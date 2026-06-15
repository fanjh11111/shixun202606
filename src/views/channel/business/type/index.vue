<template>
  <ModulePage v-bind="moduleConfigs.businessType" />
</template>

<script setup name="ChannelBusinessType">
import ModulePage from '../../components/ModulePage.vue'
import { moduleConfigs } from '../../configs'
</script>
