<script lang="ts">
import * as echarts from 'echarts';
const option = {
  title: {
    text: '开票数量统计图',
    left: 'center'
  },
  tooltip: {
    trigger: 'axis'
  },
  legend: {
    left: 'left'
  },
  xAxis: {
    name: '开票日期',
    type: 'category',
    data: ['周一', '周二', '周三', '周四', '周五', '周六', '周天']
  },
  yAxis: {
    type: 'value'
  },
  series: [
    {
      name: '普票',
      data: [15, 20, 28, 28, 35, 47, 26],
      type: 'line',
      smooth: true
    },
    {
      name: '专票',
      data: [20, 30, 24, 21, 13, 17, 26],
      type: 'line',
      smooth: true
    }
  ]
};
const option1 = {
  title: {
    text: '开票金额统计图',
    left: 'center'
  },
  tooltip: {
    trigger: 'axis'
  },
  legend: {
    left: 'left'
  },
  xAxis: {
    name: '发票类型',
    type: 'category',
    data: ['一季度', '二季度', '三季度', '四季度']
  },
  yAxis: {
    type: 'value'
  },
  series: [
    {
      name: '普票',
      data: [288, 170, 230,240],
      type: 'bar',
      smooth: true
    },
    {
      name: '专票',
      data: [170, 20, 28,46],
      type: 'bar',
      smooth: true
    },
    {
      name: '红票',
      data: [230, 20, 28,0],
      type: 'bar',
      smooth: true
    }
  ]
};
const option2 = {
  title: {
    text: '发票到账状态占比图',
    subtext: '当月发票统计',
    left: 'center'
  },
  tooltip: {
    trigger: 'item'
  },
  legend: {
    orient: 'vertical',
    left: 'left'
  },
  series: [
    {
      name: '到账状态',
      type: 'pie',
      radius: '50%',
      data: [
        { value: 1048, name: '已到账' },
        { value: 735, name: '未到账' },
        { value: 580, name: '冲红票' }
      ],
      emphasis: {
        itemStyle: {
          shadowBlur: 10,
          shadowOffsetX: 0,
          shadowColor: 'rgba(0, 0, 0, 0.5)'
        }
      }
    }
  ]
};


export default {
  name: 'Charts',
  data() {
    return {}
  },
  mounted() {
    let lineDom = document.getElementById('line');
    let lineChart = echarts.init(lineDom);
    lineChart.setOption(option);

    let barDom = document.getElementById('bar');
    let barChart = echarts.init(barDom);
    barChart.setOption(option1);

    let pieDom = document.getElementById('pie');
    let pieChart = echarts.init(pieDom);
    pieChart.setOption(option2);

  },
  methods: {}
}


</script>

<template>
<el-row :gutter="10">
  <el-col :span="12">
    <el-card>
      <div style="width: 100%;height: 400px" id="line"></div>
    </el-card>
  </el-col>

  <el-col :span="12">
    <el-card>
      <div style="width: 100%;height: 400px" id="bar"></div>
    </el-card>
  </el-col>
</el-row>
  <el-row :gutter="10" style="margin: 10px -4px">
    <el-col :span="12">
      <el-card>
        <div style="width: 100%;height: 400px" id="pie"></div>
      </el-card>
    </el-col>

    <el-col :span="12">
      <el-card>

      </el-card>
    </el-col>
  </el-row>
</template>

<style scoped lang="scss">

</style>