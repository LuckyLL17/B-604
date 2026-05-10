<template>
  <div class="about-page">
    <div class="container">
      <div class="about-header">
        <div class="about-avatar">
          <div class="about-avatar__inner">墨</div>
        </div>
        <h1 class="about-name">墨染轩主</h1>
        <p class="about-tagline">技术爱好者 · 终身学习者 · 文字记录者</p>
      </div>
      
      <div class="about-content">
        <section class="about-section">
          <h2 class="about-section__title">
            <span class="about-section__icon">👋</span>
            关于我
          </h2>
          <div class="about-section__content">
            <p>你好！欢迎来到我的个人博客「墨染轩」。</p>
            <p>我是一名热爱技术的开发者，专注于Web开发领域。这个博客是我记录学习心得、分享技术经验、沉淀生活感悟的地方。</p>
            <p>我相信「输出是最好的学习方式」，通过写作整理思路、巩固知识、与更多人交流。</p>
          </div>
        </section>
        
        <section class="about-section">
          <h2 class="about-section__title">
            <span class="about-section__icon">🛠️</span>
            技术栈
          </h2>
          <div class="about-skills">
            <div class="skill-group">
              <h3>前端</h3>
              <div class="skill-tags">
                <span class="skill-tag">Vue.js</span>
                <span class="skill-tag">React</span>
                <span class="skill-tag">TypeScript</span>
                <span class="skill-tag">JavaScript</span>
                <span class="skill-tag">CSS/SCSS</span>
              </div>
            </div>
            <div class="skill-group">
              <h3>后端</h3>
              <div class="skill-tags">
                <span class="skill-tag">Java</span>
                <span class="skill-tag">Spring Boot</span>
                <span class="skill-tag">Node.js</span>
                <span class="skill-tag">Python</span>
              </div>
            </div>
            <div class="skill-group">
              <h3>数据库 & 工具</h3>
              <div class="skill-tags">
                <span class="skill-tag">MySQL</span>
                <span class="skill-tag">Redis</span>
                <span class="skill-tag">Docker</span>
                <span class="skill-tag">Git</span>
              </div>
            </div>
          </div>
        </section>
        
        <section class="about-section">
          <h2 class="about-section__title">
            <span class="about-section__icon">📬</span>
            联系我
          </h2>
          <div class="about-contact">
            <a href="mailto:blog@example.com" class="contact-item">
              <svg viewBox="0 0 24 24" width="24" height="24">
                <path fill="currentColor" d="M20 4H4c-1.1 0-1.99.9-1.99 2L2 18c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V6c0-1.1-.9-2-2-2zm0 4l-8 5-8-5V6l8 5 8-5v2z"/>
              </svg>
              <span>blog@example.com</span>
            </a>
            <a href="https://github.com" target="_blank" class="contact-item">
              <svg viewBox="0 0 24 24" width="24" height="24">
                <path fill="currentColor" d="M12 0c-6.626 0-12 5.373-12 12 0 5.302 3.438 9.8 8.207 11.387.599.111.793-.261.793-.577v-2.234c-3.338.726-4.033-1.416-4.033-1.416-.546-1.387-1.333-1.756-1.333-1.756-1.089-.745.083-.729.083-.729 1.205.084 1.839 1.237 1.839 1.237 1.07 1.834 2.807 1.304 3.492.997.107-.775.418-1.305.762-1.604-2.665-.305-5.467-1.334-5.467-5.931 0-1.311.469-2.381 1.236-3.221-.124-.303-.535-1.524.117-3.176 0 0 1.008-.322 3.301 1.23.957-.266 1.983-.399 3.003-.404 1.02.005 2.047.138 3.006.404 2.291-1.552 3.297-1.23 3.297-1.23.653 1.653.242 2.874.118 3.176.77.84 1.235 1.911 1.235 3.221 0 4.609-2.807 5.624-5.479 5.921.43.372.823 1.102.823 2.222v3.293c0 .319.192.694.801.576 4.765-1.589 8.199-6.086 8.199-11.386 0-6.627-5.373-12-12-12z"/>
              </svg>
              <span>GitHub</span>
            </a>
          </div>
        </section>
        
        <section class="about-section">
          <h2 class="about-section__title">
            <span class="about-section__icon">📝</span>
            关于本站
          </h2>
          <div class="about-section__content">
            <p>本站使用 Vue 2 + Spring Boot 3 构建，采用前后端分离架构。</p>
            <p>设计风格采用东方水墨美学，追求简洁、优雅、舒适的阅读体验。</p>
            <p>感谢你的访问，希望这里的内容能对你有所帮助！</p>
          </div>
        </section>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'About'
}
</script>

