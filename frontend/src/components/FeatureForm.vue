<template>
  <form @submit.prevent="submit" class="grid">
    <Input label="Key" v-model="local.key" placeholder="e.g. bandwidth"/>
    <div>
      <label>Data Type</label>
      <select v-model="local.dataType">
        <option value="NUMBER">NUMBER</option>
        <option value="BOOLEAN">BOOLEAN</option>
        <option value="TEXT">TEXT</option>
      </select>
    </div>
    <Input label="Value" v-model="local.value" placeholder="e.g. 10 / true / Tariff Name"/>

    <div class="actions">
      <Button type="submit">{{ submitLabel }}</Button>
      <Button type="button" @click="$emit('cancel')" style="background:#6b7280">Cancel</Button>
    </div>
  </form>
</template>

<script setup lang="ts">
import {reactive, watch, computed} from "vue";
import type {FeaturesDTO} from "@/api/client";
import Input from "@/components/ui/Input.vue";
import Button from "@/components/ui/Button.vue";

const props = withDefaults(defineProps<{
  modelValue: FeaturesDTO,
  submitLabel?: string
}>(), {
  submitLabel: "Save"
});

const emit = defineEmits<{
  (e: "update:modelValue", v: FeaturesDTO): void
  (e: "submit"): void
  (e: "cancel"): void
}>();

const local = reactive<FeaturesDTO>({...props.modelValue});

watch(() => props.modelValue, v => Object.assign(local, v), {deep: true});
watch(local, v => emit("update:modelValue", v), {deep: true});

const submit = () => emit("submit");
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

.actions {
  grid-column: 1 / -1;
  display: flex;
  gap: .5rem;
}
</style>
