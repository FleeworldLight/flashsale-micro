<template>
  <div class="app-container">
    <div class="header-bar">
      <div class="header-left">
        <h2 class="header-title">📋 我的订单</h2>
        <span class="header-subtitle">共 {{ orders.length }} 笔订单</span>
      </div>
      <div class="header-right">
        <el-button @click="$router.push('/seckill')" :icon="ShoppingCart">
          继续秒杀
        </el-button>
      </div>
    </div>

    <el-card shadow="never" class="table-card">
      <el-table :data="orders" stripe style="width: 100%" v-loading="loading" empty-text="暂无订单数据">
        <el-table-column prop="orderNo" label="订单号" width="220" />
        <el-table-column prop="productId" label="商品ID" width="100" align="center" />
        <el-table-column label="金额" width="140" align="center">
          <template #default="scope">
            <span style="color: #f56c6c; font-weight: 600">¥{{ scope.row.price }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="quantity" label="数量" width="80" align="center" />
        <el-table-column label="状态" width="120" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'warning'" effect="plain" size="large">
              {{ scope.row.status === 1 ? '已支付' : '待支付' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" min-width="180" align="center" />
      </el-table>
    </el-card>

    <div class="footer-bar">
      <span>电商秒杀系统 © 2026 - 微服务 + 消息队列架构实践</span>
    </div>
  </div>
</template>

<script>
import { ElMessage } from 'element-plus'
import { ShoppingCart } from '@element-plus/icons-vue'
import { getOrderListApi } from '@/api'

export default {
  name: 'OrderList',
  data() {
    return {
      orders: [],
      loading: true
    }
  },
  async created() {
    await this.fetchOrders()
    if (this.orders.length === 0) {
      setTimeout(() => { this.fetchOrders() }, 2000)
    }
  },
  methods: {
    async fetchOrders() {
      try {
        const res = await getOrderListApi()
        if (res.code === 200) {
          this.orders = res.data || []
        }
      } catch (e) {
        ElMessage.error('获取订单列表失败')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.app-container {
  max-width: 1000px;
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
.table-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  flex: 1;
}
.footer-bar {
  text-align: center;
  padding: 30px 0 10px;
  color: #c0c4cc;
  font-size: 13px;
}
</style>
