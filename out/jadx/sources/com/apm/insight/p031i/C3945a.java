package com.apm.insight.p031i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.C4029s;
import java.util.UUID;

/* JADX INFO: renamed from: com.apm.insight.i.a */
/* JADX INFO: loaded from: classes5.dex */
public class C3945a {

    /* JADX INFO: renamed from: a */
    private static volatile UUID f52129a = null;

    /* JADX INFO: renamed from: b */
    private static String f52130b = "";

    @SuppressLint({"MissingPermission", "HardwareIds"})
    private C3945a(Context context) {
        if (f52129a == null) {
            synchronized (C3945a.class) {
                if (f52129a == null) {
                    String string = null;
                    String strM45436a = C4029s.m45427a().m45436a((String) null);
                    if (strM45436a != null) {
                        f52129a = UUID.fromString(strM45436a);
                    } else {
                        try {
                            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        } catch (Throwable unused) {
                        }
                        try {
                            f52129a = string != null ? UUID.nameUUIDFromBytes(string.getBytes("utf8")) : UUID.randomUUID();
                        } catch (Throwable unused2) {
                        }
                        try {
                            C4029s.m45427a().m45442c(f52129a.toString());
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m44771a(Context context) {
        UUID uuidM44772a;
        try {
            if (TextUtils.isEmpty(f52130b) && (uuidM44772a = new C3945a(context).m44772a()) != null) {
                f52130b = uuidM44772a.toString();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f52130b;
    }

    /* JADX INFO: renamed from: a */
    public UUID m44772a() {
        return f52129a;
    }
}
