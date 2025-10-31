package com.kd.utils;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Optional;

public class DateTime {

  // Common formatters. DateTimeFormatter is immutable and thread-safe.
  public static final DateTimeFormatter ISO_INSTANT_FORMATTER = DateTimeFormatter.ISO_INSTANT;
  public static final DateTimeFormatter ISO_LOCAL_DATE_TIME_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
  public static final DateTimeFormatter ISO_LOCAL_DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
  public static final DateTimeFormatter DD_MM_YYYY_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

  private DateTime() {
    // Private constructor to prevent instantiation
  }

  /**
   * Converts an Instant to a LocalDateTime using the UTC time zone.
   *
   * @param instant The Instant to convert.
   * @return A LocalDateTime object in UTC.
   */
  public static LocalDateTime instantToUtcLocalDateTime(Instant instant) {
    return LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
  }

  /**
   * Converts an Instant to a LocalDateTime using a specific ZoneId.
   *
   * @param instant The Instant to convert.
   * @param zoneId  The ZoneId to apply.
   * @return A LocalDateTime object in the specified zone.
   */
  public static LocalDateTime instantToLocalDateTime(Instant instant, ZoneId zoneId) {
    return LocalDateTime.ofInstant(instant, zoneId);
  }

  /**
   * Converts a LocalDateTime to an Instant using the UTC time zone.
   *
   * @param localDateTime The LocalDateTime to convert.
   * @return An Instant representing the same point in time in UTC.
   */
  public static Instant localDateTimeToInstantInUtc(LocalDateTime localDateTime) {

    LocalDateTime now = LocalDateTime.now();
    now.withDayOfMonth(1).toLocalDate().atStartOfDay();
    now.with(DayOfWeek.MONDAY).toLocalDate().atStartOfDay();
    return localDateTime.toInstant(ZoneOffset.UTC);
  }

  /**
   * Formats a ZonedDateTime into a string using the ISO Instant formatter.
   *
   * @param zonedDateTime The ZonedDateTime to format.
   * @return A formatted String in ISO format (e.g., "2025-10-08T02:49:00.000Z").
   */
  public static String formatIsoInstant(ZonedDateTime zonedDateTime) {
    return ISO_INSTANT_FORMATTER.format(zonedDateTime);
  }

  /**
   * Formats a LocalDateTime into a string with a specified pattern.
   *
   * @param localDateTime The LocalDateTime to format.
   * @param pattern       The format pattern (e.g., "dd-MM-yyyy HH:mm:ss").
   * @return The formatted date-time string.
   */
  public static String formatLocalDateTime(LocalDateTime localDateTime, String pattern) {
    return localDateTime.format(DateTimeFormatter.ofPattern(pattern));
  }

  /**
   * Parses a date-time string into a LocalDateTime using the given pattern.
   *
   * @param dateTimeString The date-time string to parse.
   * @param pattern        The format pattern.
   * @return An Optional containing the parsed LocalDateTime, or empty if parsing fails.
   */
  public static Optional<LocalDateTime> parseLocalDateTime(String dateTimeString, String pattern) {
    try {
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
      return Optional.of(LocalDateTime.parse(dateTimeString, formatter));
    } catch (Exception e) {
      return Optional.empty();
    }
  }

  /**
   * Calculates the difference in days between two LocalDate objects.
   *
   * @param startDate The start date.
   * @param endDate   The end date.
   * @return The number of days between the two dates (can be negative).
   */
  public static long getDayDifference(LocalDate startDate, LocalDate endDate) {
    return ChronoUnit.DAYS.between(startDate, endDate);
  }

  /**
   * Checks if a date is between two other dates (inclusive).
   *
   * @param date      The date to check.
   * @param startDate The start date.
   * @param endDate   The end date.
   * @return true if the date is within the range, otherwise false.
   */
  public static boolean isBetween(LocalDate date, LocalDate startDate, LocalDate endDate) {
    return !date.isBefore(startDate) && !date.isAfter(endDate);
  }
}
