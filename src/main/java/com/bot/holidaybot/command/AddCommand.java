package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import com.bot.holidaybot.service.HolidayService;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Команда /add — добавить праздник: /add 31.12 Название.
 */
@Component
public class AddCommand implements Command {
    private static final DateTimeFormatter FMT = DateTimeFormatter
            .ofPattern("dd.MM.uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private final TelegramBot bot;
    private final HolidayService service;

    public AddCommand(TelegramBot bot, HolidayService service) {
        this.bot = bot;
        this.service = service;
    }

    @Override public String getName() { return "/add"; }
    @Override public String getDescription() { return "Добавить праздник"; }

    @Override
    public void execute(Message message, String[] args) {
        if (args.length < 2) {
            bot.sendMessage(message.getChatId(),
                    "Формат: /add 31.12.2026 Название праздника");
            return;
        }
        LocalDate date;
        try {
            date = LocalDate.parse(args[0], FMT);
        } catch (DateTimeParseException e) {
            bot.sendMessage(message.getChatId(),
                    "Некорректная дата. Формат: дд.мм.гггг");
            return;
        }
        String name = String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length));
        service.add(date, name);
        bot.sendMessage(message.getChatId(), "Добавлено: " + name + " (" + args[0] + ")");
    }
}