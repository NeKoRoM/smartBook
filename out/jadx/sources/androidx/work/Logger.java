package androidx.work;

import android.util.Log;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public abstract class Logger {

    /* JADX INFO: renamed from: a */
    private static final Object f48726a = new Object();

    /* JADX INFO: renamed from: b */
    private static volatile Logger f48727b = null;

    /* JADX INFO: renamed from: c */
    private static final int f48728c = 20;

    /* JADX INFO: loaded from: classes7.dex */
    public static class LogcatLogger extends Logger {

        /* JADX INFO: renamed from: d */
        private final int f48729d;

        public LogcatLogger(int i3) {
            super(i3);
            this.f48729d = i3;
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: a */
        public void mo41907a(String str, String str2) {
            if (this.f48729d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: b */
        public void mo41908b(String str, String str2, Throwable th) {
            if (this.f48729d <= 3) {
                Log.d(str, str2, th);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: c */
        public void mo41909c(String str, String str2) {
            if (this.f48729d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: d */
        public void mo41910d(String str, String str2, Throwable th) {
            if (this.f48729d <= 6) {
                Log.e(str, str2, th);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: f */
        public void mo41911f(String str, String str2) {
            if (this.f48729d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: g */
        public void mo41912g(String str, String str2, Throwable th) {
            if (this.f48729d <= 4) {
                Log.i(str, str2, th);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: j */
        public void mo41913j(String str, String str2) {
            if (this.f48729d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: k */
        public void mo41914k(String str, String str2) {
            if (this.f48729d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // androidx.work.Logger
        /* JADX INFO: renamed from: l */
        public void mo41915l(String str, String str2, Throwable th) {
            if (this.f48729d <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public Logger(int i3) {
    }

    /* JADX INFO: renamed from: e */
    public static Logger m41904e() {
        Logger logger;
        synchronized (f48726a) {
            try {
                if (f48727b == null) {
                    f48727b = new LogcatLogger(3);
                }
                logger = f48727b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logger;
    }

    /* JADX INFO: renamed from: h */
    public static void m41905h(Logger logger) {
        synchronized (f48726a) {
            f48727b = logger;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m41906i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i3 = f48728c;
        if (length >= i3) {
            sb.append(str.substring(0, i3));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo41907a(String str, String str2);

    /* JADX INFO: renamed from: b */
    public abstract void mo41908b(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: c */
    public abstract void mo41909c(String str, String str2);

    /* JADX INFO: renamed from: d */
    public abstract void mo41910d(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: f */
    public abstract void mo41911f(String str, String str2);

    /* JADX INFO: renamed from: g */
    public abstract void mo41912g(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: j */
    public abstract void mo41913j(String str, String str2);

    /* JADX INFO: renamed from: k */
    public abstract void mo41914k(String str, String str2);

    /* JADX INFO: renamed from: l */
    public abstract void mo41915l(String str, String str2, Throwable th);
}
