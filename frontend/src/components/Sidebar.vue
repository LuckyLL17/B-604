<template>
  <aside class="sidebar">
    <!-- 博主信息 -->
    <div class="sidebar__card sidebar__profile">
      <div class="sidebar__avatar">
        <div class="sidebar__avatar-inner">墨</div>
      </div>
      <h3 class="sidebar__name">墨染轩主</h3>
      <p class="sidebar__bio">技术爱好者，终身学习者</p>
      <div class="sidebar__stats">
        <div class="sidebar__stat">
          <span class="sidebar__stat-value">{{ stats.articles }}</span>
          <span class="sidebar__stat-label">文章</span>
        </div>
        <div class="sidebar__stat">
          <span class="sidebar__stat-value">{{ stats.categories }}</span>
          <span class="sidebar__stat-label">分类</span>
        </div>
        <div class="sidebar__stat">
          <span class="sidebar__stat-value">{{ stats.tags }}</span>
          <span class="sidebar__stat-label">标签</span>
        </div>
      </div>
    </div>
    
    <!-- 分类 -->
    <div class="sidebar__card">
      <h4 class="sidebar__title">
        <svg viewBox="0 0 24 24" width="18" height="18">
          <path fill="currentColor" d="M10 4H4c-1.1 0-1.99.9-1.99 2L2 18c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V8c0-1.1-.9-2-2-2h-8l-2-2z"/>
        </svg>
        分类
      </h4>
      <ul class="sidebar__list">
        <li v-for="category in categories" :key="category.id">
          <router-link :to="`/category/${category.id}`" class="sidebar__link">
            <span :style="{ color: category.color }">●</span>
            {{ category.name }}
            <span class="sidebar__count">{{ category.articleCount || 0 }}</span>
          </router-link>
        </li>
      </ul>
    </div>
    
    <!-- 标签云 -->
    <div class="sidebar__card">
      <h4 class="sidebar__title">
        <svg viewBox="0 0 24 24" width="18" height="18">
          <path fill="currentColor" d="M21.41 11.58l-9-9C12.05 2.22 11.55 2 11 2H4c-1.1 0-2 .9-2 2v7c0 .55.22 1.05.59 1.42l9 9c.36.36.86.58 1.41.58.55 0 1.05-.22 1.41-.59l7-7c.37-.36.59-.86.59-1.41 0-.55-.23-1.06-.59-1.42zM5.5 7C4.67 7 4 6.33 4 5.5S4.67 4 5.5 4 7 4.67 7 5.5 6.33 7 5.5 7z"/>
        </svg>
        标签
      </h4>
      <div class="sidebar__tags">
        <router-link 
          v-for="tag in tags" 
          :key="tag.id" 
          :to="`/tag/${tag.id}`"
          class="sidebar__tag"
          :style="{ backgroundColor: tag.color || '#e94560' }"
        >
          {{ tag.name }}
        </router-link>
      </div>
    </div>
    
    <!-- 热门文章 -->
    <div class="sidebar__card">
      <h4 class="sidebar__title">
        <svg viewBox="0 0 24 24" width="18" height="18">
          <path fill="currentColor" d="M13.5.67s.74 2.65.74 4.8c0 2.06-1.35 3.73-3.41 3.73-2.07 0-3.63-1.67-3.63-3.73l.03-.36C5.21 7.51 4 10.62 4 14c0 4.42 3.58 8 8 8s8-3.58 8-8C20 8.61 17.41 3.8 13.5.67zM11.71 19c-1.78 0-3.22-1.4-3.22-3.14 0-1.62 1.05-2.76 2.81-3.12 1.77-.36 3.6-1.21 4.62-2.58.39 1.29.59 2.65.59 4.04 0 2.65-2.15 4.8-4.8 4.8z"/>
        </svg>
        热门文章
      </h4>
      <ul class="sidebar__articles">
        <li v-for="(article, index) in hotArticles" :key="article.id">
          <router-link :to="`/article/${article.id}`" class="sidebar__article">
            <span class="sidebar__article-rank" :class="`rank-${index + 1}`">{{ index + 1 }}</span>
            <span class="sidebar__article-title">{{ article.title }}</span>
          </router-link>
        </li>
      </ul>
    </div>
  </aside>
</template>

<script>
import { categoryApi, tagApi, articleApi } from '../api'

