<template>
  <ModulePage v-bind="moduleConfigs.statistics" />
</template>

<script setup name="ChannelStatistics">
import ModulePage from '../components/ModulePage.vue'
import { moduleConfigs } from '../configs'
</script>
