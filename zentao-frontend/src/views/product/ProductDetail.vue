<template>
  <div class="product-detail">
    <el-card shadow="hover">
      <div slot="header">
        <el-button icon="el-icon-back" size="small" @click="handleBack">返回</el-button>
        <span style="margin-left: 16px;">产品详情</span>
      </div>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="产品名称">{{ product.name }}</el-descriptions-item>
        <el-descriptions-item label="产品编码">{{ product.code }}</el-descriptions-item>
        <el-descriptions-item label="负责人">{{ product.ownerName }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <status-tag :value="product.status" />
        </el-descriptions-item>
        <el-descriptions-item label="描述" :span="2">{{ product.description || '暂无描述' }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ product.createTime }}</el-descriptions-item>
      </el-descriptions>

      <div style="margin-top: 20px;">
        <el-button type="primary" @click="handleViewStories">查看需求</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import { fetchProductDetail } from '@/api/product'
import StatusTag from '@/components/StatusTag.vue'

export default {
  name: 'ProductDetail',
  components: {
    StatusTag
  },
  data() {
    return {
      product: {}
    }
  },
  created() {
    this.fetchDetail()
  },
  methods: {
    fetchDetail() {
      const id = this.$route.params.id
      fetchProductDetail(id).then(res => {
        this.product = res.data || {}
      })
    },
    handleBack() {
      this.$router.push('/product/list')
    },
    handleViewStories() {
      this.$router.push(`/product/${this.$route.params.id}/stories`)
    }
  }
}
</script>

<style scoped>
</style>
