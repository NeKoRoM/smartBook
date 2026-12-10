package com.google.firebase.database.logging;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DefaultLogger implements Logger {

    /* JADX INFO: renamed from: a */
    private final Set f90792a;

    /* JADX INFO: renamed from: b */
    private final Logger.Level f90793b;

    /* JADX INFO: renamed from: com.google.firebase.database.logging.DefaultLogger$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C120311 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90794a;

        static {
            int[] iArr = new int[Logger.Level.values().length];
            f90794a = iArr;
            try {
                iArr[Logger.Level.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90794a[Logger.Level.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90794a[Logger.Level.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90794a[Logger.Level.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public DefaultLogger(Logger.Level level, List list) {
        if (list != null) {
            this.f90792a = new HashSet(list);
        } else {
            this.f90792a = null;
        }
        this.f90793b = level;
    }

    @Override // com.google.firebase.database.logging.Logger
    /* JADX INFO: renamed from: a */
    public Logger.Level mo84754a() {
        return this.f90793b;
    }

    @Override // com.google.firebase.database.logging.Logger
    /* JADX INFO: renamed from: b */
    public void mo84755b(Logger.Level level, String str, String str2, long j3) {
        if (m84756g(level, str)) {
            String strMo84749c = mo84749c(level, str, str2, j3);
            int i3 = C120311.f90794a[level.ordinal()];
            if (i3 == 1) {
                mo84751e(str, strMo84749c);
                return;
            }
            if (i3 == 2) {
                mo84753h(str, strMo84749c);
            } else if (i3 == 3) {
                mo84752f(str, strMo84749c);
            } else {
                if (i3 != 4) {
                    throw new RuntimeException("Should not reach here!");
                }
                mo84750d(str, strMo84749c);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected String mo84749c(Logger.Level level, String str, String str2, long j3) {
        return new Date(j3).toString() + " [" + level + "] " + str + ": " + str2;
    }

    /* JADX INFO: renamed from: d */
    protected void mo84750d(String str, String str2) {
        System.out.println(str2);
    }

    /* JADX INFO: renamed from: e */
    protected void mo84751e(String str, String str2) {
        System.err.println(str2);
    }

    /* JADX INFO: renamed from: f */
    protected void mo84752f(String str, String str2) {
        System.out.println(str2);
    }

    /* JADX INFO: renamed from: g */
    protected boolean m84756g(Logger.Level level, String str) {
        return level.ordinal() >= this.f90793b.ordinal() && (this.f90792a == null || level.ordinal() > Logger.Level.DEBUG.ordinal() || this.f90792a.contains(str));
    }

    /* JADX INFO: renamed from: h */
    protected void mo84753h(String str, String str2) {
        System.out.println(str2);
    }
}
