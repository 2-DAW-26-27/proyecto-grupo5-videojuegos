package proyecto5.tiendavideojugos.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/**
 * La clase `User` representa una entidad que modela un usuario en el sistema.
 * Contiene campos para almacenar información de autenticación y perfil del
 usuario,
 * incluyendo username, password, estado de habilitación, nombre, apellido e
 imagen de perfil.
 * Además, cuenta con campos de auditoría como la fecha de creación, última
 modificación
 * y la fecha del último cambio de contraseña para mejorar la ciberseguridad.
 *
 * Las anotaciones de Lombok ayudan a reducir el código repetitivo al generar
 automáticamente
 * métodos comunes como getters, setters, constructores, y otros métodos estándar
 de los objetos.
 */
@Entity // Marca esta clase como una entidad JPA.
@Table(name = "users") // Define el nombre de la tabla asociada a esta entidad.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"roles", "identities"})
@EqualsAndHashCode(exclude = {"roles", "identities"})
@EntityListeners(AuditingEntityListener.class) // Habilita las anotaciones de  auditoría.
        public class User {
            // Campo que almacena el identificador único del usuario. Es autogenerado y clave primaria.
            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Long id;
            // Campo que almacena el nombre de usuario. Actúa como la clave primaria.
            @NotEmpty(message = "{msg.user.username.notEmpty}")
            @Size(max = 50, message = "{msg.user.username.size}")
            @Column(name = "username", nullable = false, unique = true, length = 50)
            private String username;
            // Campo que almacena la contraseña encriptada del usuario.
            @Column(name = "password", length = 100)
            private String password;

            @Size(max = 100)
            @Column(name = "email", unique = true, length = 100)
            private String email;

            @NotNull(message = "{msg.user.enabled.notNull}")
            @Column(name = "enabled", nullable = false)
            private boolean enabled = true;

            @Size(max = 50, message = "{msg.user.firstName.size}")
            @Column(name = "first_name", length = 50)
            private String firstName;

            @Size(max = 50, message = "{msg.user.lastName.size}")
            @Column(name = "last_name", length = 50)
            private String lastName;
            // Campo que almacena la ruta de la imagen del perfil del usuario en disco.
            @Size(max = 255, message = "{msg.user.image.size}")
            @Column(name = "image", length = 255)
            private String image;
            // Fecha de creación del registro.
            @CreatedDate
            @Column(name = "created_date", updatable = false)
            private LocalDateTime createdDate;
            // Fecha de última modificación del registro.
            @LastModifiedDate
            @Column(name = "last_modified_date")
            private LocalDateTime lastModifiedDate;
            // Fecha del último cambio de contraseña.
            @Column(name = "last_password_change_date")
            private LocalDateTime lastPasswordChangeDate;
            // Relación muchos a muchos con la entidad `Role`.
            // Se establece FetchType.EAGER para que se carguen los roles junto al usuario
            @ManyToMany(fetch = FetchType.EAGER)
            @JoinTable(
                    name = "user_roles",
                    joinColumns = @JoinColumn(name = "user_id"),
                    inverseJoinColumns = @JoinColumn(name = "role_id")
            )
            private Set<Role> roles = new HashSet<>();
        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
        @OrderBy("provider ASC")
        private List<UserIdentity> identities = new ArrayList<>();
        public void setPassword(String password) {
            this.password = password;

            if (password != null) {
                this.lastPasswordChangeDate = LocalDateTime.now();
                }
            }
        }
