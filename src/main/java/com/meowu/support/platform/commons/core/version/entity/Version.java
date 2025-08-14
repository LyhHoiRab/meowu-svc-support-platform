package com.meowu.support.platform.commons.core.version.entity;

import com.meowu.starter.commons.entity.Creatable;
import com.meowu.starter.commons.entity.Identity;
import com.meowu.starter.commons.entity.Updatable;
import com.meowu.support.cli.commons.enums.VersionStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
@ToString
@Getter
@Setter
@Entity
@Table(name = "st_version")
public class Version implements Identity<Integer>, Creatable, Updatable{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, columnDefinition = "int")
    private Integer id;

    @Column(name = "number", nullable = false, columnDefinition = "varchar(10)")
    private String number;

    @Column(name = "content", columnDefinition = "text")
    private String content;

    @Column(name = "status", nullable = false, columnDefinition = "varchar(2)")
    private VersionStatus status;

    @Column(name = "create_time", nullable = false, columnDefinition = "timestamp")
    private Date createTime;

    @Column(name = "update_time", columnDefinition = "timestamp")
    private Date updateTime;
}
