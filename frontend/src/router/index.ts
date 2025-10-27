import { createRouter, createWebHistory } from "vue-router";
import UserTariffsPage from "@/pages/UserTariffsPage.vue";
import AdminTariffsPage from "@/pages/AdminTariffsPage.vue";

const routes = [
  { path: "/", component: UserTariffsPage, name: "user-tariffs" },
  { path: "/admin", component: AdminTariffsPage, name: "admin-tariffs" },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
