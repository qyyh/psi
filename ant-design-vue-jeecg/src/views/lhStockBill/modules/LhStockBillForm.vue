<template>
  <a-spin :spinning="confirmLoading">
    <j-form-container :disabled="formDisabled">
      <!-- 主表单区域 -->
      <a-form-model ref="form" :model="model" :rules="validatorRules" slot="detail">
        <a-row>
          <a-col :span="12" >
            <a-form-model-item label="门店code" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="orgCode">
              <j-dict-select-tag type="list" v-model="model.orgCode" dictCode="sys_depart,depart_name,org_code" placeholder="请选择门店code" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="物料类型id" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="materCategoryId">
              <j-dict-select-tag type="list" v-model="model.materCategoryId" dictCode="bas_material_category,name,id" placeholder="请选择物料类型id" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="单据类型" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="billCategory">
              <j-dict-select-tag type="list" v-model="model.billCategory" dictCode="bas_material_category,name,id" placeholder="请选择单据类型" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="单据时间" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="billTime">
              <j-date placeholder="请选择单据时间" v-model="model.billTime" :show-time="true" date-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="发货人" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="inOperator">
              <j-select-user-by-dep v-model="model.inOperator" :multi="true" />
            </a-form-model-item>
          </a-col>
          <a-col :span="12" >
            <a-form-model-item label="单据状态" :labelCol="labelCol" :wrapperCol="wrapperCol" prop="billStatus">
              <j-dict-select-tag type="list" v-model="model.billStatus" dictCode="bas_material_category,name,id" placeholder="请选择单据状态" />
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
          :loading="lhStockBillDetailTable.loading"
          :columns="lhStockBillDetailTable.columns"
          :dataSource="lhStockBillDetailTable.dataSource"
          :maxHeight="300"
          :disabled="formDisabled"
          :rowNumber="true"
          :rowSelection="true"
          :toolbar="true"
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

  export default {
    name: 'LhStockBillForm',
    mixins: [JVxeTableModelMixin],
    components: {
      JFormContainer,
    },
    data() {
      return {
        labelCol: {
          xs: { span: 24 },
          sm: { span: 5 },
        },
        wrapperCol: {
          xs: { span: 24 },
          sm: { span: 16 },
        },
        model:{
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
        lhStockBillDetailTable: {
          loading: false,
          dataSource: [],
          columns: [
            {
              title: '物料id',
              key: 'materialId',
              type: JVXETypes.selectSearch,
              dictCode:"bas_material,name,id",
              width:"200px",
              placeholder: '请输入${title}',
              defaultValue:'',
              validateRules: [{ required: true, message: '${title}不能为空' }],
            },
            {
              title: '计量单位',
              key: 'unitId',
              type: JVXETypes.selectSearch,
              dictCode:"bas_unit,name,id",
              width:"200px",
              placeholder: '请输入${title}',
              defaultValue:'',
              validateRules: [{ required: true, message: '${title}不能为空' }],
            },
            {
              title: '库存数量',
              key: 'stockQty',
               type: JVXETypes.input,
              width:"200px",
              placeholder: '请输入${title}',
              defaultValue:'',
              validateRules: [{ required: true, message: '${title}不能为空' }],
            },
            {
              title: '数量',
              key: 'qty',
               type: JVXETypes.input,
              width:"200px",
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
      addBefore(){
        this.lhStockBillDetailTable.dataSource=[]
      },
      getAllTable() {
        let values = this.tableKeys.map(key => getRefPromise(this, key))
        return Promise.all(values)
      },
      /** 调用完edit()方法之后会自动调用此方法 */
      editAfter() {
        this.$nextTick(() => {
        })
        // 加载子表数据
        if (this.model.id) {
          let params = { id: this.model.id }
          this.requestSubTableData(this.url.lhStockBillDetail.list, params, this.lhStockBillDetailTable)
        }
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

    }
  }
</script>

<style scoped>
</style>