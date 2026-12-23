import { render } from '@/common/renderUtils';
//列表数据
export const columns = [
    {
    title: '货主编码',
    align:"center",
    dataIndex: 'ownerCode'
   },
   {
    title: '货主名称',
    align:"center",
    dataIndex: 'ownerName'
   },
   {
    title: '国家',
    align:"center",
    dataIndex: 'country'
   },
   {
    title: '城市',
    align:"center",
    dataIndex: 'city'
   },
   {
    title: '地址',
    align:"center",
    dataIndex: 'address'
   },
   {
    title: '邮编',
    align:"center",
    dataIndex: 'postalCode'
   },
   {
    title: '邮箱',
    align:"center",
    dataIndex: 'email'
   },
   {
    title: '电话',
    align:"center",
    dataIndex: 'phone'
   },
   {
    title: '法人代表',
    align:"center",
    dataIndex: 'legalPerson'
   },
   {
    title: '联系人',
    align:"center",
    dataIndex: 'contactPerson'
   },
   {
    title: '联系人电话',
    align:"center",
    dataIndex: 'contactPhone'
   },
   {
    title: '许可证号码',
    align:"center",
    dataIndex: 'licenseNumber'
   },
   {
    title: '许可证有效期',
    align:"center",
    dataIndex: 'licenseValidDate',
   },
   {
    title: '许可证附件',
    align:"center",
    dataIndex: 'licenseAttachment',
   },
   {
    title: '统一社会信用代码',
    align:"center",
    dataIndex: 'usci'
   },
   {
    title: '营业执照附件路径',
    align:"center",
    dataIndex: 'businessLicenseAttachment',
   },
   {
    title: '结算币种',
    align:"center",
    dataIndex: 'settlementCurrency_dictText'
   },
   {
    title: '状态',
    align:"center",
    dataIndex: 'status_dictText'
   },
   {
    title: '备注',
    align:"center",
    dataIndex: 'remarks'
   },
];