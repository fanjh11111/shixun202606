package com.jxunicom.channel.service;

import com.jxunicom.channel.domain.AssistantKnowledge;
import com.jxunicom.channel.domain.BusinessRecord;
import com.jxunicom.channel.domain.BusinessType;
import com.jxunicom.channel.domain.Campus;
import com.jxunicom.channel.domain.ChannelMember;
import com.jxunicom.channel.domain.CommissionDetail;
import com.jxunicom.channel.domain.CommissionRule;
import com.jxunicom.channel.domain.OperationLog;
import com.jxunicom.channel.domain.Organization;
import com.jxunicom.channel.domain.RelationAdjustRequest;
import com.jxunicom.channel.domain.YouthClub;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DemoDataService {
    private final AtomicLong idGenerator = new AtomicLong(100);
    private final List<Organization> organizations = new ArrayList<Organization>();
    private final List<Campus> campuses = new ArrayList<Campus>();
    private final List<YouthClub> clubs = new ArrayList<YouthClub>();
    private final List<ChannelMember> members = new ArrayList<ChannelMember>();
    private final List<BusinessType> businessTypes = new ArrayList<BusinessType>();
    private final List<BusinessRecord> businessRecords = new ArrayList<BusinessRecord>();
    private final List<CommissionRule> commissionRules = new ArrayList<CommissionRule>();
    private final List<CommissionDetail> commissionDetails = new ArrayList<CommissionDetail>();
    private final List<AssistantKnowledge> assistantKnowledge = new ArrayList<AssistantKnowledge>();
    private final List<OperationLog> operationLogs = new ArrayList<OperationLog>();

    @PostConstruct
    public void init() {
        organizations.add(new Organization(1L, "江西联通省分公司", "province", 0L, "省分管理员", "13800000001", "enabled"));
        organizations.add(new Organization(2L, "南昌市分公司", "city", 1L, "刘经理", "13800000002", "enabled"));

        campuses.add(new Campus(1L, "江西财经大学", 2L, "南昌市分公司", 10L, "刘经理", "江西省南昌市昌北经济技术开发区", "enabled"));
        campuses.add(new Campus(2L, "南昌大学", 2L, "南昌市分公司", 11L, "陈经理", "江西省南昌市红谷滩区", "enabled"));

        clubs.add(new YouthClub(1L, "江西财经大学青创社", 1L, "江西财经大学", "王社长", 32, "enabled"));
        clubs.add(new YouthClub(2L, "南昌大学青创社", 2L, "南昌大学", "李社长", 24, "enabled"));

        members.add(new ChannelMember(1L, "王社长", "社长", "江西财经大学", "刘经理", "13900000001", "启用"));
        members.add(new ChannelMember(2L, "张队长", "队长", "江西财经大学", "王社长", "13900000002", "启用"));
        members.add(new ChannelMember(3L, "赵队员", "队员", "江西财经大学", "张队长", "13900000003", "启用"));

        businessTypes.add(new BusinessType(1L, "broadband", "宽带", "200.00", "enabled", "校园宽带新装"));
        businessTypes.add(new BusinessType(2L, "mobile_card", "移网电话卡", "80.00", "enabled", "校园号卡办理"));
        businessTypes.add(new BusinessType(3L, "secondary", "二卡", "50.00", "enabled", "存量用户加办"));

        businessRecords.add(new BusinessRecord(1L, "YW20260615001", "测试客户A", "宽带", "赵队员", "2026-06-15 09:30", "待审核"));
        BusinessRecord approved = new BusinessRecord(2L, "YW20260615002", "测试客户B", "移网电话卡", "赵队员", "2026-06-15 10:10", "已通过");
        approved.setAuditTime("2026-06-15 11:00");
        businessRecords.add(approved);

        commissionRules.add(new CommissionRule(1L, "宽带", "200.00", "10%", "5%", "2026-06-01 至 2026-12-31", "启用"));
        commissionRules.add(new CommissionRule(2L, "移网电话卡", "80.00", "8%", "4%", "2026-06-01 至 2026-12-31", "启用"));

        commissionDetails.add(new CommissionDetail(1L, "YW20260615002", "赵队员", "本人佣金", "80.00", "100%", "80.00", "待结算"));
        commissionDetails.add(new CommissionDetail(2L, "YW20260615002", "张队长", "队长分成", "80.00", "8%", "6.40", "待结算"));

        assistantKnowledge.add(new AssistantKnowledge(1L, "佣金规则说明", "业务规则", "业务审核通过后，系统根据业务类型和上下级关系生成本人佣金、队长分成和社长分成。", "enabled", "2026-06-15 10:00:00"));
        assistantKnowledge.add(new AssistantKnowledge(2L, "成员层级调整", "操作指引", "调整成员上级关系时，需要填写调整原因，历史业务和历史佣金保持原记录。", "enabled", "2026-06-15 10:05:00"));

        operationLogs.add(new OperationLog(1L, "登录", "LOGIN", "admin", "2026-06-15 09:00:00", "省分管理员登录系统"));
        operationLogs.add(new OperationLog(2L, "业务审核", "AUDIT", "刘经理", "2026-06-15 11:00:00", "审核通过业务 YW20260615002"));
    }

    public List<Organization> listOrganizations() {
        return organizations;
    }

    public Organization getOrganization(Long id) {
        return findById(organizations, id, "组织机构不存在");
    }

    public Organization saveOrganization(Organization organization) {
        return save(organizations, organization);
    }

    public void removeOrganization(Long id) {
        remove(organizations, id, "组织机构不存在");
    }

    public List<Campus> listCampuses() {
        return campuses;
    }

    public Campus getCampus(Long id) {
        return findById(campuses, id, "校园不存在");
    }

    public Campus saveCampus(Campus campus) {
        return save(campuses, campus);
    }

    public void removeCampus(Long id) {
        remove(campuses, id, "校园不存在");
    }

    public List<YouthClub> listClubs() {
        return clubs;
    }

    public YouthClub getClub(Long id) {
        return findById(clubs, id, "青创社不存在");
    }

    public YouthClub saveClub(YouthClub club) {
        return save(clubs, club);
    }

    public void removeClub(Long id) {
        remove(clubs, id, "青创社不存在");
    }

    public List<ChannelMember> listMembers() {
        return members;
    }

    public ChannelMember getMember(Long id) {
        return findById(members, id, "成员不存在");
    }

    public ChannelMember saveMember(ChannelMember member) {
        return save(members, member);
    }

    public void removeMember(Long id) {
        remove(members, id, "成员不存在");
    }

    public ChannelMember changeMemberStatus(ChannelMember request) {
        ChannelMember member = getMember(request.getId());
        member.setStatus(request.getStatus());
        addLog("成员管理", "STATUS", "admin", "修改成员状态：" + member.getName() + " -> " + request.getStatus());
        return member;
    }

    public Map<String, Object> adjustRelation(RelationAdjustRequest request) {
        if (request.getMemberUserId() != null && request.getMemberUserId().equals(request.getAfterParentUserId())) {
            throw new IllegalArgumentException("成员不能成为自己的上级");
        }
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("memberUserId", request.getMemberUserId());
        data.put("beforeParentUserId", request.getBeforeParentUserId());
        data.put("afterParentUserId", request.getAfterParentUserId());
        data.put("reason", request.getReason());
        data.put("adjustTime", now());
        addLog("层级关系", "ADJUST", "admin", "调整成员层级：" + request.getReason());
        return data;
    }

    public List<BusinessType> listBusinessTypes() {
        return businessTypes;
    }

    public BusinessType saveBusinessType(BusinessType businessType) {
        return save(businessTypes, businessType);
    }

    public void removeBusinessType(Long id) {
        remove(businessTypes, id, "业务类型不存在");
    }

    public List<BusinessRecord> listBusinessRecords() {
        return businessRecords;
    }

    public BusinessRecord getBusinessRecord(Long id) {
        return findById(businessRecords, id, "业务记录不存在");
    }

    public BusinessRecord addBusinessRecord(BusinessRecord record) {
        record.setId(idGenerator.incrementAndGet());
        if (isBlank(record.getRecordNo())) {
            record.setRecordNo("YW" + System.currentTimeMillis());
        }
        if (isBlank(record.getSubmitTime())) {
            record.setSubmitTime(now());
        }
        record.setAuditStatus("待审核");
        record.setAuditor("刘经理");
        record.setAuditTime("-");
        businessRecords.add(0, record);
        addLog("业务登记", "CREATE", record.getDeveloper(), "提交业务：" + record.getRecordNo());
        return record;
    }

    public BusinessRecord updateBusinessRecord(BusinessRecord record) {
        BusinessRecord current = getBusinessRecord(record.getId());
        if (!"待审核".equals(current.getAuditStatus())) {
            throw new IllegalArgumentException("只有待审核业务可以修改");
        }
        copyBusinessRecord(record, current);
        addLog("业务登记", "UPDATE", "admin", "修改业务：" + current.getRecordNo());
        return current;
    }

    public BusinessRecord voidBusinessRecord(Long id) {
        BusinessRecord record = getBusinessRecord(id);
        record.setAuditStatus("已作废");
        record.setAuditTime(now());
        addLog("业务登记", "VOID", "admin", "作废业务：" + record.getRecordNo());
        return record;
    }

    public BusinessRecord auditBusiness(Long id, String auditStatus) {
        BusinessRecord record = getBusinessRecord(id);
        record.setAuditStatus(auditStatus);
        record.setAuditTime(now());
        if ("已通过".equals(auditStatus)) {
            generateCommission(record);
        }
        addLog("业务审核", "AUDIT", "刘经理", "审核业务：" + record.getRecordNo() + " -> " + auditStatus);
        return record;
    }

    public List<CommissionRule> listCommissionRules() {
        return commissionRules;
    }

    public CommissionRule saveCommissionRule(CommissionRule rule) {
        return save(commissionRules, rule);
    }

    public List<CommissionDetail> listCommissionDetails() {
        return commissionDetails;
    }

    public List<CommissionDetail> calculateCommission(Long recordId) {
        BusinessRecord record = getBusinessRecord(recordId);
        generateCommission(record);
        return commissionDetails;
    }

    public List<AssistantKnowledge> listAssistantKnowledge() {
        return assistantKnowledge;
    }

    public AssistantKnowledge saveAssistantKnowledge(AssistantKnowledge knowledge) {
        knowledge.setUpdateTime(now());
        return save(assistantKnowledge, knowledge);
    }

    public Map<String, Object> askAssistant(String question) {
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("question", question);
        data.put("answer", "当前为后端基础框架演示回答：可先完成组织、成员、业务登记、审核、佣金统计等流程联调，后续再接入真实 AI 服务。");
        data.put("references", assistantKnowledge);
        return data;
    }

    public List<OperationLog> listOperationLogs() {
        return operationLogs;
    }

    public Map<String, Object> overview() {
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("organizationCount", organizations.size());
        data.put("campusCount", campuses.size());
        data.put("clubCount", clubs.size());
        data.put("memberCount", members.size());
        data.put("businessCount", businessRecords.size());
        data.put("pendingAuditCount", countPendingAudit());
        data.put("commissionAmount", "￥42,860");
        return data;
    }

    public List<Map<String, Object>> businessTrend() {
        List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
        rows.add(statRow("2026-06-10", 12, 9));
        rows.add(statRow("2026-06-11", 18, 14));
        rows.add(statRow("2026-06-12", 16, 13));
        rows.add(statRow("2026-06-13", 22, 18));
        rows.add(statRow("2026-06-14", 27, 23));
        rows.add(statRow("2026-06-15", businessRecords.size(), countApproved()));
        return rows;
    }

    public List<Map<String, Object>> campusRanking() {
        List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
        rows.add(rankRow("江西财经大学", 86, "￥18,600"));
        rows.add(rankRow("南昌大学", 64, "￥12,300"));
        rows.add(rankRow("江西师范大学", 42, "￥8,900"));
        return rows;
    }

    public List<Map<String, Object>> commissionCompare() {
        List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
        rows.add(compareRow("宽带", "￥21,000", "49%"));
        rows.add(compareRow("移网电话卡", "￥15,360", "36%"));
        rows.add(compareRow("二卡", "￥6,500", "15%"));
        return rows;
    }

    private long countPendingAudit() {
        long count = 0;
        for (BusinessRecord record : businessRecords) {
            if ("待审核".equals(record.getAuditStatus())) {
                count++;
            }
        }
        return count;
    }

    private long countApproved() {
        long count = 0;
        for (BusinessRecord record : businessRecords) {
            if ("已通过".equals(record.getAuditStatus())) {
                count++;
            }
        }
        return count;
    }

    private void generateCommission(BusinessRecord record) {
        for (CommissionDetail detail : commissionDetails) {
            if (record.getRecordNo().equals(detail.getRecordNo())) {
                return;
            }
        }
        CommissionRule rule = findRule(record.getBusinessType());
        String baseAmount = rule == null ? "80.00" : rule.getBaseAmount();
        String leaderRate = rule == null ? "8%" : rule.getLeaderRate();
        String presidentRate = rule == null ? "4%" : rule.getPresidentRate();
        commissionDetails.add(0, new CommissionDetail(idGenerator.incrementAndGet(), record.getRecordNo(), record.getDeveloper(), "本人佣金", baseAmount, "100%", baseAmount, "待结算"));
        commissionDetails.add(1, new CommissionDetail(idGenerator.incrementAndGet(), record.getRecordNo(), "张队长", "队长分成", baseAmount, leaderRate, calculateAmount(baseAmount, leaderRate), "待结算"));
        commissionDetails.add(2, new CommissionDetail(idGenerator.incrementAndGet(), record.getRecordNo(), "王社长", "社长分成", baseAmount, presidentRate, calculateAmount(baseAmount, presidentRate), "待结算"));
    }

    private CommissionRule findRule(String businessType) {
        for (CommissionRule rule : commissionRules) {
            if (rule.getBusinessType().equals(businessType)) {
                return rule;
            }
        }
        return null;
    }

    private String calculateAmount(String baseAmount, String rate) {
        BigDecimal base = new BigDecimal(baseAmount);
        BigDecimal percent = new BigDecimal(rate.replace("%", "")).divide(new BigDecimal("100"));
        return base.multiply(percent).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
    }

    private <T> T save(List<T> list, T entity) {
        Long id = getId(entity);
        if (id == null) {
            setId(entity, idGenerator.incrementAndGet());
            list.add(0, entity);
            return entity;
        }
        for (int i = 0; i < list.size(); i++) {
            if (id.equals(getId(list.get(i)))) {
                list.set(i, entity);
                return entity;
            }
        }
        list.add(0, entity);
        return entity;
    }

    private <T> T findById(List<T> list, Long id, String message) {
        for (T item : list) {
            if (id != null && id.equals(getId(item))) {
                return item;
            }
        }
        throw new IllegalArgumentException(message);
    }

    private <T> void remove(List<T> list, Long id, String message) {
        Iterator<T> iterator = list.iterator();
        while (iterator.hasNext()) {
            T item = iterator.next();
            if (id != null && id.equals(getId(item))) {
                iterator.remove();
                return;
            }
        }
        throw new IllegalArgumentException(message);
    }

    private Long getId(Object entity) {
        try {
            Method method = entity.getClass().getMethod("getId");
            return (Long) method.invoke(entity);
        } catch (Exception e) {
            throw new IllegalArgumentException("实体缺少 getId 方法");
        }
    }

    private void setId(Object entity, Long id) {
        try {
            Method method = entity.getClass().getMethod("setId", Long.class);
            method.invoke(entity, id);
        } catch (Exception e) {
            throw new IllegalArgumentException("实体缺少 setId 方法");
        }
    }

    private void copyBusinessRecord(BusinessRecord source, BusinessRecord target) {
        if (!isBlank(source.getCustomerName())) {
            target.setCustomerName(source.getCustomerName());
        }
        if (!isBlank(source.getBusinessType())) {
            target.setBusinessType(source.getBusinessType());
        }
        if (!isBlank(source.getDeveloper())) {
            target.setDeveloper(source.getDeveloper());
        }
    }

    private void addLog(String moduleName, String operationType, String operator, String content) {
        operationLogs.add(0, new OperationLog(idGenerator.incrementAndGet(), moduleName, operationType, operator, now(), content));
    }

    private Map<String, Object> statRow(String date, Object submitCount, Object approvedCount) {
        Map<String, Object> row = new HashMap<String, Object>();
        row.put("date", date);
        row.put("submitCount", submitCount);
        row.put("approvedCount", approvedCount);
        return row;
    }

    private Map<String, Object> rankRow(String campusName, Object businessCount, Object commissionAmount) {
        Map<String, Object> row = new HashMap<String, Object>();
        row.put("campusName", campusName);
        row.put("businessCount", businessCount);
        row.put("commissionAmount", commissionAmount);
        return row;
    }

    private Map<String, Object> compareRow(String businessType, Object amount, Object ratio) {
        Map<String, Object> row = new HashMap<String, Object>();
        row.put("businessType", businessType);
        row.put("amount", amount);
        row.put("ratio", ratio);
        return row;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().length() == 0;
    }

    private String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
