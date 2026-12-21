package com.bot.holidaybot.bot;

import org.springframework.context.annotation.Lazy;
import com.bot.holidaybot.command.CommandHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

/**
 * Бот-напоминалка о праздниках.
 * Работает через long polling, обрабатывает команды через CommandHandler.
 */
@Service
public class TelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.botName}")
    private String botName;

    @Value("${telegram.token}")
    private String token;

    private final CommandHandler handler;

    /**
     * Конструктор принимает CommandHandler (Spring сам его найдёт).
     */
    public TelegramBot(@Lazy CommandHandler handler) {
        this.handler = handler;
    }

    @Override
    public String getBotUsername() {
        return botName;
    }

    @Override
    public String getBotToken() {
        return token;
    }

    /**
     * Обработка входящих обновлений от Telegram.
     */
    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage()) {
            var message = update.getMessage();
            Long chatId = message.getChatId();

            if (message.hasText()) {
                handler.handle(message);
            } else {
                sendMessage(chatId, "Я понимаю только текст 🤷");
            }
        }
    }

    /**
     * Отправка текстового сообщения с Markdown-разметкой.
     */
    public void sendMessage(Long chatId, String text) {
        SendMessage msg = new SendMessage();
        msg.setChatId(chatId.toString());
        msg.setText(text);
        msg.enableMarkdown(true);
        try {
            execute(msg);
        } catch (TelegramApiException e) {
            msg.setParseMode(null);          // повторяем без разметки
            try {
                execute(msg);
            } catch (TelegramApiException ex) {
                throw new IllegalStateException("Не удалось отправить сообщение", ex);
            }
        }
    }

    /**
     * Отправка текстового сообщения с reply-клавиатурой.
     */
    public void sendMessageWithKeyboard(Long chatId, String text, ReplyKeyboardMarkup markup) {
        SendMessage msg = new SendMessage();
        msg.setChatId(chatId.toString());
        msg.setText(text);
        msg.enableMarkdown(true);
        msg.setReplyMarkup(markup);
        try {
            execute(msg);
        } catch (TelegramApiException e) {
            throw new IllegalStateException("Не удалось отправить сообщение", e);
        }
    }
}