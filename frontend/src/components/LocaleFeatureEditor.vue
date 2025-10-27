<template>
  <div class="locale-editor">
    <h4>{{ label }}</h4>
    <div v-for="loc in locales" :key="loc.locale" class="locale-block">
      <h5>{{ (loc.locale || '').toUpperCase() }}</h5>
      <input v-model="loc.name" placeholder="Localized name" @change="update(loc)"/>
      <textarea v-if="loc.shortDesc !== undefined" v-model="loc.shortDesc"
                placeholder="Short description" @change="update(loc)"/>
    </div>
  </div>
</template>

<script setup lang="ts">
import type {TariffLocalesDTO} from '@/api/client';

const props = defineProps<{ locales: TariffLocalesDTO[]; label: string }>();
const update = (locale: TariffLocalesDTO) => {
  // integrate with API in consuming page via emitted events if needed
  // e.g., $emit('update', locale)
  console.log('Update locale', locale);
};
</script>

<style scoped lang="scss">
.locale-block {
  background: #f5f5f5;
  padding: 1rem;
  border-radius: 8px;
  margin-bottom: 1rem;
  display: flex;
  flex-direction: column;
  gap: .5rem;
}

input, textarea {
  padding: .5rem .75rem;
  border: 1px solid #ccc;
  border-radius: 8px;
}
</style>
