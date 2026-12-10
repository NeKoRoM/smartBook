package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.G1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23479G1 {

    /* JADX INFO: renamed from: a */
    public final C23894X9 f163255a;

    /* JADX INFO: renamed from: b */
    public boolean f163256b;

    public C23479G1() {
        this(new C23894X9());
    }

    public C23479G1(C23894X9 c23894x9) {
        this.f163256b = false;
        this.f163255a = c23894x9;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m144177a(Context context) {
        String strM144187a;
        try {
            this.f163255a.getClass();
            strM144187a = AbstractC23488Ga.m144187a(FileUtils.getFileFromAppStorage(context, "metrica_service_settings.dat"));
        } catch (Throwable unused) {
        }
        return !TextUtils.isEmpty(strM144187a) ? new JSONObject(strM144187a).optLong("delay") : 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m144178b(Context context) {
        synchronized (this) {
        }
        if (this.f163256b) {
            return;
        }
        long jM144177a = m144177a(context);
        if (jM144177a > 0) {
            try {
                Thread.sleep(jM144177a);
            } catch (Throwable unused) {
            }
        }
        this.f163256b = true;
    }
}
