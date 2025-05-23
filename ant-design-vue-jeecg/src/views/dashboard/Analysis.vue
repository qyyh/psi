<template>
  <a-card :bordered="false">
  <div>
    <a-button @click="handleAdd1" type="primary" icon="plus">盘水果库存</a-button>
    <a-button @click="handleAdd2" type="primary" icon="plus">盘物料库存</a-button>
   </div>
  <lh-stock-check-modal ref="modalForm" @ok="modalFormOk"/>
  </a-card>

</template>

<script>
import { JeecgListMixin } from '@/mixins/JeecgListMixin'
import LhStockCheckModal from '../lhStock/modules/LhStockCheckModal'
import '@/assets/less/TableExpand.less'
import {JVXETypes} from "@comp/jeecg/JVxeTable";
import {filterMultiDictText} from '@/components/dict/JDictSelectUtil'
import Vue from "vue";
import {USER_INFO} from "@/store/mutation-types";
export default {
  name: "Analysis",
  mixins:[JeecgListMixin],
  components: {
    LhStockCheckModal
  },
  data () {
    return {
      description: '盘库存管理页面',
      operator: Vue.ls.get(USER_INFO).username,
      // 表头


    }
  },
  created() {

  },
  computed: {

  },
  methods: {
    handleAdd1: function () {
      this.$refs.modalForm.categoryId='1919645437191565313'
      this.$refs.modalForm.add();
      this.$refs.modalForm.disableSubmit = false;
    },
    handleAdd2: function () {
      this.$refs.modalForm.categoryId='1919645669014941698'
      this.$refs.modalForm.add();
      this.$refs.modalForm.disableSubmit = false;
    },


    initDictConfig(){
    },

  }
}
</script>

<style lang="less" scoped>
</style>