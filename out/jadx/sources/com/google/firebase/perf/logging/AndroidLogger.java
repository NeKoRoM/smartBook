package com.google.firebase.perf.logging;

import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class AndroidLogger {

    /* JADX INFO: renamed from: c */
    private static volatile AndroidLogger f91478c;

    /* JADX INFO: renamed from: a */
    private final LogWrapper f91479a;

    /* JADX INFO: renamed from: b */
    private boolean f91480b;

    private AndroidLogger() {
        this(null);
    }

    public AndroidLogger(LogWrapper logWrapper) {
        this.f91480b = false;
        this.f91479a = logWrapper == null ? LogWrapper.m85785c() : logWrapper;
    }

    /* JADX INFO: renamed from: e */
    public static AndroidLogger m85770e() {
        if (f91478c == null) {
            synchronized (AndroidLogger.class) {
                try {
                    if (f91478c == null) {
                        f91478c = new AndroidLogger();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f91478c;
    }

    /* JADX INFO: renamed from: a */
    public void m85771a(String str) {
        if (this.f91480b) {
            this.f91479a.m85786a(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m85772b(String str, Object... objArr) {
        if (this.f91480b) {
            this.f91479a.m85786a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m85773c(String str) {
        if (this.f91480b) {
            this.f91479a.m85787b(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m85774d(String str, Object... objArr) {
        if (this.f91480b) {
            this.f91479a.m85787b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m85775f(String str) {
        if (this.f91480b) {
            this.f91479a.m85788d(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m85776g(String str, Object... objArr) {
        if (this.f91480b) {
            this.f91479a.m85788d(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m85777h() {
        return this.f91480b;
    }

    /* JADX INFO: renamed from: i */
    public void m85778i(boolean z2) {
        this.f91480b = z2;
    }

    /* JADX INFO: renamed from: j */
    public void m85779j(String str) {
        if (this.f91480b) {
            this.f91479a.m85789e(str);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m85780k(String str, Object... objArr) {
        if (this.f91480b) {
            this.f91479a.m85789e(String.format(Locale.ENGLISH, str, objArr));
        }
    }
}
