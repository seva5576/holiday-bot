package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import com.bot.holidaybot.model.Holiday;
import com.bot.holidaybot.service.HolidayService;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.util.List;

/**
 * Команда /search — поиск праздника по названию.
 */
@Component
public class SearchCommand implements Command {
    private final TelegramBot bot;
    private final HolidayService service;

    public SearchCommand(TelegramBot bot, HolidayService service) {
        this.bot = bot;
        this.service = service;
    }

    @Override public String getName() { return "/search"; }
    @Override public String getDescription() { return "Поиск праздника"; }

    @Override
    public void execute(Message message, String[] args) {
        if (args.length == 0) {
            bot.sendMessage(message.getChatId(), "Укажите запрос. Пример: /search Новый");
            return;
        }
        String query = String.join(" ", args);
        List<Holiday> found = service.search(query);
        if (found.isEmpty()) {
            bot.sendMessage(message.getChatId(), "Ничего не найдено по запросу «" + query + "»");
            return;
        }
        StringBuilder sb = new StringBuilder("Результаты:\n");
        for (Holiday h : found) sb.append("• ").append(h).append("\n");
        bot.sendMessage(message.getChatId(), sb.toString());
    }
}