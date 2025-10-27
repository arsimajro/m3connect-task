import { createI18n } from "vue-i18n";

export const messages = {
  en: {
    app: {
      title: "m3connect Wifi Plan",
      user: "User",
      admin: "Admin",
      select: "Select",
      duration: "Duration",
      price: "Price",
    },
  },
  de: {
    app: {
      title: "m3connect Wifi Plan",
      user: "Benutzer",
      admin: "Administrator",
      select: "Auswählen",
      duration: "Dauer",
      price: "Preis",
    },
  },
};

export const i18n = createI18n({
  legacy: false,
  locale: "en",
  fallbackLocale: "en",
  messages,
});
