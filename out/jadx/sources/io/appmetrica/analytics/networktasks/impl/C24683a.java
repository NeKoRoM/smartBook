package io.appmetrica.analytics.networktasks.impl;

import android.text.TextUtils;
import com.json.C13293am;
import io.appmetrica.analytics.network.internal.NetworkClient;
import io.appmetrica.analytics.network.internal.Request;
import io.appmetrica.analytics.network.internal.Response;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: io.appmetrica.analytics.networktasks.impl.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C24683a {
    /* JADX INFO: renamed from: a */
    public static Response m146046a(String str, String str2, SSLSocketFactory sSLSocketFactory) {
        Request.Builder builderWithMethod = new Request.Builder(str2).withMethod(C13293am.f99294a);
        if (!TextUtils.isEmpty(str)) {
            builderWithMethod.addHeader("If-None-Match", str);
        }
        NetworkClient.Builder builderWithSslSocketFactory = new NetworkClient.Builder().withInstanceFollowRedirects(true).withSslSocketFactory(sSLSocketFactory);
        int i3 = AbstractC24684b.f166231a;
        return builderWithSslSocketFactory.withConnectTimeout(i3).withReadTimeout(i3).build().newCall(builderWithMethod.build()).execute();
    }
}
