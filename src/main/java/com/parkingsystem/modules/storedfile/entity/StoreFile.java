package com.parkingsystem.modules.storedfile.entity;

import com.parkingsystem.modules.basemodel.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "stored_files")
@Getter
@Setter
@NoArgsConstructor
public class StoreFile extends BaseEntity {
    @NotBlank(message = "File name can not be null")
    @Column(name = "original_file_name", nullable = false, length = 255)
    private String originalFileName;

    @NotBlank(message = "Storage key can not be null")
    @Column(name = "storage_key", nullable = false, length = 500)
    private String storageKey;

    @NotBlank(message = "Content type can not be null")
    @Column(name = "content_type", nullable = false, length = 100)
    private String contentType;

    @NotNull(message = "File size can not be null")
    @Column(name = "file_size", nullable = false)
    @Positive(message = "File size must greater than zero")
    private Long fileSize;
}
