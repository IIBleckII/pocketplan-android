package com.example.pocketplan.domain;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;


public final class MoneyUtils {
    private MoneyUtils() {
    }

    public static long toCents(BigDecimal amount){
        return amount.movePointRight(2).longValueExact();
    }

    public static BigDecimal toReais(long cents){
        return BigDecimal.valueOf(cents, 2);
    }


    public static String format(long cents){
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator(',');
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0.00", symbols);
        return df.format(toReais(cents));
    }
}
