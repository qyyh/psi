<template>
  <a-spin :spinning="confirmLoading">
    <j-form-container :disabled="formDisabled || disabledMain ">
      <!-- 主表单区域 -->
      <a-form-model ref="form" :model="model" :rules="validatorRules" slot="detail">
        <a-row>
          <a-col :span="12" >
            <a-form-model-item label="门店code" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="orgCode">
              <j-search-select-tag type="list" v-model="model.orgCode" :dict="`sys_depart,depart_name,org_code,(id IN (SELECT dept_id FROM sys_user_dept WHERE username='${operator}') and org_category <>'1' )`" placeholder="请选择门店名称" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="物料类型id" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="materCategoryId">
              <j-dict-select-tag type="list" v-model="model.materCategoryId" dictCode="bas_material_category,name,id" placeholder="请选择物料类型id" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="单据类型" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="billCategory">
              <j-dict-select-tag type="list" v-model="model.billCategory" dictCode="lh_bill_category" placeholder="请选择单据类型" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="单据时间" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="billTime">
              <j-date placeholder="请选择单据时间" v-model="model.billTime" :show-time="true" date-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
            </a-form-model-item>
          </a-col>
<!--          <a-col :span="12" >-->
<!--            <a-form-model-item label="发货人" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="inOperator">-->
<!--              <j-select-user-by-dep v-model="model.inOperator" :multi="true" />-->
<!--            </a-form-model-item>-->
<!--          </a-col>-->
          <a-col :span="12" >
            <a-form-model-item label="单据状态" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="billStatus">
              <j-dict-select-tag type="list" v-model="model.billStatus" dictCode="lh_bill_status" placeholder="请选择单据状态" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="报货人" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="operator">
              <j-select-user-by-dep v-model="model.operator" :multi="true" />
            </a-form-model-item>
          </a-col>
        </a-row>
      </a-form-model>
    </j-form-container>
      <!-- 子表单区域 -->
    <a-tabs v-model="activeKey" @change="handleChangeTabs">
      <a-tab-pane tab="表单明细" :key="refKeys[0]" :forceRender="true">
        <j-vxe-table
          keep-source
          :ref="refKeys[0]"
          :size="'mini'"
          :loading="entryTable.loading"
          :columns="entryTable.columns"
          :dataSource="entryTable.dataSource"
          :maxHeight="300"
          :disabled="formDisabled"
          :rowNumber="false"
          :rowSelection="true"
          :toolbar="true"
          @valueChange="onEntryValueChange"
          :edit-config="{trigger: 'click', mode: 'row', showIcon: false}"
        />
      </a-tab-pane>
    </a-tabs>
  </a-spin>
</template>

