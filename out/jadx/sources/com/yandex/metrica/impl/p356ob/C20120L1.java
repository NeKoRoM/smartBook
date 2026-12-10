package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.L1 */
/* JADX INFO: loaded from: classes9.dex */
public class C20120L1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20119L0 f145573a;

    /* JADX INFO: renamed from: b */
    private boolean f145574b;

    public C20120L1(@NonNull C19941Dm c19941Dm) {
        this(c19941Dm, new C20119L0());
    }

    @VisibleForTesting
    C20120L1(@NonNull C19941Dm c19941Dm, @NonNull C20119L0 c20119l0) {
        this.f145574b = false;
        this.f145573a = c20119l0;
    }

    /* JADX INFO: renamed from: a */
    public void m130680a(@NonNull Context context) {
        long jOptLong;
        synchronized (this) {
        }
        if (this.f145574b) {
            return;
        }
        synchronized (this) {
            try {
                String strM131466a = C20368V0.m131466a(this.f145573a.m130675a(context, "metrica_service_settings.dat"));
                jOptLong = !TextUtils.isEmpty(strM131466a) ? new JSONObject(strM131466a).optLong("delay") : 0L;
            } catch (Throwable unused) {
            }
        }
        if (jOptLong > 0) {
            try {
                Thread.sleep(jOptLong);
            } catch (Throwable unused2) {
            }
        }
        this.f145574b = true;
    }
}
