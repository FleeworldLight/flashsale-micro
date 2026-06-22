<template>
  <div class="login-body">
    <div class="login-bg"></div>
    <div class="login-container">
      <div class="login-card">
        <div class="login-header">
          <h2 class="login-title">电商秒杀系统</h2>
          <p class="login-desc">微服务架构 · 消息队列 · 高并发秒杀</p>
        </div>
        <el-form ref="formRef" :model="form" :rules="rules" class="login-form">
          <el-form-item prop="username">
            <el-input
              v-model="form.username"
              placeholder="用户名"
              :prefix-icon="User"
              size="large"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="form.password"
              type="password"
              placeholder="密码"
              :prefix-icon="Lock"
              show-password
              size="large"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" size="large" class="login-btn" @click="handleLogin" :loading="loading">
              登 录
            </el-button>
          </el-form-item>
        </el-form>
        <div class="login-footer">
          <span class="tips">测试账号: admin / 123456</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { loginApi } from '@/api'

export default {
  name: 'Login',
  data() {
    return {
      form: { username: 'admin', password: '123456' },
      loading: false,
      rules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
      }
    }
  },
  methods: {
    async handleLogin() {
      this.$refs.formRef.validate(async valid => {
        if (!valid) return
        this.loading = true
        try {
          const res = await loginApi(this.form)
          if (res.code === 200) {
            localStorage.setItem('token', res.data.token)
            localStorage.setItem('userId', String(res.data.userId))
            ElMessage.success('登录成功')
            const redirect = this.$route.query.redirect || '/seckill'
            this.$router.push(redirect)
          } else {
            ElMessage.error(res.msg)
          }
        } catch (e) {
          ElMessage.error('登录失败')
        } finally {
          this.loading = false
        }
      })
    }
  }
}
</script>

<style scoped>
.login-body {
  position: relative;
  height: 100vh;
  overflow: hidden;
}
.login-bg {
  position: absolute;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}
.login-container {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  z-index: 1;
}
.login-card {
  width: 420px;
  padding: 50px 40px 30px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 12px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
}
.login-header {
  text-align: center;
  margin-bottom: 40px;
}
.login-title {
  margin: 0 0 8px;
  font-size: 28px;
  font-weight: 600;
  background: linear-gradient(135deg, #667eea, #764ba2);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}
.login-desc {
  margin: 0;
  color: #999;
  font-size: 14px;
}
.login-form {
  margin-bottom: 20px;
}
.login-btn {
  width: 100%;
  font-size: 16px;
  letter-spacing: 2px;
  height: 48px;
  border-radius: 8px;
}
.login-footer {
  text-align: center;
}
.tips {
  color: #bbb;
  font-size: 12px;
}
</style>
