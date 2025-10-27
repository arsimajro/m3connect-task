<template>
  <div class="page">
    <h1>{{ t('app.title') }}</h1>
    <div class="tariffs">
      <TariffCard v-for="t in tariffs" :key="t.id" :tariff="t" @select="selectTariff"/>
    </div>
  </div>
</template>
<script setup lang="ts">
import {onMounted, computed} from 'vue';
import {useTariffStore} from '@/store/tariffs';
import {useI18n} from 'vue-i18n';
import TariffCard from '@/components/TariffCard.vue';

const store = useTariffStore();
const {t, locale} = useI18n();
onMounted(async () => {
  await store.fetchAll();
  await store.fetchLocales();
});
const tariffs = computed(() => store.localizedTariffs(locale.value));
const selectTariff = (t: any) => alert(`Selected ${t.displayName || t.name}`);
</script>
<style scoped lang="scss">
.tariffs {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: 1rem;
}
</style>
