<route lang="json5" type="page">
{
layout: 'default',
style: {
navigationStyle: 'custom',
navigationBarTitleText: '货主表',
},
}
</route>

<template>
  <PageLayout :navTitle="navTitle" :backRouteName="backRouteName">
    <scroll-view class="scrollArea" scroll-y>
      <view class="form-container">
        <wd-form ref="form" :model="myFormData">
          <wd-cell-group border>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['ownerCode']"
                  :label="get4Label('货主编码')"
                  name='ownerCode'
                  prop='ownerCode'
                  placeholder="请选择货主编码"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['ownerName']"
                  :label="get4Label('货主名称')"
                  name='ownerName'
                  prop='ownerName'
                  placeholder="请选择货主名称"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['country']"
                  :label="get4Label('国家')"
                  name='country'
                  prop='country'
                  placeholder="请选择国家"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['city']"
                  :label="get4Label('城市')"
                  name='city'
                  prop='city'
                  placeholder="请选择城市"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['address']"
                  :label="get4Label('地址')"
                  name='address'
                  prop='address'
                  placeholder="请选择地址"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['postalCode']"
                  :label="get4Label('邮编')"
                  name='postalCode'
                  prop='postalCode'
                  placeholder="请选择邮编"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['email']"
                  :label="get4Label('邮箱')"
                  name='email'
                  prop='email'
                  placeholder="请选择邮箱"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['phone']"
                  :label="get4Label('电话')"
                  name='phone'
                  prop='phone'
                  placeholder="请选择电话"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['legalPerson']"
                  :label="get4Label('法人代表')"
                  name='legalPerson'
                  prop='legalPerson'
                  placeholder="请选择法人代表"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['contactPerson']"
                  :label="get4Label('联系人')"
                  name='contactPerson'
                  prop='contactPerson'
                  placeholder="请选择联系人"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['contactPhone']"
                  :label="get4Label('联系人电话')"
                  name='contactPhone'
                  prop='contactPhone'
                  placeholder="请选择联系人电话"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['licenseNumber']"
                  :label="get4Label('许可证号码')"
                  name='licenseNumber'
                  prop='licenseNumber'
                  placeholder="请选择许可证号码"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <online-date
                  :label="get4Label('许可证有效期')"
                  labelWidth="100px"
                  type="date"
                  name='licenseValidDate'
                  v-model:value="myFormData['licenseValidDate']"
              ></online-date>
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
             <wd-cell
                :title="get4Label('许可证附件')"
                title-width="100px"
             >
           <!-- #ifndef APP-PLUS -->
           <online-file
            v-model:value="myFormData['licenseAttachment']"
            name='licenseAttachment'
             ></online-file>
           <!-- #endif -->

           <!-- #ifdef APP-PLUS -->
            <online-file-custom
            v-model:value="myFormData['licenseAttachment']"
            name='licenseAttachment'
            ></online-file-custom>
           <!-- #endif -->
            </wd-cell>
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-input
                  label-width="100px"
                  v-model="myFormData['usci']"
                  :label="get4Label('统一社会信用代码')"
                  name='usci'
                  prop='usci'
                  placeholder="请选择统一社会信用代码"
                  :rules="[
                  ]"
                  clearable
              />
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
             <wd-cell
                :title="get4Label('营业执照附件路径')"
                title-width="100px"
             >
           <!-- #ifndef APP-PLUS -->
           <online-file
            v-model:value="myFormData['businessLicenseAttachment']"
            name='businessLicenseAttachment'
             ></online-file>
           <!-- #endif -->

           <!-- #ifdef APP-PLUS -->
            <online-file-custom
            v-model:value="myFormData['businessLicenseAttachment']"
            name='businessLicenseAttachment'
            ></online-file-custom>
           <!-- #endif -->
            </wd-cell>
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <online-select
                :label="get4Label('结算币种')"
                 labelWidth="100px"
                 type="list"
                 name='settlementCurrency'
                 dict="settlement_currency"
                v-model="myFormData['settlementCurrency']"
              ></online-select>
        </view>
          <view class="{ 'mt-14px': 1 == 0 }">
              <online-select
                :label="get4Label('状态')"
                 labelWidth="100px"
                 type="list"
                 name='status'
                 dict="dict_item_status"
                v-model="myFormData['status']"
              ></online-select>
        </view>
          <view class="{ 'mt-14px': 0 == 0 }">
              <wd-textarea
                :label="get4Label('备注')"
                 labelWidth="100px"
                 type="textarea"
                 name='remarks'
                 prop='remarks'
                 clearable
                 :maxlength="300"
                v-model="myFormData['remarks']"
              ></wd-textarea>
        </view>
          </wd-cell-group>
        </wd-form>
      </view>
    </scroll-view>
    <view class="footer">
      <wd-button :disabled="loading" block :loading="loading" @click="handleSubmit">提交</wd-button>
    </view>
  </PageLayout>
