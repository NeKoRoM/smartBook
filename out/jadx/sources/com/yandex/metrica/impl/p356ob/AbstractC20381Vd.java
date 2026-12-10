package com.yandex.metrica.impl.p356ob;

import com.json.C13832nb;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vd */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20381Vd {

    /* JADX INFO: renamed from: a */
    private final String f146493a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vd$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final int f146494a = (int) TimeUnit.SECONDS.toMillis(30);
    }

    public AbstractC20381Vd(String str) {
        this.f146493a = str;
    }

    /* JADX INFO: renamed from: a */
    public HttpsURLConnection m131481a() throws IOException {
        HttpsURLConnection httpsURLConnectionM131714a = C20219P0.m130902i().m130927x().m131714a(this.f146493a);
        int i3 = a.f146494a;
        httpsURLConnectionM131714a.setConnectTimeout(i3);
        httpsURLConnectionM131714a.setReadTimeout(i3);
        httpsURLConnectionM131714a.setDoInput(true);
        httpsURLConnectionM131714a.setRequestProperty("Accept", C13832nb.f102270L);
        httpsURLConnectionM131714a.setRequestProperty("User-Agent", C19871B2.m130091c("com.yandex.mobile.metrica.sdk"));
        return httpsURLConnectionM131714a;
    }
}
