<template>
  <div class="category-page">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">
          <span class="page-title__icon">📁</span>
          分类：{{ categoryName }}
        </h1>
        <p class="page-subtitle">共 {{ total }} 篇文章</p>
      </div>
      
      <div class="page-layout">
        <section class="page-main">
          <div v-if="loading" class="loading">
            <div class="loading__spinner"></div>
            <span>加载中...</span>
          </div>
          
          <div v-else-if="articles.length" class="articles-list">
            <ArticleCard 
              v-for="article in articles" 
              :key="article.id" 
              :article="article"
            />
          </div>
          
          <div v-else class="empty">
            <p>该分类下暂无文章</p>
            <router-link to="/">返回首页</router-link>
          </div>
          
          <Pagination 
            v-if="totalPages > 1"
            :current-page="currentPage"
            :total-pages="totalPages"
            @page-change="handlePageChange"
          />
        </section>
        
        <Sidebar class="page-sidebar" />
      </div>
    </div>
  </div>
</template>

<script>
import ArticleCard from '../components/ArticleCard.vue'
import Sidebar from '../components/Sidebar.vue'
import Pagination from '../components/Pagination.vue'
import { articleApi, categoryApi } from '../api'

export default {
  name: 'Category',
  components: {
    ArticleCard,
    Sidebar,
    Pagination
  },
  data() {
    return {
      articles: [],
      categoryName: '',
      loading: true,
      currentPage: 0,
      totalPages: 0,
      total: 0,
      pageSize: 10
    }
  },
  created() {
    this.loadData()
  },
  watch: {
    '$route.params.id': 'loadData'
  },
  methods: {
    async loadData() {
      const categoryId = this.$route.params.id
      this.loading = true
      
      try {
        const [categoryRes, articlesRes] = await Promise.all([
          categoryApi.getById(categoryId),
          articleApi.getByCategory(categoryId, this.currentPage, this.pageSize)
        ])
        
        if (categoryRes.data) {
          this.categoryName = categoryRes.data.name
        }
        
        if (articlesRes.data) {
          this.articles = articlesRes.data.content || []
          this.totalPages = articlesRes.data.totalPages || 0
          this.total = articlesRes.data.totalElements || 0
        }
      } catch (error) {
        console.error('Failed to load category:', error)
      } finally {
        this.loading = false
      }
    },
    handlePageChange(page) {
      this.currentPage = page
      this.loadData()
      window.scrollTo({ top: 0, behavior: 'smooth' })
    }
  }
}
</script>

<style lang="scss" scoped>
@import './shared-page-styles.scss';

.articles-list {
  display: flex;
  flex-direction: column;
  gap: $spacing-lg;
}
</style>
