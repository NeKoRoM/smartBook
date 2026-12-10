package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ek */
/* JADX INFO: loaded from: classes.dex */
public final class C23450Ek {

    /* JADX INFO: renamed from: a */
    public final String f163202a;

    /* JADX INFO: renamed from: b */
    public final String f163203b;

    /* JADX INFO: renamed from: c */
    public final Integer f163204c;

    /* JADX INFO: renamed from: d */
    public final Integer f163205d;

    /* JADX INFO: renamed from: e */
    public final String f163206e;

    /* JADX INFO: renamed from: f */
    public final Boolean f163207f;

    public C23450Ek(StackTraceElement stackTraceElement) {
        this(stackTraceElement.getClassName(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()), null, stackTraceElement.getMethodName(), Boolean.valueOf(stackTraceElement.isNativeMethod()));
    }

    public C23450Ek(String str, String str2, Integer num, Integer num2, String str3, Boolean bool) {
        this.f163202a = str;
        this.f163203b = str2;
        this.f163204c = num;
        this.f163205d = num2;
        this.f163206e = str3;
        this.f163207f = bool;
    }
}
