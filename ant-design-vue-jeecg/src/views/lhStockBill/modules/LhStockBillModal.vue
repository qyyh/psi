<template>
  <j-modal
    :title="title"
    :width="1200"
    :visible="visible"
    :maskClosable="false"
    switchFullscreen
    @ok="handleOk"
    :okButtonProps="{ class:{'jee-hidden': disableSubmit} }"
    @cancel="handleCancel">
    <lh-stock-bill-form ref="realForm" @ok="submitCallback" :disabled="disableSubmit"/>
  </j-modal>
</template>

<script>

  import LhStockBillForm from './LhStockBillForm'

  export default {
    name: 'LhStockBillModal',
    components: {
      LhStockBillForm
    },
    data() {
      return {
        title:'',
        categoryId:'',
        billCategory: '',
        billStatus: '',
        width:900,
        visible: false,
        disableSubmit: false
      }
    },
    methods:{
      add () {
        this.visible=true
        if(this.categoryId === '1919645437191565313'){
          this.title = "报水果";
        }
        if(this.categoryId === '1919645669014941698'){
          this.title = "报耗材";
        }
        this.$nextTick(()=>{
          // this.$refs.realForm.setCheckCategory(this.categoryId)
          this.$refs.realForm.setBillDictData(this.categoryId,this.billCategory,this.billStatus)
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