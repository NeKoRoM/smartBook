package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c0 */
/* JADX INFO: loaded from: classes2.dex */
public class C20549c0 {

    /* JADX INFO: renamed from: f */
    private static final Object f147123f = new Object();

    /* JADX INFO: renamed from: g */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20549c0 f147124g;

    /* JADX INFO: renamed from: a */
    public final String f147125a = Build.MANUFACTURER;

    /* JADX INFO: renamed from: b */
    public final String f147126b = Build.MODEL;

    /* JADX INFO: renamed from: c */
    public final String f147127c = Build.VERSION.RELEASE;

    /* JADX INFO: renamed from: d */
    public final int f147128d = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final String f147129e = String.valueOf(C20957r2.m132839a());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c0$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a extends ArrayList<String> {
        a(C20549c0 c20549c0) {
            if (C20957r2.m132840b()) {
                add("Superuser.apk");
            }
            if (C20957r2.m132841c()) {
                add("su.so");
            }
        }
    }

    @VisibleForTesting
    public C20549c0() {
        Collections.unmodifiableList(new a(this));
    }

    /* JADX INFO: renamed from: a */
    public static C20549c0 m131877a() {
        if (f147124g == null) {
            synchronized (f147123f) {
                try {
                    if (f147124g == null) {
                        f147124g = new C20549c0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f147124g;
    }
}
