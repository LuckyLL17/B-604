<template>
  <div class="admin-page">
    <div class="container">
      <div class="admin-header">
        <h1 class="admin-title">后台管理</h1>
        <p class="admin-subtitle">管理你的博客内容</p>
      </div>
      
      <div class="admin-tabs">
        <button 
          v-for="tab in tabs" 
          :key="tab.key"
          class="admin-tab"
          :class="{ 'admin-tab--active': activeTab === tab.key }"
          @click="activeTab = tab.key"
        >
          {{ tab.label }}
        </button>
      </div>
      
      <div class="admin-content">
        <!-- 文章管理 -->
        <div v-if="activeTab === 'articles'" class="admin-panel">
          <div class="panel-header">
            <h2>文章管理</h2>
            <button class="btn btn--primary" @click="showArticleForm = true">新建文章</button>
          </div>
          
          <div class="table-wrapper">
            <table class="admin-table">
              <thead>
                <tr>
                  <th>标题</th>
                  <th>分类</th>
                  <th>阅读</th>
                  <th>状态</th>
                  <th>创建时间</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="article in articles" :key="article.id">
                  <td>{{ article.title }}</td>
                  <td>{{ article.categoryName || '-' }}</td>
                  <td>{{ article.viewCount }}</td>
                  <td>
                    <span class="status" :class="article.published ? 'status--success' : 'status--warning'">
                      {{ article.published ? '已发布' : '草稿' }}
                    </span>
                  </td>
                  <td>{{ formatDate(article.createdAt) }}</td>
                  <td>
                    <button class="btn btn--sm" @click="editArticle(article)">编辑</button>
                    <button class="btn btn--sm btn--danger" @click="deleteArticle(article.id)">删除</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
        
        <!-- 分类管理 -->
        <div v-if="activeTab === 'categories'" class="admin-panel">
          <div class="panel-header">
            <h2>分类管理</h2>
            <button class="btn btn--primary" @click="showCategoryForm = true">新建分类</button>
          </div>
          
          <div class="card-grid">
            <div v-for="category in categories" :key="category.id" class="admin-card">
              <div class="admin-card__header" :style="{ borderLeftColor: category.color }">
                <h3>{{ category.name }}</h3>
                <span class="admin-card__count">{{ category.articleCount || 0 }} 篇</span>
              </div>
              <p class="admin-card__desc">{{ category.description || '暂无描述' }}</p>
              <div class="admin-card__actions">
                <button class="btn btn--sm" @click="editCategory(category)">编辑</button>
                <button class="btn btn--sm btn--danger" @click="deleteCategory(category.id)">删除</button>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 标签管理 -->
        <div v-if="activeTab === 'tags'" class="admin-panel">
          <div class="panel-header">
            <h2>标签管理</h2>
            <button class="btn btn--primary" @click="showTagForm = true">新建标签</button>
          </div>
          
          <div class="tags-grid">
            <div v-for="tag in tags" :key="tag.id" class="admin-tag">
              <span class="admin-tag__name" :style="{ backgroundColor: tag.color }">{{ tag.name }}</span>
              <div class="admin-tag__actions">
                <button class="btn btn--sm" @click="editTag(tag)">编辑</button>
                <button class="btn btn--sm btn--danger" @click="deleteTag(tag.id)">删除</button>
              </div>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 文章表单弹窗 -->
      <div v-if="showArticleForm" class="modal" @click.self="closeArticleForm">
        <div class="modal__content modal__content--large">
          <h2>{{ editingArticle ? '编辑文章' : '新建文章' }}</h2>
          <form @submit.prevent="submitArticle">
            <div class="form-group">
              <label>标题</label>
              <input v-model="articleForm.title" type="text" required />
            </div>
            <div class="form-group">
              <label>摘要</label>
              <textarea v-model="articleForm.summary" rows="2"></textarea>
            </div>
            <div class="form-group">
              <label>内容</label>
              <textarea v-model="articleForm.content" rows="10" required></textarea>
            </div>
            <div class="form-row">
              <div class="form-group">
                <label>分类</label>
                <select v-model="articleForm.categoryId">
                  <option :value="null">无分类</option>
                  <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
                </select>
              </div>
              <div class="form-group">
                <label>封面图URL</label>
                <input v-model="articleForm.coverImage" type="text" />
              </div>
            </div>
            <div class="form-group">
              <label>标签</label>
              <div class="checkbox-group">
                <label v-for="tag in tags" :key="tag.id" class="checkbox-label">
                  <input type="checkbox" :value="tag.id" v-model="articleForm.tagIds" />
                  {{ tag.name }}
                </label>
              </div>
            </div>
            <div class="form-group">
              <label class="checkbox-label">
                <input type="checkbox" v-model="articleForm.published" />
                立即发布
              </label>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeArticleForm">取消</button>
              <button type="submit" class="btn btn--primary">保存</button>
            </div>
          </form>
        </div>
      </div>
      
      <!-- 分类表单弹窗 -->
      <div v-if="showCategoryForm" class="modal" @click.self="closeCategoryForm">
        <div class="modal__content">
          <h2>{{ editingCategory ? '编辑分类' : '新建分类' }}</h2>
          <form @submit.prevent="submitCategory">
            <div class="form-group">
              <label>名称</label>
              <input v-model="categoryForm.name" type="text" required />
            </div>
            <div class="form-group">
              <label>描述</label>
              <textarea v-model="categoryForm.description" rows="2"></textarea>
            </div>
            <div class="form-group">
              <label>颜色</label>
              <input v-model="categoryForm.color" type="color" />
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeCategoryForm">取消</button>
              <button type="submit" class="btn btn--primary">保存</button>
            </div>
          </form>
        </div>
      </div>
      
      <!-- 标签表单弹窗 -->
      <div v-if="showTagForm" class="modal" @click.self="closeTagForm">
        <div class="modal__content">
          <h2>{{ editingTag ? '编辑标签' : '新建标签' }}</h2>
          <form @submit.prevent="submitTag">
            <div class="form-group">
              <label>名称</label>
              <input v-model="tagForm.name" type="text" required />
            </div>
            <div class="form-group">
              <label>颜色</label>
              <input v-model="tagForm.color" type="color" />
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeTagForm">取消</button>
              <button type="submit" class="btn btn--primary">保存</button>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { articleApi, categoryApi, tagApi } from '../api'
