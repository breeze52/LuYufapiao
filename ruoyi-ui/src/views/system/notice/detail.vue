<template>
  <div class="app-container">
    <el-form ref="noticeRef" :model="form" label-width="80px">
      <el-row>
        <el-col :span="12">
          <el-form-item label="公告标题" prop="noticeTitle">
            <el-input v-model="form.noticeTitle" placeholder="请输入公告标题" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="公告类型" prop="noticeType">
            <el-select v-model="form.noticeType" placeholder="请选择">
              <el-option
                  v-for="dict in sys_notice_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
              ></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="状态">
            <el-radio-group v-model="form.status">
              <el-radio
                  v-for="dict in sys_notice_status"
                  :key="dict.value"
                  :value="dict.value"
              >{{ dict.label }}</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="内容">
            <editor v-model="form.noticeContent" :min-height="192"/>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
  </div>
</template>

<script>
import { getNotice } from "@/api/system/notice"

export default {
  name:"NoticeDetail",
  notice: ['sys_notice_type', 'sys_notice_status'],
  data(){
    return {
      form: {
        noticeId: undefined,
        noticeTitle: undefined,
        noticeType: undefined,
        noticeContent: undefined,np
        status: undefined
      }
    };
  },
created() {
  this.getInfo();
},
methods:{
  getInfo() {
    const noticeId = this.$route.params && this.$route.params.noticeId
    getNotice(noticeId).then(response => {
      this.form = response.data;
    });
  }
}
};
</script>



<style scoped lang="scss">

</style>