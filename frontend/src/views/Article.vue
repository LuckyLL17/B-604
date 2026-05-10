<template>
  <div class="article-page">
    <div class="container">
      <div v-if="loading" class="loading">
        <div class="loading__spinner"></div>
        <span>加载中...</span>
      </div>
      
      <template v-else-if="article">
        <!-- 文章头部 -->
        <header class="article-header">
          <div class="article-header__meta">
            <span v-if="article.categoryName" class="article-header__category">
              {{ article.categoryName }}
            </span>
            <span class="article-header__date">{{ formatDate(article.createdAt) }}</span>
          </div>
          <h1 class="article-header__title">{{ article.title }}</h1>
          <div class="article-header__info">
            <span class="article-header__stat">
              <svg viewBox="0 0 24 24" width="18" height="18">
                <path fill="currentColor" d="M12 4.5C7 4.5 2.73 7.61 1 12c1.73 4.39 6 7.5 11 7.5s9.27-3.11 11-7.5c-1.73-4.39-6-7.5-11-7.5zM12 17c-2.76 0-5-2.24-5-5s2.24-5 5-5 5 2.24 5 5-2.24 5-5 5zm0-8c-1.66 0-3 1.34-3 3s1.34 3 3 3 3-1.34 3-3-1.34-3-3-3z"/>
              </svg>
              {{ article.viewCount }} 阅读
            </span>
            <span class="article-header__stat">
              <svg viewBox="0 0 24 24" width="18" height="18">
                <path fill="currentColor" d="M21.99 4c0-1.1-.89-2-1.99-2H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h14l4 4-.01-18z"/>
              </svg>
              {{ comments.length }} 评论
            </span>
          </div>
          <div v-if="article.tags && article.tags.length" class="article-header__tags">
            <router-link 
              v-for="tag in article.tags" 
              :key="tag.id" 
              :to="`/tag/${tag.id}`"
              class="article-header__tag"
            >
              #{{ tag.name }}
            </router-link>
          </div>
        </header>
        
        <!-- 封面图 -->
        <div v-if="article.coverImage" class="article-cover">
          <img :src="article.coverImage" :alt="article.title" />
        </div>
        
        <!-- 文章内容 -->
        <article class="article-body">
          <div class="article-content" v-html="renderedContent"></div>
        </article>
        
        <!-- 文章尾部 -->
        <footer class="article-footer">
          <div class="article-footer__share">
            <span>分享文章：</span>
            <button @click="copyLink" class="article-footer__btn">复制链接</button>
          </div>
          <div class="article-footer__nav">
            <router-link to="/" class="article-footer__back">
              <svg viewBox="0 0 24 24" width="20" height="20">
                <path fill="currentColor" d="M20 11H7.83l5.59-5.59L12 4l-8 8 8 8 1.41-1.41L7.83 13H20v-2z"/>
              </svg>
              返回首页
            </router-link>
          </div>
        </footer>
        
        <!-- 评论区 -->
        <section class="comments">
          <h3 class="comments__title">
            <svg viewBox="0 0 24 24" width="24" height="24">
              <path fill="currentColor" d="M21.99 4c0-1.1-.89-2-1.99-2H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h14l4 4-.01-18zM18 14H6v-2h12v2zm0-3H6V9h12v2zm0-3H6V6h12v2z"/>
            </svg>
            评论 ({{ comments.length }})
          </h3>
          
          <!-- 评论表单 -->
          <form class="comment-form" @submit.prevent="submitComment">
            <div class="comment-form__row">
              <input 
                v-model="commentForm.nickname" 
                type="text" 
                placeholder="昵称 *" 
                required 
              />
              <input 
                v-model="commentForm.email" 
                type="email" 
                placeholder="邮箱（选填）" 
              />
            </div>
            <textarea 
              v-model="commentForm.content" 
              placeholder="写下你的评论..." 
              rows="4"
              required
            ></textarea>
            <button type="submit" class="comment-form__submit" :disabled="submitting">
              {{ submitting ? '提交中...' : '发表评论' }}
            </button>
          </form>
          
          <!-- 评论列表 -->
          <div class="comments__list">
            <div v-if="!comments.length" class="comments__empty">
              暂无评论，快来抢沙发吧！
            </div>
            <div v-for="comment in comments" :key="comment.id" class="comment-item">
              <div class="comment-item__avatar">
                {{ comment.nickname.charAt(0).toUpperCase() }}
              </div>
              <div class="comment-item__content">
                <div class="comment-item__header">
                  <span class="comment-item__name">{{ comment.nickname }}</span>
                  <span class="comment-item__date">{{ formatDate(comment.createdAt) }}</span>
                </div>
                <p class="comment-item__text">{{ comment.content }}</p>
              </div>
            </div>
          </div>
        </section>
      </template>
      
      <div v-else class="not-found">
        <h2>文章不存在</h2>
        <router-link to="/">返回首页</router-link>
      </div>
    </div>
  </div>
