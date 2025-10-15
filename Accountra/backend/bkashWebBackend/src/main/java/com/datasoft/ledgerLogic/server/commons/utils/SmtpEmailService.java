package com.datasoft.ledgerLogic.server.commons.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.CharEncoding;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Component;

import javax.mail.internet.MimeMessage;

@Slf4j
@Component
@EnableAsync
public class SmtpEmailService {

    @Autowired
    private JavaMailSender javaMailSender;
    @Value("${spring.mail.username}")
    private String mailUserName;
    @Value("${email.service.activated}")
    private Boolean emailServiceActivated;

//    @Async
//    public void sendEmail(String subject, String body, String toEmails[], String toCC[], String toBCC[]) throws Exception {
//
//        SimpleMailMessage mail = new SimpleMailMessage();
//        mail.setFrom(mailUserName);
//        mail.setSubject(subject);
//        mail.setTo(toEmails);
////        mail.setTo(toEmails);
////        mail.setCc(toCC);
////        mail.setBcc(toBCC);
//        mail.setText(body);
//        log.info("Email Subject: " + subject);
////        log.info("Email body: " + body);
//        log.info("To emails: " + toEmails);
//        javaMailSender.send(mail);
//        log.info("Email send successfully!");
//
//    }

    @Async
    public String sendEmail(String subject, String body, String[] toEmails, String[] toCC, String[] toBCC) throws Exception {
        String response="";
        String head = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>Document</title>\n" +
                "</head>\n" +
                "<style>\n" +
                " \n" +
                "</style>\n" +
                "<body class=\"em_body\" style=\"margin: 0px; padding: 0px;\" bgcolor=\"#ffffff\">\n" +
                "    <table align=\"left\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\" class=\"em_main_table\" style=\"width: 750px; \">\n" +
                "        <tr>\n" +
                "            <td style=\"padding: 8px;\" class=\"em_padd\" valign=\"top\" align=\"center\">\n" +
                "                <table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\" class=\"em_main_table\" style=\"width: 750px; border: 1px solid #ababb3;\">\n" +
                "                    <tr>\n" +
                "                        <td style=\"padding: 8px;\" class=\"em_padd\" valign=\"top\" bgcolor=\"#5DBAEC\" align=\"center\">\n" +
                "                            <table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\" border=\"0\" align=\"center\">\n" +
                "                                <tbody>\n" +
                "                                    <tr>\n" +
                "                                        <td style=\"font-family: 'Open Sans', Arial, sans-serif; font-size: 12px; line-height: 15px; color: #fff;\" valign=\"top\" align=\"left\">\n" +
                "                                            <p align=\"center\" style=\"font-size: 15px; margin-center: 15px; color: #f5f7fa; font-family: SourceSansPro-Regular;\">\n" +
                "                                                This is a system generated email from TrainingPro\n" +
                "                                            </p>\n" +
                "                                        </td>\n" +
                "                                    </tr>\n" +
                "                                </tbody>\n" +
                "                            </table>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td>\n" +
                "                            <table align=\"center\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\" class=\"em_table_content\" style=\"background: #fff; padding: 20px 5px; margin: 0 25px\">\n" +
                "                                <tr>\n" +
                "                                    <td>\n" +
                "                                        <p style=\"font-size: 18px; margin-top: 30px; color: #595963; font-family: SourceSansPro-Regular\">\n" +
                "                                            Dear Concern,\n" +
                "                                        </p>\n" +
                "                                        <p style=\"font-size: 20px; color: #595963; font-family: SourceSansPro-SemiBold\">\n";
        String content = body.replaceAll("(\r\n|\n)", "<br />");
        String tail = "                                        </p>\n" +
                "                                    </td>\n" +
                "                                </tr>\n" +
                "                            </table>\n" +
                "                            <table align=\"center\" border=\"0\" cellspacing=\"10\" cellpadding=\"5\" class=\"em_table_content\" style=\"background: #fff; padding: 20px 5ox; margin: 0 25px;\">\n" +
                "                                <tr>\n" +
                "                                    <td>\n" +
                "                                        <p style=\"font-size: 18px; color: #595963; font-family: SourceSansPro-Regular\">\n" +
                "                                            Regards, <br>\n" +
                "                                            TrainingPro Team <br>\n" +
//                "                                            You may check at: <a href=\"https://trainingpro.com\" target=\"_blank\">https://trainingpro.com</a>\n" +
                "                                        </p>\n" +
                "                                    </td>\n" +
                "                                </tr>\n" +
                "                            </table>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                </table>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "</body>\n" +
                "</html>";
        body = head + content + tail;
        if(emailServiceActivated) {
            try {
                MimeMessage mail = javaMailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mail, true, CharEncoding.UTF_8);
                helper.setFrom(mailUserName);
                helper.setSubject(subject);
                helper.setTo(toEmails);
                helper.setText(body, true);
                log.info("Email Subject: " + subject);
                log.info("To emails: " + toEmails);
                System.out.println(toEmails);
                javaMailSender.send(mail);
                log.info("Email send successfully!");
                response="Email send successfully";
            } catch (Exception e) {
                response="Error found";
                log.error("Error => ", e);
            }
        }else{
            response="Email service is not activated";
        }
        return response;
    }

    @Async
    public String sendEmail(String subject, String body, String toEmails, String[] toCC, String[] toBCC){
        String response="";
        if(emailServiceActivated) {
            try {
                SimpleMailMessage mail = new SimpleMailMessage();
                mail.setFrom(mailUserName);
                mail.setSubject(subject);
                mail.setTo(toEmails);
                mail.setText(body);
                log.info("Email Subject: " + subject);
                log.info("To emails: " + toEmails);
                javaMailSender.send(mail);
                log.info("Email send successfully!");
                response="Email send successfully";
            } catch (Exception e) {
                response="Error found";
                log.error("Error => ", e);
            }
        }else{
            response="Email service is not activated";
        }
        return response;
    }

    @Async
    public void sendHtmlEmail(String subject, String body, String toEmails){
        if(emailServiceActivated) {
            try {
                MimeMessage mail = javaMailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mail, true, CharEncoding.UTF_8);
                helper.setFrom(mailUserName);
                helper.setSubject(subject);
                helper.setTo(toEmails);
                helper.setText(body, true);
                javaMailSender.send(mail);
                log.info("Email Sent, Subject: {}, Email: {}", subject, toEmails);
            } catch (Exception e) {
                log.error("Error => ", e);
            }
        }
    }

    @Async
    public void sendUserCreationEmail(String email,String loginId, String password) {
        if(emailServiceActivated) {
            try {
                MimeMessage mail = javaMailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mail, true, CharEncoding.UTF_8);
                helper.setFrom(mailUserName);
                helper.setSubject("User Created");
                helper.setTo(email);
                helper.setText("Dear Concern,\nYour Login Credentials for TrainingPRO is \nUsername: '"+loginId+"'\nPassword: '"+password+"'");
                javaMailSender.send(mail);
                log.info("Email send successfully!");
            } catch (Exception e) {
                log.error("Error => ", e);
            }
        }
    }
}
