<template>
  <Card>
    <h2 style="margin-top:0">Features for: {{ tariffName }}</h2>

    <div class="toolbar">
      <Button @click="startCreate">+ Add Feature</Button>
    </div>

    <Table :items="tableItems"/>

    <div v-if="editing" class="editor">
      <h3>{{ editing.id ? "Edit Feature" : "Create Feature" }}</h3>
      <FeatureForm v-model="editingModel" :submitLabel="editing.id ? 'Update' : 'Create'"
                   @submit="save" @cancel="cancel"/>
    </div>

    <div v-if="selectedForLocales" class="locales-editor">
      <h3>Locales for: {{ selectedForLocales.key }}</h3>
      <FeatureLocalesEditor :featureId="selectedForLocales.id!"/>
    </div>
  </Card>
</template>

<script setup lang="ts">
import {computed, ref, onMounted, watch} from "vue";
import Card from "@/components/ui/Card.vue";
import Table from "@/components/ui/Table.vue";
import Button from "@/components/ui/Button.vue";
import FeatureForm from "@/components/FeatureForm.vue";
import FeatureLocalesEditor from "@/components/FeatureLocalesEditor.vue";
import {useFeatureStore} from "@/store/features";
import type {FeaturesDTO} from "@/api/client";

const props = defineProps<{
  tariffId: number,
  tariffName: string
}>();

const store = useFeatureStore();
const editing = ref<FeaturesDTO | null>(null);
const editingModel = ref<FeaturesDTO>({
  key: "",
  dataType: "TEXT",
  value: "",
  tariff: props.tariffId
});
const selectedForLocales = ref<FeaturesDTO | null>(null);

onMounted(async () => {
  await store.fetchAll();
  await store.fetchLocales();
});

watch(() => props.tariffId, async () => {
  // ensure we have fresh lists; filtering is client-side
  await store.fetchAll();
}, {immediate: false});

const featuresForTariff = computed(() =>
  store.features.filter(f => f.tariff === props.tariffId)
);

const tableItems = computed(() =>
  featuresForTariff.value.map(f => ({
    id: f.id,
    key: f.key,
    dataType: f.dataType,
    value: f.value,
    actions: "Edit | Delete | Locales"
  }))
);

// intercept clicks on Table row actions by overlay (simplest approach):
// you can also replace Table with a bespoke table to have real buttons per row.
watch(tableItems, () => {
  // no-op, but in a real table with slots we'd render buttons per row
});

const startCreate = () => {
  editing.value = {key: "", dataType: "TEXT", value: "", tariff: props.tariffId};
  editingModel.value = {...editing.value};
};

const editFeature = (f: FeaturesDTO) => {
  editing.value = f;
  editingModel.value = {...f};
};

const save = async () => {
  const data = {...editingModel.value, tariff: props.tariffId};
  if (editing.value?.id) {
    await store.updateFeature(editing.value.id!, data);
  } else {
    await store.addFeature(data);
  }
  editing.value = null;
};

const cancel = () => {
  editing.value = null;
};

const deleteFeature = async (id: number) => {
  await store.deleteFeature(id);
  if (selectedForLocales.value?.id === id) selectedForLocales.value = null;
};

const openLocales = (f: FeaturesDTO) => {
  selectedForLocales.value = f;
};

// Quick hack: capture clicks on actions in Table by delegating click handler on the Card
const onCardClick = (e: MouseEvent) => {
  const target = e.target as HTMLElement;
  if (!target || target.tagName.toLowerCase() !== "td") return;

  const row = target.parentElement as HTMLTableRowElement;
  const idCell = row.querySelector("td:first-child");
  const actionsText = row.querySelector("td:last-child")?.textContent || "";
  const id = Number(idCell?.textContent);

  const feature = featuresForTariff.value.find(f => f.id === id);
  if (!feature) return;

  if (target.innerText.includes("Edit")) editFeature(feature);
  if (target.innerText.includes("Delete")) deleteFeature(id);
  if (target.innerText.includes("Locales")) openLocales(feature);
};
</script>

<style scoped lang="scss">
.toolbar {
  display: flex;
  justify-content: flex-end;
  margin-bottom: .5rem;
}

.editor, .locales-editor {
  margin-top: 1rem;
}
</style>

<script lang="ts">
export default {
  mounted() {
    (this.$el as HTMLElement).addEventListener("click", (this as any).onCardClick);
  },
  unmounted() {
    (this.$el as HTMLElement).removeEventListener("click", (this as any).onCardClick);
  },
  methods: {
    onCardClick(e: MouseEvent) {
      // This gets replaced by setup handler via mix-in above
    }
  }
}
</script>
