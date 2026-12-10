package com.yandex.metrica.impl.p356ob;

import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ob */
/* JADX INFO: loaded from: classes4.dex */
public final class C20205Ob {

    /* JADX INFO: renamed from: a */
    private final C21054ui f145821a;

    public C20205Ob(@NotNull C21054ui c21054ui) {
        this.f145821a = c21054ui;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final HttpsURLConnection m130873a() {
        HttpsURLConnection httpsURLConnectionM131714a;
        String strM133122c = this.f145821a.m133122c();
        try {
            C20219P0 c20219p0M130902i = C20219P0.m130902i();
            Intrinsics.m151743i(c20219p0M130902i, "GlobalServiceLocator.getInstance()");
            httpsURLConnectionM131714a = c20219p0M130902i.m130927x().m131714a(strM133122c);
        } catch (Throwable unused) {
            httpsURLConnectionM131714a = null;
        }
        if (httpsURLConnectionM131714a == null) {
            return null;
        }
        httpsURLConnectionM131714a.setInstanceFollowRedirects(true);
        int i3 = AbstractC20381Vd.a.f146494a;
        httpsURLConnectionM131714a.setConnectTimeout(i3);
        httpsURLConnectionM131714a.setReadTimeout(i3);
        httpsURLConnectionM131714a.setUseCaches(false);
        return httpsURLConnectionM131714a;
    }
}
