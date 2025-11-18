package com.tekPyramid.BookMyDoctor.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long roleId;

    @NotBlank(message = "Role name is required")
    @Size(min = 3, max = 30, message = "Role name must be between 3 and 30 characters")
    @Column(name = "role_name", nullable = false, unique = true)
    private String roleName;
}
