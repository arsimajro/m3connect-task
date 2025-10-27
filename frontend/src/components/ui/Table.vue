<template>
  <div class="table-wrapper">
    <table class="table" role="table">
      <thead>
      <tr>
        <th v-for="col in resolvedColumns" :key="col.key">
          {{ col.label ?? col.key }}
        </th>
        <th v-if="showActions" class="actions-head"></th>
      </tr>
      </thead>

      <tbody>
      <tr
        v-for="(item, idx) in items"
        :key="rowKey(item, idx)"
        class="row"
        tabindex="0"
        @click="onRowClick(item, idx)"
        @keydown.enter.prevent="onRowClick(item, idx)"
      >
        <td
          v-for="col in resolvedColumns"
          :key="col.key"
          :data-column="col.key"
          class="cell"
        >
          <slot :name="`cell:${col.key}`" :item="item" :value="item[col.key]" :row-index="idx">
            {{ item[col.key] }}
          </slot>
        </td>

        <td v-if="showActions" class="cell actions">
          <button class="icon-btn" title="Edit" @click.stop="emitEdit(item, idx)">

            <svg viewBox="0 0 24 24" width="18" height="18" aria-hidden="true">
              <path d="M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25z" fill="currentColor"/>
              <path d="M20.71 7.04a1.003 1.003 0 0 0 0-1.42l-2.34-2.34a1.003 1.003 0 0 0-1.42 0l-1.83 1.83 3.75 3.75 1.84-1.82z" fill="currentColor"/>
            </svg>
          </button>
          <button class="icon-btn danger" title="Delete" @click.stop="emitDelete(item, idx)">
            <svg viewBox="0 0 24 24" width="18" height="18" aria-hidden="true">
              <path d="M6 19a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z" fill="currentColor"/>
            </svg>
          </button>
        </td>
      </tr>

      <tr v-if="!items?.length">
        <td :colspan="resolvedColumns.length + (showActions ? 1 : 0)" class="empty">
          <slot name="empty">No data</slot>
        </td>
      </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup lang="ts">
import { computed } from "vue";

type Row = Record<string, any>;

export interface ColumnDef {
  /** key in item (also used for default header) */
  key: string;
  /** optional header label */
  label?: string;
}

const props = withDefaults(defineProps<{
  items: Row[];
  /** Optional explicit columns (order/labels). If omitted, inferred from first row */
  columns?: ColumnDef[];
  /** Show edit/delete column */
  showActions?: boolean;
  /** Optional row key resolver */
  getRowKey?: (row: Row, index: number) => string | number;
}>(), {
  items: () => [],
  columns: undefined,
  showActions: true,
  getRowKey: undefined
});

const emit = defineEmits<{
  (e: "row-click", payload: { item: Row; index: number }): void;
  (e: "edit", payload: { item: Row; index: number }): void;
  (e: "delete", payload: { item: Row; index: number }): void;
}>();

const resolvedColumns = computed<ColumnDef[]>(() => {
  if (props.columns?.length) return props.columns;
  const first = props.items?.[0] ?? {};
  return Object.keys(first).map(k => ({ key: k, label: k }));
});

const rowKey = (row: Row, idx: number) =>
  props.getRowKey ? props.getRowKey(row, idx) : (row.id ?? idx);

const onRowClick = (item: Row, index: number) => emit("row-click", { item, index });
const emitEdit   = (item: Row, index: number) => emit("edit", { item, index });
const emitDelete = (item: Row, index: number) => emit("delete", { item, index });
</script>

<style scoped lang="scss">
@use "@/assets/styles/variables" as *;

.table-wrapper { overflow-x: auto; }

.table {
  width: 100%;
  border-collapse: collapse;
  background: #fff;
  border-radius: $border-radius;
  box-shadow: 0 1px 3px rgba(0,0,0,.05);
  th, td { padding: .75rem 1rem; text-align: left; border-bottom: 1px solid #eee; }
  thead th { background: #f8f9fa; font-weight: 600; color: #333; }
}

.row {
  cursor: pointer;
  &:hover td { background: #f5f7fa; }
  &:focus { outline: 2px solid rgba(59,130,246,.4); outline-offset: 2px; }
}

.cell.actions {
  width: 92px;
  text-align: right;
  white-space: nowrap;
}

.actions-head {
  width: 92px;
}

.icon-btn {
  appearance: none;
  border: 0;
  background: transparent;
  color: #374151;
  padding: .25rem .35rem;
  margin-left: .25rem;
  border-radius: 8px;
  cursor: pointer;
  transition: background .15s, transform .05s;
  &:hover { background: #eef2ff; }
  &:active { transform: translateY(1px); }
  &.danger:hover { background: #fee2e2; color: #b91c1c; }
}

.empty {
  text-align: center;
  color: #666;
  padding: 1.25rem;
}
</style>
