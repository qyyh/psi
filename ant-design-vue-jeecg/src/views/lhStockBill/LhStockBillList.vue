<template>
  <a-card :bordered="false">
    <!-- 查询区域 -->
    <div class="table-page-search-wrapper">
      <a-form layout="inline" @keyup.enter.native="searchQuery">
        <a-row :gutter="24">
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <a-form-item label="门店code">
              <j-search-select-tag type="list" v-model="queryParam.orgCode" :dict="`sys_depart,depart_name,org_code,(id IN (SELECT dept_id FROM sys_user_dept WHERE username='${operator}') and org_category <>'1' )`" placeholder="请选择门店名称" />
            </a-form-item>
          </a-col>
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <a-form-item label="单据类型">
              <j-dict-select-tag placeholder="请选择单据类型" v-model="queryParam.billCategory" dictCode="lh_bill_category"/>
            </a-form-item>
          </a-col>
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <a-form-item label="物料类型id">
              <j-dict-select-tag placeholder="请选择物料类型id" v-model="queryParam.materCategoryId" dictCode="bas_material_category,name,id"/>
            </a-form-item>
          </a-col>

          <template v-if="toggleSearchStatus">
            <a-col :xl="6" :lg="7" :md="8" :sm="24">
              <a-form-item label="单据时间">
                <j-date :show-time="true" date-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择单据时间" v-model="queryParam.billTime"></j-date>
              </a-form-item>
            </a-col>
<!--            <a-col :xl="6" :lg="7" :md="8" :sm="24">-->
<!--              <a-form-item label="发货人">-->
<!--                <j-select-user-by-dep placeholder="请选择发货人" v-model="queryParam.inOperator"/>-->
<!--              </a-form-item>-->
<!--            </a-col>-->
            <a-col :xl="6" :lg="7" :md="8" :sm="24">
              <a-form-item label="单据状态">
                <j-dict-select-tag placeholder="请选择单据状态" v-model="queryParam.billStatus" dictCode="lh_bill_status"/>
              </a-form-item>
            </a-col>
            <a-col :xl="6" :lg="7" :md="8" :sm="24">
              <a-form-item label="报货人">
                <j-select-user-by-dep placeholder="请选择报货人" v-model="queryParam.operator"/>
              </a-form-item>
            </a-col>
          </template>
          <a-col :xl="6" :lg="7" :md="8" :sm="24">
            <span style="float: left;overflow: hidden;" class="table-page-search-submitButtons">
              <a-button type="primary" @click="searchQuery" icon="search">查询</a-button>
              <a-button type="primary" @click="searchReset" icon="reload" style="margin-left: 8px">重置</a-button>
              <a @click="handleToggleSearch" style="margin-left: 8px">
                {{ toggleSearchStatus ? '收起' : '展开' }}
                <a-icon :type="toggleSearchStatus ? 'up' : 'down'"/>
              </a>
            </span>
          </a-col>
        </a-row>
      </a-form>
    </div>
    <!-- 查询区域-END -->
    
    <!-- 操作按钮区域 -->
    <div class="table-operator">
<!--      <a-button @click="handleAdd" type="primary" icon="plus">新增</a-button>-->
      <a-button @click="handleAdd1" type="primary" icon="plus">报水果</a-button>
      <a-button @click="handleAdd2" type="primary" icon="plus">报耗材</a-button>
      <a-button type="primary" icon="download" @click="handleExportXls('报货/出货单')">导出</a-button>
<!--      <a-upload name="file" :showUploadList="false" :multiple="false" :headers="tokenHeader" :action="importExcelUrl" @change="handleImportExcel">-->
<!--        <a-button type="primary" icon="import">导入</a-button>-->
<!--      </a-upload>-->
      <!-- 高级查询区域 -->
<!--      <j-super-query :fieldList="superFieldList" ref="superQueryModal" @handleSuperQuery="handleSuperQuery"></j-super-query>-->
      <a-dropdown v-if="selectedRowKeys.length > 0">
        <a-menu slot="overlay">
          <a-menu-item key="1" @click="batchDel"><a-icon type="delete"/>删除</a-menu-item>
        </a-menu>
        <a-button style="margin-left: 8px"> 批量操作 <a-icon type="down" /></a-button>
      </a-dropdown>
    </div>

    <!-- table区域-begin -->
    <div>
      <div class="ant-alert ant-alert-info" style="margin-bottom: 16px;">
        <i class="anticon anticon-info-circle ant-alert-icon"></i> 已选择 <a style="font-weight: 600">{{ selectedRowKeys.length }}</a>项
        <a style="margin-left: 24px" @click="onClearSelected">清空</a>
      </div>

      <a-table
        ref="table"
        size="middle"
        bordered
        rowKey="id"
        class="j-table-force-nowrap"
        :scroll="{x:true}"
        :columns="columns"
        :dataSource="dataSource"
        :pagination="ipagination"
        :loading="loading"
        :rowSelection="{selectedRowKeys: selectedRowKeys, onChange: onSelectChange}"
        @change="handleTableChange">

        <template slot="htmlSlot" slot-scope="text">
          <div v-html="text"></div>
        </template>
        <template slot="imgSlot" slot-scope="text,record">
          <span v-if="!text" style="font-size: 12px;font-style: italic;">无图片</span>
          <img v-else :src="getImgView(text)" :preview="record.id" height="25px" alt="" style="max-width:80px;font-size: 12px;font-style: italic;"/>
        </template>
        <template slot="fileSlot" slot-scope="text">
          <span v-if="!text" style="font-size: 12px;font-style: italic;">无文件</span>
          <a-button
            v-else
            :ghost="true"
            type="primary"
            icon="download"
            size="small"
            @click="downloadFile(text)">
            下载
          </a-button>
        </template>

        <span slot="action" slot-scope="text, record">
          <a @click="handleEdit(record)">编辑</a>

          <a-divider type="vertical" />
          <a-dropdown>
            <a class="ant-dropdown-link">更多 <a-icon type="down" /></a>
            <a-menu slot="overlay">
              <a-menu-item>
                <a @click="handleDetail(record)">详情</a>
              </a-menu-item>
              <a-menu-item>
                <a-popconfirm title="确定删除吗?" @confirm="() => handleDelete(record.id)">
                  <a>删除</a>
                </a-popconfirm>
              </a-menu-item>
            </a-menu>
          </a-dropdown>
        </span>

      </a-table>
    </div>

    <lh-stock-bill-modal ref="modalForm" @ok="modalFormOk"/>
  </a-card>