</template>

<script>
import { articleApi, commentApi } from '../api'
import { formatDateTime } from '../utils/date'
import { escapeHtml } from '../utils/security'

export default {
  name: 'Article',
  data() {
    return {
      article: null,
      comments: [],
      loading: true,
      submitting: false,
      commentForm: {
        nickname: '',
        email: '',
        content: ''
      }
    }
  },
  computed: {
    renderedContent() {
      if (!this.article || !this.article.content) return ''
      const escaped = escapeHtml(this.article.content)
      return escaped
        .replace(/\n\n/g, '</p><p>')
        .replace(/\n/g, '<br>')
        .replace(/^/, '<p>')
        .replace(/$/, '</p>')
    }
  },
  created() {
    this.loadArticle()
  },
  watch: {
    '$route.params.id': 'loadArticle'
  },
  methods: {
    async loadArticle() {
      const id = this.$route.params.id
      this.loading = true
      
      try {
        const [articleRes, commentsRes] = await Promise.all([
          articleApi.getById(id),
          commentApi.getByArticle(id)
        ])
        
        this.article = articleRes.data
        this.comments = commentsRes.data || []
      } catch (error) {
        console.error('Failed to load article:', error)
        this.article = null
      } finally {
        this.loading = false
      }
    },
    async submitComment() {
      if (!this.commentForm.nickname.trim() || !this.commentForm.content.trim()) {
        alert('请填写昵称和评论内容')
        return
      }
      
      this.submitting = true
      try {
        const res = await commentApi.create({
          ...this.commentForm,
          articleId: this.article.id
        })
        
        if (res.data) {
          this.comments.unshift(res.data)
          this.commentForm.content = ''
        }
      } catch (error) {
        console.error('Failed to submit comment:', error)
        alert('评论提交失败')
      } finally {
        this.submitting = false
      }
    },
    formatDate(dateStr) {
      return formatDateTime(dateStr)
    },
    copyLink() {
      navigator.clipboard.writeText(window.location.href)
      alert('链接已复制')
    }
  }
}
</script>

<style lang="scss" scoped>
.article-page {
  max-width: 800px;
  margin: 0 auto;
  padding-top: $spacing-xl;
}

.article-header {
  text-align: center;
  margin-bottom: $spacing-xl;
  
  &__meta {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: $spacing-md;
    margin-bottom: $spacing-lg;
  }
  
  &__category {
    padding: $spacing-xs $spacing-md;
    background: $color-accent;
    color: $color-paper;
    border-radius: $radius-sm;
    font-size: 0.85rem;
  }
  
  &__date {
    color: $color-text-muted;
    font-size: 0.9rem;
  }
  
  &__title {
    font-size: 2.5rem;
    font-weight: 700;
    color: $color-ink-dark;
    line-height: 1.3;
    margin-bottom: $spacing-lg;
    
    @media (max-width: $breakpoint-md) {
      font-size: 1.75rem;
    }
  }
  
  &__info {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: $spacing-lg;
    margin-bottom: $spacing-md;
  }
  
  &__stat {
    display: flex;
    align-items: center;
    gap: $spacing-xs;
    color: $color-text-muted;
    font-size: 0.9rem;
  }
  
  &__tags {
    display: flex;
    flex-wrap: wrap;
    justify-content: center;
    gap: $spacing-sm;
  }
  
  &__tag {
    color: $color-text-secondary;
    font-size: 0.9rem;
    
    &:hover {
      color: $color-accent;
    }
  }
}

