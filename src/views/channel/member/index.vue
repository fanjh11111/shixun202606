<template>
  <ModulePage v-bind="moduleConfigs.member" />
</template>

<script setup name="ChannelMember">
import ModulePage from '../components/ModulePage.vue'
import { moduleConfigs } from '../configs'
</script>
