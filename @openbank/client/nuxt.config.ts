// https://nuxt.com/docs/api/configuration/nuxt-config
export default defineNuxtConfig({
  modules: ['@nuxt/hints', '@nuxt/image', '@nuxt/ui', '@nuxtjs/device', '@pinia/nuxt', '@peterbud/nuxt-query'],
  compatibilityDate: '2025-07-15',
  devtools: { enabled: true }
})
