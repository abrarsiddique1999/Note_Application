package com.example.note.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name="users",
       uniqueConstraints = {
        @UniqueConstraint(columnNames = "username"),
               @UniqueConstraint(columnNames = "emial")
       })
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private Long userId;

    @NotNull
    @Size(max=20)
    @Column(name="username")
    private String userName;

    @NotNull
    @Size(max=50)
    @Email
    @Column(name="email")
    private String email;


    @NotNull
    @Column(name="password")
    @JsonIgnore
    private String password;

    private boolean accountNonLocked = true;
    private boolean accountNonExpired = true;
    private boolean credentialsNonExpired = true;
    private boolean enabled = true;

    private LocalDate credentialsExpiryDate;
    private LocalDate accountExpiryDate;


    private String twoFactorSecret;
    private boolean isTwoFactorEnabled = false;
    private String signUpMethod;


    @ManyToOne(fetch=FetchType.EAGER,cascade = CascadeType.MERGE)
    @JoinColumn(name="role_id",referencedColumnName = "role_id")
    @JsonBackReference
    @ToString.Exclude
    private Role role;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createDate;


    @UpdateTimestamp
    private LocalDateTime updateDate;


    public User(String userName,String email, String password){
        this.userName=userName;
        this.email=email;
        this.password=password;
    }

    public User(String userName, String email){
        this.userName=userName;
        this.email=email;
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof User)) return false;
        return userId != null && userId.equals(((User) o).getUserId());
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }


}
