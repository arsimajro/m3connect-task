<template>
  <div class="input-group">
    <label v-if="label" :for="id">{{ label }}</label>
    <input :id="id" :type="type" v-model="model" :placeholder="placeholder" :disabled="disabled" class="input" />
  </div>
</template>

<script setup lang="ts">

const model = defineModel<string | number>();
defineProps<{
  id?: string;
  label?: string;
  type?: string;
  placeholder?: string;
  disabled?: boolean;
}>();
</script>

<style scoped lang="scss">
@use "@/assets/styles/variables" as *;
.input-group {
  display: flex; flex-direction: column; margin-bottom: 1rem;
  label { font-weight: 500; margin-bottom: .25rem; }
  .input {
    padding: .5rem .75rem; border: 1px solid #ccc; border-radius: $border-radius; font-size: 1rem; outline: none;
    transition: border-color .2s, box-shadow .2s;
    &:focus { border-color: $primary; box-shadow: 0 0 0 2px rgba(59,130,246,.15); }
    &:disabled { background: #f5f5f5; cursor: not-allowed; }
  }
}
</style>
