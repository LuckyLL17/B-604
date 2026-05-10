<template>
  <div class="search-page">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">
          <span class="page-title__icon">🔍</span>
          搜索：{{ keyword }}
        </h1>
        <p class="page-subtitle">找到 {{ total }} 篇相关文章</p>
      </div>
      
      <div class="page-layout">
        <section class="page-main">
          <div v-if="loading" class="loading">
            <div class="loading__spinner"></div>
            <span>搜索中...</span>
          </div>
          
          <div v-else-if="articles.length" class="articles-list">
            <ArticleCard 
              v-for="article in articles" 
              :key="article.id" 
              :article="article"
            />
          </div>
          
          <div v-else class="empty">
            <svg viewBox="0 0 24 24" width="64" height="64">
              <path fill="currentColor" d="M15.5 14h-.79l-.28-.27C15.41 12.59 16 11.11 16 9.5 16 5.91 13.09 3 9.5 3S3 5.91 3 9.5 5.91 16 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z"/>
            </svg>
            <p>没有找到相关文章</p>
            <p class="empty__hint">试试其他关键词？</p>
            <router-link to="/" class="empty__link">返回首页</router-link>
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
import { articleApi } from '../api'

export default {
  name: 'Search',
  components: {
    ArticleCard,
    Sidebar,
    Pagination
  },
  data() {
    return {
      articles: [],
      keyword: '',
      loading: true,
      currentPage: 0,
      totalPages: 0,
      total: 0,
      pageSize: 10
    }
  },
  created() {
    this.keyword = this.$route.query.q || ''
    this.search()
  },
  watch: {
    '$route.query.q': function(newVal) {
      this.keyword = newVal || ''
      this.currentPage = 0
      this.search()
    }
  },
  methods: {
    async search() {
      if (!this.keyword) {
        this.articles = []
        this.loading = false
        return
      }
      
      this.loading = true
      
      try {
        const res = await articleApi.search(this.keyword, this.currentPage, this.pageSize)
        
        if (res.data) {
          this.articles = res.data.content || []
          this.totalPages = res.data.totalPages || 0
          this.total = res.data.totalElements || 0
        }
      } catch (error) {
        console.error('Failed to search:', error)
      } finally {
        this.loading = false
      }
    },
    handlePageChange(page) {
      this.currentPage = page
      this.search()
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

.empty {
  &__hint {
    font-size: 0.9rem;
    color: $color-text-muted;
    margin-top: $spacing-sm;
  }
  
  &__link {
    display: inline-block;
    margin-top: $spacing-lg;
    padding: $spacing-sm $spacing-lg;
    background: $color-ink-dark;
    color: $color-paper;
    border-radius: $radius-md;
    
    &:hover {
      background: $color-accent;
    }
  }
}
</style>
