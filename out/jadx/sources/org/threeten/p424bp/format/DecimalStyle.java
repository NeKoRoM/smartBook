package org.threeten.p424bp.format;

import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.threeten.p424bp.jdk8.Jdk8Methods;

/* JADX INFO: loaded from: classes9.dex */
public final class DecimalStyle {
    private final char decimalSeparator;
    private final char negativeSign;
    private final char positiveSign;
    private final char zeroDigit;
    public static final DecimalStyle STANDARD = new DecimalStyle('0', '+', '-', '.');
    private static final ConcurrentMap<Locale, DecimalStyle> CACHE = new ConcurrentHashMap(16, 0.75f, 2);

    private DecimalStyle(char c3, char c4, char c5, char c6) {
        this.zeroDigit = c3;
        this.positiveSign = c4;
        this.negativeSign = c5;
        this.decimalSeparator = c6;
    }

    private static DecimalStyle create(Locale locale) {
        DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(locale);
        char zeroDigit = decimalFormatSymbols.getZeroDigit();
        char minusSign = decimalFormatSymbols.getMinusSign();
        char decimalSeparator = decimalFormatSymbols.getDecimalSeparator();
        return (zeroDigit == '0' && minusSign == '-' && decimalSeparator == '.') ? STANDARD : new DecimalStyle(zeroDigit, '+', minusSign, decimalSeparator);
    }

    public static Set<Locale> getAvailableLocales() {
        return new HashSet(Arrays.asList(DecimalFormatSymbols.getAvailableLocales()));
    }

    /* JADX INFO: renamed from: of */
    public static DecimalStyle m165394of(Locale locale) {
        Jdk8Methods.requireNonNull(locale, CommonUrlParts.LOCALE);
        ConcurrentMap<Locale, DecimalStyle> concurrentMap = CACHE;
        DecimalStyle decimalStyle = concurrentMap.get(locale);
        if (decimalStyle != null) {
            return decimalStyle;
        }
        concurrentMap.putIfAbsent(locale, create(locale));
        return concurrentMap.get(locale);
    }

    public static DecimalStyle ofDefaultLocale() {
        return m165394of(Locale.getDefault());
    }

    String convertNumberToI18N(String str) {
        char c3 = this.zeroDigit;
        if (c3 == '0') {
            return str;
        }
        int i3 = c3 - '0';
        char[] charArray = str.toCharArray();
        for (int i4 = 0; i4 < charArray.length; i4++) {
            charArray[i4] = (char) (charArray[i4] + i3);
        }
        return new String(charArray);
    }

    int convertToDigit(char c3) {
        int i3 = c3 - this.zeroDigit;
        if (i3 < 0 || i3 > 9) {
            return -1;
        }
        return i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecimalStyle)) {
            return false;
        }
        DecimalStyle decimalStyle = (DecimalStyle) obj;
        return this.zeroDigit == decimalStyle.zeroDigit && this.positiveSign == decimalStyle.positiveSign && this.negativeSign == decimalStyle.negativeSign && this.decimalSeparator == decimalStyle.decimalSeparator;
    }

    public char getDecimalSeparator() {
        return this.decimalSeparator;
    }

    public char getNegativeSign() {
        return this.negativeSign;
    }

    public char getPositiveSign() {
        return this.positiveSign;
    }

    public char getZeroDigit() {
        return this.zeroDigit;
    }

    public int hashCode() {
        return this.zeroDigit + this.positiveSign + this.negativeSign + this.decimalSeparator;
    }

    public String toString() {
        return "DecimalStyle[" + this.zeroDigit + this.positiveSign + this.negativeSign + this.decimalSeparator + C14170v8.i.f104248e;
    }

    public DecimalStyle withDecimalSeparator(char c3) {
        return c3 == this.decimalSeparator ? this : new DecimalStyle(this.zeroDigit, this.positiveSign, this.negativeSign, c3);
    }

    public DecimalStyle withNegativeSign(char c3) {
        return c3 == this.negativeSign ? this : new DecimalStyle(this.zeroDigit, this.positiveSign, c3, this.decimalSeparator);
    }

    public DecimalStyle withPositiveSign(char c3) {
        return c3 == this.positiveSign ? this : new DecimalStyle(this.zeroDigit, c3, this.negativeSign, this.decimalSeparator);
    }

    public DecimalStyle withZeroDigit(char c3) {
        return c3 == this.zeroDigit ? this : new DecimalStyle(c3, this.positiveSign, this.negativeSign, this.decimalSeparator);
    }
}
