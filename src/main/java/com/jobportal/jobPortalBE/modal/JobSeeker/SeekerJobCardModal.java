package com.jobportal.jobPortalBE.modal.JobSeeker;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="employer_job_posting")
public class SeekerJobCardModal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String company;
    private String location;
    private String jobType;
    private String experienceLevel;
    private String salary;
    private String description;
    private String requirements;
    private String benefits;
    private Date postedDate;
    private Date applicationDeadline;
}

/////Query to create manual Job_Card table in database

//CREATE TABLE job_card(id                     INT         PRIMARY KEY AUTO_INCREMENT
//        ,title                  VARCHAR(100)
//					 ,company                VARCHAR(100)
//					 ,location               VARCHAR(100)
//					 ,job_type               VARCHAR(100)
//					 ,experience_level       VARCHAR(100)
//					 ,salary                 DOUBLE
//					 ,description            TEXT
//					 ,requirements           TEXT
//					 ,benefits               TEXT
//					 ,posted_date            DATE
//					 ,application_deadline   DATE
//					 );

//INSERT INTO job_cards(title
//        ,company
//        ,location
//        ,job_type
//        ,experience_level
//        ,salary
//        ,description
//        ,requirements
//        ,benefits
//        ,posted_date
//        ,application_deadline
//                      )
//VALUES               ('java developer'
//                              ,'koderz technology'
//                              ,'nagpur'
//                              ,'Full-time'
//                              ,'fresher'
//                              ,'30000'
//                              ,'immediate joiner'
//                              ,'java,springboot,sql'
//                              ,'joining bonus applicable'
//                              ,'2025-11-05'
//                              ,'2025-11-30'
//);
