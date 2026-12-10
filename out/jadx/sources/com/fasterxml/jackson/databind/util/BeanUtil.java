package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JavaType;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes7.dex */
public class BeanUtil {
    /* JADX INFO: renamed from: a */
    public static String m65477a(JavaType javaType) {
        String str;
        String str2;
        String name = javaType.m63133s().getName();
        if (m65479c(name)) {
            if (name.indexOf(46, 10) >= 0) {
                return null;
            }
            str = "Java 8 date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310";
        } else {
            if (!m65480d(name)) {
                return null;
            }
            str = "Joda date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-joda";
        }
        return String.format("%s type %s not supported by default: add Module \"%s\" to enable handling", str, ClassUtil.m65488G(javaType), str2);
    }

    /* JADX INFO: renamed from: b */
    public static Object m65478b(JavaType javaType) {
        Class clsM63133s = javaType.m63133s();
        Class clsM65511b0 = ClassUtil.m65511b0(clsM63133s);
        if (clsM65511b0 != null) {
            return ClassUtil.m65532m(clsM65511b0);
        }
        if (javaType.mo63101F() || javaType.mo62772c()) {
            return JsonInclude.Include.NON_EMPTY;
        }
        if (clsM63133s == String.class) {
            return "";
        }
        if (javaType.m63111P(Date.class)) {
            return new Date(0L);
        }
        if (!javaType.m63111P(Calendar.class)) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(0L);
        return gregorianCalendar;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m65479c(String str) {
        return str.startsWith("java.time.");
    }

    /* JADX INFO: renamed from: d */
    private static boolean m65480d(String str) {
        return str.startsWith("org.joda.time.");
    }

    /* JADX INFO: renamed from: e */
    public static String m65481e(String str, int i3) {
        int length = str.length();
        if (length == i3) {
            return null;
        }
        char cCharAt = str.charAt(i3);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i3);
        }
        int i4 = i3 + 1;
        if (i4 < length && Character.isUpperCase(str.charAt(i4))) {
            return str.substring(i3);
        }
        StringBuilder sb = new StringBuilder(length - i3);
        sb.append(lowerCase);
        sb.append((CharSequence) str, i4, length);
        return sb.toString();
    }
}
