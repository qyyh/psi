<template>
  <a-form-model ref="form" :model="model" :rules="validatorRules">
      <a-row>
        <a-col :span="8">
          <a-form-model-item label="单据编号" :labelCol="labelCol3" :wrapperCol="wrapperCol3" prop="billNo">
            <a-input v-model="model.billNo" :readOnly="true"/>
          </a-form-model-item>
        </a-col>
        <a-col :span="6">
          <a-form-model-item label="单据日期" :labelCol="{span:8}" :wrapperCol="{span:10}" prop="billDate">
            <!--JDate 清空或键盘删空，即使输入了合法日期，必填校验提示仍一直显示，故设置allowClear=false和inputReadOnly=true-->
            <j-date v-model="model.billDate" :readOnly="disabled" placeholder="请选择日期" style="width: 100%"
                    :allowClear="false" :inputReadOnly="true" />
          </a-form-model-item>
        </a-col>
      </a-row>
    </a-form-model>
</template>

<script>
  import { BillFormGridMixin } from '../mixins/BillFormMixin'
  import {ACCESS_TOKEN, TENANT_ID, USER_INFO} from "@/store/mutation-types"
  import { putAction } from '@/api/manage'
  import Vue from "vue";

  export default {
    name: "BillHeader",
    mixins: [BillFormGridMixin],
    props: {
      model: {
        type: Object,
        required: true
      },
      disabled: {//表单禁用
        type: Boolean,
        default: false,
      },
      isRubricDisabled: {//isRubric是否禁止修改
        type: Boolean,
        default: true,
      },
      moreStatus: {
        type: Boolean,
        default: false
      }
    },

    data() {
      return {
        moreStatus_: false,

        validatorRules: {
          billNo: [{required: true, message: '请输入单据编号!'}],
          billDate: [{required: true, message: '请选择单据日期!'}],
        },

        ynOptions:[{value: 0, label: '否'}, {value: 1, label: '是'}]
      }
    },

    mounted() {
      this.moreStatus_ = this.moreStatus;
    },

    methods: {
      //生成billNo：在单据的addAfter()中调用
      fillBillNo(ruleCode, callback) {
        var orgCode = Vue.ls.get(USER_INFO).orgCode;

        // 请求后台的填值规则接口地址
        const url = '/sys/fillRule/executeRuleByCode/';
        putAction(url + ruleCode, {"orgCode":orgCode}).then(res => {
          if (res.success) {
            this.model.billNo = res.result;

            if (typeof callback === 'function') callback(this.model.billNo);
          }
        })
      },

      handleMoreStatus() {
        this.moreStatus_ = !this.moreStatus_;
        this.$emit("update:moreStatus", this.moreStatus_);
      },

    }

  }
</script>

<style lang="less" scoped>
  @import "../../common/less/BillForm.less";
</style>
