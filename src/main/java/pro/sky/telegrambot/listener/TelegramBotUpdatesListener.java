package pro.sky.telegrambot.listener;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.BaseRequest;
import com.pengrad.telegrambot.request.SendMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import java.util.List;


public class TelegramBotUpdatesListener implements UpdatesListener {

    private Logger logger = LoggerFactory.getLogger(TelegramBotUpdatesListener.class);

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    private TelegramBot telegramBot;

    String botUrl = "https://api.telegram.org/bot"+telegramBot.getToken()+"s/sendMessage";

    @PostConstruct
    public void init() {
        telegramBot.setUpdatesListener(this);
    }

    @Override
    public int process(List<Update> updates) {
        updates.forEach(update -> {
            logger.info("Processing update: {}", update);
            String text = update.message().text();
            if (update.message().text().equals("/start")){
                logger.info("start");
                SendMessage sendMessage = new SendMessage(update.message().chat().id(), "Привет, я тг напоминалка!");
                telegramBot.execute(sendMessage);

            }
            // Process your updates here
        });

        return UpdatesListener.CONFIRMED_UPDATES_ALL;
    }

}
