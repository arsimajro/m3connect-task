<template>
  <form @submit.prevent="submit">
    <div class="grid">
      <Input label="Name" v-model="local.name"/>
      <Input label="Duration Quantity" type="number" v-model="local.durationQuantity"/>
      <div>
        <label>Duration Unit</label>
        <select v-model="local.durationUnit">
          <option value="HOUR">HOUR</option>
          <option value="DAY">DAY</option>
          <option value="MONTH">MONTH</option>
        </select>
      </div>
      <Input label="Price" type="number" v-model="local.price"/>
      <div>
        <label>Currency</label>
        <select v-model="local.priceCurrency">
          <option value="EUR">EUR</option>
          <option value="USD">USD</option>
        </select>
      </div>
    </div>
    <Button type="submit">Save</Button>
  </form>
</template>

<script setup lang="ts">
import {reactive, watch} from 'vue';
import type {TariffsDTO} from '@/api/client';
import Input from '@/components/ui/Input.vue';
import Button from '@/components/ui/Button.vue';

const props = defineProps<{ modelValue: TariffsDTO }>();
const emit = defineEmits<{ (e: 'update:modelValue', v: TariffsDTO): void; (e: 'save'): void }>();

const local = reactive<TariffsDTO>({...props.modelValue});

watch(() => props.modelValue, (v) => Object.assign(local, v), {deep: true});
watch(local, (v) => emit('update:modelValue', v), {deep: true});

const submit = () => emit('save');
</script>

<style scoped lang="scss">
.grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1rem;
  margin-bottom: 1rem;
}

select {
  width: 100%;
  padding: .5rem .75rem;
  border: 1px solid #ccc;
  border-radius: 12px;
}
</style>
