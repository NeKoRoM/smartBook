package org.checkerframework.checker.formatter.qual;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.StringJoiner;
import p374g2.AbstractC23052b;

/* JADX INFO: loaded from: classes5.dex */
public enum ConversionCategory {
    GENERAL("bBhHsS", null),
    CHAR("cC", Character.class, Byte.class, Short.class, Integer.class),
    INT("doxX", Byte.class, Short.class, Integer.class, Long.class, BigInteger.class),
    FLOAT("eEfgGaA", Float.class, Double.class, BigDecimal.class),
    TIME("tT", Long.class, Calendar.class, Date.class),
    CHAR_AND_INT(null, Byte.class, Short.class, Integer.class),
    INT_AND_TIME(null, Long.class),
    NULL(null, new Class[0]),
    UNUSED(null, null);


    /* JADX INFO: renamed from: b */
    public final Class[] f185945b;

    /* JADX INFO: renamed from: c */
    public final String f185946c;

    ConversionCategory(String str, Class... clsArr) {
        this.f185946c = str;
        if (clsArr == null) {
            this.f185945b = clsArr;
            return;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(cls);
            Class clsM163598a = m163598a(cls);
            if (clsM163598a != null) {
                arrayList.add(clsM163598a);
            }
        }
        this.f185945b = (Class[]) arrayList.toArray(new Class[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    private static Class m163598a(Class cls) {
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name());
        sb.append(" conversion category");
        Class[] clsArr = this.f185945b;
        if (clsArr == null || clsArr.length == 0) {
            return sb.toString();
        }
        StringJoiner stringJoinerM143831a = AbstractC23052b.m143831a(", ", "(one of: ", ")");
        for (Class cls : this.f185945b) {
            stringJoinerM143831a.add(cls.getSimpleName());
        }
        sb.append(" ");
        sb.append(stringJoinerM143831a);
        return sb.toString();
    }
}
