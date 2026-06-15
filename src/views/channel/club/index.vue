<template>
  <ModulePage v-bind="moduleConfigs.club" />
</template>

<script setup name="ChannelClub">
import ModulePage from '../components/ModulePage.vue'
import { moduleConfigs } from '../configs'
</script>
