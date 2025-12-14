<template>
  <div class="chart-container">
    <!-- 查询条件 -->
    <el-form :inline="true" :model="queryParams" class="demo-form-inline">
      <el-form-item label="开始日期">
        <el-date-picker
            v-model="queryParams.startTime"
            type="date"
            placeholder="选择开始日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
        />
      </el-form-item>
      <el-form-item label="结束日期">
        <el-date-picker
            v-model="queryParams.endTime"
            type="date"
            placeholder="选择结束日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
      </el-form-item>
    </el-form>

    <!-- 图表区域 -->
    <el-row :gutter="20">
      <el-col :span="12">
        <div class="chart-wrapper">
          <h3>饼图示例</h3>
          <v-chart :options="pieOptions" :autoresize="true" style="height: 400px;" />
        </div>
      </el-col>
      <el-col :span="12">
        <div class="chart-wrapper">
          <h3>折线图示例</h3>
          <v-chart :options="lineOptions" :autoresize="true" style="height: 400px;" />
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>

export default {
  name: "ChartComponent",
  data() {
    return {
      // 查询参数
      queryParams: {
        startTime: this.getPastDate(7), // 默认最近7天
        endTime: this.getCurrentDate()
      },
      // 饼图配置
      pieOptions: {
        title: {
          text: '数据分布',
          left: 'center'
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b} : {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left',
          data: []
        },
        series: [
          {
            name: '数据统计',
            type: 'pie',
            radius: '55%',
            center: ['50%', '60%'],
            data: [],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      },
      // 折线图配置
      lineOptions: {
        title: {
          text: '趋势图',
          left: 'center'
        },
        tooltip: {
          trigger: 'axis'
        },
        xAxis: {
          type: 'category',
          data: [],
          name: '日期'
        },
        yAxis: {
          type: 'value',
          name: '数量'
        },
        series: [
          {
            name: '数据量',
            type: 'line',
            data: [],
            smooth: true
          }
        ],
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        }
      }
    };
  },
  created() {
    this.loadChartData();
  },
  methods: {
    // 获取当前日期
    getCurrentDate() {
      const now = new Date();
      return now.toISOString().split('T')[0];
    },
    // 获取过去N天的日期
    getPastDate(days) {
      const date = new Date();
      date.setDate(date.getDate() - days);
      return date.toISOString().split('T')[0];
    },
    // 加载图表数据
    loadChartData() {
      this.loadPieChartData();
      this.loadLineChartData();
    },
    // 加载饼图数据
    async loadPieChartData() {
      try {
        const response = await getPieChartData();
        if (response.code === 200) {
          const data = response.data;
          this.pieOptions.legend.data = data.categories;
          this.pieOptions.series[0].data = data.seriesData;
        }
      } catch (error) {
        console.error('加载饼图数据失败:', error);
      }
    },
    // 加载折线图数据
    async loadLineChartData() {
      try {
        const params = {
          startTime: this.queryParams.startTime,
          endTime: this.queryParams.endTime
        };
        const response = await getLineChartData(params);
        if (response.code === 200) {
          const data = response.data;
          this.lineOptions.xAxis.data = data.dates;
          this.lineOptions.series[0].data = data.values;
        }
      } catch (error) {
        console.error('加载折线图数据失败:', error);
      }
    },
    // 处理查询
    handleQuery() {
      this.loadLineChartData();
    }
  }
};
</script>

<style scoped>
.chart-container {
  padding: 20px;
  background: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
.chart-wrapper {
  background: #fff;
  padding: 16px 16px 0;
  margin-bottom: 20px;
  border: 1px solid #ebeef5;
  border-radius: 4px;
}
</style>