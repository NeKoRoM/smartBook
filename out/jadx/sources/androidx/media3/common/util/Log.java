package androidx.media3.common.util;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class Log {

    /* JADX INFO: renamed from: b */
    private static int f39892b = 0;

    /* JADX INFO: renamed from: c */
    private static boolean f39893c = true;

    /* JADX INFO: renamed from: a */
    private static final Object f39891a = new Object();

    /* JADX INFO: renamed from: d */
    private static Logger f39894d = Logger.f39895a;

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LogLevel {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface Logger {

        /* JADX INFO: renamed from: a */
        public static final Logger f39895a = new Logger() { // from class: androidx.media3.common.util.Log.Logger.1
            @Override // androidx.media3.common.util.Log.Logger
            /* JADX INFO: renamed from: a */
            public void mo32769a(String str, String str2, Throwable th) {
                android.util.Log.d(str, Log.m32759a(str2, th));
            }

            @Override // androidx.media3.common.util.Log.Logger
            /* JADX INFO: renamed from: b */
            public void mo32770b(String str, String str2, Throwable th) {
                android.util.Log.i(str, Log.m32759a(str2, th));
            }

            @Override // androidx.media3.common.util.Log.Logger
            /* JADX INFO: renamed from: e */
            public void mo32771e(String str, String str2, Throwable th) {
                android.util.Log.e(str, Log.m32759a(str2, th));
            }

            @Override // androidx.media3.common.util.Log.Logger
            /* JADX INFO: renamed from: w */
            public void mo32772w(String str, String str2, Throwable th) {
                android.util.Log.w(str, Log.m32759a(str2, th));
            }
        };

        /* JADX INFO: renamed from: a */
        void mo32769a(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: b */
        void mo32770b(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: e */
        void mo32771e(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: w */
        void mo32772w(String str, String str2, Throwable th);
    }

    /* JADX INFO: renamed from: a */
    public static String m32759a(String str, Throwable th) {
        String strM32763e = m32763e(th);
        if (TextUtils.isEmpty(strM32763e)) {
            return str;
        }
        return str + "\n  " + strM32763e.replace("\n", "\n  ") + '\n';
    }

    /* JADX INFO: renamed from: b */
    public static void m32760b(String str, String str2) {
        synchronized (f39891a) {
            try {
                if (f39892b == 0) {
                    f39894d.mo32769a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m32761c(String str, String str2) {
        synchronized (f39891a) {
            try {
                if (f39892b <= 3) {
                    f39894d.mo32771e(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m32762d(String str, String str2, Throwable th) {
        synchronized (f39891a) {
            try {
                if (f39892b <= 3) {
                    f39894d.mo32771e(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m32763e(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f39891a) {
            try {
                if (m32766h(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f39893c) {
                    return android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m32764f(String str, String str2) {
        synchronized (f39891a) {
            try {
                if (f39892b <= 1) {
                    f39894d.mo32770b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m32765g(String str, String str2, Throwable th) {
        synchronized (f39891a) {
            try {
                if (f39892b <= 1) {
                    f39894d.mo32770b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m32766h(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static void m32767i(String str, String str2) {
        synchronized (f39891a) {
            try {
                if (f39892b <= 2) {
                    f39894d.mo32772w(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m32768j(String str, String str2, Throwable th) {
        synchronized (f39891a) {
            try {
                if (f39892b <= 2) {
                    f39894d.mo32772w(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
