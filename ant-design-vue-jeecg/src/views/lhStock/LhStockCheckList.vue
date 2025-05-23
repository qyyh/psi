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
            <a-form-item label="盘点类型">
              <j-dict-select-tag type="list" v-model="queryParam.checkCategory" dictCode="bas_material_category,name,id" placeholder="请选择物料类型" />
            </a-form-item>
          </a-col>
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
      <a-button @click="handleAdd1" type="primary" icon="plus">盘水果库存</a-button>
      <a-button @click="handleAdd2" type="primary" icon="plus">盘物料库存</a-button>
      <a-button type="primary" icon="download" @click="handleExportXls('盘库存')">导出</a-button>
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

        <a slot="billNo" @click="handleDetail(record)" slot-scope="text, record">{{text}}</a>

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

    <lh-stock-check-modal ref="modalForm" @ok="modalFormOk"/>
  </a-card>
</template>

<script>

  import { JeecgListMixin } from '@/mixins/JeecgListMixin'
  import LhStockCheckModal from './modules/LhStockCheckModal'
  import '@/assets/less/TableExpand.less'
  import {JVXETypes} from "@comp/jeecg/JVxeTable";
  import {filterMultiDictText} from '@/components/dict/JDictSelectUtil'
  import Vue from "vue";
  import {USER_INFO} from "@/store/mutation-types";

  export default {
    name: "LhStockCheckList",
    mixins:[JeecgListMixin],
    components: {
      LhStockCheckModal
    },
    data () {
      return {
        description: '盘库存管理页面',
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
            title:'盘点时间',
            align:"center",
            dataIndex: 'checkTime',
            scopedSlots: { customRender: 'billNo' },
          },
          {
            title:'盘点人',
            align:"center",
            dataIndex: 'checker_dictText'
          },
          {
            title:'盘点类型',
            align:"center",
            dataIndex: 'checkCategory_dictText',
          },
          {
            title:'门店code',
            align:"center",
            dataIndex: 'orgCode_dictText',
            // scopedSlots: { customRender: 'billNo' },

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
          list: "/lhStock/lhStockCheck/list",
          delete: "/lhStock/lhStockCheck/delete",
          deleteBatch: "/lhStock/lhStockCheck/deleteBatch",
          exportXlsUrl: "/lhStock/lhStockCheck/exportXls",
          importExcelUrl: "lhStock/lhStockCheck/importExcel",
          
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
      getSuperFieldList(){
        let fieldList=[];
        fieldList.push({type:'string',value:'orgCode',text:'门店code',dictCode:'sys_depart,depart_name,org_code'})
        fieldList.push({type:'string',value:'checkCategory',text:'盘点类型',dictCode:'bas_material_category,name,id'})
        fieldList.push({type:'date',value:'checkTime',text:'盘点时间'})
        fieldList.push({type:'sel_user',value:'checker',text:'盘点人'})
        this.superFieldList = fieldList
      }
    }
  }
</script>
<style scoped>
  @import '~@assets/less/common.less';
</style>