<script>

  import { getAction } from '@/api/manage'
  import { JVxeTableModelMixin } from '@/mixins/JVxeTableModelMixin.js'
  import { JVXETypes } from '@/components/jeecg/JVxeTable'
  import { getRefPromise,VALIDATE_FAILED} from '@/components/jeecg/JVxeTable/utils/vxeUtils.js'
  import { validateDuplicateValue } from '@/utils/util'
  import JFormContainer from '@/components/jeecg/JFormContainer'
  import Vue from "vue";
  import {USER_INFO} from "@/store/mutation-types";
  import {BillVxeTableMixin} from "@views/erp/common/mixins/BillVxeTableMixin";
  import VxeTableColumnsSetter from "@views/erp/common/components/VxeTableColumnsSetter";
  import moment from "moment";

  export default {
    name: 'LhStockBillForm',
    mixins: [JVxeTableModelMixin,BillVxeTableMixin],
    components: {
      JFormContainer,VxeTableColumnsSetter
    },
    data() {
      return {
        operator: Vue.ls.get(USER_INFO).username,
        disabledMain: false,
        labelCol: {
          xs: { span: 24 },
          sm: { span: 5 },
        },
        wrapperCol: {
          xs: { span: 24 },
          sm: { span: 16 },
        },
        model:{
          materCategoryId:'',
          orgCode:Vue.ls.get(USER_INFO).orgCode,
          operator: Vue.ls.get(USER_INFO).username,
          billTime: moment(new Date()).format('YYYY-MM-DD HH:mm:ss'),

        },
        // 新增时子表默认添加几行空数据
        addDefaultRowNum: 1,
        validatorRules: {
           orgCode: [
              { required: true, message: '请输入门店code!'},
           ],
           materCategoryId: [
              { required: true, message: '请输入物料类型id!'},
           ],
           billCategory: [
              { required: true, message: '请输入单据类型!'},
           ],
           billTime: [
              { required: true, message: '请输入单据时间!'},
           ],
           operator: [
              { required: true, message: '请输入报货人!'},
           ],
        },
        refKeys: ['lhStockBillDetail', ],
        tableKeys:['lhStockBillDetail', ],
        activeKey: 'lhStockBillDetail',
        // 表单明细
        entryTable: {
          loading: false,
          dataSource: [],
          columns: [
            {
              title: '物料id',
              key: 'materialId',
              align:'left',
              type: JVXETypes.selectSearch,
              dictCode:"bas_material,name,id",
              width:"30%",
              placeholder: '请输入${title}',
              defaultValue:'',
              validateRules: [{ required: true, message: '${title}不能为空' }],
            },

            {
              title: '库存数量',
              key: 'stockQty',
              align:'left',
              type: JVXETypes.input,
              width:"70px",
              placeholder: '请输入${title}',
              defaultValue:'0',
              disabled:true,
              validateRules: [],
            },
            {
              title: '数量',
              key: 'qty',
              align:'left',
               type: JVXETypes.input,
              width:"60px",
              placeholder: '请输入${title}',
              defaultValue:'',
              validateRules: [{ required: true, message: '${title}不能为空' }],
            },
            {
              title: '计量单位',
              key: 'unitId',
              align:'left',
              type: JVXETypes.selectSearch,
              dictCode:"bas_unit,name,id",
              width:"25%",
              placeholder: '请输入${title}',
              defaultValue:'',
              validateRules: [{ required: true, message: '${title}不能为空' }],
            },
          ]
        },
        url: {
          add: "/lhStockBill/lhStockBill/add",
          edit: "/lhStockBill/lhStockBill/edit",
          queryById: "/lhStockBill/lhStockBill/queryById",
          lhStockBillDetail: {
            list: '/lhStockBill/lhStockBill/queryLhStockBillDetailByMainId'
          },
        }
      }
    },
    props: {
      //表单禁用
      disabled: {
        type: Boolean,
        default: false,
        required: false
      }
    },
    computed: {
      formDisabled(){
        return this.disabled
      },
    },
    created () {
    },
    methods: {
      setBillDictData(checkCategory,billCategory,billStatus){
        this.$nextTick(() => {
          this.model.materCategoryId = checkCategory;
          this.model.billCategory = billCategory;
          this.model.billStatus = billStatus;
          this.disabledMain = true;
          this.refreshMaterialRelated(null, this.model.materCategoryId)
        });
      },
      // setCheckCategory(checkCategory){
      //   this.$nextTick(() => {
      //     this.model.materCategoryId = checkCategory;
      //     this.disabledMain = true;
      //     this.refreshMaterialRelated(null, this.model.materCategoryId)
      //   });
      // },

      addBefore(){
        this.entryTable.dataSource=[]
      },
      getAllTable() {
        let values = this.tableKeys.map(key => getRefPromise(this, key))
        return Promise.all(values)
      },
      /** 调用完edit()方法之后会自动调用此方法 */
      editAfter() {
        this.disabledMain =true
        this.$nextTick(() => {
        })
        // 加载子表数据
        setTimeout( () => {
          // 加载子表数据
          if (this.model.id) {
            let params = { id: this.model.id }
            this.requestSubTableData(this.url.lhStockBillDetail.list, params, this.entryTable)
          }
        }, 100)
      },
      //校验所有一对一子表表单
        validateSubForm(allValues){
            return new Promise((resolve,reject)=>{
              Promise.all([
              ]).then(() => {
                resolve(allValues)
              }).catch(e => {
                if (e.error === VALIDATE_FAILED) {
                  // 如果有未通过表单验证的子表，就自动跳转到它所在的tab
                  this.activeKey = e.index == null ? this.activeKey : this.refKeys[e.index]
                } else {
                  console.error(e)
                }
              })
            })
        },
      /** 整理成formData */
      classifyIntoFormData(allValues) {
        let main = Object.assign(this.model, allValues.formValue)
        return {
          ...main, // 展开
          lhStockBillDetailList: allValues.tablesValue[0].tableData,
        }
      },
      validateError(msg){
        this.$message.error(msg)
      },
      onEntryValueChange(event) {
        const { type, value, oldValue, row, column, target, isSetValues } = event;
        if (value === oldValue || isSetValues) return;

        switch (column.property) {
          case "materialId":
            this.handleMaterialChange(row, target);
            break;
          case "unitId":
            if (!oldValue || oldValue.length === 0 || !value || value.length === 0) break;
            let rate = this.getUnitRate(row.materialId, oldValue, value);
            if (!rate)
              target.setValues([{rowKey: row.id, values: {unitId: oldValue} }]);
            else
              target.setValues([{rowKey: row.id,
                values: {qty: (row.qty*rate).toFixed(3),
                  price: (row.price/rate).toFixed(2)
                }}]);
            break;
        }
      },

    }
  }
</script>

<style scoped>
</style>