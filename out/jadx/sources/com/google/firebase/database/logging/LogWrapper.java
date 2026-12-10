package com.google.firebase.database.logging;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes13.dex */
public class LogWrapper {

    /* JADX INFO: renamed from: a */
    private final Logger f90795a;

    /* JADX INFO: renamed from: b */
    private final String f90796b;

    /* JADX INFO: renamed from: c */
    private final String f90797c;

    public LogWrapper(Logger logger, String str) {
        this(logger, str, null);
    }

    public LogWrapper(Logger logger, String str, String str2) {
        this.f90795a = logger;
        this.f90796b = str;
        this.f90797c = str2;
    }

    /* JADX INFO: renamed from: d */
    private static String m84757d(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: g */
    private long m84758g() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: h */
    private String m84759h(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        if (this.f90797c == null) {
            return str;
        }
        return this.f90797c + " - " + str;
    }

    /* JADX INFO: renamed from: a */
    public void m84760a(String str, Throwable th, Object... objArr) {
        if (m84764f()) {
            String strM84759h = m84759h(str, objArr);
            if (th != null) {
                strM84759h = strM84759h + "\n" + m84757d(th);
            }
            this.f90795a.mo84755b(Logger.Level.DEBUG, this.f90796b, strM84759h, m84758g());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m84761b(String str, Object... objArr) {
        m84760a(str, null, objArr);
    }

    /* JADX INFO: renamed from: c */
    public void m84762c(String str, Throwable th) {
        this.f90795a.mo84755b(Logger.Level.ERROR, this.f90796b, m84759h(str, new Object[0]) + "\n" + m84757d(th), m84758g());
    }

    /* JADX INFO: renamed from: e */
    public void m84763e(String str) {
        this.f90795a.mo84755b(Logger.Level.INFO, this.f90796b, m84759h(str, new Object[0]), m84758g());
    }

    /* JADX INFO: renamed from: f */
    public boolean m84764f() {
        return this.f90795a.mo84754a().ordinal() <= Logger.Level.DEBUG.ordinal();
    }

    /* JADX INFO: renamed from: i */
    public void m84765i(String str) {
        m84766j(str, null);
    }

    /* JADX INFO: renamed from: j */
    public void m84766j(String str, Throwable th) {
        String strM84759h = m84759h(str, new Object[0]);
        if (th != null) {
            strM84759h = strM84759h + "\n" + m84757d(th);
        }
        this.f90795a.mo84755b(Logger.Level.WARN, this.f90796b, strM84759h, m84758g());
    }
}
