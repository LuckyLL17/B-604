<template>
  <div class="pagination" v-if="totalPages > 1">
    <button 
      class="pagination__btn pagination__btn--prev"
      :disabled="currentPage === 0"
      @click="goToPage(currentPage - 1)"
    >
      <svg viewBox="0 0 24 24" width="20" height="20">
        <path fill="currentColor" d="M15.41 7.41L14 6l-6 6 6 6 1.41-1.41L10.83 12z"/>
      </svg>
      上一页
    </button>
    
    <div class="pagination__pages">
      <button 
        v-for="page in visiblePages" 
        :key="page"
        class="pagination__page"
        :class="{ 'pagination__page--active': page === currentPage + 1, 'pagination__page--ellipsis': page === '...' }"
        :disabled="page === '...'"
        @click="page !== '...' && goToPage(page - 1)"
      >
        {{ page }}
      </button>
    </div>
    
    <button 
      class="pagination__btn pagination__btn--next"
      :disabled="currentPage >= totalPages - 1"
      @click="goToPage(currentPage + 1)"
    >
      下一页
      <svg viewBox="0 0 24 24" width="20" height="20">
        <path fill="currentColor" d="M10 6L8.59 7.41 13.17 12l-4.58 4.59L10 18l6-6z"/>
      </svg>
    </button>
  </div>
</template>

<script>
export default {
  name: 'Pagination',
  props: {
    currentPage: {
      type: Number,
      required: true
    },
    totalPages: {
      type: Number,
      required: true
    }
  },
  computed: {
    visiblePages() {
      const pages = []
      const current = this.currentPage + 1
      const total = this.totalPages
      
      if (total <= 7) {
        for (let i = 1; i <= total; i++) {
          pages.push(i)
        }
      } else {
        if (current <= 4) {
          for (let i = 1; i <= 5; i++) pages.push(i)
          pages.push('...')
          pages.push(total)
        } else if (current >= total - 3) {
          pages.push(1)
          pages.push('...')
          for (let i = total - 4; i <= total; i++) pages.push(i)
        } else {
          pages.push(1)
          pages.push('...')
          for (let i = current - 1; i <= current + 1; i++) pages.push(i)
          pages.push('...')
          pages.push(total)
        }
      }
      
      return pages
    }
  },
  methods: {
    goToPage(page) {
      if (page >= 0 && page < this.totalPages) {
        this.$emit('page-change', page)
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.pagination {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: $spacing-md;
  margin-top: $spacing-xl;
  
  &__btn {
    display: flex;
    align-items: center;
    gap: $spacing-xs;
    padding: $spacing-sm $spacing-md;
    background: $color-paper;
    border: 1px solid $color-border;
    border-radius: $radius-md;
    color: $color-text-secondary;
    font-size: 0.9rem;
    transition: all $transition-fast;
    
    &:hover:not(:disabled) {
      background: $color-ink-dark;
      border-color: $color-ink-dark;
      color: $color-paper;
    }
    
    &:disabled {
      opacity: 0.4;
      cursor: not-allowed;
    }
  }
  
  &__pages {
    display: flex;
    gap: $spacing-xs;
  }
  
  &__page {
    min-width: 40px;
    height: 40px;
    display: flex;
    align-items: center;
    justify-content: center;
    background: $color-paper;
    border: 1px solid $color-border;
    border-radius: $radius-md;
    color: $color-text-secondary;
    font-size: 0.9rem;
    transition: all $transition-fast;
    
    &:hover:not(:disabled) {
      border-color: $color-accent;
      color: $color-accent;
    }
    
    &--active {
      background: $color-ink-dark;
      border-color: $color-ink-dark;
      color: $color-paper;
      
      &:hover:not(:disabled) {
        background: $color-ink-dark;
        border-color: $color-ink-dark;
        color: $color-paper;
      }
    }
    
    &--ellipsis {
      border: none;
      background: none;
      cursor: default;
    }
  }
}
</style>
