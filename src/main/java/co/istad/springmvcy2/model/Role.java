package co.istad.springmvcy2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

// Entity តំណាងឱ្យ Table "roles" ក្នុង Database (ដូចគម្រូមេរៀនរបស់គ្រូ)
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // ឈ្មោះ Role (ឧទាហរណ៍: "USER", "ADMIN", "CUSTOMER") — មិនត្រូវស្ទួនគ្នាទេ
    @Column(nullable = false, unique = true, length = 30)
    private String name;

    // ទំនាក់ទំនង Many-to-Many ត្រឡប់ទៅ User (គ្រប់គ្រងដោយ field "roles" ក្នុង User)
    @ManyToMany(mappedBy = "roles")
    private List<User> users;
}
