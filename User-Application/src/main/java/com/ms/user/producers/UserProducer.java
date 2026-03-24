package com.ms.user.producers;

import com.ms.user.dtos.EmailDto;
import com.ms.user.models.UserModel;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UserProducer {

    final RabbitTemplate rabbitTemplate;

    public UserProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Value(value= "${broker.queue.email.name}")
    private String routingKey;

    public void publishMessageEmail(UserModel userModel) {
        var emailDto = new EmailDto();
        emailDto.setUserId(userModel.getUserId());
        emailDto.setEmailTo(userModel.getEmail());
        emailDto.setSubject("Cadastro realizado com sucesso!");
        emailDto.setText(userModel.getName() + ", seja bem vindo(a)! \nA partir de agora, você vai receber conteúdos exclusivos sobre tecnologia, novidades do mercado, dicas práticas e atualizações importantes diretamente no seu e-mail.\n\nNosso objetivo é trazer informações relevantes de forma simples, rápida e útil para o seu dia a dia.\n\nSe em algum momento quiser parar de receber nossos e-mails, você poderá se descadastrar facilmente através do link presente nas mensagens.\n\nMais uma vez, seja bem-vindo(a)!\n\nAtenciosamente,\nEquipe TecTec");

        rabbitTemplate.convertAndSend("",routingKey, emailDto);
    }
}
