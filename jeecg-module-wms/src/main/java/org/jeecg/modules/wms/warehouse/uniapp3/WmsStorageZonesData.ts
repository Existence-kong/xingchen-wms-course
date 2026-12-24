import { render } from '@/common/renderUtils';
//列表数据
export const columns = [
    {
    title: '库区编码',
    align:"center",
    dataIndex: 'zoneCode'
   },
   {
    title: '库区名称',
    align:"center",
    dataIndex: 'zoneName'
   },
   {
    title: '库区类型',
    align:"center",
    dataIndex: 'zoneType'
   },
   {
    title: '状态: 创建,禁用, 启用',
    align:"center",
    dataIndex: 'status_dictText'
   },
   {
    title: '是否可售库存 0-否, 1-是',
    align:"center",
    dataIndex: 'isSellable_dictText'
   },
   {
    title: '所属仓库',
    align:"center",
    dataIndex: 'warehouseId'
   },
];