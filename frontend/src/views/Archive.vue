<template>
  <div class="archive-page">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">
          <span class="page-title__icon">📚</span>
          文章归档
        </h1>
        <p class="page-subtitle">共 {{ total }} 篇文章，持续更新中</p>
      </div>
      
      <div class="archive-content">
        <div v-if="loading" class="loading">
          <div class="loading__spinner"></div>
          <span>加载中...</span>
        </div>
        
        <template v-else>
          <div v-for="(group, year) in groupedArticles" :key="year" class="archive-year">
            <h2 class="archive-year__title">
              <span class="archive-year__icon">📅</span>
              {{ year }}年
              <span class="archive-year__count">{{ group.length }}篇</span>
            </h2>
            
            <div class="archive-list">
              <div v-for="article in group" :key="article.id" class="archive-item">
                <span class="archive-item__date">{{ formatDate(article.createdAt) }}</span>
                <router-link :to="`/article/${article.id}`" class="archive-item__title">
                  {{ article.title }}
                </router-link>
                <span v-if="article.categoryName" class="archive-item__category">
                  {{ article.categoryName }}
                </span>
              </div>
            </div>
          </div>
          
          <div v-if="!Object.keys(groupedArticles).length" class="empty">
            <p>暂无文章</p>
          </div>
        </template>
      </div>
    </div>
  </div>
</template>

<script>
import { articleApi } from '../api'
import { getYear, formatShortDate } from '../utils/date'

export default {
  name: 'Archive',
  data() {
    return {
      articles: [],
      loading: true,
      total: 0
    }
  },
  computed: {
    groupedArticles() {
      const groups = {}
      this.articles.forEach(article => {
        const year = getYear(article.createdAt)
        if (isNaN(year)) return
        if (!groups[year]) {
          groups[year] = []
        }
        groups[year].push(article)
      })
      
      // 按年份降序排序
      const sorted = {}
      Object.keys(groups)
        .sort((a, b) => b - a)
        .forEach(key => {
          sorted[key] = groups[key]
        })
      
      return sorted
    }
  },
  created() {
    this.loadArticles()
  },
  methods: {
    async loadArticles() {
      this.loading = true
      try {
        // 获取所有文章用于归档
        const res = await articleApi.getList(0, 1000)
        if (res.data) {
          this.articles = res.data.content || []
          this.total = res.data.totalElements || 0
        }
      } catch (error) {
        console.error('Failed to load articles:', error)
      } finally {
        this.loading = false
      }
    },
    formatDate(dateStr) {
      return formatShortDate(dateStr)
    }
  }
}
</script>

<style lang="scss" scoped>
.archive-page {
  max-width: 900px;
  margin: 0 auto;
}

.page-header {
  text-align: center;
  margin-bottom: $spacing-xxl;
  padding: $spacing-xxl 0;
  background: linear-gradient(135deg, rgba($color-ink-dark, 0.03), rgba($color-accent, 0.03));
  border-radius: $radius-lg;
}

.page-title {
  font-size: 2rem;
  font-weight: 700;
  color: $color-ink-dark;
  margin-bottom: $spacing-sm;
  
  &__icon {
    margin-right: $spacing-sm;
  }
}

.page-subtitle {
  color: $color-text-muted;
}

.archive-content {
  background: $color-paper;
  border-radius: $radius-lg;
  padding: $spacing-xl;
  box-shadow: $shadow-sm;
}

.archive-year {
  margin-bottom: $spacing-xl;
  
  &:last-child {
    margin-bottom: 0;
  }
  
  &__title {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    font-size: 1.5rem;
    font-weight: 600;
    color: $color-ink-dark;
    margin-bottom: $spacing-lg;
    padding-bottom: $spacing-sm;
    border-bottom: 2px solid $color-accent;
  }
  
  &__icon {
    font-size: 1.2rem;
  }
  
  &__count {
    font-size: 0.9rem;
    font-weight: normal;
    color: $color-text-muted;
    margin-left: auto;
  }
}

.archive-list {
  position: relative;
  padding-left: $spacing-xl;
  
  &::before {
    content: '';
    position: absolute;
    left: 6px;
    top: 0;
    bottom: 0;
    width: 2px;
    background: linear-gradient(to bottom, $color-accent, $color-gold);
    border-radius: 1px;
  }
}

.archive-item {
  position: relative;
  display: flex;
  align-items: center;
  gap: $spacing-md;
  padding: $spacing-md 0;
  
  &::before {
    content: '';
    position: absolute;
    left: -$spacing-xl + 2px;
    width: 10px;
    height: 10px;
    background: $color-paper;
    border: 2px solid $color-accent;
    border-radius: 50%;
  }
  
  &:hover::before {
    background: $color-accent;
  }
  
  &__date {
    flex-shrink: 0;
    font-size: 0.9rem;
    color: $color-text-muted;
    font-family: $font-mono;
    width: 60px;
  }
  
  &__title {
    flex: 1;
    color: $color-text-primary;
    transition: color $transition-fast;
    
    &:hover {
      color: $color-accent;
    }
  }
  
  &__category {
    flex-shrink: 0;
    font-size: 0.8rem;
    padding: $spacing-xs $spacing-sm;
    background: $color-paper-dark;
    border-radius: $radius-sm;
    color: $color-text-muted;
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
}
</style>
