package com.haier.voice.mbg.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FaqProgramInfoExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public FaqProgramInfoExample() {
        oredCriteria = new ArrayList<>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andIdIsNull() {
            addCriterion("id is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("id is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Integer value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Integer value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Integer value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Integer value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Integer value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Integer> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Integer> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Integer value1, Integer value2) {
            addCriterion("id between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Integer value1, Integer value2) {
            addCriterion("id not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andNameIsNull() {
            addCriterion("name is null");
            return (Criteria) this;
        }

        public Criteria andNameIsNotNull() {
            addCriterion("name is not null");
            return (Criteria) this;
        }

        public Criteria andNameEqualTo(String value) {
            addCriterion("name =", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotEqualTo(String value) {
            addCriterion("name <>", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameGreaterThan(String value) {
            addCriterion("name >", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameGreaterThanOrEqualTo(String value) {
            addCriterion("name >=", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameLessThan(String value) {
            addCriterion("name <", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameLessThanOrEqualTo(String value) {
            addCriterion("name <=", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameLike(String value) {
            addCriterion("name like", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotLike(String value) {
            addCriterion("name not like", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameIn(List<String> values) {
            addCriterion("name in", values, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotIn(List<String> values) {
            addCriterion("name not in", values, "name");
            return (Criteria) this;
        }

        public Criteria andNameBetween(String value1, String value2) {
            addCriterion("name between", value1, value2, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotBetween(String value1, String value2) {
            addCriterion("name not between", value1, value2, "name");
            return (Criteria) this;
        }

        public Criteria andAliasIsNull() {
            addCriterion("alias is null");
            return (Criteria) this;
        }

        public Criteria andAliasIsNotNull() {
            addCriterion("alias is not null");
            return (Criteria) this;
        }

        public Criteria andAliasEqualTo(String value) {
            addCriterion("alias =", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasNotEqualTo(String value) {
            addCriterion("alias <>", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasGreaterThan(String value) {
            addCriterion("alias >", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasGreaterThanOrEqualTo(String value) {
            addCriterion("alias >=", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasLessThan(String value) {
            addCriterion("alias <", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasLessThanOrEqualTo(String value) {
            addCriterion("alias <=", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasLike(String value) {
            addCriterion("alias like", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasNotLike(String value) {
            addCriterion("alias not like", value, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasIn(List<String> values) {
            addCriterion("alias in", values, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasNotIn(List<String> values) {
            addCriterion("alias not in", values, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasBetween(String value1, String value2) {
            addCriterion("alias between", value1, value2, "alias");
            return (Criteria) this;
        }

        public Criteria andAliasNotBetween(String value1, String value2) {
            addCriterion("alias not between", value1, value2, "alias");
            return (Criteria) this;
        }

        public Criteria andWashDescIsNull() {
            addCriterion("wash_desc is null");
            return (Criteria) this;
        }

        public Criteria andWashDescIsNotNull() {
            addCriterion("wash_desc is not null");
            return (Criteria) this;
        }

        public Criteria andWashDescEqualTo(String value) {
            addCriterion("wash_desc =", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescNotEqualTo(String value) {
            addCriterion("wash_desc <>", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescGreaterThan(String value) {
            addCriterion("wash_desc >", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescGreaterThanOrEqualTo(String value) {
            addCriterion("wash_desc >=", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescLessThan(String value) {
            addCriterion("wash_desc <", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescLessThanOrEqualTo(String value) {
            addCriterion("wash_desc <=", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescLike(String value) {
            addCriterion("wash_desc like", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescNotLike(String value) {
            addCriterion("wash_desc not like", value, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescIn(List<String> values) {
            addCriterion("wash_desc in", values, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescNotIn(List<String> values) {
            addCriterion("wash_desc not in", values, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescBetween(String value1, String value2) {
            addCriterion("wash_desc between", value1, value2, "washDesc");
            return (Criteria) this;
        }

        public Criteria andWashDescNotBetween(String value1, String value2) {
            addCriterion("wash_desc not between", value1, value2, "washDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescIsNull() {
            addCriterion("dry_desc is null");
            return (Criteria) this;
        }

        public Criteria andDryDescIsNotNull() {
            addCriterion("dry_desc is not null");
            return (Criteria) this;
        }

        public Criteria andDryDescEqualTo(String value) {
            addCriterion("dry_desc =", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescNotEqualTo(String value) {
            addCriterion("dry_desc <>", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescGreaterThan(String value) {
            addCriterion("dry_desc >", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescGreaterThanOrEqualTo(String value) {
            addCriterion("dry_desc >=", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescLessThan(String value) {
            addCriterion("dry_desc <", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescLessThanOrEqualTo(String value) {
            addCriterion("dry_desc <=", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescLike(String value) {
            addCriterion("dry_desc like", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescNotLike(String value) {
            addCriterion("dry_desc not like", value, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescIn(List<String> values) {
            addCriterion("dry_desc in", values, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescNotIn(List<String> values) {
            addCriterion("dry_desc not in", values, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescBetween(String value1, String value2) {
            addCriterion("dry_desc between", value1, value2, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andDryDescNotBetween(String value1, String value2) {
            addCriterion("dry_desc not between", value1, value2, "dryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescIsNull() {
            addCriterion("wash_dry_desc is null");
            return (Criteria) this;
        }

        public Criteria andWashDryDescIsNotNull() {
            addCriterion("wash_dry_desc is not null");
            return (Criteria) this;
        }

        public Criteria andWashDryDescEqualTo(String value) {
            addCriterion("wash_dry_desc =", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescNotEqualTo(String value) {
            addCriterion("wash_dry_desc <>", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescGreaterThan(String value) {
            addCriterion("wash_dry_desc >", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescGreaterThanOrEqualTo(String value) {
            addCriterion("wash_dry_desc >=", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescLessThan(String value) {
            addCriterion("wash_dry_desc <", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescLessThanOrEqualTo(String value) {
            addCriterion("wash_dry_desc <=", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescLike(String value) {
            addCriterion("wash_dry_desc like", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescNotLike(String value) {
            addCriterion("wash_dry_desc not like", value, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescIn(List<String> values) {
            addCriterion("wash_dry_desc in", values, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescNotIn(List<String> values) {
            addCriterion("wash_dry_desc not in", values, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescBetween(String value1, String value2) {
            addCriterion("wash_dry_desc between", value1, value2, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andWashDryDescNotBetween(String value1, String value2) {
            addCriterion("wash_dry_desc not between", value1, value2, "washDryDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescIsNull() {
            addCriterion("nurse_desc is null");
            return (Criteria) this;
        }

        public Criteria andNurseDescIsNotNull() {
            addCriterion("nurse_desc is not null");
            return (Criteria) this;
        }

        public Criteria andNurseDescEqualTo(String value) {
            addCriterion("nurse_desc =", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescNotEqualTo(String value) {
            addCriterion("nurse_desc <>", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescGreaterThan(String value) {
            addCriterion("nurse_desc >", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescGreaterThanOrEqualTo(String value) {
            addCriterion("nurse_desc >=", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescLessThan(String value) {
            addCriterion("nurse_desc <", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescLessThanOrEqualTo(String value) {
            addCriterion("nurse_desc <=", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescLike(String value) {
            addCriterion("nurse_desc like", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescNotLike(String value) {
            addCriterion("nurse_desc not like", value, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescIn(List<String> values) {
            addCriterion("nurse_desc in", values, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescNotIn(List<String> values) {
            addCriterion("nurse_desc not in", values, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescBetween(String value1, String value2) {
            addCriterion("nurse_desc between", value1, value2, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andNurseDescNotBetween(String value1, String value2) {
            addCriterion("nurse_desc not between", value1, value2, "nurseDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescIsNull() {
            addCriterion("upkeep_desc is null");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescIsNotNull() {
            addCriterion("upkeep_desc is not null");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescEqualTo(String value) {
            addCriterion("upkeep_desc =", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescNotEqualTo(String value) {
            addCriterion("upkeep_desc <>", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescGreaterThan(String value) {
            addCriterion("upkeep_desc >", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescGreaterThanOrEqualTo(String value) {
            addCriterion("upkeep_desc >=", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescLessThan(String value) {
            addCriterion("upkeep_desc <", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescLessThanOrEqualTo(String value) {
            addCriterion("upkeep_desc <=", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescLike(String value) {
            addCriterion("upkeep_desc like", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescNotLike(String value) {
            addCriterion("upkeep_desc not like", value, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescIn(List<String> values) {
            addCriterion("upkeep_desc in", values, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescNotIn(List<String> values) {
            addCriterion("upkeep_desc not in", values, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescBetween(String value1, String value2) {
            addCriterion("upkeep_desc between", value1, value2, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andUpkeepDescNotBetween(String value1, String value2) {
            addCriterion("upkeep_desc not between", value1, value2, "upkeepDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescIsNull() {
            addCriterion("wetwash_desc is null");
            return (Criteria) this;
        }

        public Criteria andWetwashDescIsNotNull() {
            addCriterion("wetwash_desc is not null");
            return (Criteria) this;
        }

        public Criteria andWetwashDescEqualTo(String value) {
            addCriterion("wetwash_desc =", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescNotEqualTo(String value) {
            addCriterion("wetwash_desc <>", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescGreaterThan(String value) {
            addCriterion("wetwash_desc >", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescGreaterThanOrEqualTo(String value) {
            addCriterion("wetwash_desc >=", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescLessThan(String value) {
            addCriterion("wetwash_desc <", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescLessThanOrEqualTo(String value) {
            addCriterion("wetwash_desc <=", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescLike(String value) {
            addCriterion("wetwash_desc like", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescNotLike(String value) {
            addCriterion("wetwash_desc not like", value, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescIn(List<String> values) {
            addCriterion("wetwash_desc in", values, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescNotIn(List<String> values) {
            addCriterion("wetwash_desc not in", values, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescBetween(String value1, String value2) {
            addCriterion("wetwash_desc between", value1, value2, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andWetwashDescNotBetween(String value1, String value2) {
            addCriterion("wetwash_desc not between", value1, value2, "wetwashDesc");
            return (Criteria) this;
        }

        public Criteria andDateIsNull() {
            addCriterion("date is null");
            return (Criteria) this;
        }

        public Criteria andDateIsNotNull() {
            addCriterion("date is not null");
            return (Criteria) this;
        }

        public Criteria andDateEqualTo(Date value) {
            addCriterion("date =", value, "date");
            return (Criteria) this;
        }

        public Criteria andDateNotEqualTo(Date value) {
            addCriterion("date <>", value, "date");
            return (Criteria) this;
        }

        public Criteria andDateGreaterThan(Date value) {
            addCriterion("date >", value, "date");
            return (Criteria) this;
        }

        public Criteria andDateGreaterThanOrEqualTo(Date value) {
            addCriterion("date >=", value, "date");
            return (Criteria) this;
        }

        public Criteria andDateLessThan(Date value) {
            addCriterion("date <", value, "date");
            return (Criteria) this;
        }

        public Criteria andDateLessThanOrEqualTo(Date value) {
            addCriterion("date <=", value, "date");
            return (Criteria) this;
        }

        public Criteria andDateIn(List<Date> values) {
            addCriterion("date in", values, "date");
            return (Criteria) this;
        }

        public Criteria andDateNotIn(List<Date> values) {
            addCriterion("date not in", values, "date");
            return (Criteria) this;
        }

        public Criteria andDateBetween(Date value1, Date value2) {
            addCriterion("date between", value1, value2, "date");
            return (Criteria) this;
        }

        public Criteria andDateNotBetween(Date value1, Date value2) {
            addCriterion("date not between", value1, value2, "date");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {
        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}