export default {
  name: 'Sidebar',
  data() {
    return {
      categories: [],
      tags: [],
      hotArticles: [],
      stats: {
        articles: 0,
        categories: 0,
        tags: 0
      }
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const [categoriesRes, tagsRes, hotRes] = await Promise.all([
          categoryApi.getAll(),
          tagApi.getAll(),
          articleApi.getHot()
        ])
        
        this.categories = categoriesRes.data || []
        this.tags = tagsRes.data || []
        this.hotArticles = hotRes.data || []
        
        this.stats.categories = this.categories.length
        this.stats.tags = this.tags.length
        this.stats.articles = this.categories.reduce((sum, c) => sum + (c.articleCount || 0), 0)
      } catch (error) {
        console.error('Failed to load sidebar data:', error)
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.sidebar {
  width: $sidebar-width;
  display: flex;
  flex-direction: column;
  gap: $spacing-lg;
  
  @media (max-width: $breakpoint-lg) {
    width: 100%;
  }
  
  &__card {
    background: $color-paper;
    border-radius: $radius-lg;
    padding: $spacing-lg;
    box-shadow: $shadow-sm;
  }
  
  &__profile {
    text-align: center;
  }
  
  &__avatar {
    width: 100px;
    height: 100px;
    margin: 0 auto $spacing-md;
    border-radius: 50%;
    background: linear-gradient(135deg, $color-accent, $color-gold);
    padding: 4px;
    
    &-inner {
      width: 100%;
      height: 100%;
      border-radius: 50%;
      background: $color-paper;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 2.5rem;
      font-weight: 700;
      color: $color-ink-dark;
    }
  }
  
  &__name {
    font-size: 1.25rem;
    font-weight: 600;
    color: $color-ink-dark;
    margin-bottom: $spacing-xs;
  }
  
  &__bio {
    font-size: 0.9rem;
    color: $color-text-muted;
    margin-bottom: $spacing-lg;
  }
  
  &__stats {
    display: flex;
    justify-content: center;
    gap: $spacing-xl;
    padding-top: $spacing-md;
    border-top: 1px solid $color-border;
  }
  
  &__stat {
    text-align: center;
    
    &-value {
      display: block;
      font-size: 1.5rem;
      font-weight: 700;
      color: $color-ink-dark;
    }
    
    &-label {
      font-size: 0.8rem;
      color: $color-text-muted;
    }
  }
  
  &__title {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    font-size: 1rem;
    font-weight: 600;
    color: $color-ink-dark;
    margin-bottom: $spacing-md;
    padding-bottom: $spacing-sm;
    border-bottom: 2px solid $color-accent;
    
    svg {
      color: $color-accent;
    }
  }
  
  &__list {
    list-style: none;
    
    li {
      margin: $spacing-sm 0;
    }
  }
  
  &__link {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    padding: $spacing-sm;
    border-radius: $radius-sm;
    color: $color-text-secondary;
    transition: all $transition-fast;
    
    &:hover {
      background: rgba($color-ink-dark, 0.05);
      color: $color-ink-dark;
    }
  }
  
  &__count {
    margin-left: auto;
    font-size: 0.8rem;
    color: $color-text-muted;
    background: $color-paper-dark;
    padding: 2px 8px;
    border-radius: $radius-sm;
  }
  
  &__tags {
    display: flex;
    flex-wrap: wrap;
    gap: $spacing-sm;
  }
  
  &__tag {
    padding: $spacing-xs $spacing-sm;
    border-radius: $radius-sm;
    font-size: 0.8rem;
    color: $color-paper;
    transition: all $transition-fast;
    
    &:hover {
      transform: scale(1.05);
      filter: brightness(1.1);
    }
  }
  
  &__articles {
    list-style: none;
    
    li {
      margin: $spacing-sm 0;
    }
  }
  
  &__article {
    display: flex;
    align-items: flex-start;
    gap: $spacing-sm;
    padding: $spacing-sm;
    border-radius: $radius-sm;
    transition: background $transition-fast;
    
    &:hover {
      background: rgba($color-ink-dark, 0.05);
      
      .sidebar__article-title {
        color: $color-accent;
      }
    }
    
    &-rank {
      flex-shrink: 0;
      width: 20px;
      height: 20px;
      display: flex;
      align-items: center;
      justify-content: center;
      border-radius: $radius-sm;
      font-size: 0.75rem;
      font-weight: 600;
      background: $color-paper-dark;
      color: $color-text-muted;
      
      &.rank-1 { background: $color-gold; color: white; }
      &.rank-2 { background: #c0c0c0; color: white; }
      &.rank-3 { background: #cd7f32; color: white; }
    }
    
    &-title {
      font-size: 0.9rem;
      color: $color-text-secondary;
      line-height: 1.4;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
      transition: color $transition-fast;
    }
  }
}
</style>
