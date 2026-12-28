package com.korai.study06.domain.mail.service;

import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {
    //원래 스프링부트 내부에 있던 Bean으로 등록해 둔 객체임
    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")   //from에 객체주입을 해주느겅미
    private String from;

    public void sendText() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);  //누가 보내는지, 내가 보내는거니까 야믈에 저장해둔 내 이메일로
        message.setTo("kstiger5302@naver.com"); //테스트할 이메일
        message.setSubject("메일 제목입니다."); //제목
        message.setText("단순 텍스트 메일 내용입니다.");   //내부 텍스트내용
        javaMailSender.send(message);
    }

    public void sendHTML() {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
            helper.setFrom(from);
            helper.setTo("kstiger5302@naver.com");
            helper.setSubject("메일 제목입니다.");
            helper.setText("<html><body><button onclick=\"alert('확인 버튼 클릭')\">확인</button></body></html>", true);

            javaMailSender.send(message);
        } catch (MessagingException e) {
            throw new BusinessException(ErrorCode.FIELD_MAIL_SEND);
        }
    }
}
