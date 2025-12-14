<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="数电票id" prop="faid">
        <el-input
            v-model="queryParams.faid"
            placeholder="请输入数电票id"
            clearable
            @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发票金额" prop="famoney">
        <el-input
            v-model="queryParams.famoney"
            placeholder="请输入发票金额"
            clearable
            @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发票状态" prop="fatype">
        <el-select v-model="queryParams.fatype" placeholder="请选择发票状态" clearable>
          <el-option
              v-for="dict in ly_fapiao_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="发票类型" prop="fastyle">
        <el-select v-model="queryParams.fastyle" placeholder="请选择发票类型" clearable>
          <el-option
              v-for="dict in ly_fapiao_style"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="发票联系人" prop="fauser">
        <el-input
            v-model="queryParams.fauser"
            placeholder="请输入发票联系人"
            clearable
            @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开票日期" prop="facreatime">
        <el-date-picker clearable
                        v-model="queryParams.facreatime"
                        type="date"
                        value-format="YYYY-MM-DD"
                        placeholder="请选择开票日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="到账状态" prop="famoneytype">
        <el-select v-model="queryParams.famoneytype" placeholder="请选择到账状态" clearable>
          <el-option
              v-for="dict in ly_fapiao_money"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
            type="primary"
            plain
            icon="Plus"
            @click="handleAdd"
            v-hasPermi="['fapiao:fapiao:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="Edit"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['fapiao:fapiao:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="danger"
            plain
            icon="Delete"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['fapiao:fapiao:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="Download"
            @click="handleExport"
            v-hasPermi="['fapiao:fapiao:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="fapiaoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="数电票id" align="center" prop="faid" />
      <el-table-column label="发票内容" align="center" prop="facon" />
      <el-table-column label="发票金额" align="center" prop="famoney">
        <template #default="scope">
          <span>¥ {{ parseFloat(scope.row.famoney || 0).toFixed(2) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="发票状态" align="center" prop="fatype">
        <template #default="scope">
          <dict-tag :options="ly_fapiao_type" :value="scope.row.fatype"/>
        </template>
      </el-table-column>
      <el-table-column label="发票类型" align="center" prop="fastyle">
        <template #default="scope">
          <dict-tag :options="ly_fapiao_style" :value="scope.row.fastyle"/>
        </template>
      </el-table-column>
      <el-table-column label="发票联系人" align="center" prop="fauser" />
      <el-table-column label="开票日期" align="center" prop="facreatime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.facreatime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="到账日期" align="center" prop="fagetime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.fagetime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="到账状态" align="center" prop="famoneytype">
        <template #default="scope">
          <dict-tag :options="ly_fapiao_money" :value="scope.row.famoneytype"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="图片" align="center" prop="images" width="100">
        <template #default="scope">
          <image-preview :src="scope.row.images" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['fapiao:fapiao:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['fapiao:fapiao:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
        v-show="total>0"
        :total="total"
        v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改发票管理对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="fapiaoRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="数电票id" prop="faid">
          <el-input v-model="form.faid" placeholder="请输入数电票id" />
        </el-form-item>
        <el-form-item label="发票内容" prop="facon">
          <el-input v-model="form.facon" placeholder="请输入发票内容" />
        </el-form-item>
        <el-form-item label="发票金额" prop="famoney">
          <el-input v-model="form.famoney" placeholder="请输入发票金额" />
        </el-form-item>
        <el-form-item label="发票状态" prop="fatype">
          <el-select v-model="form.fatype" placeholder="请选择发票状态">
            <el-option
                v-for="dict in ly_fapiao_type"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="发票类型" prop="fastyle">
          <el-select v-model="form.fastyle" placeholder="请选择发票类型">
            <el-option
                v-for="dict in ly_fapiao_style"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="发票联系人" prop="fauser">
          <el-input v-model="form.fauser" placeholder="请输入发票联系人" />
        </el-form-item>
        <el-form-item label="开票日期" prop="facreatime">
          <el-date-picker clearable
                          v-model="form.facreatime"
                          type="date"
                          value-format="YYYY-MM-DD"
                          placeholder="请选择开票日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="到账日期" prop="fagetime">
          <el-date-picker clearable
                          v-model="form.fagetime"
                          type="date"
                          value-format="YYYY-MM-DD"
                          placeholder="请选择到账日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="到账状态" prop="famoneytype">
          <el-select v-model="form.famoneytype" placeholder="请选择到账状态">
            <el-option
                v-for="dict in ly_fapiao_money"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="图片" prop="images">
          <image-upload v-model="form.images"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Fapiao">
import { listFapiao, getFapiao, delFapiao, addFapiao, updateFapiao } from "@/api/fapiao/fapiao"

const { proxy } = getCurrentInstance()
const { ly_fapiao_style, ly_fapiao_type, ly_fapiao_money } = proxy.useDict('ly_fapiao_style', 'ly_fapiao_type', 'ly_fapiao_money')

const fapiaoList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    faid: null,
    famoney: null,
    fatype: null,
    fastyle: null,
    fauser: null,
    facreatime: null,
    famoneytype: null,
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询发票管理列表 */
function getList() {
  loading.value = true
  listFapiao(queryParams.value).then(response => {
    fapiaoList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

// 取消按钮
function cancel() {
  open.value = false
  reset()
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    faid: null,
    facon: null,
    famoney: null,
    fatype: null,
    fastyle: null,
    fauser: null,
    facreatime: null,
    fagetime: null,
    famoneytype: null,
    remark: null,
    images: null
  }
  proxy.resetForm("fapiaoRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加发票管理"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getFapiao(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改发票管理"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["fapiaoRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateFapiao(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addFapiao(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除发票管理编号为"' + _ids + '"的数据项？').then(function() {
    return delFapiao(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('fapiao/fapiao/export', {
    ...queryParams.value
  }, `fapiao_${new Date().getTime()}.xlsx`)
}

getList()
</script>
