package com.mysite.sbb3;

import com.mysite.sbb3.answer.AnswerService;
import com.mysite.sbb3.question.Question;
import com.mysite.sbb3.question.QuestionRepository;
import com.mysite.sbb3.question.QuestionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest // 스프링부트의 테스트 클래스이다
class Sbb3ApplicationTests {

    @Autowired // 질문 엔티티의 데이터 생성시 DI를 해서 QuestionRepository 객체를 주입
    private QuestionRepository questionRepository;
    @Autowired
    private QuestionService questionService;

//    @Test // 테스트 메서드이다
//    void testJpa(){
//        Question q1 = new Question();
//        q1.setSubject("sbb가 무엇인가요?");
//        q1.setContent("sbb에 대해서 알고 싶습니다.");
//        q1.setCreateDate(LocalDateTime.now());
//        this.questionRepository.save(q1);
//
//        Question q2 = new Question();
//        q2.setSubject("스프링부트 모델 질문입니다.");
//        q2.setContent("id는 자동으로 생성되나요?");
//        q2.setCreateDate(LocalDateTime.now());
//        this.questionRepository.save(q2);
//    }

//    @Test
//    void testJpa(){
//        List<Question> all = this.questionRepository.findAll();
//        assertEquals(2, all.size());
//
//        Question q = all.get(0);
//        assertEquals("sbb가 무엇인가요?", q.getSubject());
//    }

//    @Test
//    void testJpa(){
//        Optional<Question> oq = this.questionRepository.findById(1);
//        if(oq.isPresent()){
//            Question q = oq.get();
//            assertEquals("sbb가 무엇인가요?", q.getSubject());
//        }
//    }

//    @Test
//    void testJpa(){
//        List<Question> qList = this.questionRepository.findBySubjectLike("sbb%");
//        Question q = qList.get(0);
//        assertEquals("sbb가 무엇인가요?", q.getSubject());
//    }

//    @Test
//    void testJpa(){
//        Optional<Question> oq = this.questionRepository.findById(1);
//        assertTrue(oq.isPresent());
//        Question q = oq.get();
//        q.setSubject("수정된 제목");
//        this.questionRepository.save(q);
//    }

//    @Test
//    void testJpa(){
//        assertEquals(2, this.questionRepository.count());
//        Optional<Question> oq = this.questionRepository.findById(1);
//        assertTrue(oq.isPresent());
//        Question q = oq.get();
//        this.questionRepository.delete(q);
//        assertEquals(1, this.questionRepository.count());
//    }

    @Test
    void testJpa(){
        for(int i=0;i<=300;i++){
            String subject = String.format("테스트 데이터입니다:[%03d]", i);
            String content = "내용무";
            this.questionService.create(subject, content, null);
        }
    }

}
