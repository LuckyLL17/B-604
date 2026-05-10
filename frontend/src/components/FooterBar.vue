<template>
  <footer class="footer">
    <div class="footer__wave">
      <svg viewBox="0 0 1440 120" preserveAspectRatio="none">
        <path d="M0,64 C480,150 960,-20 1440,64 L1440,120 L0,120 Z" fill="currentColor"/>
      </svg>
    </div>
    <div class="footer__content">
      <div class="container">
        <div class="footer__grid">
          <div class="footer__brand">
            <div class="footer__logo">
              <span class="footer__logo-icon">墨</span>
              <span>墨染轩</span>
            </div>
            <p class="footer__desc">记录技术，分享生活，沉淀思考。</p>
          </div>
          
          <div class="footer__links">
            <h4>导航</h4>
            <router-link to="/">首页</router-link>
            <router-link to="/archive">归档</router-link>
            <router-link to="/about">关于</router-link>
          </div>
          
          <div class="footer__links">
            <h4>联系</h4>
            <a href="mailto:blog@example.com">blog@example.com</a>
            <a href="https://github.com" target="_blank">GitHub</a>
          </div>
        </div>
        
        <div class="footer__bottom">
          <p>© {{ currentYear }} 墨染轩. 以墨养心，以文会友。</p>
        </div>
      </div>
    </div>
  </footer>
</template>

<script>
export default {
  name: 'FooterBar',
  computed: {
    currentYear() {
      return new Date().getFullYear()
    }
  }
}
</script>

<style lang="scss" scoped>
.footer {
  margin-top: auto;
  position: relative;
  
  &__wave {
    color: $color-ink-dark;
    line-height: 0;
    
    svg {
      width: 100%;
      height: 80px;
    }
  }
  
  &__content {
    background: $color-ink-dark;
    color: rgba($color-paper, 0.8);
    padding: $spacing-xxl 0 $spacing-lg;
  }
  
  &__grid {
    display: grid;
    grid-template-columns: 2fr 1fr 1fr;
    gap: $spacing-xxl;
    
    @media (max-width: $breakpoint-md) {
      grid-template-columns: 1fr;
      gap: $spacing-xl;
      text-align: center;
    }
  }
  
  &__brand {
    max-width: 300px;
    
    @media (max-width: $breakpoint-md) {
      max-width: none;
    }
  }
  
  &__logo {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    font-size: 1.5rem;
    font-weight: 700;
    color: $color-paper;
    margin-bottom: $spacing-md;
    
    @media (max-width: $breakpoint-md) {
      justify-content: center;
    }
    
    &-icon {
      display: flex;
      align-items: center;
      justify-content: center;
      width: 40px;
      height: 40px;
      background: linear-gradient(135deg, $color-accent, $color-gold);
      border-radius: $radius-md;
    }
  }
  
  &__desc {
    font-size: 0.95rem;
    line-height: 1.6;
  }
  
  &__links {
    h4 {
      color: $color-paper;
      font-size: 1.1rem;
      margin-bottom: $spacing-md;
      position: relative;
      
      &::after {
        content: '';
        position: absolute;
        bottom: -8px;
        left: 0;
        width: 30px;
        height: 2px;
        background: $color-accent;
        
        @media (max-width: $breakpoint-md) {
          left: 50%;
          transform: translateX(-50%);
        }
      }
    }
    
    a {
      display: block;
      margin: $spacing-sm 0;
      color: rgba($color-paper, 0.7);
      transition: color $transition-fast;
      
      &:hover {
        color: $color-accent;
      }
    }
  }
  
  &__bottom {
    margin-top: $spacing-xxl;
    padding-top: $spacing-lg;
    border-top: 1px solid rgba($color-paper, 0.1);
    text-align: center;
    font-size: 0.9rem;
    color: rgba($color-paper, 0.5);
  }
}
</style>
