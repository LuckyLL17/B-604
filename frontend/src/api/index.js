import axios from 'axios'

const api = axios.create({
  baseURL: process.env.VUE_APP_API_URL || '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

api.interceptors.response.use(
  response => {
    return response.data
  },
  error => {
    console.error('API Error:', error)
    return Promise.reject(error)
  }
)

// 文章相关API
export const articleApi = {
  getList: (page = 0, size = 10) => api.get('/articles', { params: { page, size } }),
  getById: (id) => api.get(`/articles/${id}`),
  getByCategory: (categoryId, page = 0, size = 10) => api.get(`/articles/category/${categoryId}`, { params: { page, size } }),
  getByTag: (tagId, page = 0, size = 10) => api.get(`/articles/tag/${tagId}`, { params: { page, size } }),
  search: (keyword, page = 0, size = 10) => api.get('/articles/search', { params: { keyword, page, size } }),
  getHot: () => api.get('/articles/hot'),
  getRecent: () => api.get('/articles/recent'),
  create: (data) => api.post('/articles', data),
  update: (id, data) => api.put(`/articles/${id}`, data),
  delete: (id) => api.delete(`/articles/${id}`)
}

// 分类相关API
export const categoryApi = {
  getAll: () => api.get('/categories'),
  getById: (id) => api.get(`/categories/${id}`),
  create: (data) => api.post('/categories', data),
  update: (id, data) => api.put(`/categories/${id}`, data),
  delete: (id) => api.delete(`/categories/${id}`)
}

// 标签相关API
export const tagApi = {
  getAll: () => api.get('/tags'),
  getById: (id) => api.get(`/tags/${id}`),
  create: (data) => api.post('/tags', data),
  update: (id, data) => api.put(`/tags/${id}`, data),
  delete: (id) => api.delete(`/tags/${id}`)
}

// 评论相关API
export const commentApi = {
  getByArticle: (articleId) => api.get(`/comments/article/${articleId}`),
  create: (data) => api.post('/comments', data),
  delete: (id) => api.delete(`/comments/${id}`)
}

export default api
