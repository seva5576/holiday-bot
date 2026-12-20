package com.bot.holidaybot.command;

import com.bot.holidaybot.bot.TelegramBot;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

@Component
public class StartCommand implements Command {
    private final TelegramBot bot;

    public StartCommand(TelegramBot bot) {
        this.bot = bot;
    }

    @Override public String getName() { return "/start"; }
    @Override public String getDescription() { return "Запуск бота"; }

    @Override
    public void execute(Message message, String[] args) {
        String text = "Привет! Я бот-напоминалка о праздниках 🎉\n" +
                "Нажми на кнопку или напиши /help";
        bot.sendMessageWithKeyboard(message.getChatId(), text, getReplyMarkup());
    }

    private ReplyKeyboardMarkup getReplyMarkup() {
        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        List<KeyboardRow> keyboard = new ArrayList<>();

        KeyboardRow firstRow = new KeyboardRow();
        firstRow.add("/today");
        firstRow.add("/upcoming");

        KeyboardRow secondRow = new KeyboardRow();
        secondRow.add("/holidays");
        secondRow.add("/help");

        keyboard.add(firstRow);
        keyboard.add(secondRow);
        markup.setKeyboard(keyboard);
        markup.setResizeKeyboard(true);
        return markup;
    }
}