<style lang="scss" scoped>
.about-page {
  max-width: 800px;
  margin: 0 auto;
  padding-top: $spacing-xl;
}

.about-header {
  text-align: center;
  margin-bottom: $spacing-xxl;
  padding: $spacing-xxl;
  background: linear-gradient(135deg, $color-ink-dark, $color-ink-light);
  border-radius: $radius-lg;
  color: $color-paper;
}

.about-avatar {
  width: 120px;
  height: 120px;
  margin: 0 auto $spacing-lg;
  border-radius: 50%;
  background: linear-gradient(135deg, $color-accent, $color-gold);
  padding: 4px;
  
  &__inner {
    width: 100%;
    height: 100%;
    border-radius: 50%;
    background: $color-paper;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 3rem;
    font-weight: 700;
    color: $color-ink-dark;
  }
}

.about-name {
  font-size: 2rem;
  font-weight: 700;
  margin-bottom: $spacing-sm;
}

.about-tagline {
  font-size: 1rem;
  opacity: 0.8;
}

.about-content {
  background: $color-paper;
  border-radius: $radius-lg;
  padding: $spacing-xl;
  box-shadow: $shadow-sm;
}

.about-section {
  margin-bottom: $spacing-xl;
  
  &:last-child {
    margin-bottom: 0;
  }
  
  &__title {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    font-size: 1.25rem;
    font-weight: 600;
    color: $color-ink-dark;
    margin-bottom: $spacing-lg;
    padding-bottom: $spacing-sm;
    border-bottom: 2px solid $color-accent;
  }
  
  &__icon {
    font-size: 1.2rem;
  }
  
  &__content {
    p {
      margin-bottom: $spacing-md;
      color: $color-text-secondary;
      line-height: 1.8;
      
      &:last-child {
        margin-bottom: 0;
      }
    }
  }
}

.about-skills {
  display: flex;
  flex-direction: column;
  gap: $spacing-lg;
}

.skill-group {
  h3 {
    font-size: 1rem;
    font-weight: 600;
    color: $color-text-secondary;
    margin-bottom: $spacing-sm;
  }
}

.skill-tags {
  display: flex;
  flex-wrap: wrap;
  gap: $spacing-sm;
}

.skill-tag {
  padding: $spacing-xs $spacing-md;
  background: linear-gradient(135deg, rgba($color-ink-dark, 0.05), rgba($color-accent, 0.05));
  border: 1px solid $color-border;
  border-radius: $radius-md;
  font-size: 0.9rem;
  color: $color-text-secondary;
  transition: all $transition-fast;
  
  &:hover {
    background: $color-ink-dark;
    border-color: $color-ink-dark;
    color: $color-paper;
  }
}

.about-contact {
  display: flex;
  gap: $spacing-lg;
  flex-wrap: wrap;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  padding: $spacing-md $spacing-lg;
  background: $color-paper-dark;
  border-radius: $radius-md;
  color: $color-text-secondary;
  transition: all $transition-fast;
  
  &:hover {
    background: $color-ink-dark;
    color: $color-paper;
  }
}
</style>
