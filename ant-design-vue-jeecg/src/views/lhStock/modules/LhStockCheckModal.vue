<template>
  <j-modal
    :title="title"
    :width="width"
    :visible="visible"
    :maskClosable="false"
    switchFullscreen
    @ok="handleOk"
    :okButtonProps="{ class:{'jee-hidden': disableSubmit} }"
    @cancel="handleCancel">
    <lh-stock-check-form ref="realForm" @ok="submitCallback"  :modalData="modalData" :disabled="disableSubmit"/>
  </j-modal>

</template>

<script>

  import LhStockCheckForm from './LhStockCheckForm'

  export default {
    name: 'LhStockCheckModal',
    components: {
      LhStockCheckForm
    },
    data() {
      return {
        title:'',
        categoryId:'',
        width:900,
        visible: false,
        disableSubmit: true,
        modalData: { checkCategory: '' }
      }
    },
    methods:{
      add () {
        this.visible=true
        if(this.categoryId === '1919645437191565313'){
          this.title = "盘水果库存";
        }
        if(this.categoryId === '1919645669014941698'){
          this.title = "盘耗材库存";
        }
        this.$nextTick(()=>{
          this.$refs.realForm.setCheckCategory(this.categoryId)
          this.$refs.realForm.addEdit();
        })
      },
      edit (record) {
        this.visible=true
        this.$nextTick(()=>{
          this.$refs.realForm.edit(record);
        })
      },
      close () {
        this.$emit('close');
        this.visible = false;
      },
      handleOk () {
        this.$refs.realForm.handleOk();
      },
      submitCallback(){
        this.$emit('ok');
        this.visible = false;
      },
      handleCancel () {
        this.close()
      }
    }
  }
</script>

<style scoped>
</style>