import { formatFullDate } from '../utils/date'

export default {
  name: 'Admin',
  data() {
    return {
      activeTab: 'articles',
      tabs: [
        { key: 'articles', label: '文章管理' },
        { key: 'categories', label: '分类管理' },
        { key: 'tags', label: '标签管理' }
      ],
      articles: [],
      categories: [],
      tags: [],
      showArticleForm: false,
      showCategoryForm: false,
      showTagForm: false,
      editingArticle: null,
      editingCategory: null,
      editingTag: null,
      articleForm: {
        title: '',
        summary: '',
        content: '',
        coverImage: '',
        categoryId: null,
        tagIds: [],
        published: true
      },
      categoryForm: {
        name: '',
        description: '',
        color: '#e94560'
      },
      tagForm: {
        name: '',
        color: '#e94560'
      }
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const [articlesRes, categoriesRes, tagsRes] = await Promise.all([
          articleApi.getList(0, 100),
          categoryApi.getAll(),
          tagApi.getAll()
        ])
        
        this.articles = articlesRes.data?.content || []
        this.categories = categoriesRes.data || []
        this.tags = tagsRes.data || []
      } catch (error) {
        console.error('Failed to load data:', error)
      }
    },
    formatDate(dateStr) {
      return formatFullDate(dateStr)
    },
    
    // 文章操作
    editArticle(article) {
      this.editingArticle = article
      this.articleForm = {
        title: article.title,
        summary: article.summary || '',
        content: article.content,
        coverImage: article.coverImage || '',
        categoryId: article.categoryId || null,
        tagIds: article.tags?.map(t => t.id) || [],
        published: article.published
      }
      this.showArticleForm = true
    },
    async submitArticle() {
      try {
        if (this.editingArticle) {
          await articleApi.update(this.editingArticle.id, this.articleForm)
        } else {
          await articleApi.create(this.articleForm)
        }
        this.closeArticleForm()
        this.loadData()
      } catch (error) {
        console.error('Failed to save article:', error)
        alert('保存失败')
      }
    },
    async deleteArticle(id) {
      if (!confirm('确定要删除这篇文章吗？')) return
      try {
        await articleApi.delete(id)
        this.loadData()
      } catch (error) {
        console.error('Failed to delete article:', error)
        alert('删除失败')
      }
    },
    closeArticleForm() {
      this.showArticleForm = false
      this.editingArticle = null
      this.articleForm = {
        title: '',
        summary: '',
        content: '',
        coverImage: '',
        categoryId: null,
        tagIds: [],
        published: true
      }
    },
    
    // 分类操作
    editCategory(category) {
      this.editingCategory = category
      this.categoryForm = {
        name: category.name,
        description: category.description || '',
        color: category.color || '#e94560'
      }
      this.showCategoryForm = true
    },
    async submitCategory() {
      try {
        if (this.editingCategory) {
          await categoryApi.update(this.editingCategory.id, this.categoryForm)
        } else {
          await categoryApi.create(this.categoryForm)
        }
        this.closeCategoryForm()
        this.loadData()
      } catch (error) {
        console.error('Failed to save category:', error)
        alert('保存失败')
      }
    },
    async deleteCategory(id) {
      if (!confirm('确定要删除这个分类吗？')) return
      try {
        await categoryApi.delete(id)
        this.loadData()
      } catch (error) {
        console.error('Failed to delete category:', error)
        alert('删除失败')
      }
    },
    closeCategoryForm() {
      this.showCategoryForm = false
      this.editingCategory = null
      this.categoryForm = { name: '', description: '', color: '#e94560' }
    },
    
    // 标签操作
    editTag(tag) {
      this.editingTag = tag
      this.tagForm = {
        name: tag.name,
        color: tag.color || '#e94560'
      }
      this.showTagForm = true
    },
    async submitTag() {
      try {
        if (this.editingTag) {
          await tagApi.update(this.editingTag.id, this.tagForm)
        } else {
          await tagApi.create(this.tagForm)
        }
        this.closeTagForm()
        this.loadData()
      } catch (error) {
        console.error('Failed to save tag:', error)
        alert('保存失败')
      }
    },
    async deleteTag(id) {
      if (!confirm('确定要删除这个标签吗？')) return
      try {
        await tagApi.delete(id)
        this.loadData()
      } catch (error) {
        console.error('Failed to delete tag:', error)
        alert('删除失败')
      }
    },
    closeTagForm() {
      this.showTagForm = false
      this.editingTag = null
      this.tagForm = { name: '', color: '#e94560' }
    }
  }
}
</script>

