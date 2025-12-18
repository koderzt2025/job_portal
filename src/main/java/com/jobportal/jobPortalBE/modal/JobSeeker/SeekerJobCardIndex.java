package com.jobportal.jobPortalBE.modal.JobSeeker;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.util.Date;

@Data
@Document(indexName = "jobseeker_job")
@JsonIgnoreProperties(ignoreUnknown = true)
public class SeekerJobCardIndex {

    @Id
    private String id; // IMPORTANT: Elasticsearch ID should be String

    private String title;
    private String company;
    private String location;
    private String jobType;
    private String experienceLevel;
    private String salary;
    private String description;
    private String requirements;
    private String benefits;

    @Field(type = FieldType.Date, format = DateFormat.date_time)
    private Date postedDate;

    @Field(type = FieldType.Date, format = DateFormat.date_time)
    private Date applicationDeadline;
}
