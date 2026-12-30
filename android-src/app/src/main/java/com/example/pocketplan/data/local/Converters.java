package com.example.pocketplan.data.local;

import androidx.room.TypeConverter;

import com.example.pocketplan.domain.AllocationType;
import com.example.pocketplan.domain.IncomeType;
import com.example.pocketplan.domain.LedgerEntryKind;
import com.example.pocketplan.domain.MaximumLimitBehavior;
import com.example.pocketplan.domain.MaximumLimitType;

import java.time.LocalDate;

public class Converters {
    @TypeConverter
    public static String fromIncomeType(IncomeType type) {
        return type == null ? null : type.name();
    }

    @TypeConverter
    public static IncomeType toIncomeType(String value) {
        return value == null ? null : IncomeType.valueOf(value);
    }
    @TypeConverter
    public static String fromAllocationType(AllocationType type) {
        return type == null ? null : type.name();
    }

    @TypeConverter
    public static AllocationType toAllocationType(String value) {
        return value == null ? null : AllocationType.valueOf(value);
    }
    @TypeConverter
    public static String fromLedgerEntryKind(LedgerEntryKind type) {
        return type == null ? null : type.name();
    }

    @TypeConverter
    public static LedgerEntryKind toLedgerEntryKind(String value) {
        return value == null ? null : LedgerEntryKind.valueOf(value);
    }
    @TypeConverter
    public static String fromMaximumLimitBehavior(MaximumLimitBehavior type) {
        return type == null ? null : type.name();
    }

    @TypeConverter
    public static MaximumLimitBehavior toMaximumLimitBehavior(String value) {
        return value == null ? null : MaximumLimitBehavior.valueOf(value);
    }
    @TypeConverter
    public static String fromMaximumLimitType(MaximumLimitType type) {
        return type == null ? null : type.name();
    }

    @TypeConverter
    public static MaximumLimitType toMaximumLimitType(String value) {
        return value == null ? null : MaximumLimitType.valueOf(value);
    }
    @TypeConverter
    public static String fromLocalDate(LocalDate date) {
        return date == null ? null : date.toString();
    }

    @TypeConverter
    public static LocalDate toLocalDate(String value){
        return value == null ? null : LocalDate.parse(value);
    }

}
