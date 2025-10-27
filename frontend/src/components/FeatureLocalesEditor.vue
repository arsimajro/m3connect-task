<template>
  <Card>
    <h3 style="margin-top:0">Localized Labels</h3>

    <div class="row" v-for="fl in listForFeature" :key="fl.id || fl.locale">
      <div class="row-grid">
        <Input label="Locale" v-model="fl.locale" placeholder="en or de"/>
        <Input label="Label" v-model="fl.label" placeholder="Human-readable label"/>
      </div>
      <div class="btns">
        <Button @click="save(fl)">Save</Button>
        <Button v-if="fl.id" style="background:#ef4444" @click="remove(fl.id!)">Delete</Button>
      </div>
    </div>

    <div class="add">
      <Button @click="addBlank">+ Add Locale</Button>
    </div>
  </Card>
</template>

<script setup lang="ts">
import {computed} from "vue";
import Card from "@/components/ui/Card.vue";
import Button from "@/components/ui/Button.vue";
import Input from "@/components/ui/Input.vue";
import {useFeatureStore} from "@/store/features";
import type {FeatureLocalesDTO} from "@/api/client";

const props = defineProps<{ featureId: number }>();
const store = useFeatureStore();

const listForFeature = computed({
  get: () =>
    store.featureLocales
      .filter(l => l.features === props.featureId)
      .map(l => ({...l})), // shallow clone for editing
  set: () => {
  }
});

const addBlank = () => {
  const draft: FeatureLocalesDTO = {locale: "", label: "", features: props.featureId};
  // push locally for UX; persisted on Save
  (store.featureLocales as any).push(draft);
};

const save = async (loc: FeatureLocalesDTO) => {
  await store.saveFeatureLocale({...loc, features: props.featureId});
};

const remove = async (id: number) => {
  await store.deleteFeatureLocale(id);
};
</script>

<style scoped lang="scss">
.row {
  padding: .75rem;
  border: 1px solid #eee;
  border-radius: 12px;
  margin-bottom: .75rem;
  background: #fff;
}

.row-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: .75rem;
}

.btns {
  display: flex;
  gap: .5rem;
  margin-top: .5rem;
}

.add {
  margin-top: .5rem;
}
</style>
