<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="关键字" prop="keyword">
              <el-input v-model="queryParams.keyword" placeholder="请输入合同名称或编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合同类别" prop="contractTypeId">
              <el-select v-model="queryParams.contractTypeId" placeholder="请选择合同类别" clearable class="!w-[200px]">
                <el-option v-for="item in contractTypeOptions" :key="item.value" :label="item.label"
                  :value="item.value" />
              </el-select>
            </el-form-item>
            <el-form-item label="合同状态" prop="contractStatus">
              <el-select v-model="queryParams.contractStatus" placeholder="请选择合同状态" clearable class="!w-[180px]">
                <el-option v-for="item in contractStatusOptions" :key="item.value" :label="item.label"
                  :value="item.value" />
              </el-select>
            </el-form-item>
            <el-form-item label="签订日期">
              <el-date-picker v-model="signDateRange" type="daterange" value-format="YYYY-MM-DD HH:mm:ss"
                range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="never">
      <template #header>
        <div class="flex flex-wrap items-center justify-between gap-3">
          <div>
            <div class="text-base font-semibold text-slate-800">合同管理</div>
            <div class="mt-1 text-xs text-slate-500">管理公司合同和分包合同，包含收付款计划、执行记录和统计分析</div>
          </div>
          <div class="flex items-center gap-2">
            <el-button icon="Refresh" @click="loadPageData">刷新</el-button>
            <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['co:contract:add']">
              {{ activeTab === '1' ? '新增合同' : '新增合同' }}
            </el-button>
            <el-button type="warning" icon="Download" @click="handleExport"
              v-hasPermi="['co:contract:export']">导出合同</el-button>
            <right-toolbar v-model:showSearch="showSearch" @queryTable="loadPageData" />
          </div>
        </div>
      </template>

      <div class="summary-grid">
        <div v-for="card in summaryCards" :key="card.label" class="summary-card">
          <div class="summary-card__icon" :class="card.iconClass">{{ card.iconText }}</div>
          <div class="summary-card__content">
            <div class="summary-card__value">{{ card.value }}</div>
            <div class="summary-card__label">{{ card.label }}</div>
            <div class="summary-card__desc">{{ card.desc }}</div>
          </div>
        </div>
      </div>

      <el-tabs v-model="activeTab" class="mt-4" @tab-change="handleTabChange">
        <el-tab-pane label="公司合同" name="1" />
        <el-tab-pane label="分包合同" name="2" />
      </el-tabs>

      <el-table v-loading="loading" border :data="contractList">
        <el-table-column label="合同编号" align="center" prop="contractCode" min-width="140" />
        <el-table-column v-if="activeTab === '1'" label="合同名称" align="center" prop="contractName" min-width="210"
          show-overflow-tooltip />
        <el-table-column v-else label="合同名称" align="center" prop="contractName" min-width="180" show-overflow-tooltip />
        <el-table-column v-if="activeTab === '1'" label="业主单位" align="center" prop="ownerPartyName" min-width="180"
          show-overflow-tooltip />
        <el-table-column v-else label="实施单位" align="center" prop="partyBName" min-width="180" show-overflow-tooltip />
        <el-table-column label="合同类别" align="center" min-width="120">
          <template #default="{ row }">
            <span>{{ getContractTypeLabel(row) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="合同金额（元）" align="center" min-width="140">
          <template #default="{ row }">
            <span>{{ formatMoney(row.contractAmount) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="签订日期" align="center" prop="signDate" width="120">
          <template #default="{ row }">
            <span>{{ formatDate(row.signDate) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="有效期限" align="center" prop="validUntil" width="120">
          <template #default="{ row }">
            <span>{{ formatDate(row.validUntil) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" width="90">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.contractStatus)">{{ row.contractStatusName ||
              getStatusLabel(row.contractStatus) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column v-if="activeTab === '1'" label="收款金额（元）" align="center" min-width="130">
          <template #default="{ row }">
            <span>{{ formatMoney(row.receivedAmount) }}</span>
          </template>
        </el-table-column>
        <el-table-column v-else label="付款金额（元）" align="center" min-width="130">
          <template #default="{ row }">
            <span>{{ formatMoney(row.paidAmount) }}</span>
          </template>
        </el-table-column>
        <el-table-column v-if="activeTab === '1'" label="收款进度" align="center" min-width="140">
          <template #default="{ row }">
            <div class="progress-cell">
              <el-progress :percentage="Number(row.receiptProgress || 0)" :stroke-width="8" :show-text="false" />
              <span>{{ formatPercent(row.receiptProgress) }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column v-else label="付款进度" align="center" min-width="140">
          <template #default="{ row }">
            <div class="progress-cell">
              <el-progress :percentage="Number(row.paymentProgress || 0)" :stroke-width="8" :show-text="false" />
              <span>{{ formatPercent(row.paymentProgress) }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="负责人" align="center" prop="projectManagerName" min-width="100" />
        <el-table-column label="操作" align="center" fixed="right" width="220">
          <template #default="{ row }">
            <el-button link type="primary" @click="handleView(row)">详情</el-button>
            <el-button link type="primary" @click="handleUpdate(row)" v-hasPermi="['co:contract:edit']">编辑</el-button>
            <el-button link :type="activeTab === '1' ? 'success' : 'warning'" @click="openPaymentDialog(row)">
              {{ activeTab === '1' ? '收款' : '付款' }}
            </el-button>
            <el-button link type="danger" @click="handleDelete(row)" v-hasPermi="['co:contract:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="loadPageData" />
    </el-card>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="1120px" append-to-body destroy-on-close>
      <template v-if="isViewMode">
        <div class="detail-layout">
          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">基本信息</span>
              <el-button type="primary" @click="switchToEdit" v-hasPermi="['co:contract:edit']">编辑</el-button>
            </div>
            <div class="detail-card__body">
              <table class="detail-table">
                <tbody>
                  <tr>
                    <th>合同名称</th>
                    <td>{{ displayValue(form.contractName) }}</td>
                    <th>合同编号</th>
                    <td>{{ displayValue(form.contractCode) }}</td>
                  </tr>
                  <tr>
                    <th>相关项目</th>
                    <td>{{ displayValue(form.projectName) }}</td>
                    <th>合同类别</th>
                    <td>{{ displayValue(getContractTypeLabel(form)) }}</td>
                  </tr>
                  <tr>
                    <th>合同总额</th>
                    <td class="text-primary">{{ formatMoney(form.contractAmount) }}</td>
                    <th>履约保证金</th>
                    <td class="text-success">{{ formatMoney(form.performanceBondAmount) }}</td>
                  </tr>
                  <tr>
                    <th>业主单位</th>
                    <td>{{ displayValue(form.ownerPartyName) }}</td>
                    <th>{{ contactPersonLabel }}</th>
                    <td>{{ displayValue(form.ownerContactPerson) }}</td>
                  </tr>
                  <tr>
                    <th>{{ contactPhoneLabel }}</th>
                    <td>{{ displayValue(form.ownerContactPhone) }}</td>
                    <th>{{ partyBLabel }}</th>
                    <td>{{ displayValue(form.partyBName) }}</td>
                  </tr>
                  <tr v-if="isCompanyContract(form)">
                    <th>项目资质单位</th>
                    <td>{{ displayValue(form.qualificationPartyName) }}</td>
                    <th>项目负责人</th>
                    <td>{{ displayValue(form.projectManagerName) }}</td>
                  </tr>
                  <tr v-else>
                    <th>项目负责人</th>
                    <td>{{ displayValue(form.projectManagerName) }}</td>
                    <th>签订日期</th>
                    <td>{{ displayValue(formatDate(form.signDate)) }}</td>
                  </tr>
                  <tr v-if="isCompanyContract(form)">
                    <th>签订日期</th>
                    <td>{{ displayValue(formatDate(form.signDate)) }}</td>
                    <th>尾款金额</th>
                    <td>{{ formatMoney(form.tailAmount) }}</td>
                  </tr>
                  <tr v-if="isCompanyContract(form)">
                    <th>尾款比例</th>
                    <td>{{ formatPercent(form.tailRatio) }}</td>
                    <th>备注</th>
                    <td>{{ displayValue(form.remark) }}</td>
                  </tr>
                  <tr v-else>
                    <th>尾款金额</th>
                    <td>{{ formatMoney(form.tailAmount) }}</td>
                    <th>尾款比例</th>
                    <td>{{ formatPercent(form.tailRatio) }}</td>
                  </tr>
                  <tr v-if="!isCompanyContract(form)">
                    <th>备注</th>
                    <td colspan="3">{{ displayValue(form.remark) }}</td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>

          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">收付款记录</span>
              <div class="flex items-center gap-2">
                <el-tag :type="isCompanyContract(form) ? 'success' : 'warning'">
                  {{ isCompanyContract(form) ? `应收款：${formatMoney(form.receivableAmount)}` :
                    `应付款：${formatMoney(form.payableAmount)}` }}
                </el-tag>
                <el-button type="primary" @click="openPaymentDialog(form)">{{ isCompanyContract(form) ? '收款管理' : '付款管理'
                  }}</el-button>
              </div>
            </div>
            <div class="detail-card__body">
              <el-table :data="detailPaymentList" border>
                <el-table-column label="实际日期" align="center" width="120">
                  <template #default="{ row }">
                    <span>{{ formatDate(row.actualDate) }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="实际金额" align="center" min-width="120">
                  <template #default="{ row }">
                    <span>{{ formatMoney(row.actualAmount) }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="付款方式" align="center" min-width="120">
                  <template #default="{ row }">
                    <span>{{ getPaymentMethodLabel(row) }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="凭证号" align="center" prop="voucherNo" min-width="120" />
                <el-table-column label="备注" align="center" prop="remark" min-width="120" show-overflow-tooltip />
                <el-table-column label="操作人" align="center" prop="operatorName" width="100" />
                <el-table-column label="操作时间" align="center" width="160">
                  <template #default="{ row }">
                    <span>{{ formatDateTime(row.createTime) }}</span>
                  </template>
                </el-table-column>
              </el-table>
              <el-empty v-if="!detailPaymentList.length" description="暂无数据" :image-size="70" />
            </div>
          </div>

          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">合同附件</span>
              <el-button v-if="attachmentList.length" type="primary" plain
                @click="previewAllAttachments">预览附件</el-button>
            </div>
            <div class="detail-card__body">
              <SysFileUpload
                v-model="form.attachmentOssIds"
                :business-id="form.id"
                :position="1"
                :disabled="true"
                business-type="co_contract"
              />
            </div>
          </div>
        </div>
      </template>

      <el-form v-else ref="contractFormRef" :model="form" :rules="rules" label-width="115px">
        <div class="form-section">
          <div class="form-section__title">基本信息</div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="合同名称" prop="contractName">
                <el-input v-model="form.contractName" placeholder="请输入合同名称" maxlength="200" show-word-limit />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合同编号" prop="contractCode">
                <el-input v-model="form.contractCode" placeholder="请输入合同编号" maxlength="100" show-word-limit />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="相关项目" prop="projectId">
                <el-select v-model="form.projectId" filterable remote reserve-keyword clearable class="w-full"
                  placeholder="请选择相关项目" :remote-method="remoteProjectSearch" :loading="projectLoading"
                  @change="handleProjectChange">
                  <el-option v-for="item in projectOptions" :key="item.value" :label="item.label" :value="item.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合同类别" prop="contractTypeId">
                <el-select v-model="form.contractTypeId" placeholder="请选择合同类别" clearable class="w-full">
                  <el-option v-for="item in contractTypeOptions" :key="item.value" :label="item.label"
                    :value="item.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合同总额(元)" prop="contractAmount">
                <el-input-number style="width: 100%;" v-model="form.contractAmount" :min="0" :precision="2"
                  class="w-full">
                  <template #suffix>
                    <span>元</span>
                  </template>
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="履约保证金(元)" prop="performanceBondAmount">
                <el-input-number style="width: 100%;" v-model="form.performanceBondAmount" :min="0" :precision="2"
                  class="w-full">
                  <template #suffix>
                    <span>元</span>
                  </template>
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="业主单位" prop="ownerPartyId">
                <el-select v-model="form.ownerPartyId" filterable remote reserve-keyword clearable class="w-full"
                  placeholder="请选择相关方" :remote-method="remoteRelatedPartySearch" :loading="relatedPartyLoading"
                  @change="(value) => handlePartyChange('ownerPartyName', value)">
                  <el-option v-for="item in relatedPartyOptions" :key="item.value" :label="item.label"
                    :value="item.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item :label="contactPersonLabel" prop="ownerContactPerson">
                <el-input v-model="form.ownerContactPerson" :placeholder="`请输入${contactPersonLabel}`" maxlength="50"
                  show-word-limit />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item :label="contactPhoneLabel" prop="ownerContactPhone">
                <el-input v-model="form.ownerContactPhone" :placeholder="`请输入${contactPhoneLabel}`" maxlength="30"
                  show-word-limit />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item :label="partyBLabel" prop="partyBId">
                <el-select v-model="form.partyBId" filterable remote reserve-keyword clearable class="w-full"
                  placeholder="请选择相关方" :remote-method="remoteRelatedPartySearch" :loading="relatedPartyLoading"
                  @change="(value) => handlePartyChange('partyBName', value)">
                  <el-option v-for="item in relatedPartyOptions" :key="item.value" :label="item.label"
                    :value="item.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col v-if="isCompanyContract(form)" :span="12">
              <el-form-item label="项目资质单位" prop="qualificationPartyId">
                <el-select v-model="form.qualificationPartyId" filterable remote reserve-keyword clearable
                  class="w-full" placeholder="请选择相关方" :remote-method="remoteRelatedPartySearch"
                  :loading="relatedPartyLoading"
                  @change="(value) => handlePartyChange('qualificationPartyName', value)">
                  <el-option v-for="item in relatedPartyOptions" :key="item.value" :label="item.label"
                    :value="item.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="项目负责人" prop="projectManagerId">
                <el-input v-model="form.projectManagerName" readonly placeholder="请选择项目负责人" @click="openUserSelector">
                  <template #append>
                    <el-button icon="Search" @click="openUserSelector" />
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="签订日期" prop="signDate">
                <el-date-picker style="width: 100%;" v-model="form.signDate" type="date"
                  value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择签订日期" class="w-full" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合同状态" prop="contractStatus">
                <el-select v-model="form.contractStatus" placeholder="请选择合同状态" class="w-full">
                  <el-option v-for="item in contractStatusOptions" :key="item.value" :label="item.label"
                    :value="item.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="尾款金额(元)" prop="tailAmount">
                <el-input-number style="width: 100%;" v-model="form.tailAmount" :min="0" :precision="2" class="w-full">
                  <template #suffix>
                    <span>元</span>
                  </template>
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="尾款比例(%)" prop="tailRatio">
                <el-input-number style="width: 100%;" v-model="form.tailRatio" :min="0" :precision="2" class="w-full">
                  <template #suffix>
                    <span>%</span>
                  </template>
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="备注" prop="remark">
                <el-input v-model="form.remark" type="textarea" :rows="4" placeholder="请输入备注" maxlength="1000"
                  show-word-limit />
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <div class="form-section">
          <div class="form-section__title">合同附件</div>
          <el-form-item label="附件上传" prop="attachmentOssIds">
            <SysFileUpload
              v-model="form.attachmentOssIds"
              :limit="5"
              :file-size="100"
              :file-type="['pdf', 'doc', 'docx', 'xls', 'xlsx', 'jpg', 'jpeg', 'png']"
              :business-id="form.id"
              :position="1"
              business-type="co_contract"
            />
          </el-form-item>
        </div>
      </el-form>

      <template v-if="!isViewMode" #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog :title="paymentDialog.title" v-model="paymentDialog.visible" width="1020px" append-to-body
      destroy-on-close>
      <div v-if="paymentDialog.contract" class="payment-summary">
        <div class="payment-summary__row">
          <span>合同名称：{{ displayValue(paymentDialog.contract.contractName) }}</span>
          <span>合同编号：{{ displayValue(paymentDialog.contract.contractCode) }}</span>
          <span>合同金额：{{ formatMoney(paymentDialog.contract.contractAmount) }}</span>
          <span>结算金额：{{ formatMoney(paymentDialog.contract.settlementAmount) }}</span>
        </div>
      </div>

      <div class="detail-card mt-4">
        <div class="detail-card__header">
          <span class="detail-card__title">{{ `${currentRecordLabel}记录` }}</span>
          <div class="flex items-center gap-2">
            <el-button type="primary" icon="Plus" @click="handleAddRecord">{{ `添加${currentRecordLabel}记录` }}</el-button>
            <el-tag :type="paymentDialog.recordType === 1 ? 'success' : 'warning'">
              {{
                paymentDialog.recordType === 1
                  ? `已收款：${formatMoney(paymentDialog.contract?.receivedAmount)}`
                  : `已付款：${formatMoney(paymentDialog.contract?.paidAmount)}`
              }}
            </el-tag>
          </div>
        </div>
        <div class="detail-card__body">
          <el-table v-loading="paymentDialog.loading" :data="paymentList" border>
            <el-table-column label="实际日期" align="center" width="120">
              <template #default="{ row }">
                <div class="flex items-center justify-center gap-2">
                  <span>{{ formatDate(row.actualDate) }}</span>
                  <el-tag size="small" :type="row.recordType === 1 ? 'success' : 'warning'">
                    {{ row.recordType === 1 ? '收款' : '付款' }}
                  </el-tag>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="实际金额" align="center" min-width="120">
              <template #default="{ row }">
                <span>{{ formatMoney(row.actualAmount) }}</span>
              </template>
            </el-table-column>
            <el-table-column :label="paymentMethodFieldLabel" align="center" min-width="120">
              <template #default="{ row }">
                <span>{{ getPaymentMethodLabel(row) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="凭证号" align="center" prop="voucherNo" min-width="120" />
            <el-table-column :label="recordDescFieldLabel" align="center" prop="recordDesc" min-width="180" show-overflow-tooltip />
            <el-table-column label="备注" align="center" prop="remark" min-width="160" show-overflow-tooltip />
            <el-table-column label="操作人" align="center" prop="operatorName" width="100" />
            <el-table-column label="操作时间" align="center" width="160">
              <template #default="{ row }">
                <span>{{ formatDateTime(row.createTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" width="110">
              <template #default="{ row }">
                <el-button link type="primary" @click="handleEditRecord(row)">编辑</el-button>
                <el-button link type="danger" @click="handleDeleteRecord(row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>

      <div v-if="paymentDialog.contract" class="detail-card mt-4">
        <div class="detail-card__header">
          <span class="detail-card__title">质保金信息</span>
        </div>
        <div class="detail-card__body">
          <div class="guarantee-grid">
            <div class="guarantee-item">
              <span class="guarantee-item__label">项目结算金额</span>
              <span class="guarantee-item__value">{{ formatMoney(paymentDialog.contract.settlementAmount) }}</span>
            </div>
            <div class="guarantee-item">
              <span class="guarantee-item__label">合同总额</span>
              <span class="guarantee-item__value">{{ formatMoney(paymentDialog.contract.contractAmount) }}</span>
            </div>
            <div class="guarantee-item">
              <span class="guarantee-item__label">结算比例</span>
              <span class="guarantee-item__value">{{ formatPercent(paymentDialog.contract.settlementRatio) }}</span>
            </div>
            <div class="guarantee-item">
              <span class="guarantee-item__label">质保金比例</span>
              <span class="guarantee-item__value">{{ formatPercent(paymentDialog.contract.qualityBondRatio) }}</span>
            </div>
            <div class="guarantee-item">
              <span class="guarantee-item__label">质量质保金</span>
              <span class="guarantee-item__value text-warning">{{ formatMoney(paymentDialog.contract.qualityBondAmount)
                }}</span>
            </div>
            <div class="guarantee-item">
              <span class="guarantee-item__label">履约保证金</span>
              <span class="guarantee-item__value">{{ formatMoney(paymentDialog.contract.performanceBondAmount) }}</span>
            </div>
          </div>
        </div>
      </div>
    </el-dialog>

    <el-dialog :title="recordDialog.title" v-model="recordDialog.visible" width="640px" append-to-body destroy-on-close>
      <div v-if="paymentDialog.contract" class="record-contract-card">
        <div class="record-contract-card__title">合同信息</div>
        <table class="record-contract-table">
          <tbody>
            <tr>
              <th>合同名称</th>
              <td>{{ displayValue(paymentDialog.contract.contractName) }}</td>
              <th>合同类型</th>
              <td>{{ displayValue(getContractTypeLabel(paymentDialog.contract)) }}</td>
            </tr>
            <tr>
              <th>合同编号</th>
              <td>{{ displayValue(paymentDialog.contract.contractCode) }}</td>
              <th>合同金额</th>
              <td>{{ formatMoney(paymentDialog.contract.contractAmount) }}</td>
            </tr>
          </tbody>
        </table>
      </div>

      <el-form ref="paymentFormRef" :model="paymentForm" :rules="paymentRules" label-width="102px" class="mt-4">
        <el-form-item label="类型" prop="recordType">
          <el-tag :type="paymentForm.recordType === 1 ? 'success' : 'warning'">{{ paymentForm.recordType === 1 ? '收款' : '付款' }}</el-tag>
        </el-form-item>
        <el-form-item :label="dateFieldLabel" prop="actualDate">
          <el-date-picker v-model="paymentForm.actualDate" type="date" value-format="YYYY-MM-DD HH:mm:ss"
            :placeholder="`请选择${dateFieldLabel}`" class="w-full" />
        </el-form-item>
        <el-form-item :label="amountFieldLabel" prop="actualAmount">
          <el-input-number v-model="paymentForm.actualAmount" :min="0" :precision="2" style="width: 150px;" />
        </el-form-item>
        <el-form-item :label="paymentMethodFieldLabel" prop="paymentMethodId">
          <el-select v-model="paymentForm.paymentMethodId" :placeholder="`请选择${paymentMethodFieldLabel}`" class="w-full">
            <el-option v-for="item in paymentMethodOptions" :key="item.value" :label="item.label"
              :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="凭证号" prop="voucherNo">
          <el-input v-model="paymentForm.voucherNo" placeholder="请输入凭证号" maxlength="100" show-word-limit />
        </el-form-item>
        <el-form-item :label="recordDescFieldLabel" prop="recordDesc">
          <el-input v-model="paymentForm.recordDesc" type="textarea" :rows="4" :placeholder="`请输入${recordDescFieldLabel}`"
            maxlength="1000" show-word-limit />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="paymentForm.remark" type="textarea" :rows="3" placeholder="请输入备注" maxlength="1000"
            show-word-limit />
        </el-form-item>
      </el-form>

      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="paymentButtonLoading" type="primary" @click="submitPaymentForm">确 定</el-button>
          <el-button @click="closePaymentForm">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <UserSelect ref="userSelectRef" :multiple="false" :data="form.projectManagerId"
      @confirm-call-back="handleProjectManagerSelect" />
  </div>
</template>

<script setup name="Contract" lang="ts">
import { listContract, getContract, getContractStats, delContract, addContract, updateContract } from '@/api/app/co/contract';
import {
  listContractPaymentRecord,
  getContractPaymentRecord,
  addContractPaymentRecord,
  updateContractPaymentRecord,
  delContractPaymentRecord
} from '@/api/app/co/contractPaymentRecord';
import { listRelatedParty } from '@/api/app/co/relatedParty';
import { listProject } from '@/api/app/pj/project';
import { listFile } from '@/api/system/file';
import SysFileUpload from '@/components/SysFileUpload/index.vue';

const { proxy } = getCurrentInstance();
const { co_contract_type, co_contract_status, co_contract_payment_method } = toRefs<any>(
  proxy?.useDict('co_contract_type', 'co_contract_status', 'co_contract_payment_method')
);

const contractTypeOptions = computed(() => normalizeDictOptions(co_contract_type.value));
const contractStatusOptions = computed(() => normalizeDictOptions(co_contract_status.value));
const paymentMethodOptions = computed(() => normalizeDictOptions(co_contract_payment_method.value));

const showSearch = ref(true);
const loading = ref(false);
const buttonLoading = ref(false);
const paymentButtonLoading = ref(false);
const total = ref(0);
const activeTab = ref('1');
const signDateRange = ref([]);
const contractList = ref([]);
const detailPaymentList = ref([]);
const paymentList = ref([]);
const attachmentList = ref([]);
const relatedPartyOptions = ref([]);
const projectOptions = ref([]);
const relatedPartyLoading = ref(false);
const projectLoading = ref(false);

const summary = reactive({
  totalCount: 0,
  contractAmountTotal: 0,
  receivableAmountTotal: 0,
  payableAmountTotal: 0,
  bondAmountTotal: 0
});

const queryFormRef = ref();
const contractFormRef = ref();
const paymentFormRef = ref();
const userSelectRef = ref();

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  keyword: '',
  contractTypeId: undefined,
  contractStatus: undefined,
  contractCategory: 1
});

const dialog = reactive({
  visible: false,
  title: '',
  mode: 'add'
});

const paymentDialog = reactive({
  visible: false,
  title: '',
  loading: false,
  recordType: 1,
  contract: null
});

const recordDialog = reactive({
  visible: false,
  title: ''
});

const initFormData = {
  id: undefined,
  contractCategory: 1,
  contractName: '',
  contractCode: '',
  projectId: undefined,
  projectName: '',
  contractTypeId: undefined,
  contractTypeName: '',
  contractStatus: 1,
  contractAmount: 0,
  performanceBondAmount: 0,
  tailAmount: 0,
  tailRatio: 0,
  ownerPartyId: undefined,
  ownerPartyName: '',
  ownerContactPerson: '',
  ownerContactPhone: '',
  partyBId: undefined,
  partyBName: '',
  qualificationPartyId: undefined,
  qualificationPartyName: '',
  projectManagerId: undefined,
  projectManagerName: '',
  signDate: undefined,
  validUntil: undefined,
  attachmentOssIds: '',
  remark: '',
  receivedAmount: 0,
  paidAmount: 0,
  receivableAmount: 0,
  payableAmount: 0,
  receiptProgress: 0,
  paymentProgress: 0,
  settlementAmount: 0,
  settlementRatio: 0,
  qualityBondAmount: 0,
  qualityBondRatio: 0
};

const form = reactive({ ...initFormData });

const initPaymentFormData = {
  id: undefined,
  contractId: undefined,
  recordType: 1,
  actualDate: undefined,
  actualAmount: 0,
  paymentMethodId: undefined,
  voucherNo: '',
  recordDesc: '',
  remark: ''
};

const paymentForm = reactive({ ...initPaymentFormData });

const rules = {
  contractName: [{ required: true, message: '请输入合同名称', trigger: 'blur' }],
  contractCode: [{ required: true, message: '请输入合同编号', trigger: 'blur' }],
  contractTypeId: [{ required: true, message: '请选择合同类别', trigger: 'change' }],
  contractStatus: [{ required: true, message: '请选择合同状态', trigger: 'change' }],
  contractAmount: [{ required: true, message: '请输入合同总额', trigger: 'change' }],
  ownerPartyId: [{ required: true, message: '请选择业主单位', trigger: 'change' }],
  projectManagerId: [{ required: true, message: '请选择项目负责人', trigger: 'change' }]
};

const paymentRules = {
  actualDate: [{ required: true, message: '请选择实际日期', trigger: 'change' }],
  actualAmount: [{ required: true, message: '请输入实际金额', trigger: 'change' }],
  paymentMethodId: [{ required: true, message: '请选择收付款方式', trigger: 'change' }],
  recordDesc: [{ required: true, message: '请输入收付款说明', trigger: 'blur' }]
};

const isViewMode = computed(() => dialog.mode === 'view');
const currentRecordLabel = computed(() => (Number(paymentDialog.recordType) === 1 ? '收款' : '付款'));
const dateFieldLabel = computed(() => `实际日期`);
const amountFieldLabel = computed(() => `实际金额(元)`);
const paymentMethodFieldLabel = computed(() => `${currentRecordLabel.value}方式`);
const recordDescFieldLabel = computed(() => `${currentRecordLabel.value}说明`);
const partyBLabel = computed(() => (Number(form.contractCategory) === 2 ? '实施单位' : '乙方单位'));
const contactPersonLabel = computed(() => (Number(form.contractCategory) === 2 ? '分包负责人' : '业主联系人'));
const contactPhoneLabel = computed(() => (Number(form.contractCategory) === 2 ? '分包联系电话' : '业主联系电话'));

const summaryCards = computed(() => [
  {
    label: '合同总数',
    value: summary.totalCount,
    desc: activeTab.value === '1' ? '公司合同分包合同' : '公司合同分包合同',
    iconText: '合',
    iconClass: 'purple'
  },
  {
    label: '合同总额(万)',
    value: formatWan(summary.contractAmountTotal),
    desc: '合同金额合计',
    iconText: '额',
    iconClass: 'cyan'
  },
  {
    label: '待收款(万)',
    value: formatWan(summary.receivableAmountTotal),
    desc: '未完成回款',
    iconText: '收',
    iconClass: 'orange'
  },
  {
    label: '待付款(万)',
    value: formatWan(summary.payableAmountTotal),
    desc: '需重点关注',
    iconText: '付',
    iconClass: 'green'
  },
  {
    label: '质保金(万)',
    value: formatWan(summary.bondAmountTotal),
    desc: '在合同管理',
    iconText: '保',
    iconClass: 'blue'
  }
]);

const buildQueryParams = () => {
  return proxy?.addDateRange(
    {
      ...queryParams,
      params: {}
    },
    signDateRange.value,
    'SignDate'
  );
};

const resetForm = () => {
  Object.assign(form, { ...initFormData, contractCategory: Number(activeTab.value) });
  contractFormRef.value?.resetFields();
};

const resetPaymentForm = () => {
  Object.assign(paymentForm, { ...initPaymentFormData, recordType: paymentDialog.recordType, contractId: paymentDialog.contract?.id });
  paymentFormRef.value?.resetFields();
};

const normalizeContractRecord = (record = {}) => {
  return {
    ...initFormData,
    ...record,
    contractCategory: Number(record.contractCategory ?? activeTab.value),
    contractAmount: Number(record.contractAmount || 0),
    performanceBondAmount: Number(record.performanceBondAmount || 0),
    tailAmount: Number(record.tailAmount || 0),
    tailRatio: Number(record.tailRatio || 0),
    receivedAmount: Number(record.receivedAmount || 0),
    paidAmount: Number(record.paidAmount || 0),
    receivableAmount: Number(record.receivableAmount || 0),
    payableAmount: Number(record.payableAmount || 0),
    receiptProgress: Number(record.receiptProgress || 0),
    paymentProgress: Number(record.paymentProgress || 0),
    settlementAmount: Number(record.settlementAmount || 0),
    settlementRatio: Number(record.settlementRatio || 0),
    qualityBondAmount: Number(record.qualityBondAmount || 0),
    qualityBondRatio: Number(record.qualityBondRatio || 0),
    attachmentOssIds: record.attachmentOssIds || ''
  };
};

const normalizePaymentRecord = (record = {}) => {
  return {
    ...initPaymentFormData,
    ...record,
    actualAmount: Number(record.actualAmount || 0),
    recordType: Number(record.recordType || paymentDialog.recordType || 1)
  };
};

const getList = async () => {
  loading.value = true;
  try {
    const res = await listContract(buildQueryParams());
    contractList.value = res.rows || [];
    total.value = res.total || 0;
  } finally {
    loading.value = false;
  }
};

const getSummary = async () => {
  const res = await getContractStats(buildQueryParams());
  Object.assign(summary, {
    totalCount: Number(res.data?.totalCount || 0),
    contractAmountTotal: Number(res.data?.contractAmountTotal || 0),
    receivableAmountTotal: Number(res.data?.receivableAmountTotal || 0),
    payableAmountTotal: Number(res.data?.payableAmountTotal || 0),
    bondAmountTotal: Number(res.data?.bondAmountTotal || 0)
  });
};

const loadPageData = async () => {
  await Promise.all([getList(), getSummary()]);
};

const handleQuery = () => {
  queryParams.pageNum = 1;
  loadPageData();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  signDateRange.value = [];
  queryParams.pageNum = 1;
  queryParams.contractCategory = Number(activeTab.value);
  loadPageData();
};

const handleTabChange = async (name) => {
  queryParams.contractCategory = Number(name);
  queryParams.pageNum = 1;
  await loadPageData();
};

const ensureSelectOptions = () => {
  ensureOption(projectOptions.value, form.projectId, form.projectName);
  ensureOption(relatedPartyOptions.value, form.ownerPartyId, form.ownerPartyName);
  ensureOption(relatedPartyOptions.value, form.partyBId, form.partyBName);
  ensureOption(relatedPartyOptions.value, form.qualificationPartyId, form.qualificationPartyName);
};

const primeDialogOptions = async () => {
  await Promise.all([loadRelatedPartyOptions(), loadProjectOptions()]);
};

const loadContractDetail = async (id) => {
  const res = await getContract(id);
  Object.assign(form, normalizeContractRecord(res.data));
  ensureSelectOptions();
};

const loadDetailResources = async (contractId) => {
  const [paymentRes, attachmentRes] = await Promise.all([
    listContractPaymentRecord({ contractId, pageNum: 1, pageSize: 100 }),
    getAttachmentList(contractId)
  ]);
  detailPaymentList.value = paymentRes.rows || [];
  attachmentList.value = attachmentRes;
};

const handleAdd = async () => {
  resetForm();
  await primeDialogOptions();
  dialog.mode = 'add';
  dialog.title = `新增${getCategoryLabel(Number(activeTab.value))}`;
  dialog.visible = true;
};

const handleView = async (row) => {
  resetForm();
  dialog.mode = 'view';
  dialog.title = '合同详情';
  await loadContractDetail(row.id);
  await loadDetailResources(row.id);
  dialog.visible = true;
};

const handleUpdate = async (row) => {
  resetForm();
  await primeDialogOptions();
  dialog.mode = 'edit';
  dialog.title = `编辑${getCategoryLabel(row.contractCategory || activeTab.value)}`;
  await loadContractDetail(row.id);
  dialog.visible = true;
};

const switchToEdit = () => {
  dialog.mode = 'edit';
  dialog.title = `编辑${getCategoryLabel(form.contractCategory)}`;
};

const buildSubmitData = () => {
  const submitData = { ...form };
  [
    'projectName',
    'contractTypeName',
    'ownerPartyName',
    'partyBName',
    'qualificationPartyName',
    'projectManagerName',
    'validUntil',
    'receivedAmount',
    'paidAmount',
    'receivableAmount',
    'payableAmount',
    'receiptProgress',
    'paymentProgress',
    'settlementAmount',
    'settlementRatio',
    'qualityBondAmount',
    'qualityBondRatio'
  ].forEach((key) => delete submitData[key]);
  return submitData;
};

const submitForm = () => {
  contractFormRef.value?.validate(async (valid) => {
    if (!valid) {
      return;
    }
    buttonLoading.value = true;
    try {
      const submitData = buildSubmitData();
      if (submitData.id) {
        await updateContract(submitData);
      } else {
        await addContract(submitData);
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await loadPageData();
    } finally {
      buttonLoading.value = false;
    }
  });
};

const cancel = () => {
  dialog.visible = false;
  resetForm();
};

const handleDelete = async (row) => {
  await proxy?.$modal.confirm(`是否确认删除合同"${row.contractName}"？`);
  await delContract(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await loadPageData();
};

const handleExport = () => {
  proxy?.download('co/contract/export', buildQueryParams(), `contract_${new Date().getTime()}.xlsx`);
};

const openPaymentDialog = async (row) => {
  const contractId = row.id || form.id;
  const res = await getContract(contractId);
  paymentDialog.contract = normalizeContractRecord(res.data);
  paymentDialog.recordType = Number(paymentDialog.contract.contractCategory) === 1 ? 1 : 2;
  paymentDialog.title = `${getCategoryLabel(paymentDialog.contract.contractCategory)}${paymentDialog.recordType === 1 ? '收款' : '付款'}管理`;
  paymentDialog.visible = true;
  await loadPaymentList();
};

const loadPaymentList = async () => {
  if (!paymentDialog.contract?.id) {
    paymentList.value = [];
    return;
  }
  paymentDialog.loading = true;
  try {
    const res = await listContractPaymentRecord({
      contractId: paymentDialog.contract.id,
      recordType: paymentDialog.recordType,
      pageNum: 1,
      pageSize: 100
    });
    paymentList.value = res.rows || [];
  } finally {
    paymentDialog.loading = false;
  }
};

const refreshContractContext = async (contractId) => {
  const res = await getContract(contractId);
  const latest = normalizeContractRecord(res.data);
  if (form.id === contractId) {
    Object.assign(form, latest);
  }
  if (paymentDialog.contract?.id === contractId) {
    paymentDialog.contract = latest;
  }
  if (dialog.visible && isViewMode.value && form.id === contractId) {
    await loadDetailResources(contractId);
  }
  await loadPageData();
};

const handleAddRecord = () => {
  resetPaymentForm();
  paymentForm.contractId = paymentDialog.contract?.id;
  paymentForm.recordType = paymentDialog.recordType;
  recordDialog.title = `新增${currentRecordLabel.value}记录`;
  recordDialog.visible = true;
};

const handleEditRecord = async (row) => {
  const res = await getContractPaymentRecord(row.id);
  Object.assign(paymentForm, normalizePaymentRecord(res.data));
  recordDialog.title = `修改${currentRecordLabel.value}记录`;
  recordDialog.visible = true;
};

const submitPaymentForm = () => {
  paymentFormRef.value?.validate(async (valid) => {
    if (!valid) {
      return;
    }
    paymentButtonLoading.value = true;
    try {
      const submitData = { ...paymentForm };
      if (submitData.id) {
        await updateContractPaymentRecord(submitData);
      } else {
        await addContractPaymentRecord(submitData);
      }
      proxy?.$modal.msgSuccess('操作成功');
      recordDialog.visible = false;
      await loadPaymentList();
      await refreshContractContext(paymentDialog.contract.id);
    } finally {
      paymentButtonLoading.value = false;
    }
  });
};

const handleDeleteRecord = async (row) => {
  await proxy?.$modal.confirm(`是否确认删除${currentRecordLabel.value}记录？`);
  await delContractPaymentRecord(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await loadPaymentList();
  await refreshContractContext(paymentDialog.contract.id);
};

const closePaymentForm = () => {
  recordDialog.visible = false;
  resetPaymentForm();
};

const loadRelatedPartyOptions = async (keyword = '') => {
  relatedPartyLoading.value = true;
  try {
    const res = await listRelatedParty({
      pageNum: 1,
      pageSize: 20,
      keyword
    });
    relatedPartyOptions.value = (res.rows || []).map((item) => ({
      value: item.id,
      label: item.companyName
    }));
  } finally {
    relatedPartyLoading.value = false;
  }
};

const remoteRelatedPartySearch = async (query) => {
  await loadRelatedPartyOptions(query);
};

const loadProjectOptions = async (keyword = '') => {
  projectLoading.value = true;
  try {
    const res = await listProject({
      pageNum: 1,
      pageSize: 20,
      projectName: keyword
    });
    projectOptions.value = (res.rows || []).map((item) => ({
      value: item.id,
      label: item.projectName
    }));
  } finally {
    projectLoading.value = false;
  }
};

const remoteProjectSearch = async (query) => {
  await loadProjectOptions(query);
};

const handleProjectChange = (value) => {
  syncOptionLabel(projectOptions.value, value, 'projectName');
};

const handlePartyChange = (targetField, value) => {
  syncOptionLabel(relatedPartyOptions.value, value, targetField);
};

const syncOptionLabel = (options, value, targetField) => {
  const matched = options.find((item) => Number(item.value) === Number(value));
  form[targetField] = matched?.label || '';
};

const openUserSelector = () => {
  userSelectRef.value?.open?.();
};

const handleProjectManagerSelect = (users) => {
  const user = Array.isArray(users) ? users[0] : users;
  form.projectManagerId = user?.userId;
  form.projectManagerName = user?.nickName || user?.userName || '';
};

const getAttachmentList = async (contractId) => {
  if (!contractId) {
    return [];
  }
  const res = await listFile({
    pageNum: 1,
    pageSize: 100,
    businessType: 'co_contract',
    businessId: contractId,
    position: 1
  });
  return res.rows || [];
};

const previewAllAttachments = () => {
  if (!attachmentList.value.length) {
    proxy?.$modal.msgWarning('暂无附件');
    return;
  }
  attachmentList.value.forEach((file) => {
    if (file?.fileUrl) {
      window.open(file.fileUrl, '_blank');
    }
  });
};

const normalizeDictOptions = (dictOptions) =>
  (Array.isArray(dictOptions) ? dictOptions : []).map((item) => ({
    value: Number(item.value),
    label: item.label,
    type: item.elTagType || item.elTagClass || item.listClass || item.cssClass || 'info'
  }));

const ensureOption = (options, value, label) => {
  if (value === null || value === undefined || value === '' || !label) {
    return;
  }
  const exists = options.some((item) => Number(item.value) === Number(value));
  if (!exists) {
    options.unshift({ value: Number(value), label });
  }
};

const getCategoryLabel = (category) => (Number(category) === 2 ? '分包合同' : '公司合同');
const isCompanyContract = (record) => Number(record.contractCategory) === 1;
const getStatusLabel = (status) => contractStatusOptions.value.find((item) => item.value === Number(status))?.label || '-';
const getStatusTagType = (status) => contractStatusOptions.value.find((item) => item.value === Number(status))?.type || 'info';

const getDictLabel = (options, value) => {
  if (value === null || value === undefined || value === '') {
    return '-';
  }
  const match = options.find((item) => Number(item.value) === Number(value));
  return match?.label || String(value);
};

const getContractTypeLabel = (row) => row.contractTypeName || getDictLabel(contractTypeOptions.value, row.contractTypeId);
const getPaymentMethodLabel = (row) => row.paymentMethodName || getDictLabel(paymentMethodOptions.value, row.paymentMethodId);

const formatMoney = (value) => `${Number(value || 0).toFixed(2)}元`;
const formatWan = (value) => (Number(value || 0) / 10000).toFixed(2);
const formatPercent = (value) => `${Number(value || 0).toFixed(2)}%`;
const formatDate = (value) => (value ? proxy?.parseTime(value, '{y}-{m}-{d}') : '-');
const formatDateTime = (value) => (value ? proxy?.parseTime(value, '{y}-{m}-{d} {h}:{i}') : '-');
const displayValue = (value) => (value === null || value === undefined || value === '' ? '-' : value);

onMounted(async () => {
  queryParams.contractCategory = Number(activeTab.value);
  await loadPageData();
});
</script>

<style lang="scss" scoped>
.summary-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
  gap: 16px;
}

.summary-card {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 18px 20px;
  border-radius: 14px;
  background: linear-gradient(135deg, #ffffff 0%, #f8fbff 100%);
  border: 1px solid #eef2ff;
  box-shadow: 0 8px 24px rgba(15, 23, 42, 0.04);
}

.summary-card__icon {
  width: 48px;
  height: 48px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 18px;
  font-weight: 700;
}

.summary-card__icon.purple {
  background: linear-gradient(135deg, #7c3aed, #a855f7);
}

.summary-card__icon.cyan {
  background: linear-gradient(135deg, #06b6d4, #22d3ee);
}

.summary-card__icon.orange {
  background: linear-gradient(135deg, #fb7185, #f59e0b);
}

.summary-card__icon.green {
  background: linear-gradient(135deg, #86efac, #60a5fa);
}

.summary-card__icon.blue {
  background: linear-gradient(135deg, #94a3b8, #64748b);
}

.summary-card__value {
  font-size: 28px;
  font-weight: 700;
  color: #0f172a;
  line-height: 1.1;
}

.summary-card__label {
  margin-top: 2px;
  font-size: 14px;
  font-weight: 600;
  color: #0f172a;
}

.summary-card__desc {
  margin-top: 4px;
  font-size: 12px;
  color: #64748b;
}

.progress-cell {
  display: flex;
  align-items: center;
  gap: 10px;
}

.progress-cell :deep(.el-progress) {
  flex: 1;
}

.detail-layout {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.detail-card {
  border: 1px solid #ebeef5;
  border-radius: 8px;
  overflow: hidden;
}

.detail-card__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 14px 18px;
  background: #fafafa;
  border-bottom: 1px solid #ebeef5;
}

.detail-card__title {
  font-size: 15px;
  font-weight: 600;
  color: #1f2937;
}

.detail-card__body {
  padding: 18px;
}

.detail-table {
  width: 100%;
  border-collapse: collapse;
}

.detail-table th,
.detail-table td {
  border: 1px solid #ebeef5;
  padding: 12px 14px;
  font-size: 14px;
}

.detail-table th {
  width: 160px;
  font-weight: 600;
  color: #475569;
  background: #f8fafc;
  text-align: left;
}

.detail-table td {
  color: #1f2937;
}

.text-primary {
  color: #1677ff;
}

.text-success {
  color: #52c41a;
}

.text-warning {
  color: #fa8c16;
}

.form-section {
  margin-bottom: 18px;
  border: 1px solid #ebeef5;
  border-radius: 8px;
  overflow: hidden;
}

.form-section__title {
  padding: 12px 16px;
  background: #fafafa;
  border-bottom: 1px solid #ebeef5;
  font-size: 14px;
  font-weight: 600;
  color: #1f2937;
}

.form-section :deep(.el-row) {
  padding: 18px 18px 2px;
}

.form-section :deep(.el-form-item) {
  margin-bottom: 18px;
}

.payment-summary {
  padding: 18px;
  border: 1px solid #ebeef5;
  border-radius: 8px;
  background: #fafafa;
}

.record-contract-card {
  border: 1px solid #ebeef5;
  border-radius: 8px;
  overflow: hidden;
  background: #fff;
}

.record-contract-card__title {
  padding: 14px 16px;
  font-size: 15px;
  font-weight: 600;
  color: #1f2937;
  border-bottom: 1px solid #ebeef5;
  background: #fafafa;
}

.record-contract-table {
  width: calc(100% - 32px);
  margin: 16px;
  border-collapse: collapse;
}

.record-contract-table th,
.record-contract-table td {
  border: 1px solid #ebeef5;
  padding: 12px 14px;
  font-size: 14px;
}

.record-contract-table th {
  width: 110px;
  color: #475569;
  font-weight: 600;
  background: #f8fafc;
  text-align: left;
}

.record-contract-table td {
  color: #1f2937;
  background: #fff;
}

.payment-summary__row {
  display: flex;
  flex-wrap: wrap;
  gap: 24px;
  font-size: 14px;
  color: #334155;
}

.guarantee-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
  gap: 16px;
}

.guarantee-item {
  padding: 14px 16px;
  border-radius: 10px;
  background: #f8fafc;
}

.guarantee-item__label {
  display: block;
  margin-bottom: 6px;
  font-size: 13px;
  color: #64748b;
}

.guarantee-item__value {
  font-size: 18px;
  font-weight: 600;
  color: #0f172a;
}

.mt-4 {
  margin-top: 16px;
}
</style>
