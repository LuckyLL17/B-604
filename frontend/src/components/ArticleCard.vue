<template>
  <article class="article-card" :class="{ 'article-card--featured': featured }">
    <div v-if="article.coverImage" class="article-card__image">
      <img :src="article.coverImage" :alt="article.title" />
    </div>
    <div class="article-card__content">
      <div class="article-card__meta">
        <span v-if="article.categoryName" class="article-card__category" :style="categoryStyle">
          {{ article.categoryName }}
        </span>
        <span class="article-card__date">{{ formatDate(article.createdAt) }}</span>
      </div>
      
      <router-link :to="`/article/${article.id}`" class="article-card__title">
        <h2>{{ article.title }}</h2>
      </router-link>
      
      <p v-if="article.summary" class="article-card__summary">{{ article.summary }}</p>
      
      <div class="article-card__footer">
        <div class="article-card__tags" v-if="article.tags && article.tags.length">
          <span v-for="tag in article.tags.slice(0, 3)" :key="tag.id" class="article-card__tag">
            #{{ tag.name }}
          </span>
        </div>
        <div class="article-card__stats">
          <span class="article-card__stat">
            <svg viewBox="0 0 24 24" width="16" height="16">
              <path fill="currentColor" d="M12 4.5C7 4.5 2.73 7.61 1 12c1.73 4.39 6 7.5 11 7.5s9.27-3.11 11-7.5c-1.73-4.39-6-7.5-11-7.5zM12 17c-2.76 0-5-2.24-5-5s2.24-5 5-5 5 2.24 5 5-2.24 5-5 5zm0-8c-1.66 0-3 1.34-3 3s1.34 3 3 3 3-1.34 3-3-1.34-3-3-3z"/>
            </svg>
            {{ article.viewCount || 0 }}
          </span>
          <span class="article-card__stat">
            <svg viewBox="0 0 24 24" width="16" height="16">
              <path fill="currentColor" d="M21.99 4c0-1.1-.89-2-1.99-2H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h14l4 4-.01-18z"/>
            </svg>
            {{ article.commentCount || 0 }}
          </span>
        </div>
      </div>
    </div>
  </article>
</template>

<script>
import { formatFullDate } from '../utils/date'

export default {
  name: 'ArticleCard',
  props: {
    article: {
      type: Object,
      required: true
    },
    featured: {
      type: Boolean,
      default: false
    }
  },
  computed: {
    categoryStyle() {
      const colors = ['#e94560', '#0f3460', '#d4af37', '#16a085', '#8e44ad']
      const index = this.article.categoryId ? this.article.categoryId % colors.length : 0
      return { backgroundColor: colors[index] }
    }
  },
  methods: {
    formatDate(dateStr) {
      return formatFullDate(dateStr)
    }
  }
}
</script>

<style lang="scss" scoped>
.article-card {
  background: $color-paper;
  border-radius: $radius-lg;
  overflow: hidden;
  box-shadow: $shadow-sm;
  transition: all $transition-normal;
  display: flex;
  flex-direction: column;
  
  &:hover {
    transform: translateY(-4px);
    box-shadow: $shadow-md;
    
    .article-card__image img {
      transform: scale(1.05);
    }
  }
  
  &--featured {
    grid-column: span 2;
    flex-direction: row;
    
    .article-card__image {
      width: 45%;
      height: auto;
      min-height: 280px;
    }
    
    .article-card__content {
      width: 55%;
    }
    
    .article-card__title h2 {
      font-size: 1.75rem;
    }
    
    @media (max-width: $breakpoint-md) {
      grid-column: span 1;
      flex-direction: column;
      
      .article-card__image,
      .article-card__content {
        width: 100%;
      }
      
      .article-card__image {
        min-height: 200px;
      }
    }
  }
  
  &__image {
    position: relative;
    height: 200px;
    overflow: hidden;
    
    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
      transition: transform $transition-slow;
    }
  }
  
  &__content {
    padding: $spacing-lg;
    display: flex;
    flex-direction: column;
    flex: 1;
  }
  
  &__meta {
    display: flex;
    align-items: center;
    gap: $spacing-md;
    margin-bottom: $spacing-md;
  }
  
  &__category {
    padding: $spacing-xs $spacing-sm;
    border-radius: $radius-sm;
    font-size: 0.75rem;
    color: $color-paper;
    font-weight: 500;
  }
  
  &__date {
    font-size: 0.85rem;
    color: $color-text-muted;
  }
  
  &__title {
    margin-bottom: $spacing-sm;
    
    h2 {
      font-size: 1.25rem;
      font-weight: 600;
      color: $color-ink-dark;
      line-height: 1.4;
      transition: color $transition-fast;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
    }
    
    &:hover h2 {
      color: $color-accent;
    }
  }
  
  &__summary {
    color: $color-text-secondary;
    font-size: 0.95rem;
    line-height: 1.7;
    display: -webkit-box;
    -webkit-line-clamp: 3;
    -webkit-box-orient: vertical;
    overflow: hidden;
    margin-bottom: $spacing-md;
    flex: 1;
  }
  
  &__footer {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-top: auto;
    padding-top: $spacing-md;
    border-top: 1px solid $color-border;
  }
  
  &__tags {
    display: flex;
    gap: $spacing-sm;
  }
  
  &__tag {
    font-size: 0.8rem;
    color: $color-text-muted;
    transition: color $transition-fast;
    
    &:hover {
      color: $color-accent;
    }
  }
  
  &__stats {
    display: flex;
    gap: $spacing-md;
  }
  
  &__stat {
    display: flex;
    align-items: center;
    gap: $spacing-xs;
    font-size: 0.85rem;
    color: $color-text-muted;
    
    svg {
      opacity: 0.6;
    }
  }
}
</style>
