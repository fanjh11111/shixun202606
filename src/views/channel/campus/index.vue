<template>
  <ModulePage v-bind="moduleConfigs.campus" />
</template>

<script setup name="ChannelCampus">
import ModulePage from '../components/ModulePage.vue'
import { moduleConfigs } from '../configs'
</script>
