<template>
  <ModulePage v-bind="moduleConfigs.organization" />
</template>

<script setup name="ChannelOrganization">
import ModulePage from '../components/ModulePage.vue'
import { moduleConfigs } from '../configs'
</script>
