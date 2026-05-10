<template>
  <div class="home">
    <!-- 顶部横幅 -->
    <section class="hero">
      <div class="hero__bg">
        <div class="hero__pattern"></div>
      </div>
      <div class="container hero__content">
        <h1 class="hero__title">
          <span class="hero__title-line">笔墨生花</span>
          <span class="hero__title-line hero__title-line--accent">思绪成章</span>
        </h1>
        <p class="hero__subtitle">记录技术之旅，分享学习心得，沉淀生活感悟</p>
        <div class="hero__scroll" @click="scrollToContent">
          <svg viewBox="0 0 24 24" width="32" height="32">
            <path fill="currentColor" d="M7.41 8.59L12 13.17l4.59-4.58L18 10l-6 6-6-6 1.41-1.41z"/>
          </svg>
        </div>
      </div>
    </section>
    
    <!-- 主要内容 -->
    <div class="container">
      <div class="home__layout">
        <!-- 文章列表 -->
        <section class="home__main">
          <div class="section-header">
            <h2 class="section-title">最新文章</h2>
            <div class="section-line"></div>
          </div>
          
          <div v-if="loading" class="loading">
            <div class="loading__spinner"></div>
            <span>加载中...</span>
          </div>
          
          <div v-else-if="articles.length" class="articles-grid">
            <ArticleCard 
              v-for="(article, index) in articles" 
              :key="article.id" 
              :article="article"
              :featured="index === 0"
            />
          </div>
          
          <div v-else class="empty">
            <svg viewBox="0 0 24 24" width="64" height="64">
              <path fill="currentColor" d="M14 2H6c-1.1 0-1.99.9-1.99 2L4 20c0 1.1.89 2 1.99 2H18c1.1 0 2-.9 2-2V8l-6-6zm2 16H8v-2h8v2zm0-4H8v-2h8v2zm-3-5V3.5L18.5 9H13z"/>
            </svg>
            <p>暂无文章</p>
          </div>
          
          <Pagination 
            v-if="totalPages > 1"
            :current-page="currentPage"
            :total-pages="totalPages"
            @page-change="handlePageChange"
          />
        </section>
        
        <!-- 侧边栏 -->
        <Sidebar class="home__sidebar" />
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
  name: 'Home',
  components: {
    ArticleCard,
    Sidebar,
    Pagination
  },
  data() {
    return {
      articles: [],
      loading: true,
      currentPage: 0,
      totalPages: 0,
      pageSize: 10
    }
  },
  created() {
    this.loadArticles()
  },
  methods: {
    async loadArticles() {
      this.loading = true
      try {
        const res = await articleApi.getList(this.currentPage, this.pageSize)
        if (res.data) {
          this.articles = res.data.content || []
          this.totalPages = res.data.totalPages || 0
        }
      } catch (error) {
        console.error('Failed to load articles:', error)
      } finally {
        this.loading = false
      }
    },
    handlePageChange(page) {
      this.currentPage = page
      this.loadArticles()
      window.scrollTo({ top: 400, behavior: 'smooth' })
    },
    scrollToContent() {
      window.scrollTo({ top: 500, behavior: 'smooth' })
    }
  }
}
</script>

<style lang="scss" scoped>
.home {
  &__layout {
    display: flex;
    gap: $spacing-xl;
    
    @media (max-width: $breakpoint-lg) {
      flex-direction: column;
    }
  }
  
  &__main {
    flex: 1;
    min-width: 0;
  }
  
  &__sidebar {
    flex-shrink: 0;
    
    @media (max-width: $breakpoint-lg) {
      width: 100%;
    }
  }
}

.hero {
  position: relative;
  height: 500px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: $spacing-xxl;
  overflow: hidden;
  
  &__bg {
    position: absolute;
    inset: 0;
    background: linear-gradient(135deg, $color-ink-dark 0%, $color-ink-medium 50%, $color-ink-light 100%);
    
    &::before {
      content: '';
      position: absolute;
      inset: 0;
      background: 
        radial-gradient(circle at 20% 30%, rgba($color-accent, 0.15) 0%, transparent 40%),
        radial-gradient(circle at 80% 70%, rgba($color-gold, 0.1) 0%, transparent 40%);
    }
  }
  
  &__pattern {
    position: absolute;
    inset: 0;
    opacity: 0.05;
    background-image: url("data:image/svg+xml,%3Csvg width='60' height='60' viewBox='0 0 60 60' xmlns='http://www.w3.org/2000/svg'%3E%3Cg fill='none' fill-rule='evenodd'%3E%3Cg fill='%23ffffff' fill-opacity='1'%3E%3Cpath d='M36 34v-4h-2v4h-4v2h4v4h2v-4h4v-2h-4zm0-30V0h-2v4h-4v2h4v4h2V6h4V4h-4zM6 34v-4H4v4H0v2h4v4h2v-4h4v-2H6zM6 4V0H4v4H0v2h4v4h2V6h4V4H6z'/%3E%3C/g%3E%3C/g%3E%3C/svg%3E");
  }
  
  &__content {
    position: relative;
    text-align: center;
    color: $color-paper;
  }
  
  &__title {
    font-size: 3.5rem;
    font-weight: 700;
    letter-spacing: 0.1em;
    margin-bottom: $spacing-lg;
    
    @media (max-width: $breakpoint-md) {
      font-size: 2.5rem;
    }
    
    &-line {
      display: block;
      animation: fadeIn 0.8s ease backwards;
      
      &--accent {
        color: $color-accent;
        animation-delay: 0.3s;
      }
    }
  }
  
  &__subtitle {
    font-size: 1.2rem;
    opacity: 0.8;
    margin-bottom: $spacing-xl;
    animation: fadeIn 0.8s ease 0.6s backwards;
    
    @media (max-width: $breakpoint-md) {
      font-size: 1rem;
    }
  }
  
  &__scroll {
    cursor: pointer;
    animation: bounce 2s infinite;
    opacity: 0.6;
    transition: opacity $transition-fast;
    
    &:hover {
      opacity: 1;
    }
  }
}

@keyframes bounce {
  0%, 20%, 50%, 80%, 100% { transform: translateY(0); }
  40% { transform: translateY(10px); }
  60% { transform: translateY(5px); }
}

.section-header {
  margin-bottom: $spacing-xl;
}

.section-title {
  font-size: 1.5rem;
  font-weight: 600;
  color: $color-ink-dark;
  margin-bottom: $spacing-sm;
}

.section-line {
  width: 60px;
  height: 3px;
  background: linear-gradient(to right, $color-accent, $color-gold);
  border-radius: 2px;
}

.articles-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: $spacing-lg;
  
  @media (max-width: $breakpoint-md) {
    grid-template-columns: 1fr;
  }
}

.loading {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: $spacing-md;
  padding: $spacing-xxl;
  color: $color-text-muted;
  
  &__spinner {
    width: 40px;
    height: 40px;
    border: 3px solid $color-border;
    border-top-color: $color-accent;
    border-radius: 50%;
    animation: spin 1s linear infinite;
  }
}

@keyframes spin {
  to { transform: rotate(360deg); }
}

.empty {
  text-align: center;
  padding: $spacing-xxl;
  color: $color-text-muted;
  
  svg {
    opacity: 0.3;
    margin-bottom: $spacing-md;
  }
  
  p {
    font-size: 1.1rem;
  }
}
</style>
