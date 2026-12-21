package com.bot.holidaybot.service;

import com.bot.holidaybot.model.Holiday;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class HolidayService {
    private final List<Holiday> holidays = new ArrayList<>();

    public HolidayService() {
        holidays.add(new Holiday(LocalDate.of(2026, 1, 1), "Новый год"));
        holidays.add(new Holiday(LocalDate.of(2026, 1, 7), "Рождество"));
        holidays.add(new Holiday(LocalDate.of(2026, 2, 23), "День защитника Отечества"));
        holidays.add(new Holiday(LocalDate.of(2026, 3, 8), "8 Марта"));
        holidays.add(new Holiday(LocalDate.of(2026, 5, 1), "Праздник Весны и Труда"));
        holidays.add(new Holiday(LocalDate.of(2026, 5, 9), "День Победы"));
        holidays.add(new Holiday(LocalDate.of(2026, 6, 12), "День России"));
        holidays.add(new Holiday(LocalDate.of(2026, 11, 4), "День народного единства"));
        holidays.add(new Holiday(LocalDate.of(2026, 12, 31), "Новый год (канун)"));
    }

    public List<Holiday> getAll() {
        List<Holiday> copy = new ArrayList<>(holidays);
        copy.sort(Comparator.comparing(Holiday::getDate));
        return copy;
    }

    public List<Holiday> getToday() {
        LocalDate today = LocalDate.now();
        List<Holiday> result = new ArrayList<>();
        for (Holiday h : holidays) {
            if (h.getDate().getMonth() == today.getMonth()
                    && h.getDate().getDayOfMonth() == today.getDayOfMonth()) {
                result.add(h);
            }
        }
        return result;
    }

    public List<Holiday> getUpcoming(int limit) {
        if (limit < 1) {
            return List.of();
        }
        LocalDate today = LocalDate.now();
        List<Holiday> result = new ArrayList<>();
        for (Holiday h : holidays) {
            LocalDate next = h.getDate().withYear(today.getYear());
            if (next.isBefore(today)) {
                next = next.plusYears(1);
            }
            result.add(new Holiday(next, h.getName()));
        }
        result.sort(Comparator.comparing(Holiday::getDate));
        return result.size() > limit ? new ArrayList<>(result.subList(0, limit)) : result;
    }

    public List<Holiday> search(String query) {
        String q = query.toLowerCase();
        List<Holiday> result = new ArrayList<>();
        for (Holiday h : holidays) {
            if (h.getName().toLowerCase().contains(q)) {
                result.add(h);
            }
        }
        return result;
    }

    public void add(LocalDate date, String name) {
        Holiday h = new Holiday(date, name);
        int pos = 0;
        while (pos < holidays.size() && holidays.get(pos).getDate().isBefore(date)) {
            pos++;
        }
        holidays.add(pos, h);
    }

    public boolean delete(int index) {
        if (index < 0 || index >= holidays.size()) {
            return false;
        }
        holidays.remove(index);
        return true;
    }
}