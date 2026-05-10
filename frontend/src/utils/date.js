/**
 * 解析日期字符串
 * 支持格式: "yyyy-MM-dd HH:mm:ss" 或 ISO 格式
 * @param {string|Array} dateStr 日期字符串或数组
 * @returns {Date|null} Date对象
 */
export function parseDate(dateStr) {
  if (!dateStr) return null
  
  // 如果是数组格式 [year, month, day, hour, minute, second]
  if (Array.isArray(dateStr)) {
    const [year, month, day, hour = 0, minute = 0, second = 0] = dateStr
    return new Date(year, month - 1, day, hour, minute, second)
  }
  
  // 如果是字符串格式
  if (typeof dateStr === 'string') {
    // 处理 "yyyy-MM-dd HH:mm:ss" 格式
    if (dateStr.includes(' ') && !dateStr.includes('T')) {
      const [datePart, timePart] = dateStr.split(' ')
      const [year, month, day] = datePart.split('-').map(Number)
      const [hour, minute, second] = (timePart || '00:00:00').split(':').map(Number)
      return new Date(year, month - 1, day, hour || 0, minute || 0, second || 0)
    }
    
    // ISO 格式直接解析
    const date = new Date(dateStr)
    if (!isNaN(date.getTime())) {
      return date
    }
  }
  
  return null
}

/**
 * 格式化日期为完整格式
 * @param {string|Array} dateStr 日期字符串或数组
 * @returns {string} 格式化后的日期字符串
 */
export function formatFullDate(dateStr) {
  const date = parseDate(dateStr)
  if (!date || isNaN(date.getTime())) return ''
  
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

/**
 * 格式化日期为短格式 (MM-dd)
 * @param {string|Array} dateStr 日期字符串或数组
 * @returns {string} 格式化后的日期字符串
 */
export function formatShortDate(dateStr) {
  const date = parseDate(dateStr)
  if (!date || isNaN(date.getTime())) return ''
  
  const month = (date.getMonth() + 1).toString().padStart(2, '0')
  const day = date.getDate().toString().padStart(2, '0')
  return `${month}-${day}`
}

/**
 * 格式化日期时间
 * @param {string|Array} dateStr 日期字符串或数组
 * @returns {string} 格式化后的日期时间字符串
 */
export function formatDateTime(dateStr) {
  const date = parseDate(dateStr)
  if (!date || isNaN(date.getTime())) return ''
  
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  })
}

/**
 * 获取年份
 * @param {string|Array} dateStr 日期字符串或数组
 * @returns {number|NaN} 年份
 */
export function getYear(dateStr) {
  const date = parseDate(dateStr)
  if (!date || isNaN(date.getTime())) return NaN
  return date.getFullYear()
}