</template>

<script lang="ts" setup>
import { onLoad } from '@dcloudio/uni-app'
import { http } from '@/utils/http'
import { useToast } from 'wot-design-uni'
import { useRouter } from '@/plugin/uni-mini-router'
import { ref, onMounted, computed,reactive } from 'vue'
import OnlineImage from '@/components/online/view/online-image.vue'
import OnlineFile from '@/components/online/view/online-file.vue'
import OnlineFileCustom from '@/components/online/view/online-file-custom.vue'
import OnlineSelect from '@/components/online/view/online-select.vue'
import OnlineTime from '@/components/online/view/online-time.vue'
import OnlineDate from '@/components/online/view/online-date.vue'
import OnlineRadio from '@/components/online/view/online-radio.vue'
import OnlineCheckbox from '@/components/online/view/online-checkbox.vue'
import OnlineMulti from '@/components/online/view/online-multi.vue'
import OnlinePopupLinkRecord from '@/components/online/view/online-popup-link-record.vue'
import SelectDept from '@/components/SelectDept/SelectDept.vue'
import SelectUser from '@/components/SelectUser/SelectUser.vue'
defineOptions({
  name: 'WmsCargoOwnersForm',
  options: {
    styleIsolation: 'shared',
  },
})
const toast = useToast()
const router = useRouter()
const form = ref(null)
// 定义响应式数据
const myFormData = reactive({})
const loading = ref(false)
const navTitle = ref('新增')
const dataId = ref('')
const backRouteName = ref('WmsCargoOwnersList')
// 定义 initForm 方法
const initForm = (item) => {
  console.log('initForm item', item)
  if(item?.dataId){
    dataId.value = item.dataId;
    navTitle.value = item.dataId?'编辑':'新增';
    initData();
  }
}
// 初始化数据
const initData = () => {
  http.get("/goods/wmsCargoOwners/queryById",{id:dataId.value}).then((res) => {
    if (res.success) {
      let obj = res.result
      Object.assign(myFormData, { ...obj })
    }else{
      toast.error(res?.message || '表单加载失败！')
    }
  })
}
const handleSuccess = () => {
  uni.$emit('refreshList');
  router.back()
}
// 提交表单
const handleSubmit = () => {
  let url = dataId.value?'/goods/wmsCargoOwners/edit':'/goods/wmsCargoOwners/add';
  form.value
    .validate()
    .then(({ valid, errors }) => {
      if (valid) {
        loading.value = true;
        http.post(url,myFormData).then((res) => {
          loading.value = false;
          if (res.success) {
            toast.success('保存成功');
            handleSuccess()
          }else{
            toast.error(res?.message || '表单保存失败！')
          }
        })
      }
    })
    .catch((error) => {
      console.log(error, 'error')
      loading.value = false;
    })
}
// 标题
const get4Label = computed(() => {
  return (label) => {
    return label && label.length > 4 ? label.substring(0, 4) : label;
  }
})

// 标题
const getFormSchema = computed(() => {
  return (dictTable,dictCode,dictText) => {
    return {
      dictCode,
      dictTable,
      dictText
    };
  }
})
/**
 * 获取日期控件的扩展类型
 * @param picker
 * @returns {string}
 */
const getDateExtendType = (picker: string) => {
    let mapField = {
      month: 'year-month',
      year: 'year',
      quarter: 'quarter',
      week: 'week',
      day: 'date',
    }
    return picker && mapField[picker]
      ? mapField[picker]
      : 'date'
}
//设置pop返回值
const setFieldsValue = (data) => {
   Object.assign(myFormData, {...data })
}
// onLoad 生命周期钩子
onLoad((option) => {
  initForm(option)
})
</script>

<style lang="scss" scoped>
.footer {
  width: 100%;
  padding: 10px 20px;
  padding-bottom: calc(constant(safe-area-inset-bottom) + 10px);
  padding-bottom: calc(env(safe-area-inset-bottom) + 10px);
}
</style>
