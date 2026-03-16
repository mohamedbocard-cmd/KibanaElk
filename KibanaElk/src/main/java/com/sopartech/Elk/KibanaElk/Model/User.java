package com.sopartech.Elk.KibanaElk.Model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter @Builder
@Data
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "name" ,length = 10)
    private String name;
}