<template>
  <div class="app-container">
    <div class="header-bar">
      <div class="header-left">
        <h2 class="header-title">🔥 限时秒杀</h2>
        <span class="header-subtitle">每日精选好货，限时抢购</span>
      </div>
      <div class="header-right">
        <el-button @click="$router.push('/orders')" :icon="List">
          我的订单
        </el-button>
        <el-button @click="logout" type="danger" plain :icon="SwitchButton">
          退出登录
        </el-button>
      </div>
    </div>

    <div v-if="seckillList.length" class="seckill-grid">
      <div
        v-for="item in seckillList"
        :key="item.id"
        class="seckill-card"
        @click="$router.push('/seckill/' + item.id)"
      >
        <div class="card-img">
          <img src="https://via.placeholder.com/200" alt="product" />
          <span class="card-tag">限时秒杀</span>
        </div>
        <div class="card-body">
          <h3 class="card-title">商品 ID: {{ item.productId }}</h3>
          <div class="card-price-row">
            <span class="price-now">¥{{ item.seckillPrice }}</span>
            <span class="price-original">¥9999</span>
          </div>
          <div class="card-footer">
            <span class="stock" :class="{ 'stock-low': item.stock <= 5 }">
              库存 {{ item.stock }}
            </span>
            <el-button type="danger" size="small" round @click.stop="$router.push('/seckill/' + item.id)">
              立即抢购
            </el-button>
          </div>
        </div>
      </div>
    </div>

    <el-empty v-else-if="!loading" description="暂无秒杀活动" />

    <div class="footer-bar">
      <span>电商秒杀系统 © 2026 - 微服务 + 消息队列架构实践</span>
    </div>
  </div>
</template>

<script>
import { ElMessage } from 'element-plus'
import { List, SwitchButton } from '@element-plus/icons-vue'
import { getSeckillListApi } from '@/api'

export default {
  name: 'SeckillList',
  data() {
    return {
      seckillList: [],
      loading: true
    }
  },
  async created() {
    await this.fetchList()
  },
  methods: {
    async fetchList() {
      try {
        const res = await getSeckillListApi()
        if (res.code === 200) {
          this.seckillList = Object.values(res.data || res)
        }
      } catch (e) {
        ElMessage.error('获取秒杀列表失败')
      } finally {
        this.loading = false
      }
    },
    logout() {
      localStorage.removeItem('token')
      localStorage.removeItem('userId')
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.app-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.header-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: #fff;
  padding: 20px 30px;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  margin-bottom: 24px;
}
.header-left {
  display: flex;
  align-items: baseline;
  gap: 12px;
}
.header-title {
  margin: 0;
  font-size: 22px;
  color: #303133;
}
.header-subtitle {
  color: #909399;
  font-size: 14px;
}
.header-right {
  display: flex;
  gap: 10px;
}
.seckill-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  flex: 1;
}
.seckill-card {
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
}
.seckill-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 12px 32px rgba(0, 0, 0, 0.12);
}
.card-img {
  position: relative;
  height: 200px;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
}
.card-img img {
  max-width: 160px;
  max-height: 160px;
}
.card-tag {
  position: absolute;
  top: 12px;
  left: 12px;
  background: linear-gradient(135deg, #f56c6c, #e64545);
  color: #fff;
  padding: 4px 12px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 600;
}
.card-body {
  padding: 16px 20px 20px;
}
.card-title {
  margin: 0 0 12px;
  font-size: 16px;
  color: #303133;
  font-weight: 500;
}
.card-price-row {
  display: flex;
  align-items: baseline;
  gap: 8px;
  margin-bottom: 12px;
}
.price-now {
  color: #f56c6c;
  font-size: 24px;
  font-weight: 700;
}
.price-original {
  color: #c0c4cc;
  font-size: 14px;
  text-decoration: line-through;
}
.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.stock {
  color: #909399;
  font-size: 13px;
}
.stock.stock-low {
  color: #e6a23c;
  font-weight: 600;
}
.footer-bar {
  text-align: center;
  padding: 30px 0 10px;
  color: #c0c4cc;
  font-size: 13px;
}
</style>
