<template>
  <div class="app-container">
    <div class="header-bar">
      <el-button :icon="ArrowLeft" @click="$router.push('/seckill')" text>
        返回列表
      </el-button>
      <span class="header-title">秒杀详情</span>
    </div>

    <el-card v-if="seckill" class="detail-card" shadow="never">
      <div class="detail-body">
        <div class="detail-img-wrapper">
          <img src="https://via.placeholder.com/300" class="detail-img" />
        </div>
        <div class="detail-info">
          <h2 class="product-name">商品 ID: {{ seckill.productId }}</h2>
          <el-tag type="danger" size="small" effect="dark" class="tag">限时秒杀</el-tag>

          <div class="price-section">
            <div class="current-price">
              <span class="symbol">¥</span>
              <span class="price">{{ seckill.seckillPrice }}</span>
            </div>
            <div class="original-price">原价 ¥9999</div>
          </div>

          <el-divider />

          <div class="info-grid">
            <div class="info-item">
              <span class="label">活动状态</span>
              <el-tag type="success" size="small">进行中</el-tag>
            </div>
            <div class="info-item">
              <span class="label">剩余库存</span>
              <span class="value" :class="{ 'value-danger': seckill.stock <= 5 }">
                {{ seckill.stock }} 件
              </span>
            </div>
            <div class="info-item">
              <span class="label">开始时间</span>
              <span class="value">{{ seckill.startTime }}</span>
            </div>
            <div class="info-item">
              <span class="label">结束时间</span>
              <span class="value">{{ seckill.endTime }}</span>
            </div>
          </div>

          <el-button
            type="danger"
            size="large"
            class="seckill-btn"
            @click="startSeckill"
            :loading="loading"
            :disabled="seckill.stock <= 0"
          >
            {{ seckill.stock <= 0 ? '已售罄' : '立即秒杀' }}
          </el-button>
        </div>
      </div>
    </el-card>

    <el-dialog v-model="resultVisible" width="420px" top="30vh" center :show-close="false">
      <div class="result-content">
        <el-icon class="result-icon" :size="60" color="#67c23a">
          <CircleCheckFilled />
        </el-icon>
        <h3 class="result-title">🎉 秒杀成功！</h3>
        <p class="result-msg">订单正在处理中，请稍后查看</p>
      </div>
      <template #footer>
        <el-button @click="goOrders" type="primary">查看订单</el-button>
        <el-button @click="goList">继续秒杀</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ElMessage } from 'element-plus'
import { ArrowLeft, CircleCheckFilled } from '@element-plus/icons-vue'
import { getSeckillDetailApi, doSeckillApi } from '@/api'

export default {
  name: 'SeckillDetail',
  data() {
    return {
      seckill: null,
      loading: false,
      resultVisible: false
    }
  },
  async created() {
    await this.fetchDetail()
  },
  methods: {
    async fetchDetail() {
      try {
        const res = await getSeckillDetailApi(this.$route.params.id)
        if (res.code === 200) {
          this.seckill = res.data
        }
      } catch (e) {
        ElMessage.error('获取秒杀详情失败')
      }
    },
    async startSeckill() {
      this.loading = true
      try {
        const res = await doSeckillApi(this.$route.params.id)
        if (res.code === 200) {
          this.resultVisible = true
        } else {
          ElMessage.error(res.msg)
        }
      } catch (e) {
        ElMessage.error('秒杀请求失败')
      } finally {
        this.loading = false
      }
    },
    goOrders() {
      this.resultVisible = false
      this.$router.push('/orders')
    },
    goList() {
      this.resultVisible = false
      this.$router.push('/seckill')
    }
  }
}
</script>

<style scoped>
.app-container {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}
.header-bar {
  display: flex;
  align-items: center;
  gap: 16px;
  background: #fff;
  padding: 16px 24px;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  margin-bottom: 24px;
}
.header-title {
  font-size: 16px;
  color: #303133;
  font-weight: 500;
}
.detail-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
}
.detail-body {
  display: flex;
  gap: 40px;
  padding: 20px;
}
.detail-img-wrapper {
  width: 360px;
  height: 360px;
  background: #f5f7fa;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}
.detail-img {
  max-width: 300px;
  max-height: 300px;
}
.detail-info {
  flex: 1;
  display: flex;
  flex-direction: column;
}
.product-name {
  margin: 0 0 8px;
  font-size: 22px;
  color: #303133;
}
.tag {
  align-self: flex-start;
  margin-bottom: 16px;
}
.price-section {
  display: flex;
  align-items: baseline;
  gap: 12px;
  padding: 16px;
  background: linear-gradient(135deg, #fef0f0, #fde2e2);
  border-radius: 8px;
  margin-bottom: 8px;
}
.current-price {
  display: flex;
  align-items: baseline;
}
.symbol {
  font-size: 18px;
  color: #f56c6c;
}
.price {
  font-size: 36px;
  font-weight: 700;
  color: #f56c6c;
}
.original-price {
  color: #c0c4cc;
  text-decoration: line-through;
  font-size: 14px;
}
.info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
  margin: 8px 0 20px;
}
.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 0;
  border-bottom: 1px dashed #f0f0f0;
}
.label {
  color: #909399;
  font-size: 14px;
}
.value {
  color: #303133;
  font-size: 14px;
  font-weight: 500;
}
.value-danger {
  color: #f56c6c;
}
.seckill-btn {
  width: 100%;
  height: 52px;
  font-size: 18px;
  letter-spacing: 2px;
  border-radius: 8px;
  margin-top: auto;
}
.result-content {
  text-align: center;
  padding: 20px 0;
}
.result-icon {
  margin-bottom: 16px;
}
.result-title {
  margin: 0 0 8px;
  font-size: 20px;
  color: #303133;
}
.result-msg {
  margin: 0;
  color: #909399;
}
</style>