<style lang="scss" scoped>
.admin-page {
  padding-top: $spacing-xl;
}

.admin-header {
  margin-bottom: $spacing-xl;
}

.admin-title {
  font-size: 2rem;
  font-weight: 700;
  color: $color-ink-dark;
  margin-bottom: $spacing-xs;
}

.admin-subtitle {
  color: $color-text-muted;
}

.admin-tabs {
  display: flex;
  gap: $spacing-sm;
  margin-bottom: $spacing-xl;
  border-bottom: 2px solid $color-border;
  padding-bottom: $spacing-md;
}

.admin-tab {
  padding: $spacing-sm $spacing-lg;
  color: $color-text-secondary;
  font-size: 1rem;
  transition: all $transition-fast;
  border-radius: $radius-md $radius-md 0 0;
  
  &:hover {
    color: $color-ink-dark;
  }
  
  &--active {
    color: $color-paper;
    background: $color-ink-dark;
  }
}

.admin-content {
  background: $color-paper;
  border-radius: $radius-lg;
  padding: $spacing-xl;
  box-shadow: $shadow-sm;
}

.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: $spacing-xl;
  
  h2 {
    font-size: 1.25rem;
    font-weight: 600;
    color: $color-ink-dark;
  }
}

.btn {
  padding: $spacing-sm $spacing-md;
  border-radius: $radius-md;
  font-size: 0.9rem;
  transition: all $transition-fast;
  background: $color-paper-dark;
  color: $color-text-secondary;
  
  &:hover {
    background: $color-border;
  }
  
  &--primary {
    background: $color-ink-dark;
    color: $color-paper;
    
    &:hover {
      background: $color-accent;
    }
  }
  
  &--danger {
    color: $color-accent;
    
    &:hover {
      background: $color-accent;
      color: $color-paper;
    }
  }
  
  &--sm {
    padding: $spacing-xs $spacing-sm;
    font-size: 0.8rem;
  }
}

