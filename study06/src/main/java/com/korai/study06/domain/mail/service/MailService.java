package com.korai.study06.domain.mail.service;

import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.util.jwt.JwtProvider;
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
    private final JwtProvider jwtProvider;

    @Value("${spring.mail.username}")   //어플리케이션 야믈에 들어있는 정보값을 가져오는거를 , from에 객체주입을 해주느겅미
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

    //인증번호 또는 토큰으로 할 것인지 확정해야 함
    //여기서는 토큰인증 방식을 사용할거임
    public void sendSignupEmailVerified(String to, int userId) {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject("SpringStudy 사이트 회원가입 인증");
            StringBuilder html = new StringBuilder();

            html.append("<html>");
            html.append("<head>");
            html.append("</head>");
            html.append("<body>");

            html.append("<div>");
            html.append("<h1>SpringStudy 사이트 회원가입 인증</h1>");
            //주소에 ? 있으면 파라미터, 즉 Key Value임
            //저 주소로 토큰을 GET요청으로 전달하는코드임
            html.append("<a href=\"http://localhost:8080/api/auth/email?token=");
            html.append(jwtProvider.createEmailVerifiedToken(userId));
            html.append("\"> 인증하기 </a>");
            html.append("</div>");

            html.append("</body>");
            html.append("</html>");

            helper.setText(html.toString(), true);

            javaMailSender.send(message);
        } catch (MessagingException e) {
            throw new BusinessException(ErrorCode.FIELD_MAIL_SEND);
        }
    }
}
