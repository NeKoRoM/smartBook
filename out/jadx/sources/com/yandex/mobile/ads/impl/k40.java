package com.yandex.mobile.ads.impl;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface k40 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f154394d = 0;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.fm2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return gm2.m136769b();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    g40[] mo134005a();

    /* JADX INFO: renamed from: a */
    g40[] mo134006a(Uri uri, Map<String, List<String>> map);
}
