<template>
  <a-spin :spinning="confirmLoading">
    <j-form-container :disabled="formDisabled">
      <a-form-model ref="form" :model="model" :rules="validatorRules" slot="detail">
        <a-row>
          <a-col :span="24">
            <a-form-model-item label="门店名称" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="orgCode">
              <j-search-select-tag v-model="model.orgCode" :dict="`sys_depart,depart_name,org_code,(id IN (SELECT dept_id FROM sys_user_dept WHERE username='${operator}') and org_category <>'1' )`" placeholder="请选择门店名称" />
            </a-form-model-item>
          </a-col>
          <a-col :span="24">
            <a-form-model-item label="物料类型" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="materCategoryId">
              <j-dict-select-tag type="list" v-model="model.materCategoryId" dictCode="bas_material_category,name,id" placeholder="请选择物料类型" />
            </a-form-model-item>
          </a-col>
          <a-col :span="24">
            <a-form-model-item label="物料" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="materialId">
              <j-dict-select-tag type="list" v-model="model.materialId" dictCode="bas_material,name,id" placeholder="请选择物料" />
            </a-form-model-item>
          </a-col>
          <a-col :span="24">
            <a-form-model-item label="数量" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="qty">
              <a-input-number v-model="model.qty" placeholder="请输入数量" style="width: 100%" />
            </a-form-model-item>
          </a-col>
          <a-col :span="24">
            <a-form-model-item label="计量单位" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="unitId">
              <j-dict-select-tag type="list" v-model="model.unitId" dictCode="bas_unit,name,id" placeholder="请选择计量单位" />
            </a-form-model-item>
          </a-col>
          <a-col :span="24">
            <a-form-model-item label="最近盘点时间" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="checkTime">
              <j-date placeholder="请选择最近盘点时间" v-model="model.checkTime"  style="width: 100%" />
            </a-form-model-item>
          </a-col>
          <a-col :span="24">
            <a-form-model-item label="最近盘点人" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="checker">
              <j-select-user-by-dep v-model="model.checker" :multi="true" />
            </a-form-model-item>
          </a-col>
        </a-row>
      </a-form-model>
    </j-form-container>
  </a-spin>
</template>

<script>

  import { httpAction, getAction } from '@/api/manage'
  import { validateDuplicateValue } from '@/utils/util'
  import Vue from "vue";
  import {USER_INFO} from "@/store/mutation-types";

  export default {
    name: 'LhStockForm',
    components: {
    },
    props: {
      //表单禁用
      disabled: {
        type: Boolean,
        default: false,
        required: false
      }
    },
    data () {
      return {
        model:{
         },
        operator: Vue.ls.get(USER_INFO).username,
        labelCol: {
          xs: { span: 24 },
          sm: { span: 5 },
        },
        wrapperCol: {
          xs: { span: 24 },
          sm: { span: 16 },
        },
        confirmLoading: false,
        validatorRules: {
           orgCode: [
              { required: true, message: '请输入门店名称!'},
           ],
           materCategoryId: [
              { required: true, message: '请输入物料类型!'},
           ],
           materialId: [
              { required: true, message: '请输入物料!'},
           ],
           qty: [
              { required: true, message: '请输入数量!'},
              { pattern: /^-?\d+\.?\d*$/, message: '请输入数字!'},
           ],
           unitId: [
              { required: true, message: '请输入计量单位!'},
           ],
           checkTime: [
              { required: true, message: '请输入最近盘点时间!'},
           ],
           checker: [
              { required: true, message: '请输入最近盘点人!'},
           ],
        },
        url: {
          add: "/lhStock/lhStock/add",
          edit: "/lhStock/lhStock/edit",
          queryById: "/lhStock/lhStock/queryById"
        }
      }
    },
    computed: {
      formDisabled(){
        return this.disabled
      },
    },
    created () {
       //备份model原始值
      this.modelDefault = JSON.parse(JSON.stringify(this.model));
    },
    methods: {
      add () {
        this.edit(this.modelDefault);
      },
      edit (record) {
        this.model = Object.assign({}, record);
        this.visible = true;
      },
      submitForm () {
        const that = this;
        // 触发表单验证
        this.$refs.form.validate(valid => {
          if (valid) {
            that.confirmLoading = true;
            let httpurl = '';
            let method = '';
            if(!this.model.id){
              httpurl+=this.url.add;
              method = 'post';
            }else{
              httpurl+=this.url.edit;
               method = 'put';
            }
            httpAction(httpurl,this.model,method).then((res)=>{
              if(res.success){
                that.$message.success(res.message);
                that.$emit('ok');
              }else{
                that.$message.warning(res.message);
              }
            }).finally(() => {
              that.confirmLoading = false;
            })
          }
         
        })
      },
    }
  }
</script>