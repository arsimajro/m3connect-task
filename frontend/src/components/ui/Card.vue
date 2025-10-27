<template>
  <div class="card"><slot /></div>
</template>

<script setup lang="ts"></script>

<style scoped lang="scss">
@use "@/assets/styles/variables" as *;
.card {
  background: #fff;
  border-radius: $border-radius;
  box-shadow: 0 2px 6px rgba(0,0,0,.05);
  padding: $spacing;
  transition: transform .2s, box-shadow .2s;
  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 10px rgba(0,0,0,.08);
  }
}
</style>
