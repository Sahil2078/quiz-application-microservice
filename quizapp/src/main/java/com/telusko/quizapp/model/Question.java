package com.telusko.quizapp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "questiondb", schema = "public")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String rightAnswer;
    private String difficultylevel;
    private String Category;

public Integer getId() {
    return id;
}

public String getQuestionTitle() {
    return questionTitle;
}

public String getOption1() {
    return option1;
}

public String getOption2() {
    return option2;
}

public String getOption3() {
    return option3;
}

public String getOption4() {
    return option4;
}

    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

}




//package com.telusko.quizapp.model;
//
//import jakarta.persistence.*;
//import lombok.Data;
//
//@Data
//@Entity
//@Table(name = "questiondb", schema = "public")
//public class Question {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    @Column(name = "question_title")
//    private String questionTitle;
//
//    @Column(name = "option1")
//    private String option1;
//
//    @Column(name = "option2")
//    private String option2;
//
//    @Column(name = "option3")
//    private String option3;
//
//    @Column(name = "option4")
//    private String option4;
//
//    @Column(name = "right_answer")
//    private String rightAnswer;
//
//    @Column(name = "difficultylevel")
//    private String difficultylevel;
//
//    @Column(name = "category")
//    private String category;
//
//}