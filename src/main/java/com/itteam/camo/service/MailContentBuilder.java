package com.itteam.camo.service;

import com.itteam.camo.model.MailContent;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
@AllArgsConstructor
public class MailContentBuilder {

    private final TemplateEngine templateEngine;

    public String build(MailContent content, String template) {
        Context context = new Context();
        context.setVariable("message", content.getMessage());
        context.setVariable("signature", content.getSignature());
        context.setVariable("company", content.getCompany());
        context.setVariable("contact", content.getContact());
        return templateEngine.process(template, context);
    }
}