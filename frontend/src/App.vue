<template>
  <div id="app">
    <header class="app-header">
      <h1 class="logo">{{ t('app.title') }}</h1>
      <nav>
        <RouterLink to="/" class="nav-link" exact-active-class="active">{{ t('app.user') }}</RouterLink>
        <RouterLink to="/admin" class="nav-link" exact-active-class="active">{{ t('app.admin') }}</RouterLink>
      </nav>
      <LocaleSwitcher />
    </header>

    <main class="app-content">
      <RouterView />
    </main>
  </div>
</template>

<script setup lang="ts">
import { useI18n } from "vue-i18n";
import { RouterLink, RouterView } from "vue-router";
import LocaleSwitcher from "@/components/LocaleSwitcher.vue";
const { t } = useI18n();
</script>

<style lang="scss" scoped>
@use "@/assets/styles/variables" as *;

#app { display: flex; flex-direction: column; min-height: 100vh; }
.app-header {
  background: $primary; color: #fff; display: flex; align-items: center; gap: 1rem;
  justify-content: space-between; padding: $spacing 2rem; box-shadow: 0 2px 6px rgba(0,0,0,.1);
  .logo { margin: 0; font-size: 1.5rem; font-weight: 600; }
  nav { display: flex; gap: 1rem;
    .nav-link {
      color: #fff; text-decoration: none; font-weight: 500; padding: .25rem .5rem; border-radius: $border-radius; transition: background .2s;
      &:hover { background: rgba(255,255,255,.2); }
      &.active { background: rgba(255,255,255,.35); }
    }
  }
}
.app-content { flex: 1; padding: 2rem; }
.app-footer { text-align: center; padding: 1rem; font-size: .9rem; color: #666; border-top: 1px solid #ddd; background: #f9f9f9; }
</style>
