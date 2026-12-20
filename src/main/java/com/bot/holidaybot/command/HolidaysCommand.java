package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import com.bot.holidaybot.model.Holiday;
import com.bot.holidaybot.service.HolidayService;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.util.List;

@Component
public class HolidaysCommand implements Command {
    private final TelegramBot bot;
    private final HolidayService service;

    public HolidaysCommand(TelegramBot bot, HolidayService service) {
        this.bot = bot;
        this.service = service;
    }

    @Override public String getName() { return "/holidays"; }
    @Override public String getDescription() { return "Все праздники"; }

    @Override
    public void execute(Message message, String[] args) {
        List<Holiday> all = service.getAll();
        if (all.isEmpty()) {
            bot.sendMessage(message.getChatId(), "Список пуст");
        } else {
            StringBuilder sb = new StringBuilder("Все праздники:\n");
            for (int i = 0; i < all.size(); i++) {
                sb.append(i+1).append(". ").append(all.get(i)).append("\n");
            }
            bot.sendMessage(message.getChatId(), sb.toString());
        }
    }
}