.article-cover {
  margin-bottom: $spacing-xl;
  border-radius: $radius-lg;
  overflow: hidden;
  box-shadow: $shadow-md;
  
  img {
    width: 100%;
    height: auto;
    display: block;
  }
}

.article-body {
  background: $color-paper;
  border-radius: $radius-lg;
  padding: $spacing-xl;
  box-shadow: $shadow-sm;
  margin-bottom: $spacing-xl;
  overflow: hidden;
  word-wrap: break-word;
  overflow-wrap: break-word;
  word-break: break-all;
}

.article-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: $spacing-lg;
  background: $color-paper;
  border-radius: $radius-lg;
  box-shadow: $shadow-sm;
  margin-bottom: $spacing-xl;
  
  @media (max-width: $breakpoint-sm) {
    flex-direction: column;
    gap: $spacing-md;
  }
  
  &__share {
    display: flex;
    align-items: center;
    gap: $spacing-md;
    color: $color-text-secondary;
  }
  
  &__btn {
    padding: $spacing-sm $spacing-md;
    background: $color-ink-dark;
    color: $color-paper;
    border-radius: $radius-md;
    font-size: 0.9rem;
    transition: background $transition-fast;
    
    &:hover {
      background: $color-accent;
    }
  }
  
  &__back {
    display: flex;
    align-items: center;
    gap: $spacing-xs;
    color: $color-text-secondary;
    
    &:hover {
      color: $color-accent;
    }
  }
}

.comments {
  background: $color-paper;
  border-radius: $radius-lg;
  padding: $spacing-xl;
  box-shadow: $shadow-sm;
  
  &__title {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    font-size: 1.25rem;
    font-weight: 600;
    color: $color-ink-dark;
    margin-bottom: $spacing-xl;
    padding-bottom: $spacing-md;
    border-bottom: 2px solid $color-accent;
    
    svg {
      color: $color-accent;
    }
  }
  
  &__list {
    margin-top: $spacing-xl;
  }
  
  &__empty {
    text-align: center;
    color: $color-text-muted;
    padding: $spacing-xl;
  }
}

.comment-form {
  &__row {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: $spacing-md;
    margin-bottom: $spacing-md;
    
    @media (max-width: $breakpoint-sm) {
      grid-template-columns: 1fr;
    }
  }
  
  input, textarea {
    width: 100%;
    padding: $spacing-md;
    background: $color-paper-dark;
    border: 1px solid $color-border;
    border-radius: $radius-md;
    font-size: 1rem;
    transition: border-color $transition-fast;
    
    &:focus {
      border-color: $color-accent;
    }
  }
  
  textarea {
    resize: vertical;
    min-height: 100px;
    margin-bottom: $spacing-md;
  }
  
  &__submit {
    padding: $spacing-md $spacing-xl;
    background: $color-ink-dark;
    color: $color-paper;
    border-radius: $radius-md;
    font-size: 1rem;
    transition: background $transition-fast;
    
    &:hover:not(:disabled) {
      background: $color-accent;
    }
    
    &:disabled {
      opacity: 0.6;
      cursor: not-allowed;
    }
  }
}

.comment-item {
  display: flex;
  gap: $spacing-md;
  padding: $spacing-lg 0;
  border-bottom: 1px solid $color-border;
  
  &:last-child {
    border-bottom: none;
  }
  
  &__avatar {
    width: 48px;
    height: 48px;
    flex-shrink: 0;
    display: flex;
    align-items: center;
    justify-content: center;
    background: linear-gradient(135deg, $color-accent, $color-gold);
    color: $color-paper;
    border-radius: 50%;
    font-size: 1.25rem;
    font-weight: 600;
  }
  
  &__content {
    flex: 1;
  }
  
  &__header {
    display: flex;
    align-items: center;
    gap: $spacing-md;
    margin-bottom: $spacing-sm;
  }
  
  &__name {
    font-weight: 600;
    color: $color-ink-dark;
  }
  
  &__date {
    font-size: 0.85rem;
    color: $color-text-muted;
  }
  
  &__text {
    color: $color-text-secondary;
    line-height: 1.7;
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

.not-found {
  text-align: center;
  padding: $spacing-xxl;
  
  h2 {
    color: $color-text-muted;
    margin-bottom: $spacing-lg;
  }
  
  a {
    color: $color-accent;
  }
}
</style>