</template>

<script>

  import { JeecgListMixin } from '@/mixins/JeecgListMixin'
  import LhStockBillModal from './modules/LhStockBillModal'
  import {filterMultiDictText} from '@/components/dict/JDictSelectUtil'
  import '@/assets/less/TableExpand.less'
  import Vue from "vue";
  import {USER_INFO} from "@/store/mutation-types";

  export default {
    name: "LhStockBillList",
    mixins:[JeecgListMixin],
    components: {
      LhStockBillModal
    },
    data () {
      return {
        description: '报货/出货单管理页面',
        operator: Vue.ls.get(USER_INFO).username,

        // 表头
        columns: [
          {
            title: '#',
            dataIndex: '',
            key:'rowIndex',
            width:60,
            align:"center",
            customRender:function (t,r,index) {
              return parseInt(index)+1;
            }
          },
          {
            title:'门店code',
            align:"center",
            dataIndex: 'orgCode_dictText'
          },
          {
            title:'物料类型id',
            align:"center",
            dataIndex: 'materCategoryId_dictText'
          },
          {
            title:'单据类型',
            align:"center",
            dataIndex: 'billCategory_dictText'
          },
          {
            title:'单据时间',
            align:"center",
            dataIndex: 'billTime'
          },
          {
            title:'发货人',
            align:"center",
            dataIndex: 'inOperator_dictText'
          },
          {
            title:'单据状态',
            align:"center",
            dataIndex: 'billStatus_dictText'
          },
          {
            title:'报货人',
            align:"center",
            dataIndex: 'operator_dictText'
          },
          {
            title: '操作',
            dataIndex: 'action',
            align:"center",
            fixed:"right",
            width:147,
            scopedSlots: { customRender: 'action' },
          }
        ],
        url: {
          list: "/lhStockBill/lhStockBill/list",
          delete: "/lhStockBill/lhStockBill/delete",
          deleteBatch: "/lhStockBill/lhStockBill/deleteBatch",
          exportXlsUrl: "/lhStockBill/lhStockBill/exportXls",
          importExcelUrl: "lhStockBill/lhStockBill/importExcel",
          
        },
        dictOptions:{},
        superFieldList:[],
      }
    },
    created() {
      this.getSuperFieldList();
    },
    computed: {
      importExcelUrl: function(){
        return `${window._CONFIG['domianURL']}/${this.url.importExcelUrl}`;
      }
    },
    methods: {
      handleAdd1: function () {
        this.$refs.modalForm.categoryId='1919645437191565313'
        this.$refs.modalForm.billCategory='bill_in'
        this.$refs.modalForm.billStatus='init'
        this.$refs.modalForm.add();
        this.$refs.modalForm.disableSubmit = false;
      },
      handleAdd2: function () {
        this.$refs.modalForm.categoryId='1919645669014941698'
        this.$refs.modalForm.billCategory='bill_in'
        this.$refs.modalForm.billStatus='init'
        this.$refs.modalForm.add();
        this.$refs.modalForm.disableSubmit = false;
      },

      initDictConfig(){
      },
      getSuperFieldList(){
        let fieldList=[];
        fieldList.push({type:'string',value:'orgCode',text:'门店code',dictCode:"sys_depart,depart_name,org_code"})
        fieldList.push({type:'string',value:'materCategoryId',text:'物料类型id',dictCode:"bas_material_category,name,id"})
        fieldList.push({type:'string',value:'billCategory',text:'单据类型',dictCode:"lh_bill_category"})
        fieldList.push({type:'datetime',value:'billTime',text:'单据时间'})
        fieldList.push({type:'sel_user',value:'inOperator',text:'发货人'})
        fieldList.push({type:'string',value:'billStatus',text:'单据状态',dictCode:"lh_bill_status"})
        fieldList.push({type:'sel_user',value:'operator',text:'报货人'})
        this.superFieldList = fieldList
      }
    }
  }
</script>
<style scoped>
  @import '~@assets/less/common.less';
</style>