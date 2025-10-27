import axios from "axios";
;

const baseURL = "http://localhost:8080/api";

export const api = axios.create({
  baseURL,
});

// --- Schemas (from Swagger) ---
export interface ApiFieldError {
  code?: string;
  message?: string;
  property?: string;
  rejectedValue?: unknown;
  path?: string;
}

export interface ApiErrorResponse {
  status?: number;
  code?: string;
  message?: string;
  fieldErrors?: ApiFieldError[];
}

export interface TariffsDTO {
  id?: number;
  name: string;
  durationQuantity: number;
  durationUnit: "HOUR" | "DAY" | "MONTH";
  price: number;
  priceCurrency: "EUR" | "USD";
}

export interface TariffLocalesDTO {
  id?: number;
  locale: string;
  name?: string;
  shortDesc?: string;
  longDesc?: string;
  tariffs?: number; // tariff id
}

export interface TariffFeatureValuesDTO {
  id?: number;
  valueNumber?: number;
  valueText?: string;
  tariffs?: number;
  features?: number;
  isUnlimited?: boolean;
}

export interface FeaturesDTO {
  id?: number;
  key: string;
  dataType: "NUMBER" | "BOOLEAN" | "TEXT";
  value: string;
  tariff?: number;
}

export interface FeatureLocalesDTO {
  id?: number;
  locale?: string;
  label?: string;
  features?: number; // feature id
}

export interface BookingDTO {
  id?: number;
  bookedUntil: string; // date-time
  tariff: number;
}

// --- APIs ---
export const TariffApi = {
  getAll: () => api.get<TariffsDTO[]>("/tariffs"),
  get: (id: number) => api.get<TariffsDTO>(`/tariffs/${id}`),
  create: (data: TariffsDTO) => api.post<number>("/tariffs", data),
  update: (id: number, data: TariffsDTO) => api.put<number>(`/tariffs/${id}`, data),
  delete: (id: number) => api.delete<void>(`/tariffs/${id}`),
};

export const TariffLocalesApi = {
  getAll: () => api.get<TariffLocalesDTO[]>("/tariffLocales"),
  get: (id: number) => api.get<TariffLocalesDTO>(`/tariffLocales/${id}`),
  create: (data: TariffLocalesDTO) => api.post<number>("/tariffLocales", data),
  update: (id: number, data: TariffLocalesDTO) => api.put<number>(`/tariffLocales/${id}`, data),
  delete: (id: number) => api.delete<void>(`/tariffLocales/${id}`),
};

export const FeaturesApi = {
  getAll: () => api.get<FeaturesDTO[]>("/features"),
  get: (id: number) => api.get<FeaturesDTO>(`/features/${id}`),
  create: (data: FeaturesDTO) => api.post<number>("/features", data),
  update: (id: number, data: FeaturesDTO) => api.put<number>(`/features/${id}`, data),
  delete: (id: number) => api.delete<void>(`/features/${id}`),
};

export const FeatureLocalesApi = {
  getAll: () => api.get<FeatureLocalesDTO[]>("/featureLocales"),
  get: (id: number) => api.get<FeatureLocalesDTO>(`/featureLocales/${id}`),
  create: (data: FeatureLocalesDTO) => api.post<number>("/featureLocales", data),
  update: (id: number, data: FeatureLocalesDTO) => api.put<number>(`/featureLocales/${id}`, data),
  delete: (id: number) => api.delete<void>(`/featureLocales/${id}`),
};

export const TariffFeatureValuesApi = {
  getAll: () => api.get<TariffFeatureValuesDTO[]>("/tariffFeatureValues"),
  get: (id: number) => api.get<TariffFeatureValuesDTO>(`/tariffFeatureValues/${id}`),
  create: (data: TariffFeatureValuesDTO) => api.post<number>("/tariffFeatureValues", data),
  update: (id: number, data: TariffFeatureValuesDTO) => api.put<number>(`/tariffFeatureValues/${id}`, data),
  delete: (id: number) => api.delete<void>(`/tariffFeatureValues/${id}`),
};

export const BookingApi = {
  getAll: () => api.get<BookingDTO[]>("/bookings"),
  get: (id: number) => api.get<BookingDTO>(`/bookings/${id}`),
  create: (data: BookingDTO) => api.post<number>("/bookings", data),
  update: (id: number, data: BookingDTO) => api.put<number>(`/bookings/${id}`, data),
  delete: (id: number) => api.delete<void>(`/bookings/${id}`),
};
