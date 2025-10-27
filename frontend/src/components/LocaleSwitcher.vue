<template>
  <div class="locale-switcher">
    <select v-model="locale" @change="changeLocale">
      <option value="en">English</option>
      <option value="de">Deutsch</option>
    </select>
  </div>
</template>

<script setup lang="ts">
import {useI18n} from "vue-i18n";

const {locale} = useI18n();
const changeLocale = () => {
  document.documentElement.lang = locale.value;
};
</script>

<style scoped lang="scss">
.locale-switcher select {
  border-radius: 6px;
  padding: .25rem .5rem;
}
</style>
