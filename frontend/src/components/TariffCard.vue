<template>
  <Card>
    <h3>{{ title }}</h3>
    <p>{{ details }}</p>
    <p><strong>{{ tariff.price }} {{ tariff.priceCurrency }}</strong></p>
    <Button @click="$emit('select', tariff)">{{ t('app.select') }}</Button>
  </Card>
</template>

<script setup lang="ts">
import {computed} from 'vue';
import {useI18n} from 'vue-i18n';
import type {TariffsDTO} from '@/api/client';
import Card from '@/components/ui/Card.vue';
import Button from '@/components/ui/Button.vue';

const {t} = useI18n();
const props = defineProps<{ tariff: TariffsDTO & { displayName?: string; shortDesc?: string } }>();

const title = computed(() => props.tariff.displayName ?? props.tariff.name);
const details = computed(() => `${props.tariff.durationQuantity} ${props.tariff.durationUnit}`);
</script>
