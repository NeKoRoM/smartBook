package com.google.firebase.crashlytics.internal;

import android.util.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Logger {

    /* JADX INFO: renamed from: c */
    static final Logger f89112c = new Logger("FirebaseCrashlytics");

    /* JADX INFO: renamed from: a */
    private final String f89113a;

    /* JADX INFO: renamed from: b */
    private int f89114b = 4;

    public Logger(String str) {
        this.f89113a = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m82700a(int i3) {
        return this.f89114b <= i3 || Log.isLoggable(this.f89113a, i3);
    }

    /* JADX INFO: renamed from: f */
    public static Logger m82701f() {
        return f89112c;
    }

    /* JADX INFO: renamed from: b */
    public void m82702b(String str) {
        m82703c(str, null);
    }

    /* JADX INFO: renamed from: c */
    public void m82703c(String str, Throwable th) {
        if (m82700a(3)) {
            Log.d(this.f89113a, str, th);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m82704d(String str) {
        m82705e(str, null);
    }

    /* JADX INFO: renamed from: e */
    public void m82705e(String str, Throwable th) {
        if (m82700a(6)) {
            Log.e(this.f89113a, str, th);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m82706g(String str) {
        m82707h(str, null);
    }

    /* JADX INFO: renamed from: h */
    public void m82707h(String str, Throwable th) {
        if (m82700a(4)) {
            Log.i(this.f89113a, str, th);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m82708i(String str) {
        m82709j(str, null);
    }

    /* JADX INFO: renamed from: j */
    public void m82709j(String str, Throwable th) {
        if (m82700a(2)) {
            Log.v(this.f89113a, str, th);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m82710k(String str) {
        m82711l(str, null);
    }

    /* JADX INFO: renamed from: l */
    public void m82711l(String str, Throwable th) {
        if (m82700a(5)) {
            Log.w(this.f89113a, str, th);
        }
    }
}
