<template>
  <ModulePage v-bind="moduleConfigs.businessRecord" />
</template>

<script setup name="ChannelBusinessRecord">
import ModulePage from '../../components/ModulePage.vue'
import { moduleConfigs } from '../../configs'
</script>
