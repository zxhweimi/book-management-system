import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/login'},
    {
      path: '/manager',
      name: 'Manager',
      component: () => import('@/views/Manager.vue'),
      redirect: '/manager/login',
      children: [
        { path: 'password', meta: { name: '修改密码' }, component: () => import('@/views/manager/Password.vue')},
        { path: 'home', meta: { name: '系统首页' }, component: () => import('@/views/manager/Home.vue')},
		{ path: 'bookFenlei', meta: { name: '图书分类' }, component: () => import("@/views/manager/BookFenlei.vue") },
		{ path: 'bookXinxi', meta: { name: '图书信息' }, component: () => import("@/views/manager/BookXinxi.vue") },
		{ path: 'jieyueGuanli', meta: { name: '借阅管理' }, component: () => import("@/views/manager/JieyueGuanli.vue") },
		{ path: 'admin', meta: { name: '管理员' }, component: () => import("@/views/manager/Admin.vue") },
		{ path: 'student', meta: { name: '学生' }, component: () => import("@/views/manager/Student.vue") },
		{ path: 'pAdmin', meta: { name: '个人信息' }, component: () => import("@/views/manager/pAdmin.vue")  },
		{ path: 'pStudent', meta: { name: '个人信息' }, component: () => import("@/views/manager/pStudent.vue")  },

      ]
    },
    { path: '/login', component: () => import('@/views/Login.vue')},
	{ path: '/register', component: () => import("@/views/Register.vue") },
    { path: '/404', component: () => import('@/views/404.vue')},
    { path: '/:pathMatch(.*)', redirect: '/404', hidden: true }
  ]
})

export default router
