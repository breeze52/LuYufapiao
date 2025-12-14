<template>
  <div class="app-container home">
    <!-- 顶部横幅区域 -->
    <div class="banner-section">
      <el-row :gutter="20" align="middle">
        <el-col :sm="24" :lg="12" class="banner-content">
          <div class="banner-text">
            <h1 class="main-title">欢迎 <span class="user-nickname"> {{ userStore.nickName }} </span> 回来 —— 鹿屿财务管理系统</h1>
            <p class="description">
              专业的企业级后台管理系统解决方案，帮助开发者快速构建稳定可靠的Web应用
            </p>
            <div class="version-info">
              <el-tag type="danger" size="large">￥免费开源</el-tag>
              <span class="version-text">当前版本: v{{ version }}</span>
            </div>
            <div class="action-buttons">
              <el-button
                type="primary"
                icon="Cloudy"
                size="large"
                @click="goTarget('https://gitee.com/y_project/RuoYi-Vue')"
              >
                访问码云
              </el-button>
              <el-button
                icon="HomeFilled"
                size="large"
                @click="goTarget('http://ruoyi.vip')"
              >
                访问主页
              </el-button>
            </div>
          </div>
        </el-col>
        <el-col :sm="24" :lg="12" class="banner-illustration">
          <div class="illustration-container">
            <svg viewBox="0 0 500 300" xmlns="http://www.w3.org/2000/svg">
              <!-- 装饰性圆圈 -->
              <circle cx="100" cy="100" r="80" fill="#409EFF" opacity="0.1" />
              <circle cx="400" cy="200" r="60" fill="#67C23A" opacity="0.1" />

              <!-- 数据图表抽象图形 -->
              <rect x="150" y="80" width="20" height="120" rx="3" fill="#409EFF" />
              <rect x="180" y="120" width="20" height="80" rx="3" fill="#67C23A" />
              <rect x="210" y="60" width="20" height="140" rx="3" fill="#E6A23C" />
              <rect x="240" y="100" width="20" height="100" rx="3" fill="#F56C6C" />
              <rect x="270" y="70" width="20" height="130" rx="3" fill="#909399" />

              <!-- 连接线 -->
              <polyline points="160,80 190,120 220,60 250,100 280,70"
                       fill="none" stroke="#409EFF" stroke-width="2" stroke-dasharray="5,5" />

              <!-- 人物抽象图形 -->
              <circle cx="380" cy="100" r="15" fill="#409EFF" />
              <rect x="365" y="120" width="30" height="40" rx="5" fill="#67C23A" />
            </svg>
          </div>
        </el-col>
      </el-row>
    </div>

    <el-divider />

    <!-- 技术栈展示区域 -->
    <div class="tech-stack-section">
      <h2 class="section-title">技术选型</h2>
      <el-row :gutter="30">
        <el-col :xs="24" :sm="12" :md="12" :lg="6">
          <div class="tech-card">
            <div class="tech-icon backend">
              <i class="el-icon-setting"></i>
            </div>
            <h3>后端技术</h3>
            <ul>
              <li>SpringBoot</li>
              <li>Spring Security</li>
              <li>JWT</li>
              <li>MyBatis</li>
              <li>Druid</li>
              <li>Fastjson</li>
              <li>...</li>
            </ul>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="12" :lg="6">
          <div class="tech-card">
            <div class="tech-icon frontend">
              <i class="el-icon-monitor"></i>
            </div>
            <h3>前端技术</h3>
            <ul>
              <li>Vue</li>
              <li>Vuex</li>
              <li>Element-ui</li>
              <li>Axios</li>
              <li>Sass</li>
              <li>Quill</li>
              <li>...</li>
            </ul>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="12" :lg="6">
          <div class="tech-card">
            <div class="tech-icon features">
              <i class="el-icon-star-on"></i>
            </div>
            <h3>核心特性</h3>
            <ul>
              <li>权限管理</li>
              <li>代码生成</li>
              <li>定时任务</li>
              <li>系统监控</li>
              <li>日志管理</li>
              <li>在线用户</li>
              <li>...</li>
            </ul>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="12" :lg="6">
          <div class="tech-card">
            <div class="tech-icon deployment">
              <i class="el-icon-upload"></i>
            </div>
            <h3>部署支持</h3>
            <ul>
              <li>Docker</li>
              <li>Jenkins</li>
              <li>Nginx</li>
              <li>Linux</li>
              <li>Windows</li>
              <li>MySQL</li>
              <li>...</li>
            </ul>
          </div>
        </el-col>
      </el-row>
    </div>

    <el-divider />

    <!-- 功能模块区域 -->
    <div class="login-chart-container">
      <div ref="chartRef" class="chart-wrapper"></div>
    </div>
    <el-row :gutter="20">
      <el-col :xs="24" :sm="24" :md="12" :lg="8">
        <el-card class="update-log contact-card">
          <template #header>
            <div class="clearfix card-header">
              <i class="el-icon-phone"></i>
              <span>联系信息</span>
            </div>
          </template>
          <div class="body">
            <div class="contact-item">
              <i class="el-icon-s-promotion"></i>
              <div class="contact-content">
                <span>官网：</span>
                <el-link href="http://www.ruoyi.vip" target="_blank">
                  http://www.ruoyi.vip
                </el-link>
              </div>
            </div>
            <div class="contact-item">
              <i class="el-icon-user-solid"></i>
              <div class="contact-content">
                <span>QQ群：</span>
                <a href="http://qm.qq.com/cgi-bin/qm/qr?_wv=1027&k=EeCBXu51I1zPWRia2uskpjDRx6VrbnFN&authKey=Xm8yDxk0%2FyYGI11oxhXaQnTn4K7UwCk7Kn2MZTh3P1JxLctollAkyeySjnaILDkb&noverify=0&group_code=174569686" target="_blank">
                  174569686
                </a>
              </div>
            </div>
            <div class="contact-item">
              <i class="el-icon-chat-dot-round"></i>
              <div class="contact-content">
                <span>微信：</span>
                <span>/ *若依</span>
              </div>
            </div>
            <div class="contact-item">
              <i class="el-icon-money"></i>
              <div class="contact-content">
                <span>支付宝：</span>
                <span>/ *若依</span>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="24" :md="12" :lg="8">
        <el-card class="update-log">
          <template #header>
            <div class="clearfix card-header">
              <i class="el-icon-time"></i>
              <span>更新日志</span>
            </div>
          </template>
          <el-collapse accordion>
            <el-collapse-item title="v3.9.0 - 2025-05-28">
              <ol>
                <li>优化菜单搜索查询页</li>
                <li>导航栏显示昵称&设置</li>
                <li>菜单管理新增路由名称</li>
                <li>添加底部版权信息&开关</li>
                <li>分配角色禁用不允许勾选</li>
                <li>Excel导入导出支持多图片</li>
                <li>添加页签图标显示开关功能</li>
                <li>上传组件新增拖动排序属性</li>
                <li>显隐列组件支持全选/全不选</li>
                <li>初始密码支持自定义修改策略</li>
              </ol>
            </el-collapse-item>
            <el-collapse-item title="v3.8.9 - 2024-12-30">
              <ol>
                <li>用户管理支持分栏拖动</li>
                <li>修改主题样式本地读取</li>
                <li>用户头像http(s)链接支持</li>
                <li>用户管理过滤掉已禁用部门</li>
                <li>支持自定义显示Excel属性列</li>
                <li>操作日志记录DELETE请求参数</li>
                <li>白名单支持对通配符路径匹配</li>
                <li>校检文件名是否包含特殊字符</li>
                <li>代码生成创建表屏蔽违规的字符</li>
                <li>菜单面包屑导航支持多层级显示</li>
              </ol>
            </el-collapse-item>
            <el-collapse-item title="v3.8.8 - 2024-06-30">
              <ol>
                <li>菜单管理新增路由名称</li>
                <li>新增数据脱敏过滤注解</li>
                <li>用户密码新增非法字符验证</li>
                <li>限制用户操作数据权限范围</li>
                <li>代码生成新增创建表结构功能</li>
                <li>定时任务白名单配置范围缩小</li>
                <li>优化代码生成主子表关联查询方式</li>
                <li>Excel注解新增属性comboReadDict</li>
                <li>Excel注解ColumnType类型新增文本</li>
                <li>新增国际化资源文件配置</li>
              </ol>
            </el-collapse-item>
          </el-collapse>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="24" :md="12" :lg="8">
        <el-card class="update-log donate-card">
          <template #header>
            <div class="clearfix card-header">
              <i class="el-icon-present"></i>
              <span>捐赠支持</span>
            </div>
          </template>
          <div class="body">
            <div class="donate-illustration">
              <svg viewBox="0 0 200 150" xmlns="http://www.w3.org/2000/svg">
                <rect x="50" y="40" width="100" height="70" rx="5" fill="#409EFF" opacity="0.2" />
                <circle cx="100" cy="30" r="15" fill="#409EFF" />
                <rect x="70" y="60" width="60" height="8" rx="4" fill="#67C23A" />
                <rect x="70" y="75" width="40" height="8" rx="4" fill="#E6A23C" />
                <path d="M90 100 Q100 90 110 100" stroke="#F56C6C" stroke-width="3" fill="none" />
              </svg>
            </div>
            <p class="donate-text">你的支持是我们持续改进的动力</p>
            <img
              src="@/assets/images/pay.png"
              alt="donate"
              class="donate-qrcode"
            />
            <p class="donate-description">你可以请作者喝杯咖啡表示鼓励</p>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="Index">
