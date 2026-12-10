package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class Log {

    /* JADX INFO: renamed from: b */
    private static int f80504b = 0;

    /* JADX INFO: renamed from: c */
    private static boolean f80505c = true;

    /* JADX INFO: renamed from: a */
    private static final Object f80503a = new Object();

    /* JADX INFO: renamed from: d */
    private static Logger f80506d = Logger.f80507a;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LogLevel {
    }

    public interface Logger {

        /* JADX INFO: renamed from: a */
        public static final Logger f80507a = new Logger() { // from class: com.google.android.exoplayer2.util.Log.Logger.1
            @Override // com.google.android.exoplayer2.util.Log.Logger
            /* JADX INFO: renamed from: a */
            public void mo73744a(String str, String str2) {
                android.util.Log.e(str, str2);
            }

            @Override // com.google.android.exoplayer2.util.Log.Logger
            /* JADX INFO: renamed from: b */
            public void mo73745b(String str, String str2) {
                android.util.Log.i(str, str2);
            }

            @Override // com.google.android.exoplayer2.util.Log.Logger
            /* JADX INFO: renamed from: d */
            public void mo73746d(String str, String str2) {
                android.util.Log.d(str, str2);
            }

            @Override // com.google.android.exoplayer2.util.Log.Logger
            /* JADX INFO: renamed from: w */
            public void mo73747w(String str, String str2) {
                android.util.Log.w(str, str2);
            }
        };

        /* JADX INFO: renamed from: a */
        void mo73744a(String str, String str2);

        /* JADX INFO: renamed from: b */
        void mo73745b(String str, String str2);

        /* JADX INFO: renamed from: d */
        void mo73746d(String str, String str2);

        /* JADX INFO: renamed from: w */
        void mo73747w(String str, String str2);
    }

    /* JADX INFO: renamed from: a */
    private static String m73734a(String str, Throwable th) {
        String strM73738e = m73738e(th);
        if (TextUtils.isEmpty(strM73738e)) {
            return str;
        }
        return str + "\n  " + strM73738e.replace("\n", "\n  ") + '\n';
    }

    /* JADX INFO: renamed from: b */
    public static void m73735b(String str, String str2) {
        synchronized (f80503a) {
            try {
                if (f80504b == 0) {
                    f80506d.mo73746d(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m73736c(String str, String str2) {
        synchronized (f80503a) {
            try {
                if (f80504b <= 3) {
                    f80506d.mo73744a(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m73737d(String str, String str2, Throwable th) {
        m73736c(str, m73734a(str2, th));
    }

    /* JADX INFO: renamed from: e */
    public static String m73738e(Throwable th) {
        synchronized (f80503a) {
            try {
                if (th == null) {
                    return null;
                }
                if (m73741h(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f80505c) {
                    return android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m73739f(String str, String str2) {
        synchronized (f80503a) {
            try {
                if (f80504b <= 1) {
                    f80506d.mo73745b(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m73740g(String str, String str2, Throwable th) {
        m73739f(str, m73734a(str2, th));
    }

    /* JADX INFO: renamed from: h */
    private static boolean m73741h(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static void m73742i(String str, String str2) {
        synchronized (f80503a) {
            try {
                if (f80504b <= 2) {
                    f80506d.mo73747w(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m73743j(String str, String str2, Throwable th) {
        m73742i(str, m73734a(str2, th));
    }
}
