<template>
  <ModulePage v-bind="moduleConfigs.assistant" />
</template>

<script setup name="ChannelAssistant">
import ModulePage from '../components/ModulePage.vue'
import { moduleConfigs } from '../configs'
</script>
