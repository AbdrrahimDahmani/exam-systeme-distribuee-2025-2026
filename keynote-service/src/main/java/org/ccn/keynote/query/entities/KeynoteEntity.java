package org.ccn.keynote.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "keynotes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KeynoteEntity {

    @Id
    private String id;

    private String name;

    private String firstName;

    private String email;

    private String function;
}

