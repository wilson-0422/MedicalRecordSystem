package com.medical.dto;

import jakarta.validation.constraints.*;

public class PrescriptionDTO {

    @NotNull(message = "请选择病历")
    private Long medicalRecordId;

    @NotBlank(message = "药品名称不能为空")
    private String drugName;

    private String specification;

    @NotBlank(message = "用量不能为空")
    private String dosage;

    @NotBlank(message = "频次不能为空")
    private String frequency;

    @NotBlank(message = "用法不能为空")
    private String usageMethod;

    private Integer quantity;
    private String unit;
    private Integer days;
    private String remark;

    public Long getMedicalRecordId() { return medicalRecordId; }
    public void setMedicalRecordId(Long medicalRecordId) { this.medicalRecordId = medicalRecordId; }
    public String getDrugName() { return drugName; }
    public void setDrugName(String drugName) { this.drugName = drugName; }
    public String getSpecification() { return specification; }
    public void setSpecification(String specification) { this.specification = specification; }
    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }
    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }
    public String getUsageMethod() { return usageMethod; }
    public void setUsageMethod(String usageMethod) { this.usageMethod = usageMethod; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public Integer getDays() { return days; }
    public void setDays(Integer days) { this.days = days; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}