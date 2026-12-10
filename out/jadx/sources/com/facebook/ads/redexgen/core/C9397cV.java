package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9397cV extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9396cU A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ Map A02;

    public C9397cV(C9396cU c9396cU, Map map, Map map2) {
        this.A00 = c9396cU;
        this.A02 = map;
        this.A01 = map2;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (!TextUtils.isEmpty(this.A00.A01.A6r())) {
            HashMap map = new HashMap();
            Map<String, String> extraData = this.A02;
            map.putAll(extraData);
            Map<String, String> extraData2 = this.A01;
            map.putAll(extraData2);
            this.A00.A0A.A09().AAU(this.A00.A01.A6r(), map);
        }
    }
}