import useAppStore from "@/store/modules/app.js";
import useUserStore from "@/store/modules/user.js";
import useSettingsStore from "@/store/modules/settings.js";
import * as echarts from 'echarts'

// 图表实例引用
const chartRef = ref(null)
let chartInstance = null

// 登录数据（模拟数据）
const loginData = [
  { date: '2023-10-01', count: 120 },
  { date: '2023-10-02', count: 132 },
  { date: '2023-10-03', count: 101 },
  { date: '2023-10-04', count: 134 },
  { date: '2023-10-05', count: 90 },
  { date: '2023-10-06', count: 230 },
  { date: '2023-10-07', count: 210 },
  { date: '2023-10-08', count: 150 },
  { date: '2023-10-09', count: 180 },
  { date: '2023-10-10', count: 200 },
  { date: '2023-10-11', count: 190 },
  { date: '2023-10-12', count: 210 },
  { date: '2023-10-13', count: 220 },
  { date: '2023-10-14', count: 230 }
]

// 初始化图表
onMounted(() => {
  initChart()
})

// 销毁图表实例
onUnmounted(() => {
  if (chartInstance) {
    chartInstance.dispose()
  }
})

// 初始化ECharts图表
function initChart() {
  if (!chartRef.value) return

  chartInstance = echarts.init(chartRef.value)

  // 图表配置项
  const option = {
    title: {
      text: '用户登录次数统计',
      subtext: '近14天登录趋势',
      left: 'center',
      textStyle: {
        fontSize: 18,
        fontWeight: 'bold'
      },
      subtextStyle: {
        color: '#666'
      }
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      },
      formatter: (params) => {
        const item = params[0]
        return `${item.name}<br/>登录次数: ${item.value}`
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: loginData.map(item => item.date),
      axisTick: {
        alignWithLabel: true
      },
      axisLabel: {
        rotate: 45,
        fontSize: 12
      }
    },
    yAxis: {
      type: 'value',
      name: '登录次数',
      nameLocation: 'middle',
      nameGap: 50
    },
    series: [{
      name: '登录次数',
      type: 'bar',
      barWidth: '60%',
      data: loginData.map(item => item.count),
      itemStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: '#83bff6' },
          { offset: 0.5, color: '#188df0' },
          { offset: 1, color: '#188df0' }
        ]),
        borderRadius: [4, 4, 0, 0]
      },
      emphasis: {
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#2378f7' },
            { offset: 0.7, color: '#2378f7' },
            { offset: 1, color: '#83bff6' }
          ])
        }
      }
    }]
  }

  // 设置图表配置
  chartInstance.setOption(option)

  // 监听窗口大小变化，自适应图表
  window.addEventListener('resize', handleResize)
}

