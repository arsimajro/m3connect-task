<template>
  <button class="btn" :type="type"><slot /></button>
</template>

<script setup lang="ts">
defineProps<{ type?: 'button' | 'submit' | 'reset' }>();
</script>

<style scoped lang="scss">
@use "@/assets/styles/variables" as *;

.btn {
  background: $primary;
  color: #fff;
  border: none;
  border-radius: $border-radius;
  padding: 0.6rem 1rem;
  cursor: pointer;
  transition: opacity .2s;
  &:hover { opacity: .9; }
  &:active { opacity: .85; }
}
</style>
