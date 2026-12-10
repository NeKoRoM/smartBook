package com.yandex.metrica.billing_interface;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.billing_interface.c */
/* JADX INFO: loaded from: classes3.dex */
public class C19804c {

    /* JADX INFO: renamed from: c */
    private static final Pattern f144666c = Pattern.compile("P(\\d+)(\\S+)");

    /* JADX INFO: renamed from: a */
    public final int f144667a;

    /* JADX INFO: renamed from: b */
    public final a f144668b;

    /* JADX INFO: renamed from: com.yandex.metrica.billing_interface.c$a */
    /* JADX INFO: loaded from: classes12.dex */
    public enum a {
        TIME_UNIT_UNKNOWN,
        DAY,
        WEEK,
        MONTH,
        YEAR
    }

    public C19804c(int i3, a aVar) {
        this.f144667a = i3;
        this.f144668b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static C19804c m129976a(String str) {
        a aVar;
        Matcher matcher = f144666c.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        String strGroup = matcher.group(1);
        String strGroup2 = matcher.group(2);
        if (strGroup == null || strGroup2 == null) {
            return null;
        }
        try {
            int i3 = Integer.parseInt(strGroup);
            char cCharAt = strGroup2.charAt(0);
            if (cCharAt == 'D') {
                aVar = a.DAY;
            } else if (cCharAt == 'M') {
                aVar = a.MONTH;
            } else if (cCharAt != 'W') {
                aVar = cCharAt != 'Y' ? a.TIME_UNIT_UNKNOWN : a.YEAR;
            } else {
                aVar = a.WEEK;
            }
            return new C19804c(i3, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19804c.class != obj.getClass()) {
            return false;
        }
        C19804c c19804c = (C19804c) obj;
        return this.f144667a == c19804c.f144667a && this.f144668b == c19804c.f144668b;
    }

    public int hashCode() {
        return (this.f144667a * 31) + this.f144668b.hashCode();
    }

    public String toString() {
        return "Period{number=" + this.f144667a + "timeUnit=" + this.f144668b + "}";
    }
}
