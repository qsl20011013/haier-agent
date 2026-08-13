package com.haier.voice.mbg.model;

import java.io.Serializable;
import java.util.Date;

public class FaqProgramInfo implements Serializable {
    private Integer id;

    private String name;

    private String alias;

    private String washDesc;

    private String dryDesc;

    private String washDryDesc;

    private String nurseDesc;

    private String upkeepDesc;

    private String wetwashDesc;

    private Date date;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getWashDesc() {
        return washDesc;
    }

    public void setWashDesc(String washDesc) {
        this.washDesc = washDesc;
    }

    public String getDryDesc() {
        return dryDesc;
    }

    public void setDryDesc(String dryDesc) {
        this.dryDesc = dryDesc;
    }

    public String getWashDryDesc() {
        return washDryDesc;
    }

    public void setWashDryDesc(String washDryDesc) {
        this.washDryDesc = washDryDesc;
    }

    public String getNurseDesc() {
        return nurseDesc;
    }

    public void setNurseDesc(String nurseDesc) {
        this.nurseDesc = nurseDesc;
    }

    public String getUpkeepDesc() {
        return upkeepDesc;
    }

    public void setUpkeepDesc(String upkeepDesc) {
        this.upkeepDesc = upkeepDesc;
    }

    public String getWetwashDesc() {
        return wetwashDesc;
    }

    public void setWetwashDesc(String wetwashDesc) {
        this.wetwashDesc = wetwashDesc;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", alias=").append(alias);
        sb.append(", washDesc=").append(washDesc);
        sb.append(", dryDesc=").append(dryDesc);
        sb.append(", washDryDesc=").append(washDryDesc);
        sb.append(", nurseDesc=").append(nurseDesc);
        sb.append(", upkeepDesc=").append(upkeepDesc);
        sb.append(", wetwashDesc=").append(wetwashDesc);
        sb.append(", date=").append(date);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}