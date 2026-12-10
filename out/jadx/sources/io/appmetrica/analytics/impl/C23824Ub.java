package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ub */
/* JADX INFO: loaded from: classes11.dex */
public final class C23824Ub {

    /* JADX INFO: renamed from: a */
    public volatile String f163905a;

    /* JADX INFO: renamed from: a */
    public static String m144635a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (String) cls.getMethod("getProcessName", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m144636a(@NonNull String str) {
        try {
            if (TextUtils.isEmpty(m144637b())) {
                return false;
            }
            String strM144637b = m144637b();
            StringBuilder sb = new StringBuilder(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(str);
            return strM144637b.endsWith(sb.toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m144637b() {
        if (this.f163905a != null) {
            return this.f163905a;
        }
        synchronized (this) {
            try {
                if (this.f163905a == null) {
                    this.f163905a = m144635a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f163905a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m144638c() {
        try {
            return (TextUtils.isEmpty(m144637b()) || m144637b().contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
