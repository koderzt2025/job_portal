package com.jobportal.jobPortalBE.modal.Employer;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.util.Date;

@Data
@Document(indexName = "company_index")
@JsonIgnoreProperties(ignoreUnknown = true)
public class EmployerProfileIndex {

    @Id
    private Long id;   // employer_reg_id

    @Field(type = FieldType.Text)
    private String companyName;

    @Field(type = FieldType.Text)
    private String companyDescription;

    @Field(type = FieldType.Keyword)
    private String companyWebsite;

    @Field(type = FieldType.Integer)
    private Integer companySize;

    @Field(type = FieldType.Text, index = false)
    private String logo;

    @Field(type = FieldType.Keyword)
    private String industry;

    @Field(type = FieldType.Text)
    private String location;

    @Field(type = FieldType.Keyword)
    private String address;

    @Field(type = FieldType.Keyword)
    private String city;

    @Field(type = FieldType.Keyword)
    private String state;

    @Field(type = FieldType.Integer)
    private Integer zipCode;

    @Field(type = FieldType.Keyword)
    private String phone;

    @Field(type = FieldType.Keyword)
    private String email;

    @Field(type = FieldType.Keyword)
    private String contactPerson;

    @Field(type = FieldType.Keyword)
    private String designation;

    @Field(type = FieldType.Date, format = DateFormat.basic_date)
    private Date foundedYear;

    @Field(type = FieldType.Integer)
    private Integer openJobs;//logic has to implement

    @Field(type = FieldType.Keyword)
    private String benefits;


}
