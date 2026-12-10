package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.et */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC21568et extends InterfaceC21369bt {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.et$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC21568et mo135984a();
    }

    /* JADX INFO: renamed from: a */
    long mo135066a(C21884jt c21884jt) throws IOException;

    /* JADX INFO: renamed from: a */
    void mo135983a(uz1 uz1Var);

    void close() throws IOException;

    Map<String, List<String>> getResponseHeaders();

    @Nullable
    Uri getUri();
}
