<template>
  <div class="p-2 car-page">
    <el-card shadow="never">
      <template #header>
        <div class="car-page__header">
          <div>
            <div class="car-page__title">车辆管理</div>
            <div class="car-page__subtitle">管理公司车辆信息、出车申请和还车登记</div>
          </div>
          <div class="car-page__actions">
            <el-button icon="Refresh" @click="loadActiveTabData">刷新</el-button>
            <el-button type="warning" icon="Download" @click="handleExportCurrent">导出</el-button>
            <el-button type="primary" icon="Plus" @click="handlePrimaryAction">{{ primaryActionText }}</el-button>
          </div>
        </div>
      </template>

      <el-tabs v-model="activeTab" @tab-change="handleTabChange">
        <el-tab-pane label="车辆档案" name="vehicle" />
        <el-tab-pane label="出车申请" name="useApply" />
        <el-tab-pane label="还车登记" name="returnRecord" />
      </el-tabs>

      <div v-if="activeTab === 'vehicle'">
        <el-form :inline="true" :model="vehicleQuery" class="mb-3">
          <el-form-item label="车牌号/品牌型号">
            <el-input v-model="vehicleQuery.keyword" placeholder="请输入车牌号或品牌型号" clearable @keyup.enter="loadVehicles" />
          </el-form-item>
          <el-form-item label="车辆类型">
            <el-select v-model="vehicleQuery.vehicleTypeId" placeholder="请选择车辆类型" clearable class="!w-[200px]">
              <el-option v-for="item in car_vehicle_type" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
        </el-form>

        <el-table v-loading="vehicleLoading" border :data="vehicleList">
          <el-table-column label="车牌号" prop="plateNo" min-width="130" />
          <el-table-column label="品牌型号" prop="brandModel" min-width="130" />
          <el-table-column label="车辆类型" align="center" width="100">
            <template #default="{ row }">
              <dict-tag :options="car_vehicle_type" :value="row.vehicleTypeId" :show-value="false" />
            </template>
          </el-table-column>
          <el-table-column label="使用部门" align="center" prop="useDeptName" min-width="120" />
          <el-table-column label="保险到期" align="center" width="120">
            <template #default="{ row }">
              <span>{{ formatDate(row.insuranceExpireDate) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="下次年检" align="center" width="120">
            <template #default="{ row }">
              <span>{{ formatDate(row.nextAnnualInspectionDate) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="里程(km)" align="center" prop="currentMileage" width="90" />
          <el-table-column label="操作" align="center" fixed="right" width="150">
            <template #default="{ row }">
              <el-button link type="primary" @click="openVehicleDetail(row)">查看</el-button>
              <el-button link type="primary" @click="openVehicleDialog(row)">编辑</el-button>
              <el-button link type="danger" @click="deleteVehicle(row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        <pagination v-show="vehicleTotal > 0" :total="vehicleTotal" v-model:page="vehicleQuery.pageNum" v-model:limit="vehicleQuery.pageSize" @pagination="loadVehicles" />
      </div>

      <div v-else-if="activeTab === 'useApply'">
        <el-form :inline="true" :model="useApplyQuery" class="mb-3">
          <el-form-item label="申请人">
            <el-input v-model="useApplyQuery.applicantNameKeyword" placeholder="请输入申请人" clearable @keyup.enter="loadUseApplies" />
          </el-form-item>
          <el-form-item label="创建时间">
            <el-date-picker
              v-model="useApplyDateRange"
              type="daterange"
              value-format="YYYY-MM-DD HH:mm:ss"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            />
          </el-form-item>
        </el-form>

        <el-table v-loading="useApplyLoading" border :data="useApplyList">
          <el-table-column label="申请编号" prop="applyNo" min-width="120" />
          <el-table-column label="申请人" prop="applicantName" width="100" />
          <el-table-column label="申请部门" prop="applyVehicleDeptName" min-width="120" />
          <el-table-column label="用车事由" prop="useReason" min-width="180" show-overflow-tooltip />
          <el-table-column label="目的地" prop="routeDesc" min-width="160" show-overflow-tooltip />
          <el-table-column label="开始时间" min-width="160">
            <template #default="{ row }">
              <span>{{ formatDateTime(row.useStartTime) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" fixed="right" width="140">
            <template #default="{ row }">
              <el-button link type="primary" @click="openUseApplyDetail(row)">查看</el-button>
              <el-button link type="success" @click="downloadDispatchSheet(row)">下载派车单</el-button>
            </template>
          </el-table-column>
        </el-table>
        <pagination v-show="useApplyTotal > 0" :total="useApplyTotal" v-model:page="useApplyQuery.pageNum" v-model:limit="useApplyQuery.pageSize" @pagination="loadUseApplies" />
      </div>

      <div v-else>
        <el-form :inline="true" :model="returnRecordQuery" class="mb-3">
          <el-form-item label="申请编号/还车人">
            <el-input v-model="returnRecordQuery.keyword" placeholder="请输入申请编号或还车人" clearable @keyup.enter="loadReturnRecords" />
          </el-form-item>
          <el-form-item label="车辆状况">
            <el-select v-model="returnRecordQuery.vehicleConditionId" placeholder="请选择车辆状况" clearable class="!w-[200px]">
              <el-option v-for="item in car_vehicle_condition" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="还车时间">
            <el-date-picker
              v-model="returnRecordDateRange"
              type="daterange"
              value-format="YYYY-MM-DD HH:mm:ss"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            />
          </el-form-item>
        </el-form>

        <el-table v-loading="returnRecordLoading" border :data="returnRecordList">
          <el-table-column label="登记编号" prop="id" width="110" />
          <el-table-column label="申请编号" prop="applyNo" width="120" />
          <el-table-column label="还车时间" width="160">
            <template #default="{ row }">
              <span>{{ formatDateTime(row.actualReturnTime) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="行驶里程" prop="actualMileage" width="100" />
          <el-table-column label="费用明细" min-width="180">
            <template #default="{ row }">
              <div>过路费：{{ formatMoney(row.tollFee) }}</div>
              <div>停车费：{{ formatMoney(row.parkingFee) }}</div>
              <div>维修费：{{ formatMoney(row.maintenanceFee) }}</div>
              <div>洗车费：{{ formatMoney(row.carWashFee) }}</div>
              <div>其他费用：{{ formatMoney(row.otherFee) }}</div>
            </template>
          </el-table-column>
          <el-table-column label="总费用" width="100">
            <template #default="{ row }">
              <span>{{ formatMoney(row.totalFee) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="车辆状况" align="center" width="100">
            <template #default="{ row }">
              <dict-tag :options="car_vehicle_condition" :value="row.vehicleConditionId" :show-value="false" />
            </template>
          </el-table-column>
          <el-table-column label="还车人" prop="returnUserName" width="100" />
          <el-table-column label="操作" align="center" fixed="right" width="120">
            <template #default="{ row }">
              <el-button link type="primary" @click="openReturnRecordDetail(row)">查看详情</el-button>
            </template>
          </el-table-column>
        </el-table>
        <pagination v-show="returnRecordTotal > 0" :total="returnRecordTotal" v-model:page="returnRecordQuery.pageNum" v-model:limit="returnRecordQuery.pageSize" @pagination="loadReturnRecords" />
      </div>
    </el-card>

    <el-dialog :title="vehicleDialog.title" v-model="vehicleDialog.visible" width="920px" append-to-body destroy-on-close>
      <el-form ref="vehicleFormRef" :model="vehicleForm" :rules="vehicleRules" label-width="92px">
        <div class="car-form__grid">
          <el-form-item label="车牌号" prop="plateNo">
            <el-input v-model="vehicleForm.plateNo" placeholder="请输入车牌号" />
          </el-form-item>
          <el-form-item label="品牌型号" prop="brandModel">
            <el-input v-model="vehicleForm.brandModel" placeholder="请输入品牌型号" />
          </el-form-item>
          <el-form-item label="车辆类型" prop="vehicleTypeId">
            <el-select v-model="vehicleForm.vehicleTypeId" placeholder="请选择车辆类型" class="w-full">
              <el-option v-for="item in car_vehicle_type" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="燃料类型" prop="fuelTypeId">
            <el-select v-model="vehicleForm.fuelTypeId" placeholder="请选择燃料类型" class="w-full">
              <el-option v-for="item in car_fuel_type" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="购买日期" prop="purchaseDate">
            <el-date-picker v-model="vehicleForm.purchaseDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择购买日期" class="w-full" />
          </el-form-item>
          <el-form-item label="座位数" prop="seatCount">
            <el-input-number v-model="vehicleForm.seatCount" :min="1" class="w-full" />
          </el-form-item>
          <el-form-item label="发动机号" prop="engineNo">
            <el-input v-model="vehicleForm.engineNo" placeholder="请输入发动机号" />
          </el-form-item>
          <el-form-item label="车架号" prop="frameNo">
            <el-input v-model="vehicleForm.frameNo" placeholder="请输入车架号" />
          </el-form-item>
          <el-form-item label="使用部门" prop="useDeptId">
            <el-select v-model="vehicleForm.useDeptId" placeholder="请选择使用部门" class="w-full" filterable>
              <el-option v-for="item in deptOptions" :key="item.deptId || item.id" :label="item.deptName" :value="Number(item.deptId || item.id)" />
            </el-select>
          </el-form-item>
          <el-form-item label="当前里程" prop="currentMileage">
            <el-input-number v-model="vehicleForm.currentMileage" :min="0" class="w-full" />
          </el-form-item>
        </div>

        <div class="car-section">
          <div class="car-section__title">保险信息</div>
          <div class="car-form__grid">
            <el-form-item label="保险公司" prop="insuranceCompany">
              <el-input v-model="vehicleForm.insuranceCompany" placeholder="请输入保险公司" />
            </el-form-item>
            <el-form-item label="保险单号" prop="insurancePolicyNo">
              <el-input v-model="vehicleForm.insurancePolicyNo" placeholder="请输入保险单号" />
            </el-form-item>
            <el-form-item label="保险到期日期" prop="insuranceExpireDate">
              <el-date-picker v-model="vehicleForm.insuranceExpireDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择保险到期日期" class="w-full" />
            </el-form-item>
          </div>
        </div>

        <div class="car-section">
          <div class="car-section__title">年检信息</div>
          <div class="car-form__grid">
            <el-form-item label="年检日期" prop="annualInspectionDate">
              <el-date-picker v-model="vehicleForm.annualInspectionDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择年检日期" class="w-full" />
            </el-form-item>
            <el-form-item label="下次年检日期" prop="nextAnnualInspectionDate">
              <el-date-picker v-model="vehicleForm.nextAnnualInspectionDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择下次年检日期" class="w-full" />
            </el-form-item>
          </div>
        </div>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="vehicleDialog.visible = false">取消</el-button>
          <el-button :loading="vehicleSubmitting" type="primary" @click="submitVehicleForm">提交</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="车辆详情" v-model="vehicleDetailDialog.visible" width="820px" append-to-body destroy-on-close>
      <div class="car-detail" v-if="vehicleDetail">
        <div class="car-detail__section">
          <div class="car-detail__title">基本信息</div>
          <div class="car-detail__grid">
            <div><span>车牌号：</span><el-tag>{{ vehicleDetail.plateNo }}</el-tag></div>
            <div><span>品牌型号：</span>{{ vehicleDetail.brandModel || '-' }}</div>
            <div><span>车辆类型：</span>{{ getDictLabel(car_vehicle_type, vehicleDetail.vehicleTypeId) }}</div>
            <div><span>购买日期：</span>{{ formatDate(vehicleDetail.purchaseDate) }}</div>
            <div><span>使用部门：</span>{{ vehicleDetail.useDeptName || '-' }}</div>
            <div><span>当前里程：</span>{{ vehicleDetail.currentMileage || 0 }} km</div>
            <div><span>座位数：</span>{{ vehicleDetail.seatCount || '-' }}座</div>
          </div>
        </div>

        <div class="car-detail__section">
          <div class="car-detail__title">技术参数</div>
          <div class="car-detail__grid">
            <div><span>发动机号：</span>{{ vehicleDetail.engineNo || '-' }}</div>
            <div><span>车架号：</span>{{ vehicleDetail.frameNo || '-' }}</div>
            <div><span>燃料类型：</span>{{ getDictLabel(car_fuel_type, vehicleDetail.fuelTypeId) }}</div>
            <div><span>使用年限：</span>{{ getVehicleUseYears(vehicleDetail) }}</div>
          </div>
        </div>

        <div class="car-detail__section">
          <div class="car-detail__title">保险信息</div>
          <div class="car-detail__grid">
            <div><span>保险公司：</span>{{ vehicleDetail.insuranceCompany || '-' }}</div>
            <div><span>保险单号：</span>{{ vehicleDetail.insurancePolicyNo || '-' }}</div>
            <div><span>保险到期：</span>{{ formatDate(vehicleDetail.insuranceExpireDate) }}</div>
          </div>
        </div>

        <div class="car-detail__section">
          <div class="car-detail__title">年检信息</div>
          <div class="car-detail__grid">
            <div><span>上次年检：</span>{{ formatDate(vehicleDetail.annualInspectionDate) }}</div>
            <div><span>下次年检：</span>{{ formatDate(vehicleDetail.nextAnnualInspectionDate) }}</div>
          </div>
        </div>

        <div class="car-detail__section">
          <div class="car-detail__title">使用统计</div>
          <div class="car-detail__stats">
            <div class="car-detail__stat"><strong>{{ vehicleDetail.currentMileage || 0 }}</strong><span>总里程 (km)</span></div>
            <div class="car-detail__stat"><strong>{{ getVehicleUseYears(vehicleDetail) }}</strong><span>使用年限</span></div>
            <div class="car-detail__stat"><strong>{{ getVehicleMaintenanceStatus(vehicleDetail) }}</strong><span>维修状态</span></div>
            <div class="car-detail__stat"><strong>{{ getAverageYearMileage(vehicleDetail) }}</strong><span>年均里程</span></div>
          </div>
        </div>

        <div class="car-detail__section">
          <div class="car-detail__title">档案信息</div>
          <div class="car-detail__grid">
            <div><span>创建时间：</span>{{ formatDateTime(vehicleDetail.createTime) }}</div>
            <div><span>更新时间：</span>{{ formatDateTime(vehicleDetail.updateTime) }}</div>
          </div>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="vehicleDetailDialog.visible = false">关闭</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="出车申请" v-model="useApplyDialog.visible" width="980px" append-to-body destroy-on-close>
      <el-form ref="useApplyFormRef" :model="useApplyForm" :rules="useApplyRules" label-width="110px">
        <div class="car-section">
          <div class="car-section__title">申请基本信息</div>
          <div class="car-form__grid">
            <el-form-item label="申请用车单位" prop="applyVehicleDeptId">
              <el-select v-model="useApplyForm.applyVehicleDeptId" placeholder="请选择申请用车单位" class="w-full" filterable>
                <el-option v-for="item in deptOptions" :key="item.deptId || item.id" :label="item.deptName" :value="Number(item.deptId || item.id)" />
              </el-select>
            </el-form-item>
            <el-form-item label="申请日期">
              <el-date-picker v-model="useApplyForm.applyDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" class="w-full" disabled />
            </el-form-item>
            <el-form-item label="用车时间" prop="useStartTime" class="car-form__grid-span2">
              <el-date-picker
                v-model="useApplyDateTimeRange"
                type="datetimerange"
                value-format="YYYY-MM-DD HH:mm:ss"
                range-separator="至"
                start-placeholder="开始时间"
                end-placeholder="结束时间"
                class="w-full"
                @change="syncUseApplyTimeRange"
              />
            </el-form-item>
            <el-form-item label="申请人" prop="applicantUserId">
              <el-input :model-value="useApplyForm.applicantUserName" readonly placeholder="请选择申请人" @click="openUserSelector('applicantUser')">
                <template #append><el-button icon="Search" @click="openUserSelector('applicantUser')" /></template>
              </el-input>
            </el-form-item>
            <el-form-item label="申请单位负责人" prop="applyDeptLeaderId">
              <el-input :model-value="useApplyForm.applyDeptLeaderName" readonly placeholder="请选择" @click="openUserSelector('applyDeptLeader')">
                <template #append><el-button icon="Search" @click="openUserSelector('applyDeptLeader')" /></template>
              </el-input>
            </el-form-item>
            <el-form-item label="分管队领导" prop="branchLeaderId">
              <el-input :model-value="useApplyForm.branchLeaderName" readonly placeholder="请选择" @click="openUserSelector('branchLeader')">
                <template #append><el-button icon="Search" @click="openUserSelector('branchLeader')" /></template>
              </el-input>
            </el-form-item>
            <el-form-item label="用车事由" class="car-form__grid-span2">
              <el-input v-model="useApplyForm.useReason" type="textarea" :rows="3" placeholder="请详细描述用车事由" />
            </el-form-item>
          </div>
        </div>

        <div class="car-section">
          <div class="car-section__title">派车部门信息</div>
          <div class="car-form__grid">
            <el-form-item label="派车部门（实体）" prop="dispatchDeptId">
              <el-select v-model="useApplyForm.dispatchDeptId" placeholder="请选择派车部门" class="w-full" filterable>
                <el-option v-for="item in deptOptions" :key="item.deptId || item.id" :label="item.deptName" :value="Number(item.deptId || item.id)" />
              </el-select>
            </el-form-item>
            <el-form-item label="派车部门负责人审批" prop="dispatchApproverUserId">
              <el-input :model-value="useApplyForm.dispatchApproverName" readonly placeholder="请选择" @click="openUserSelector('dispatchApprover')">
                <template #append><el-button icon="Search" @click="openUserSelector('dispatchApprover')" /></template>
              </el-input>
            </el-form-item>
          </div>
        </div>

        <div class="car-section">
          <div class="car-section__title">出行信息</div>
          <div class="car-form__grid">
            <el-form-item label="起止及途经地点" class="car-form__grid-span2">
              <el-input v-model="useApplyForm.routeDesc" type="textarea" :rows="3" placeholder="详细描述起点、终点及途经地点" />
            </el-form-item>
            <el-form-item label="行驶公里数" prop="plannedMileage">
              <el-input-number v-model="useApplyForm.plannedMileage" :min="0" :precision="2" class="w-full" />
            </el-form-item>
          </div>
        </div>

        <div class="car-section">
          <div class="car-section__title">车辆和驾驶员安排</div>
          <div class="car-form__grid">
            <el-form-item label="车牌号" prop="vehicleId">
              <el-select v-model="useApplyForm.vehicleId" placeholder="请选择" class="w-full" filterable @change="handleUseApplyVehicleChange">
                <el-option v-for="item in vehicleOptions" :key="item.id" :label="item.plateNo" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="驾驶员" prop="driverUserId">
              <el-input :model-value="useApplyForm.driverName" readonly placeholder="请选择" @click="openUserSelector('driverUser')">
                <template #append><el-button icon="Search" @click="openUserSelector('driverUser')" /></template>
              </el-input>
            </el-form-item>
          </div>
        </div>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="useApplyDialog.visible = false">取消</el-button>
          <el-button :loading="useApplySubmitting" type="primary" @click="submitUseApplyForm">提交申请</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="出车申请详情" v-model="useApplyDetailDialog.visible" width="980px" append-to-body destroy-on-close>
      <div class="use-apply-detail" v-if="useApplyDetail">
        <div class="car-detail__section">
          <div class="car-detail__title">申请基本信息</div>
          <div class="car-detail__grid">
            <div><span>申请编号：</span>{{ useApplyDetail.applyNo || '-' }}</div>
            <div><span>申请用车单位：</span>{{ useApplyDetail.applyVehicleDeptName || '-' }}</div>
            <div><span>申请日期：</span>{{ formatDate(useApplyDetail.applyDate) }}</div>
            <div><span>用车时间：</span>{{ formatRange(useApplyDetail.useStartTime, useApplyDetail.useEndTime) }}</div>
          </div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">人员信息</div>
          <div class="car-detail__grid">
            <div><span>申请人：</span>{{ useApplyDetail.applicantUserName || '-' }}</div>
            <div><span>申请单位负责人：</span>{{ useApplyDetail.applyDeptLeaderName || '-' }}</div>
            <div><span>分管队领导：</span>{{ useApplyDetail.branchLeaderName || '-' }}</div>
            <div><span>用车事由：</span>{{ useApplyDetail.useReason || '-' }}</div>
          </div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">派车部门信息</div>
          <div class="car-detail__grid">
            <div><span>派车部门（实体）：</span>{{ useApplyDetail.dispatchDeptName || '-' }}</div>
            <div><span>派车部门负责人审批：</span>{{ useApplyDetail.dispatchApproverName || '-' }}</div>
          </div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">出行信息</div>
          <div class="car-detail__grid">
            <div><span>起止及途经地点：</span>{{ useApplyDetail.routeDesc || '-' }}</div>
            <div><span>行驶公里数：</span>{{ useApplyDetail.plannedMileage || 0 }}公里</div>
          </div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">车辆和驾驶员安排</div>
          <div class="car-detail__grid">
            <div><span>车牌号：</span>{{ useApplyDetail.plateNo || '-' }}</div>
            <div><span>驾驶员：</span>{{ useApplyDetail.driverName || '-' }}</div>
            <div><span>车辆品牌型号：</span>{{ useApplyDetail.brandModel || '-' }}</div>
            <div><span>车辆类型：</span>{{ getDictLabel(car_vehicle_type, useApplyDetail.vehicleTypeId) }}</div>
          </div>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="useApplyDetailDialog.visible = false">关闭</el-button>
          <el-button type="success" @click="downloadDispatchSheet(useApplyDetail)">下载派车单</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="还车登记" v-model="returnRecordDialog.visible" width="980px" append-to-body destroy-on-close>
      <el-form ref="returnRecordFormRef" :model="returnRecordForm" :rules="returnRecordRules" label-width="110px">
        <div class="car-form__grid">
          <el-form-item label="申请编号" prop="applyId">
            <el-select v-model="returnRecordForm.applyId" placeholder="请选择申请" class="w-full" filterable @change="handleReturnApplyChange">
              <el-option v-for="item in availableUseApplyOptions" :key="item.id" :label="item.applyNo" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="实际还车时间" prop="actualReturnTime">
            <el-date-picker v-model="returnRecordForm.actualReturnTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择还车时间" class="w-full" />
          </el-form-item>
          <el-form-item label="车辆">
            <el-input :model-value="returnRecordForm.plateNo" readonly placeholder="请选择车辆" />
          </el-form-item>
          <el-form-item label="驾驶员">
            <el-input :model-value="returnRecordForm.driverName" readonly placeholder="请选择驾驶员" />
          </el-form-item>
          <el-form-item label="实际行驶里程" prop="actualMileage">
            <el-input-number v-model="returnRecordForm.actualMileage" :min="0" :precision="2" class="w-full" />
          </el-form-item>
        </div>

        <div class="car-section">
          <div class="car-section__title">费用明细</div>
          <div class="car-form__grid">
            <el-form-item label="过路费（元）"><el-input-number v-model="returnRecordForm.tollFee" :min="0" :precision="2" class="w-full" /></el-form-item>
            <el-form-item label="停车费（元）"><el-input-number v-model="returnRecordForm.parkingFee" :min="0" :precision="2" class="w-full" /></el-form-item>
            <el-form-item label="维修费用（元）"><el-input-number v-model="returnRecordForm.maintenanceFee" :min="0" :precision="2" class="w-full" /></el-form-item>
            <el-form-item label="洗车费用（元）"><el-input-number v-model="returnRecordForm.carWashFee" :min="0" :precision="2" class="w-full" /></el-form-item>
            <el-form-item label="其他费用（元）"><el-input-number v-model="returnRecordForm.otherFee" :min="0" :precision="2" class="w-full" /></el-form-item>
            <el-form-item label="其他费用备注"><el-input v-model="returnRecordForm.otherFeeRemark" placeholder="其他费用说明" /></el-form-item>
            <el-form-item label="总费用（元）">
              <el-input :model-value="formatMoney(totalReturnFee, false)" disabled />
            </el-form-item>
          </div>
        </div>

        <div class="car-section">
          <div class="car-section__title">车辆状况</div>
          <div class="car-form__grid">
            <el-form-item label="车辆状况" prop="vehicleConditionId">
              <el-select v-model="returnRecordForm.vehicleConditionId" placeholder="请选择车辆状况" class="w-full">
                <el-option v-for="item in car_vehicle_condition" :key="item.value" :label="item.label" :value="Number(item.value)" />
              </el-select>
            </el-form-item>
            <el-form-item label="还车人" prop="returnUserId">
              <el-input :model-value="returnRecordForm.returnUserName" readonly placeholder="请选择" @click="openUserSelector('returnUser')">
                <template #append><el-button icon="Search" @click="openUserSelector('returnUser')" /></template>
              </el-input>
            </el-form-item>
            <el-form-item label="损坏描述" class="car-form__grid-span2">
              <el-input v-model="returnRecordForm.damageDesc" type="textarea" :rows="3" placeholder="请详细描述车辆损坏情况" />
            </el-form-item>
            <el-form-item label="备注" class="car-form__grid-span2">
              <el-input v-model="returnRecordForm.remark" type="textarea" :rows="3" placeholder="其他备注信息" />
            </el-form-item>
          </div>
        </div>
        <div class="car-section">
          <div class="car-section__title">票据上传</div>
          <div class="car-ticket-upload">
            <div class="car-ticket-upload__label">票据照片</div>
            <div>
              <SysFileUpload v-model="returnRecordForm.attachmentFileIds" :limit="1" :file-size="10" business-type="car_return_record" />
              <div class="car-ticket-upload__tip">支持上传过路费、停车费、加油费等相关票据照片</div>
            </div>
          </div>
        </div>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="returnRecordDialog.visible = false">取消</el-button>
          <el-button :loading="returnRecordSubmitting" type="primary" @click="submitReturnRecordForm">提交</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="还车记录详情" v-model="returnRecordDetailDialog.visible" width="980px" append-to-body destroy-on-close>
      <div class="use-apply-detail" v-if="returnRecordDetail">
        <div class="car-detail__section">
          <div class="car-detail__title">基本信息</div>
          <div class="car-detail__grid">
            <div><span>登记编号：</span>{{ returnRecordDetail.id }}</div>
            <div><span>申请编号：</span>{{ returnRecordDetail.applyNo || '-' }}</div>
            <div><span>还车时间：</span>{{ formatDateTime(returnRecordDetail.actualReturnTime) }}</div>
            <div><span>还车人：</span>{{ returnRecordDetail.returnUserName || '-' }}</div>
            <div><span>行驶里程：</span>{{ returnRecordDetail.actualMileage || 0 }} km</div>
            <div><span>车辆状况：</span>{{ getDictLabel(car_vehicle_condition, returnRecordDetail.vehicleConditionId) }}</div>
          </div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">车辆信息</div>
          <div class="car-detail__grid">
            <div><span>车牌号：</span>{{ returnRecordDetail.plateNo || '-' }}</div>
            <div><span>品牌型号：</span>{{ returnRecordDetail.brandModel || '-' }}</div>
            <div><span>车辆类型：</span>{{ getDictLabel(car_vehicle_type, returnRecordDetail.vehicleTypeId) }}</div>
          </div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">驾驶员信息</div>
          <div class="car-detail__grid">
            <div><span>姓名：</span>{{ returnRecordDetail.driverName || '-' }}</div>
            <div><span>联系电话：</span>{{ returnRecordDetail.driverPhone || '-' }}</div>
            <div><span>所属部门：</span>{{ returnRecordDetail.driverDeptName || '-' }}</div>
          </div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">费用明细</div>
          <table class="car-fee-table">
            <tbody>
              <tr><th>费用类型</th><th>金额</th><th>备注</th></tr>
              <tr><td>过路费</td><td>{{ formatMoney(returnRecordDetail.tollFee) }}</td><td></td></tr>
              <tr><td>停车费</td><td>{{ formatMoney(returnRecordDetail.parkingFee) }}</td><td></td></tr>
              <tr><td>维修费用</td><td>{{ formatMoney(returnRecordDetail.maintenanceFee) }}</td><td></td></tr>
              <tr><td>洗车费用</td><td>{{ formatMoney(returnRecordDetail.carWashFee) }}</td><td></td></tr>
              <tr><td>其他费用</td><td>{{ formatMoney(returnRecordDetail.otherFee) }}</td><td>{{ returnRecordDetail.otherFeeRemark || '' }}</td></tr>
            </tbody>
          </table>
          <div class="car-fee-total">总费用：{{ formatMoney(returnRecordDetail.totalFee) }}</div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">损坏描述</div>
          <div class="car-detail__warn">{{ returnRecordDetail.damageDesc || '-' }}</div>
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">票据上传</div>
          <SysFileUpload
            v-model="returnRecordDetail.attachmentFileIds"
            :business-id="returnRecordDetail.id"
            :disabled="true"
            :limit="1"
            :is-show-tip="false"
            business-type="car_return_record"
          />
        </div>
        <div class="car-detail__section">
          <div class="car-detail__title">登记时间</div>
          <div>{{ formatDateTime(returnRecordDetail.createTime) }}</div>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="returnRecordDetailDialog.visible = false">关闭</el-button>
          <el-button type="primary" @click="printReturnRecord(returnRecordDetail)">打印记录</el-button>
        </div>
      </template>
    </el-dialog>

    <UserSelect ref="userSelectRef" :multiple="false" :data="currentUserId" @confirm-call-back="handleUserSelected" />
  </div>
</template>

<script setup name="Vehicle">
import { listVehicle, getVehicle, delVehicle, addVehicle, updateVehicle } from '@/api/app/car/vehicle';
import { listUseApply, getUseApply, addUseApply, updateUseApply } from '@/api/app/car/useApply';
import { listReturnRecord, getReturnRecord, addReturnRecord } from '@/api/app/car/returnRecord';
import { listDept, optionSelect as deptOptionSelect } from '@/api/system/dept';
import { optionSelect as userOptionSelect } from '@/api/system/user';
import { useUserStore } from '@/store/modules/user';
import UserSelect from '@/components/UserSelect/index.vue';
import SysFileUpload from '@/components/SysFileUpload/index.vue';

const { proxy } = getCurrentInstance();
const userStore = useUserStore();
const { car_vehicle_type, car_fuel_type, car_vehicle_status, car_use_apply_status, car_vehicle_condition } = toRefs(
  proxy?.useDict('car_vehicle_type', 'car_fuel_type', 'car_vehicle_status', 'car_use_apply_status', 'car_vehicle_condition')
);

const activeTab = ref('vehicle');

const vehicleList = ref([]);
const vehicleOptions = ref([]);
const useApplyList = ref([]);
const returnRecordList = ref([]);
const deptOptions = ref([]);
const deptMap = ref({});
const userMap = ref({});
const vehicleMap = ref({});

const vehicleLoading = ref(false);
const useApplyLoading = ref(false);
const returnRecordLoading = ref(false);
const vehicleSubmitting = ref(false);
const useApplySubmitting = ref(false);
const returnRecordSubmitting = ref(false);

const vehicleTotal = ref(0);
const useApplyTotal = ref(0);
const returnRecordTotal = ref(0);

const currentUserScene = ref('');
const currentUserId = ref();

const vehicleFormRef = ref();
const useApplyFormRef = ref();
const returnRecordFormRef = ref();
const userSelectRef = ref();

const vehicleDialog = reactive({ visible: false, title: '新增车辆' });
const vehicleDetailDialog = reactive({ visible: false });
const useApplyDialog = reactive({ visible: false });
const useApplyDetailDialog = reactive({ visible: false });
const returnRecordDialog = reactive({ visible: false });
const returnRecordDetailDialog = reactive({ visible: false });

const vehicleDetail = ref();
const useApplyDetail = ref();
const returnRecordDetail = ref();

const vehicleQuery = reactive({
  pageNum: 1,
  pageSize: 10,
  keyword: '',
  vehicleTypeId: undefined
});

const useApplyQuery = reactive({
  pageNum: 1,
  pageSize: 10,
  applicantNameKeyword: ''
});
const useApplyDateRange = ref([]);

const returnRecordQuery = reactive({
  pageNum: 1,
  pageSize: 10,
  keyword: '',
  vehicleConditionId: undefined
});
const returnRecordDateRange = ref([]);

const initVehicleForm = () => ({
  id: undefined,
  plateNo: '',
  brandModel: '',
  vehicleTypeId: undefined,
  fuelTypeId: undefined,
  purchaseDate: undefined,
  seatCount: 1,
  engineNo: '',
  frameNo: '',
  useDeptId: undefined,
  useDeptName: '',
  currentMileage: 0,
  insuranceCompany: '',
  insurancePolicyNo: '',
  insuranceExpireDate: undefined,
  annualInspectionDate: undefined,
  nextAnnualInspectionDate: undefined,
  vehicleStatus: 1,
  remark: '',
  createTime: undefined,
  updateTime: undefined
});
const vehicleForm = reactive(initVehicleForm());

const initUseApplyForm = () => ({
  id: undefined,
  applyNo: '',
  applyVehicleDeptId: undefined,
  applyVehicleDeptName: '',
  applyDate: nowDateTime(),
  useStartTime: undefined,
  useEndTime: undefined,
  applicantUserId: userStore.userId || undefined,
  applicantUserName: userStore.nickname || userStore.userName || '',
  applyDeptLeaderId: undefined,
  applyDeptLeaderName: '',
  branchLeaderId: undefined,
  branchLeaderName: '',
  useReason: '',
  dispatchDeptId: undefined,
  dispatchDeptName: '',
  dispatchApproverUserId: undefined,
  dispatchApproverName: '',
  routeDesc: '',
  plannedMileage: 0,
  vehicleId: undefined,
  plateNo: '',
  brandModel: '',
  vehicleTypeId: undefined,
  driverUserId: undefined,
  driverName: '',
  applyStatus: 3,
  remark: ''
});
const useApplyForm = reactive(initUseApplyForm());
const useApplyDateTimeRange = ref([]);

const initReturnRecordForm = () => ({
  id: undefined,
  applyId: undefined,
  applyNo: '',
  vehicleId: undefined,
  plateNo: '',
  brandModel: '',
  vehicleTypeId: undefined,
  driverUserId: undefined,
  driverName: '',
  actualReturnTime: nowDateTime(),
  actualMileage: undefined,
  tollFee: 0,
  parkingFee: 0,
  maintenanceFee: 0,
  carWashFee: 0,
  otherFee: 0,
  otherFeeRemark: '',
  totalFee: 0,
  vehicleConditionId: undefined,
  returnUserId: undefined,
  returnUserName: '',
  attachmentFileIds: '',
  damageDesc: '',
  remark: ''
});
const returnRecordForm = reactive(initReturnRecordForm());

const vehicleRules = {
  plateNo: [{ required: true, message: '请输入车牌号', trigger: 'blur' }],
  brandModel: [{ required: true, message: '请输入品牌型号', trigger: 'blur' }],
  vehicleTypeId: [{ required: true, message: '请选择车辆类型', trigger: 'change' }],
  purchaseDate: [{ required: true, message: '请选择购买日期', trigger: 'change' }],
  engineNo: [{ required: true, message: '请输入发动机号', trigger: 'blur' }],
  frameNo: [{ required: true, message: '请输入车架号', trigger: 'blur' }],
  insuranceCompany: [{ required: true, message: '请输入保险公司', trigger: 'blur' }],
  insurancePolicyNo: [{ required: true, message: '请输入保险单号', trigger: 'blur' }],
  insuranceExpireDate: [{ required: true, message: '请选择保险到期日期', trigger: 'change' }]
};

const useApplyRules = {
  applyVehicleDeptId: [{ required: true, message: '请选择申请用车单位', trigger: 'change' }],
  applicantUserId: [{ required: true, message: '请选择申请人', trigger: 'change' }],
  useStartTime: [
    { required: true, message: '请选择用车时间', trigger: 'change' },
    {
      validator: (rule, value, callback) => {
        if (!useApplyForm.useStartTime || !useApplyForm.useEndTime) {
          callback(new Error('请选择用车时间'));
        } else {
          callback();
        }
      },
      trigger: 'change'
    }
  ],
  vehicleId: [{ required: true, message: '请选择车辆', trigger: 'change' }],
  driverUserId: [{ required: true, message: '请选择驾驶员', trigger: 'change' }]
};

const returnRecordRules = {
  applyId: [{ required: true, message: '请选择申请', trigger: 'change' }],
  actualReturnTime: [{ required: true, message: '请选择还车时间', trigger: 'change' }],
  actualMileage: [
    { required: true, message: '请输入实际行驶里程', trigger: 'change' },
    {
      validator: (rule, value, callback) => {
        if (value === null || value === undefined || value === '') {
          callback(new Error('请输入实际行驶里程'));
        } else if (Number(value) < 0) {
          callback(new Error('实际行驶里程不能为负数'));
        } else {
          callback();
        }
      },
      trigger: 'blur'
    }
  ],
  vehicleConditionId: [{ required: true, message: '请选择车辆状况', trigger: 'change' }],
  returnUserId: [{ required: true, message: '请选择还车人', trigger: 'change' }]
};

const primaryActionText = computed(() => {
  if (activeTab.value === 'vehicle') return '新增车辆';
  if (activeTab.value === 'useApply') return '出车申请';
  return '新增还车';
});

const availableUseApplyOptions = computed(() => useApplyList.value.filter((item) => Number(item.applyStatus) !== 4 && Number(item.applyStatus) !== 5));

const totalReturnFee = computed(() => {
  return Number(returnRecordForm.tollFee || 0)
    + Number(returnRecordForm.parkingFee || 0)
    + Number(returnRecordForm.maintenanceFee || 0)
    + Number(returnRecordForm.carWashFee || 0)
    + Number(returnRecordForm.otherFee || 0);
});

function nowDateTime() {
  const date = new Date();
  const pad = (v) => String(v).padStart(2, '0');
  return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())} ${pad(date.getHours())}:${pad(date.getMinutes())}:${pad(date.getSeconds())}`;
}

function formatDate(value) {
  return value ? proxy?.parseTime(value, '{y}-{m}-{d}') : '-';
}

function formatDateTime(value) {
  return value ? proxy?.parseTime(value, '{y}-{m}-{d} {h}:{i}:{s}') : '-';
}

function formatRange(start, end) {
  return `${formatDateTime(start)} 至 ${formatDateTime(end)}`;
}

function formatMoney(value, withUnit = true) {
  const amount = Number(value || 0).toFixed(2);
  return withUnit ? `￥${amount}` : amount;
}

function getDictLabel(options, value) {
  return options.value?.find((item) => Number(item.value) === Number(value))?.label || '-';
}

function getVehicleUseYears(row) {
  if (!row?.purchaseDate) return '-';
  const diff = (Date.now() - new Date(row.purchaseDate).getTime()) / (365 * 24 * 3600 * 1000);
  return `${Math.max(diff, 0).toFixed(1)}年`;
}

function getAverageYearMileage(row) {
  if (!row?.purchaseDate) return '0.0';
  const years = Math.max((Date.now() - new Date(row.purchaseDate).getTime()) / (365 * 24 * 3600 * 1000), 1);
  return (Number(row.currentMileage || 0) / years).toFixed(1);
}

function getVehicleMaintenanceStatus(row) {
  return Number(row?.vehicleStatus) === 3 ? '维修中' : '-';
}

async function loadDeptOptions() {
  const res = await listDept();
  const rows = res.data || res.rows || [];
  deptOptions.value = rows;
  const map = {};
  rows.forEach((item) => {
    map[Number(item.deptId || item.id)] = item.deptName;
  });
  deptMap.value = map;
}

async function loadUserMap(ids = []) {
  const distinct = [...new Set(ids.filter(Boolean))];
  if (!distinct.length) return;
  const res = await userOptionSelect(distinct);
  (res.data || []).forEach((item) => {
    userMap.value[Number(item.userId)] = item;
  });
}

function enrichVehicleRows(rows = []) {
  rows.forEach((row) => {
    row.useDeptName = deptMap.value[Number(row.useDeptId)] || '-';
  });
  return rows;
}

async function enrichUseApplyRows(rows = []) {
  const userIds = rows.flatMap((row) => [row.applicantUserId, row.applyDeptLeaderId, row.branchLeaderId, row.dispatchApproverUserId, row.driverUserId]);
  const deptIds = rows.flatMap((row) => [row.applyVehicleDeptId, row.dispatchDeptId]);
  const vehicleIds = rows.map((row) => row.vehicleId);
  await loadUserMap(userIds);
  if (deptIds.filter(Boolean).length) {
    const res = await deptOptionSelect([...new Set(deptIds.filter(Boolean))]);
    (res.data || []).forEach((item) => {
      deptMap.value[Number(item.deptId || item.id)] = item.deptName;
    });
  }
  if (vehicleIds.filter(Boolean).length) {
    const res = await listVehicle({ pageNum: 1, pageSize: 1000 });
    vehicleOptions.value = res.rows || [];
    vehicleOptions.value.forEach((item) => {
      vehicleMap.value[Number(item.id)] = item;
    });
  }
  rows.forEach((row) => {
    row.applicantUserName = userMap.value[Number(row.applicantUserId)]?.nickName || userMap.value[Number(row.applicantUserId)]?.userName || '-';
    row.applyDeptLeaderName = userMap.value[Number(row.applyDeptLeaderId)]?.nickName || userMap.value[Number(row.applyDeptLeaderId)]?.userName || '-';
    row.branchLeaderName = userMap.value[Number(row.branchLeaderId)]?.nickName || userMap.value[Number(row.branchLeaderId)]?.userName || '-';
    row.dispatchApproverName = userMap.value[Number(row.dispatchApproverUserId)]?.nickName || userMap.value[Number(row.dispatchApproverUserId)]?.userName || '-';
    row.driverName = userMap.value[Number(row.driverUserId)]?.nickName || userMap.value[Number(row.driverUserId)]?.userName || '-';
    row.applyVehicleDeptName = deptMap.value[Number(row.applyVehicleDeptId)] || '-';
    row.dispatchDeptName = deptMap.value[Number(row.dispatchDeptId)] || '-';
    const vehicle = vehicleMap.value[Number(row.vehicleId)];
    row.plateNo = vehicle?.plateNo || '-';
    row.brandModel = vehicle?.brandModel || '-';
    row.vehicleTypeId = vehicle?.vehicleTypeId;
  });
  return rows;
}

async function enrichReturnRecordRows(rows = []) {
  const applyIds = rows.map((row) => row.applyId).filter(Boolean);
  const userIds = rows.flatMap((row) => [row.driverUserId, row.returnUserId]);
  await loadUserMap(userIds);
  const applyMap = {};
  if (applyIds.length) {
    const res = await listUseApply({ pageNum: 1, pageSize: 1000 });
    (res.rows || []).forEach((item) => {
      applyMap[Number(item.id)] = item;
    });
  }
  const vehicleRes = await listVehicle({ pageNum: 1, pageSize: 1000 });
  vehicleOptions.value = vehicleRes.rows || [];
  vehicleOptions.value.forEach((item) => {
    vehicleMap.value[Number(item.id)] = item;
  });

  rows.forEach((row) => {
    const vehicle = vehicleMap.value[Number(row.vehicleId)];
    const apply = applyMap[Number(row.applyId)];
    row.returnUserName = userMap.value[Number(row.returnUserId)]?.nickName || userMap.value[Number(row.returnUserId)]?.userName || '-';
    row.driverName = userMap.value[Number(row.driverUserId)]?.nickName || userMap.value[Number(row.driverUserId)]?.userName || '-';
    row.driverPhone = userMap.value[Number(row.driverUserId)]?.phonenumber || '-';
    row.driverDeptName = userMap.value[Number(row.driverUserId)]?.deptName || '-';
    row.plateNo = vehicle?.plateNo || '-';
    row.brandModel = vehicle?.brandModel || '-';
    row.vehicleTypeId = vehicle?.vehicleTypeId;
    row.applyNo = row.applyNo || apply?.applyNo || '-';
  });
  return rows;
}

async function loadVehicles() {
  vehicleLoading.value = true;
  try {
    const res = await listVehicle({
      pageNum: vehicleQuery.pageNum,
      pageSize: vehicleQuery.pageSize,
      plateNo: vehicleQuery.keyword,
      brandModel: vehicleQuery.keyword,
      vehicleTypeId: vehicleQuery.vehicleTypeId
    });
    vehicleList.value = enrichVehicleRows(res.rows || []);
    vehicleOptions.value = res.rows || [];
    vehicleTotal.value = res.total || 0;
  } finally {
    vehicleLoading.value = false;
  }
}

async function loadUseApplies() {
  useApplyLoading.value = true;
  try {
    const query = {
      pageNum: useApplyQuery.pageNum,
      pageSize: useApplyQuery.pageSize,
      params: {}
    };
    if (useApplyDateRange.value?.length === 2) {
      query.params.beginCreateTime = useApplyDateRange.value[0];
      query.params.endCreateTime = useApplyDateRange.value[1];
    }
    const res = await listUseApply(query);
    useApplyList.value = await enrichUseApplyRows((res.rows || []).filter((row) => {
      if (!useApplyQuery.applicantNameKeyword) return true;
      return (row.applicantUserName || '').includes(useApplyQuery.applicantNameKeyword);
    }));
    useApplyTotal.value = res.total || useApplyList.value.length;
  } finally {
    useApplyLoading.value = false;
  }
}

async function loadReturnRecords() {
  returnRecordLoading.value = true;
  try {
    const query = {
      pageNum: returnRecordQuery.pageNum,
      pageSize: returnRecordQuery.pageSize,
      vehicleConditionId: returnRecordQuery.vehicleConditionId,
      params: {}
    };
    if (returnRecordDateRange.value?.length === 2) {
      query.params.beginActualReturnTime = returnRecordDateRange.value[0];
      query.params.endActualReturnTime = returnRecordDateRange.value[1];
    }
    const res = await listReturnRecord(query);
    let rows = await enrichReturnRecordRows(res.rows || []);
    if (returnRecordQuery.keyword) {
      rows = rows.filter((row) => String(row.applyNo || '').includes(returnRecordQuery.keyword) || String(row.returnUserName || '').includes(returnRecordQuery.keyword));
    }
    returnRecordList.value = rows;
    returnRecordTotal.value = res.total || rows.length;
  } finally {
    returnRecordLoading.value = false;
  }
}

async function loadActiveTabData() {
  if (activeTab.value === 'vehicle') return loadVehicles();
  if (activeTab.value === 'useApply') return loadUseApplies();
  return loadReturnRecords();
}

function handleTabChange() {
  loadActiveTabData();
}

function handlePrimaryAction() {
  if (activeTab.value === 'vehicle') {
    openVehicleDialog();
    return;
  }
  if (activeTab.value === 'useApply') {
    openUseApplyDialog();
    return;
  }
  openReturnRecordDialog();
}

function handleExportCurrent() {
  if (activeTab.value === 'vehicle') {
    proxy?.download('car/vehicle/export', {}, `vehicle_${Date.now()}.xlsx`);
    return;
  }
  if (activeTab.value === 'useApply') {
    proxy?.download('car/useApply/export', {}, `useApply_${Date.now()}.xlsx`);
    return;
  }
  proxy?.download('car/returnRecord/export', {}, `returnRecord_${Date.now()}.xlsx`);
}

function resetVehicleForm() {
  Object.assign(vehicleForm, initVehicleForm());
}

function openVehicleDialog(row) {
  resetVehicleForm();
  if (row) {
    Object.assign(vehicleForm, row);
    vehicleDialog.title = '编辑车辆';
  } else {
    vehicleDialog.title = '新增车辆';
  }
  vehicleDialog.visible = true;
}

async function submitVehicleForm() {
  vehicleFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    vehicleSubmitting.value = true;
    try {
      const payload = { ...vehicleForm };
      if (payload.id) {
        await updateVehicle(payload);
      } else {
        await addVehicle(payload);
      }
      proxy?.$modal.msgSuccess('操作成功');
      vehicleDialog.visible = false;
      await loadVehicles();
    } finally {
      vehicleSubmitting.value = false;
    }
  });
}

async function openVehicleDetail(row) {
  const res = await getVehicle(row.id);
  const detail = { ...row, ...(res.data || {}) };
  detail.useDeptName = deptMap.value[Number(detail.useDeptId)] || '-';
  vehicleDetail.value = detail;
  vehicleDetailDialog.visible = true;
}

async function deleteVehicle(row) {
  await proxy?.$modal.confirm(`是否确认删除车辆“${row.plateNo}”？`);
  await delVehicle(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await loadVehicles();
}

function resetUseApplyForm() {
  Object.assign(useApplyForm, initUseApplyForm());
  useApplyDateTimeRange.value = [];
}

function openUseApplyDialog() {
  resetUseApplyForm();
  useApplyDialog.visible = true;
}

function handleUseApplyVehicleChange(vehicleId) {
  const vehicle = vehicleMap.value[Number(vehicleId)] || vehicleOptions.value.find((item) => Number(item.id) === Number(vehicleId));
  useApplyForm.plateNo = vehicle?.plateNo || '';
  useApplyForm.brandModel = vehicle?.brandModel || '';
  useApplyForm.vehicleTypeId = vehicle?.vehicleTypeId;
}

async function submitUseApplyForm() {
  syncUseApplyTimeRange();
  useApplyFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    useApplySubmitting.value = true;
    try {
      const payload = {
        ...useApplyForm,
        applyNo: useApplyForm.applyNo || `${new Date().getFullYear()}${String(Date.now()).slice(-8)}`,
        applyStatus: 3
      };
      await addUseApply(payload);
      proxy?.$modal.msgSuccess('申请成功');
      useApplyDialog.visible = false;
      await Promise.all([loadUseApplies(), loadVehicles()]);
    } finally {
      useApplySubmitting.value = false;
    }
  });
}

function syncUseApplyTimeRange() {
  if (useApplyDateTimeRange.value?.length === 2) {
    useApplyForm.useStartTime = useApplyDateTimeRange.value[0];
    useApplyForm.useEndTime = useApplyDateTimeRange.value[1];
  } else {
    useApplyForm.useStartTime = undefined;
    useApplyForm.useEndTime = undefined;
  }
}

async function openUseApplyDetail(row) {
  const res = await getUseApply(row.id);
  const [detail] = await enrichUseApplyRows([{ ...row, ...(res.data || {}) }]);
  useApplyDetail.value = detail;
  useApplyDetailDialog.visible = true;
}

function resetReturnRecordForm() {
  Object.assign(returnRecordForm, initReturnRecordForm());
}

function openReturnRecordDialog() {
  resetReturnRecordForm();
  returnRecordDialog.visible = true;
}

function handleReturnApplyChange(applyId) {
  const apply = useApplyList.value.find((item) => Number(item.id) === Number(applyId));
  if (!apply) return;
  returnRecordForm.applyId = apply.id;
  returnRecordForm.applyNo = apply.applyNo;
  returnRecordForm.vehicleId = apply.vehicleId;
  returnRecordForm.plateNo = apply.plateNo;
  returnRecordForm.brandModel = apply.brandModel;
  returnRecordForm.vehicleTypeId = apply.vehicleTypeId;
  returnRecordForm.driverUserId = apply.driverUserId;
  returnRecordForm.driverName = apply.driverName;
}

async function submitReturnRecordForm() {
  returnRecordFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    returnRecordSubmitting.value = true;
    try {
      const payload = {
        ...returnRecordForm,
        totalFee: totalReturnFee.value
      };
      await addReturnRecord(payload);
      proxy?.$modal.msgSuccess('提交成功');
      returnRecordDialog.visible = false;
      await Promise.all([loadReturnRecords(), loadUseApplies(), loadVehicles()]);
    } finally {
      returnRecordSubmitting.value = false;
    }
  });
}

async function openReturnRecordDetail(row) {
  const res = await getReturnRecord(row.id);
  const [detail] = await enrichReturnRecordRows([{ ...row, ...(res.data || {}) }]);
  returnRecordDetail.value = detail;
  returnRecordDetailDialog.visible = true;
}

function openUserSelector(scene) {
  currentUserScene.value = scene;
  if (scene === 'applicantUser') currentUserId.value = useApplyForm.applicantUserId;
  if (scene === 'applyDeptLeader') currentUserId.value = useApplyForm.applyDeptLeaderId;
  if (scene === 'branchLeader') currentUserId.value = useApplyForm.branchLeaderId;
  if (scene === 'dispatchApprover') currentUserId.value = useApplyForm.dispatchApproverUserId;
  if (scene === 'driverUser') currentUserId.value = useApplyForm.driverUserId;
  if (scene === 'returnUser') currentUserId.value = returnRecordForm.returnUserId;
  userSelectRef.value?.open?.();
}

function handleUserSelected(users) {
  const user = Array.isArray(users) ? users[0] : undefined;
  if (!user) return;
  if (currentUserScene.value === 'applicantUser') {
    useApplyForm.applicantUserId = user.userId;
    useApplyForm.applicantUserName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'applyDeptLeader') {
    useApplyForm.applyDeptLeaderId = user.userId;
    useApplyForm.applyDeptLeaderName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'branchLeader') {
    useApplyForm.branchLeaderId = user.userId;
    useApplyForm.branchLeaderName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'dispatchApprover') {
    useApplyForm.dispatchApproverUserId = user.userId;
    useApplyForm.dispatchApproverName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'driverUser') {
    useApplyForm.driverUserId = user.userId;
    useApplyForm.driverName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'returnUser') {
    returnRecordForm.returnUserId = user.userId;
    returnRecordForm.returnUserName = user.nickName || user.userName;
  }
}

function buildDispatchSheetHtml(row) {
  return `<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>派车单</title><style>
body{font-family:Arial,"Microsoft YaHei";padding:20px;color:#111}
h1{text-align:center;letter-spacing:8px;margin-bottom:0}
.sub{text-align:center;margin:6px 0 18px}
table{width:100%;border-collapse:collapse}
td,th{border:1px solid #111;padding:10px;vertical-align:top}
.sign td{height:70px}
.foot{text-align:center;color:#666;margin-top:18px}
</style></head><body>
<h1>派车单</h1>
<div class="sub">申请编号：${row.applyNo || ''}</div>
<table>
<tr><th>申请用车单位：</th><td>${row.applyVehicleDeptName || ''}</td><th>申请日期：</th><td>${formatDateTime(row.applyDate)}</td></tr>
<tr><th>用车时间：</th><td colspan="3">${formatRange(row.useStartTime, row.useEndTime)}</td></tr>
<tr><th>申请人：</th><td>${row.applicantUserName || ''}</td><th>申请单位负责人：</th><td>${row.applyDeptLeaderName || ''}</td></tr>
<tr><th>分管队领导：</th><td>${row.branchLeaderName || ''}</td><th>派车部门负责人：</th><td>${row.dispatchApproverName || ''}</td></tr>
<tr><th>用车事由：</th><td colspan="3">${row.useReason || ''}</td></tr>
<tr><th>派车部门（实体）：</th><td>${row.dispatchDeptName || ''}</td><th>行驶公里数：</th><td>${row.plannedMileage || 0} 公里</td></tr>
<tr><th>起止及途经地点：</th><td colspan="3">${row.routeDesc || ''}</td></tr>
<tr><th>车牌号：</th><td>${row.plateNo || ''}</td><th>驾驶员：</th><td>${row.driverName || ''}</td></tr>
<tr class="sign"><th>申请人签字</th><th>申请单位负责人签字</th><th>分管队领导签字</th><th>派车部门负责人签字</th></tr>
<tr class="sign"><th>驾驶员签字</th><th>日期</th><td colspan="2"></td></tr>
</table>
<div class="foot">生成时间：${formatDateTime(nowDateTime())}</div>
</body></html>`;
}

function downloadDispatchSheet(row) {
  proxy?.$download.get(`/car/useApply/dispatchSheet/${row.id}`, `dispatchSheet_${row.applyNo || row.id}.docx`);
}

function printReturnRecord(row) {
  proxy?.$download.get(`/car/returnRecord/print/${row.id}`, `returnRecord_${row.applyNo || row.id}.docx`);
}

onMounted(async () => {
  await Promise.all([loadDeptOptions(), loadVehicles(), loadUseApplies(), loadReturnRecords()]);
});
</script>

<style scoped>
.car-page__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}

.car-page__title {
  font-size: 16px;
  font-weight: 600;
  color: #0f172a;
}

.car-page__subtitle {
  margin-top: 4px;
  font-size: 12px;
  color: #94a3b8;
}

.car-page__actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.car-form__grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 0 20px;
}

.car-form__grid-span2 {
  grid-column: 1 / -1;
}

.car-section {
  margin-top: 8px;
  padding-top: 12px;
  border-top: 1px solid #e5e7eb;
}

.car-section__title,
.car-detail__title {
  font-size: 14px;
  font-weight: 600;
  color: #0b61a4;
  margin-bottom: 14px;
}

.car-detail__section {
  margin-bottom: 18px;
  padding-bottom: 12px;
  border-bottom: 1px solid #e5e7eb;
}

.car-detail__grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 14px 20px;
}

.car-detail__grid span:first-child {
  color: #475569;
  font-weight: 600;
}

.car-detail__stats {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 16px;
}

.car-detail__stat {
  padding: 20px;
  text-align: center;
  border: 1px solid #dbe3ef;
  border-radius: 10px;
  background: #f8fbff;
}

.car-detail__stat strong {
  display: block;
  font-size: 18px;
  color: #0f172a;
  margin-bottom: 8px;
}

.car-detail__stat span {
  color: #64748b;
  font-size: 12px;
}

.car-fee-table {
  width: 100%;
  border-collapse: collapse;
}

.car-fee-table th,
.car-fee-table td {
  border: 1px solid #dbe3ef;
  padding: 10px;
}

.car-fee-total {
  margin-top: 12px;
  text-align: right;
  font-size: 18px;
  font-weight: 700;
  color: #0b61a4;
}

.car-detail__warn {
  padding: 14px;
  background: #fff7ed;
  border: 1px solid #fed7aa;
  border-radius: 6px;
  color: #0b61a4;
}

.car-ticket-upload {
  display: flex;
  align-items: flex-start;
  gap: 18px;
}

.car-ticket-upload__label {
  width: 80px;
  padding-top: 6px;
  color: #334155;
  line-height: 32px;
}

.car-ticket-upload__tip {
  margin-top: 10px;
  color: #6b7280;
  line-height: 1.6;
}

@media (max-width: 900px) {
  .car-form__grid,
  .car-detail__grid,
  .car-detail__stats {
    grid-template-columns: 1fr;
  }

  .car-ticket-upload {
    flex-direction: column;
    gap: 8px;
  }

  .car-ticket-upload__label {
    width: auto;
    padding-top: 0;
    line-height: 1.5;
  }
}
</style>
