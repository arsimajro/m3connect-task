<template>
  <div class="page">
    <h1>Admin - Manage Tariffs</h1>
    <Card>
      <AdminTariffForm v-model="newTariff" @save="addTariff"/>
    </Card>
    <Card style="margin-top:1rem">
      <h2>Existing Tariffs</h2>
      <Table
        :items="tableTariffs"
        :headers="['id','name','duration','price']"
        @row-click="selectTariff"
      />
    </Card>
    <div v-if="selectedTariff" style="margin-top:1rem">
      <AdminTariffFeatures :tariffId="selectedTariff.id!" :tariffName="selectedTariff.name"/>
    </div>
  </div>
</template>

<script setup lang="ts">
import {ref, onMounted, computed} from 'vue';
import {useTariffStore} from '@/store/tariffs';
import type {TariffsDTO} from '@/api/client';
import Table from '@/components/ui/Table.vue';
import Card from '@/components/ui/Card.vue';
import AdminTariffForm from '@/components/AdminTariffForm.vue';
import AdminTariffFeatures from '@/components/AdminTariffFeatures.vue';

const store = useTariffStore();
onMounted(async () => {
  await store.fetchAll();
  await store.fetchLocales();
});
const newTariff = ref<TariffsDTO>({
  name: '',
  durationQuantity: 1,
  durationUnit: 'DAY',
  price: 0,
  priceCurrency: 'EUR'
});
const addTariff = async () => {
  await store.addTariff(newTariff.value);
  newTariff.value = {
    name: '',
    durationQuantity: 1,
    durationUnit: 'DAY',
    price: 0,
    priceCurrency: 'EUR'
  };
};
const selectedTariff = ref<TariffsDTO | null>(null);
const tableTariffs = computed(() => store.tariffs.map(t => ({
  id: t.id, name: t.name,
  duration: `${t.durationQuantity} ${t.durationUnit}`,
  price: `${t.price} ${t.priceCurrency}`
})));
const selectTariff = (item: any) => {
  const found = store.tariffs.find(t => t.id === item.id);
  if (found) selectedTariff.value = found;
};
</script>
<style scoped lang="scss">
.hint {
  margin-top: .5rem;
  color: #666;
  font-size: .9rem;
}
</style>
