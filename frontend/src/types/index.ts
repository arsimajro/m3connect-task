export enum DurationUnit {
  HOUR = 'HOUR',
  DAY = 'DAY',
  MONTH = 'MONTH',
}

export enum PriceCurrency {
  EUR = 'EUR',
  USD = 'USD',
}

export enum DataType {
  NUMBER = 'NUMBER',
  BOOLEAN = 'BOOLEAN',
  TEXT = 'TEXT',
}

export interface Tariff {
  id?: number
  name: string
  durationQuantity: number
  durationUnit: DurationUnit
  price?: number
  priceCurrency?: PriceCurrency
}

export interface TariffLocale {
  id?: number
  locale: string
  name?: string
  shortDesc?: string
  longDesc?: string
  tariffs?: number
}

export interface Feature {
  id?: number
  key: string
  dataType: DataType
  value: string
  tariff?: number
}

export interface FeatureLocale {
  id?: number
  locale: string
  label?: string
  features?: number
}

export interface TariffFeatureValue {
  id?: number
  valueNumber?: number
  valueText?: string
  tariffs?: number
  features?: number
  isUnlimited?: boolean
}

export interface Booking {
  id?: number
  bookedUntil: string
  tariff: number
}

export interface ApiErrorResponse {
  status: number
  code: string
  message: string
  fieldErrors?: ApiFieldError[]
}

export interface ApiFieldError {
  code: string
  message: string
  property: string
  rejectedValue: any
  path: string
}
