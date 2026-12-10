package org.checkerframework.checker.i18nformatter.qual;

import java.util.Date;
import java.util.StringJoiner;
import p374g2.AbstractC23052b;

/* JADX INFO: loaded from: classes.dex */
public enum I18nConversionCategory {
    UNUSED(null, null),
    GENERAL(null, null),
    DATE(new Class[]{Date.class, Number.class}, new String[]{"date", "time"}),
    NUMBER(new Class[]{Number.class}, new String[]{"number", "choice"});


    /* JADX INFO: renamed from: i */
    static I18nConversionCategory[] f185951i = {DATE, NUMBER};

    /* JADX INFO: renamed from: b */
    public final Class[] f185953b;

    /* JADX INFO: renamed from: c */
    public final String[] f185954c;

    I18nConversionCategory(Class[] clsArr, String[] strArr) {
        this.f185953b = clsArr;
        this.f185954c = strArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = new StringBuilder(name());
        if (this.f185953b == null) {
            sb.append(" conversion category (all types)");
        } else {
            StringJoiner stringJoinerM143831a = AbstractC23052b.m143831a(", ", " conversion category (one of: ", ")");
            for (Class cls : this.f185953b) {
                stringJoinerM143831a.add(cls.getCanonicalName());
            }
            sb.append(stringJoinerM143831a);
        }
        return sb.toString();
    }
}
