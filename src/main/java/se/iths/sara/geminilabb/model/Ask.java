package se.iths.sara.geminilabb.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Ask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000)
    private String question;

    @Column(length = 10000)
    private String answer;

    public Ask() {
    }

    public Ask(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }
}