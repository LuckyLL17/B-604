<template>
  <nav class="navbar" :class="{ 'navbar--scrolled': isScrolled }">
    <div class="container navbar__container">
      <router-link to="/" class="navbar__logo">
        <span class="navbar__logo-icon">墨</span>
        <span class="navbar__logo-text">墨染轩</span>
      </router-link>
      
      <button class="navbar__toggle" @click="toggleMenu" :class="{ 'active': menuOpen }">
        <span></span>
        <span></span>
        <span></span>
      </button>
      
      <div class="navbar__menu" :class="{ 'navbar__menu--open': menuOpen }">
        <router-link to="/" class="navbar__link" exact @click.native="closeMenu">首页</router-link>
        <router-link to="/archive" class="navbar__link" @click.native="closeMenu">归档</router-link>
        <router-link to="/about" class="navbar__link" @click.native="closeMenu">关于</router-link>
        <router-link to="/admin" class="navbar__link navbar__link--admin" @click.native="closeMenu">管理</router-link>
        
        <div class="navbar__search" @click="openSearch">
          <svg viewBox="0 0 24 24" width="20" height="20">
            <circle cx="11" cy="11" r="7" fill="none" stroke="currentColor" stroke-width="2"/>
            <line x1="16" y1="16" x2="21" y2="21" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          </svg>
        </div>
      </div>
    </div>
    
    <!-- 搜索模态框 -->
    <transition name="fade">
      <div v-if="searchOpen" class="search-modal" @click.self="closeSearch">
        <div class="search-modal__content">
          <input 
            ref="searchInput"
            v-model="searchKeyword"
            type="text" 
            placeholder="搜索文章..."
            @keyup.enter="doSearch"
            @keyup.esc="closeSearch"
          />
          <button @click="doSearch" class="search-modal__btn">搜索</button>
          <button @click="closeSearch" class="search-modal__close">&times;</button>
        </div>
      </div>
    </transition>
  </nav>
</template>

<script>
export default {
  name: 'NavBar',
  data() {
    return {
      isScrolled: false,
      menuOpen: false,
      searchOpen: false,
      searchKeyword: ''
    }
  },
  mounted() {
    window.addEventListener('scroll', this.handleScroll)
  },
  beforeDestroy() {
    window.removeEventListener('scroll', this.handleScroll)
  },
  methods: {
    handleScroll() {
      this.isScrolled = window.scrollY > 50
    },
    toggleMenu() {
      this.menuOpen = !this.menuOpen
    },
    closeMenu() {
      this.menuOpen = false
    },
    openSearch() {
      this.searchOpen = true
      this.$nextTick(() => {
        this.$refs.searchInput.focus()
      })
    },
    closeSearch() {
      this.searchOpen = false
      this.searchKeyword = ''
    },
    doSearch() {
      if (this.searchKeyword.trim()) {
        this.$router.push({ path: '/search', query: { q: this.searchKeyword.trim() } })
        this.closeSearch()
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.navbar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 80px;
  background: rgba($color-paper, 0.9);
  backdrop-filter: blur(10px);
  z-index: 1000;
  transition: all $transition-normal;
  border-bottom: 1px solid transparent;
  
  &--scrolled {
    height: 64px;
    background: rgba($color-paper, 0.98);
    border-bottom-color: $color-border;
    box-shadow: $shadow-sm;
  }
  
  &__container {
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 100%;
  }
  
  &__logo {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    font-size: 1.5rem;
    font-weight: 700;
    color: $color-ink-dark;
    
    &-icon {
      display: flex;
      align-items: center;
      justify-content: center;
      width: 42px;
      height: 42px;
      background: linear-gradient(135deg, $color-ink-dark, $color-ink-light);
      color: $color-paper;
      border-radius: $radius-md;
      font-size: 1.2rem;
    }
    
    &-text {
      @media (max-width: $breakpoint-sm) {
        display: none;
      }
    }
  }
  
  &__toggle {
    display: none;
    flex-direction: column;
    justify-content: center;
    gap: 5px;
    width: 32px;
    height: 32px;
    
    span {
      display: block;
      width: 100%;
      height: 2px;
      background: $color-ink-dark;
      transition: all $transition-fast;
    }
    
    &.active {
      span:nth-child(1) { transform: rotate(45deg) translateY(7px); }
      span:nth-child(2) { opacity: 0; }
      span:nth-child(3) { transform: rotate(-45deg) translateY(-7px); }
    }
    
    @media (max-width: $breakpoint-md) {
      display: flex;
    }
  }
  
  &__menu {
    display: flex;
    align-items: center;
    gap: $spacing-lg;
    
    @media (max-width: $breakpoint-md) {
      position: fixed;
      top: 64px;
      left: 0;
      right: 0;
      flex-direction: column;
      background: $color-paper;
      padding: $spacing-lg;
      border-bottom: 1px solid $color-border;
      transform: translateY(-100%);
      opacity: 0;
      pointer-events: none;
      transition: all $transition-normal;
      
      &--open {
        transform: translateY(0);
        opacity: 1;
        pointer-events: auto;
      }
    }
  }
  
  &__link {
    position: relative;
    font-size: 1rem;
    color: $color-text-secondary;
    padding: $spacing-sm 0;
    
    &::after {
      content: '';
      position: absolute;
      bottom: 0;
      left: 0;
      width: 0;
      height: 2px;
      background: $color-accent;
      transition: width $transition-fast;
    }
    
    &:hover, &.router-link-exact-active {
      color: $color-ink-dark;
      
      &::after {
        width: 100%;
      }
    }
    
    &--admin {
      color: $color-accent;
      
      &:hover {
        color: $color-accent-light;
      }
    }
  }
  
  &__search {
    display: flex;
    align-items: center;
    justify-content: center;
    width: 40px;
    height: 40px;
    border-radius: 50%;
    background: rgba($color-ink-dark, 0.05);
    color: $color-text-secondary;
    cursor: pointer;
    transition: all $transition-fast;
    
    &:hover {
      background: $color-ink-dark;
      color: $color-paper;
    }
  }
}

.search-modal {
  position: fixed;
  inset: 0;
  background: rgba($color-ink-dark, 0.8);
  backdrop-filter: blur(5px);
  z-index: 2000;
  display: flex;
  align-items: flex-start;
  justify-content: center;
  padding-top: 20vh;
  
  &__content {
    display: flex;
    align-items: center;
    background: $color-paper;
    border-radius: $radius-lg;
    padding: $spacing-sm;
    box-shadow: $shadow-lg;
    animation: fadeIn 0.3s ease;
    
    input {
      width: 400px;
      padding: $spacing-md $spacing-lg;
      font-size: 1.1rem;
      
      @media (max-width: $breakpoint-sm) {
        width: 200px;
      }
    }
  }
  
  &__btn {
    padding: $spacing-md $spacing-lg;
    background: $color-ink-dark;
    color: $color-paper;
    border-radius: $radius-md;
    font-size: 1rem;
    transition: background $transition-fast;
    
    &:hover {
      background: $color-accent;
    }
  }
  
  &__close {
    position: absolute;
    top: $spacing-lg;
    right: $spacing-lg;
    font-size: 2rem;
    color: $color-paper;
    width: 48px;
    height: 48px;
    display: flex;
    align-items: center;
    justify-content: center;
    
    &:hover {
      color: $color-accent;
    }
  }
}
</style>
