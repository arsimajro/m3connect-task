import {defineStore} from "pinia";
import axios from "axios";
import type {FeaturesDTO, FeatureLocalesDTO} from "@/api/client";

export const useFeatureStore = defineStore("features", {
  state: () => ({
    features: [] as FeaturesDTO[],
    featureLocales: [] as FeatureLocalesDTO[],
    loading: false,
    error: null as string | null,
  }),

  getters: {
    localizedFeatures: (state) => {
      return (locale: string) => {
        if (!state.featureLocales.length) return state.features;
        return state.features.map((feature) => {
          const loc = state.featureLocales.find(
            (f) => f.features === feature.id && f.locale === locale
          );
          return {
            ...feature,
            label: loc?.label || feature.key,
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
        const res = await axios.get<FeaturesDTO[]>("/api/features");
        this.features = res.data;
      } catch (err: any) {
        this.error = err.message;
      } finally {
        this.loading = false;
      }
    },
    async fetchLocales() {
      try {
        const res = await axios.get<FeatureLocalesDTO[]>("/api/featureLocales");
        this.featureLocales = res.data;
      } catch (err: any) {
        this.error = err.message;
      }
    },
    async addFeature(feature: FeaturesDTO) {
      await axios.post("/api/featuress", feature);
      await this.fetchAll();
    },
    async updateFeature(id: number, data: FeaturesDTO) {
      await axios.put(`/api/featuress/${id}`, data);
      await this.fetchAll();
    },
    async deleteFeature(id: number) {
      await axios.delete(`/api/featuress/${id}`);
      this.features = this.features.filter((f) => f.id !== id);
    },
    async saveFeatureLocale(locale: FeatureLocalesDTO) {
      if (locale.id) {
        await axios.put(`/api/featureLocaless/${locale.id}`, locale);
      } else {
        await axios.post("/api/featureLocaless", locale);
      }
      await this.fetchLocales();
    },
    async deleteFeatureLocale(id: number) {
      try {
        await axios.delete(`/api/featureLocaless/${id}`);
        this.featureLocales = this.featureLocales.filter(l => l.id !== id);
      } catch (err: any) {
        this.error = err.message;
        throw err;
      }
    }
  },
});