// 处理窗口大小变化
function handleResize() {
  if (chartInstance) {
    chartInstance.resize()
  }
}

// 组件卸载时移除事件监听
onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
})

const version = ref('3.9.0')
const appStore = useAppStore()
const userStore = useUserStore()
const settingsStore = useSettingsStore()

function goTarget(url) {
  window.open(url, '__blank')
}
</script>

<style scoped lang="scss">
.login-chart-container {
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.chart-wrapper {
  width: 100%;
  height: 400px;
}
.home {
  padding: 20px;

  // 顶部横幅区域样式
  .banner-section {
    background: linear-gradient(120deg, #f8f9fa 0%, #e9ecef 100%);
    border-radius: 12px;
    padding: 40px 30px;
    margin-bottom: 30px;

    .banner-content {
      display: flex;
      align-items: center;

      .banner-text {
        .main-title {
          font-size: 32px;
          font-weight: 600;
          margin-bottom: 15px;
          color: #303133;
        }

        .description {
          font-size: 16px;
          color: #606266;
          line-height: 1.6;
          margin-bottom: 25px;
        }

        .version-info {
          display: flex;
          align-items: center;
          gap: 20px;
          margin-bottom: 30px;

          .version-text {
            font-size: 16px;
            color: #909399;
          }
        }

        .action-buttons {
          .el-button {
            margin-right: 15px;
          }
        }
      }
    }

    .banner-illustration {
      display: flex;
      align-items: center;
      justify-content: center;

      .illustration-container {
        svg {
          width: 100%;
          max-width: 400px;
          height: auto;
        }
      }
    }
  }

  // 技术栈展示区域样式
  .tech-stack-section {
    margin-bottom: 30px;

    .section-title {
      text-align: center;
      font-size: 28px;
      font-weight: 500;
      margin-bottom: 30px;
      color: #303133;
    }

    .tech-card {
      background: #ffffff;
      border-radius: 10px;
      padding: 25px 20px;
      box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
      transition: all 0.3s ease;
      height: 100%;

      &:hover {
        transform: translateY(-5px);
        box-shadow: 0 4px 20px 0 rgba(0, 0, 0, 0.15);
      }

      .tech-icon {
        width: 60px;
        height: 60px;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        margin: 0 auto 20px;
        font-size: 28px;
        color: white;

        &.backend {
          background: linear-gradient(135deg, #409EFF, #1a73e8);
        }

        &.frontend {
          background: linear-gradient(135deg, #67C23A, #40981d);
        }

        &.features {
          background: linear-gradient(135deg, #E6A23C, #cf851e);
        }

        &.deployment {
          background: linear-gradient(135deg, #909399, #6b6d71);
        }
      }

      h3 {
        text-align: center;
        font-size: 20px;
        margin-bottom: 20px;
        color: #303133;
      }

      ul {
        list-style: none;
        padding: 0;
        margin: 0;

        li {
          padding: 8px 0;
          text-align: center;
          color: #606266;
          border-bottom: 1px dashed #ebeef5;

          &:last-child {
            border-bottom: none;
          }
        }
      }
    }
  }

  // 卡片统一样式
  .el-card {
    border-radius: 12px;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
    border: none;
    margin-bottom: 20px;

    :deep(.el-card__header) {
      border-bottom: 1px solid #ebeef5;
      padding: 15px 20px;
    }
  }

  // 卡片头部样式
  .card-header {
    font-size: 18px;
    font-weight: 500;

    i {
      margin-right: 10px;
      color: #409EFF;
    }
  }

  // 联系信息卡片样式
  .contact-card {
    .contact-item {
      display: flex;
      align-items: flex-start;
      margin-bottom: 20px;

      &:last-child {
        margin-bottom: 0;
      }

      i {
        font-size: 18px;
        color: #409EFF;
        margin-right: 15px;
        margin-top: 3px;
      }

      .contact-content {
        flex: 1;

        span {
          color: #606266;
        }

        a, .el-link {
          color: #409EFF;
          text-decoration: none;

          &:hover {
            color: #66b1ff;
          }
        }
      }
    }
  }

  // 捐赠卡片样式
  .donate-card {
    text-align: center;

    .donate-illustration {
      margin: 20px auto;
      width: 150px;
      height: 120px;

      svg {
        width: 100%;
        height: 100%;
      }
    }

    .donate-text {
      font-size: 16px;
      color: #606266;
      margin-bottom: 20px;
    }

    .donate-qrcode {
      max-width: 200px;
      margin: 0 auto 15px;
      display: block;
    }

    .donate-description {
      color: #909399;
      font-size: 14px;
    }
  }

  // 响应式设计
  @media (max-width: 768px) {
    .banner-section {
      padding: 20px 15px;

      .banner-content {
        text-align: center;

        .main-title {
          font-size: 24px;
        }

        .description {
          font-size: 14px;
        }
      }

      .action-buttons {
        .el-button {
          display: block;
          width: 100%;
          margin-bottom: 10px;

          &:last-child {
            margin-bottom: 0;
          }
        }
      }
    }

    .tech-stack-section {
      .section-title {
        font-size: 24px;
      }
    }
  }

  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }

  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }



  ul {
    list-style-type: none;
    padding: 0;
    margin: 0;
  }

  h4 {
    margin-top: 0px;
  }

  p {
    margin-top: 10px;

    b {
      font-weight: 700;
    }
  }

  .update-log {
    ol {
      display: block;
      list-style-type: decimal;
      margin-block-start: 1em;
      margin-block-end: 1em;
      margin-inline-start: 0;
      margin-inline-end: 0;
      padding-inline-start: 40px;
    }
  }
}
</style>