.table-wrapper {
  overflow-x: auto;
}

.admin-table {
  width: 100%;
  border-collapse: collapse;
  
  th, td {
    padding: $spacing-md;
    text-align: left;
    border-bottom: 1px solid $color-border;
  }
  
  th {
    font-weight: 600;
    color: $color-text-secondary;
    background: $color-paper-dark;
  }
  
  td {
    color: $color-text-primary;
  }
  
  tr:hover td {
    background: rgba($color-ink-dark, 0.02);
  }
}

.status {
  padding: $spacing-xs $spacing-sm;
  border-radius: $radius-sm;
  font-size: 0.8rem;
  
  &--success {
    background: #d4edda;
    color: #155724;
  }
  
  &--warning {
    background: #fff3cd;
    color: #856404;
  }
}

.card-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: $spacing-lg;
}

.admin-card {
  background: $color-paper-dark;
  border-radius: $radius-md;
  padding: $spacing-lg;
  
  &__header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: $spacing-sm;
    padding-left: $spacing-md;
    border-left: 4px solid $color-accent;
    
    h3 {
      font-size: 1.1rem;
      font-weight: 600;
      color: $color-ink-dark;
    }
  }
  
  &__count {
    font-size: 0.85rem;
    color: $color-text-muted;
  }
  
  &__desc {
    font-size: 0.9rem;
    color: $color-text-secondary;
    margin-bottom: $spacing-md;
  }
  
  &__actions {
    display: flex;
    gap: $spacing-sm;
  }
}

.tags-grid {
  display: flex;
  flex-wrap: wrap;
  gap: $spacing-md;
}

.admin-tag {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  padding: $spacing-sm;
  background: $color-paper-dark;
  border-radius: $radius-md;
  
  &__name {
    padding: $spacing-xs $spacing-md;
    border-radius: $radius-sm;
    color: $color-paper;
    font-size: 0.9rem;
  }
  
  &__actions {
    display: flex;
    gap: $spacing-xs;
  }
}

.modal {
  position: fixed;
  inset: 0;
  background: rgba($color-ink-dark, 0.7);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 2000;
  padding: $spacing-lg;
  
  &__content {
    background: $color-paper;
    border-radius: $radius-lg;
    padding: $spacing-xl;
    width: 100%;
    max-width: 500px;
    max-height: 90vh;
    overflow-y: auto;
    
    &--large {
      max-width: 800px;
    }
    
    h2 {
      font-size: 1.25rem;
      font-weight: 600;
      color: $color-ink-dark;
      margin-bottom: $spacing-xl;
    }
  }
}

.form-group {
  margin-bottom: $spacing-md;
  
  label {
    display: block;
    margin-bottom: $spacing-xs;
    font-weight: 500;
    color: $color-text-secondary;
  }
  
  input[type="text"],
  input[type="email"],
  textarea,
  select {
    width: 100%;
    padding: $spacing-sm $spacing-md;
    border: 1px solid $color-border;
    border-radius: $radius-md;
    font-size: 1rem;
    transition: border-color $transition-fast;
    
    &:focus {
      border-color: $color-accent;
    }
  }
  
  input[type="color"] {
    width: 60px;
    height: 36px;
    padding: 0;
    border: 1px solid $color-border;
    border-radius: $radius-md;
    cursor: pointer;
  }
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: $spacing-md;
  
  @media (max-width: $breakpoint-sm) {
    grid-template-columns: 1fr;
  }
}

.checkbox-group {
  display: flex;
  flex-wrap: wrap;
  gap: $spacing-md;
}

.checkbox-label {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
  cursor: pointer;
  
  input[type="checkbox"] {
    width: auto;
  }
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: $spacing-md;
  margin-top: $spacing-xl;
  padding-top: $spacing-lg;
  border-top: 1px solid $color-border;
}
</style>
