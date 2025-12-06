package com.mysite.sbb3.question;

import com.mysite.sbb3.answer.Answer;
import com.mysite.sbb3.user.SiteUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity // 엔티티로 만들기
public class Question {
    @Id // PK로 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto_increment한다. GenerationType.IDENTITY 옵션 사용하여 해당 속성만 별도로 번호가 늘어나게 함
    private Integer id;

    @Column(length = 200)
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createDate;
    // 이 테이블의 실제 칼럼명은 create_date 가 된다.

    // 질문 하나에는 여러개의 답변이 작성될 수 있다. 이때 질문을 삭제하면 그에 달린 답변들도 모두 함께 삭제하기 위해서
    // cascade = CascadeType.REMOVE 옵션을 추가
    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    private List<Answer> answerList;

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;

    @ManyToMany
    Set<SiteUser> voter;
}

