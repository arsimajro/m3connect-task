import {defineStore} from "pinia";
import axios from "axios";
import type {TariffsDTO, TariffLocalesDTO} from "@/api/client";

export const useTariffStore = defineStore("tariffs", {
  state: () => ({
    tariffs: [] as TariffsDTO[],
    tariffLocales: [] as TariffLocalesDTO[],
    loading: false,
    error: null as string | null,
  }),

  getters: {
    localizedTariffs: (state) => {
      return (locale: string) => {
        if (!state.tariffLocales.length) return state.tariffs;
        return state.tariffs.map((tariff) => {
          const localeData = state.tariffLocales.find(
            (t) => t.tariffs === tariff.id && t.locale === locale
          );
          return {
            ...tariff,
            displayName: localeData?.name || tariff.name,
            shortDesc: localeData?.shortDesc || "",
            longDesc: localeData?.longDesc || "",
          };
        });
      };
    },
  },

  actions: {
    async fetchAll() {
      this.loading = true;
      this.error = null;
      try {
        const res = await axios.get<TariffsDTO[]>("/api/tariffs");
        this.tariffs = res.data;
      } catch (err: any) {
        this.error = err.message;
      } finally {
        this.loading = false;
      }
    },
    async fetchLocales() {
      try {
        const res = await axios.get<TariffLocalesDTO[]>("/api/tariffLocales");
        this.tariffLocales = res.data;
      } catch (err: any) {
        this.error = err.message;
      }
    },
    async addTariff(data: TariffsDTO) {
      try {
        await axios.post("/api/tariffs", data);
        await this.fetchAll();
      } catch (err: any) {
        this.error = err.message;
      }
    },
    async updateTariff(id: number, data: TariffsDTO) {
      try {
        await axios.put(`/api/tariffs/${id}`, data);
        await this.fetchAll();
      } catch (err: any) {
        this.error = err.message;
      }
    },
    async deleteTariff(id: number) {
      try {
        await axios.delete(`/api/tariffs/${id}`);
        this.tariffs = this.tariffs.filter((t) => t.id !== id);
      } catch (err: any) {
        this.error = err.message;
      }
    },
    async saveTariffLocale(localeData: TariffLocalesDTO) {
      try {
        if (localeData.id) {
          await axios.put(`/api/tariffLocaless/${localeData.id}`, localeData);
        } else {
          await axios.post("/api/tariffLocales", localeData);
        }
        await this.fetchLocales();
      } catch (err: any) {
        this.error = err.message;
      }
    },
  },
});
