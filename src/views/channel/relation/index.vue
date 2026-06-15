<template>
  <ModulePage v-bind="moduleConfigs.relation" />
</template>

<script setup name="ChannelRelation">
import ModulePage from '../components/ModulePage.vue'
import { moduleConfigs } from '../configs'
</script>
