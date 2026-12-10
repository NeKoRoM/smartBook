package com.google.firebase.appcheck.internal.util;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class Logger {

    /* JADX INFO: renamed from: c */
    static final Logger f88909c = new Logger("FirebaseAppCheck");

    /* JADX INFO: renamed from: a */
    private final String f88910a;

    /* JADX INFO: renamed from: b */
    private int f88911b = 4;

    public Logger(String str) {
        this.f88910a = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m82426a(int i3) {
        return this.f88911b <= i3 || Log.isLoggable(this.f88910a, i3);
    }

    /* JADX INFO: renamed from: f */
    public static Logger m82427f() {
        return f88909c;
    }

    /* JADX INFO: renamed from: b */
    public void m82428b(String str) {
        m82429c(str, null);
    }

    /* JADX INFO: renamed from: c */
    public void m82429c(String str, Throwable th) {
        if (m82426a(3)) {
            Log.d(this.f88910a, str, th);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m82430d(String str) {
        m82431e(str, null);
    }

    /* JADX INFO: renamed from: e */
    public void m82431e(String str, Throwable th) {
        if (m82426a(6)) {
            Log.e(this.f88910a, str, th);
        }
    }
}
