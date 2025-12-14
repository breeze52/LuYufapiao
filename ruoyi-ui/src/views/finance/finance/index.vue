<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="所属公司" prop="comname">
        <el-input
          v-model="queryParams.comname"
          placeholder="请输入所属公司"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属部门" prop="dep">
        <el-input
          v-model="queryParams.dep"
          placeholder="请输入所属部门"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户姓名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入客户姓名"
          clearable
          @keyup.enter="handleQuery"
        />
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
          v-hasPermi="['finance:finance:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['finance:finance:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['finance:finance:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['finance:finance:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="financeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" />
      <el-table-column label="所属公司" align="center" prop="comname" />
      <el-table-column label="所属部门" align="center" prop="dep" />
      <el-table-column label="客户姓名" align="center" prop="name" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['finance:finance:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['finance:finance:remove']">删除</el-button>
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

    <!-- 添加或修改账套管理对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="financeRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="所属公司" prop="comname">
          <el-input v-model="form.comname" placeholder="请输入所属公司" />
        </el-form-item>
        <el-form-item label="所属部门" prop="dep">
          <el-input v-model="form.dep" placeholder="请输入所属部门" />
        </el-form-item>
        <el-form-item label="客户姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入客户姓名" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
        </el-form-item>
        <el-divider content-position="center">账套管理信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="Plus" @click="handleAddLyFinanceSon">添加</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="Delete" @click="handleDeleteLyFinanceSon">删除</el-button>
          </el-col>
        </el-row>
        <el-table :data="lyFinanceSonList" :row-class-name="rowLyFinanceSonIndex" @selection-change="handleLyFinanceSonSelectionChange" ref="lyFinanceSon">
          <el-table-column type="selection" width="50" align="center" />
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="名目" prop="item" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.item" placeholder="请输入名目" />
            </template>
          </el-table-column>
          <el-table-column label="规格" prop="spec" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.spec" placeholder="请输入规格" />
            </template>
          </el-table-column>
          <el-table-column label="数量" prop="number" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.number" placeholder="请输入数量" />
            </template>
          </el-table-column>
          <el-table-column label="单价" prop="price" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.price" placeholder="请输入单价" />
            </template>
          </el-table-column>
          <el-table-column label="总价" prop="total" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.total" placeholder="请输入总价" />
            </template>
          </el-table-column>
          <el-table-column label="开票状态" prop="type" width="150">
            <template #default="scope">
              <el-select v-model="scope.row.type" placeholder="请选择开票状态">
                <el-option
                  v-for="dict in ly_pay_fapiao"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="备注" prop="remark" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.remark" placeholder="请输入备注" />
            </template>
          </el-table-column>
        </el-table>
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

<script setup name="Finance">
import { listFinance, getFinance, delFinance, addFinance, updateFinance } from "@/api/finance/finance"

const { proxy } = getCurrentInstance()
const { ly_pay_fapiao } = proxy.useDict('ly_pay_fapiao')

const financeList = ref([])
const lyFinanceSonList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const checkedLyFinanceSon = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    comname: null,
    dep: null,
    name: null,
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询账套管理列表 */
function getList() {
  loading.value = true
  listFinance(queryParams.value).then(response => {
    financeList.value = response.rows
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
    comname: null,
    dep: null,
    name: null,
    createTime: null,
    updateBy: null,
    updateTime: null,
    remark: null
  }
  lyFinanceSonList.value = []
  proxy.resetForm("financeRef")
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
  title.value = "添加账套管理"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getFinance(_id).then(response => {
    form.value = response.data
    lyFinanceSonList.value = response.data.lyFinanceSonList
    open.value = true
    title.value = "修改账套管理"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["financeRef"].validate(valid => {
    if (valid) {
      form.value.lyFinanceSonList = lyFinanceSonList.value
      if (form.value.id != null) {
        updateFinance(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addFinance(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除账套管理编号为"' + _ids + '"的数据项？').then(function() {
    return delFinance(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 账套管理序号 */
function rowLyFinanceSonIndex({ row, rowIndex }) {
  row.index = rowIndex + 1
}

/** 账套管理添加按钮操作 */
function handleAddLyFinanceSon() {
  let obj = {}
  obj.item = ""
  obj.spec = ""
  obj.number = ""
  obj.price = ""
  obj.total = ""
  obj.type = ""
  obj.remark = ""
  lyFinanceSonList.value.push(obj)
}

/** 账套管理删除按钮操作 */
function handleDeleteLyFinanceSon() {
  if (checkedLyFinanceSon.value.length == 0) {
    proxy.$modal.msgError("请先选择要删除的账套管理数据")
  } else {
    const lyFinanceSons = lyFinanceSonList.value
    const checkedLyFinanceSons = checkedLyFinanceSon.value
    lyFinanceSonList.value = lyFinanceSons.filter(function(item) {
      return checkedLyFinanceSons.indexOf(item.index) == -1
    })
  }
}

/** 复选框选中数据 */
function handleLyFinanceSonSelectionChange(selection) {
  checkedLyFinanceSon.value = selection.map(item => item.index)
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('finance/finance/export', {
    ...queryParams.value
  }, `finance_${new Date().getTime()}.xlsx`)
}

getList()
</script>
