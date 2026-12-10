package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.H7 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23509H7 {

    /* JADX INFO: renamed from: a */
    public final Map f163339a;

    /* JADX INFO: renamed from: b */
    public final String f163340b;

    /* JADX INFO: renamed from: c */
    public final String f163341c;

    public C23509H7(String str, HashMap map, String str2) {
        this.f163340b = str;
        this.f163339a = map;
        this.f163341c = str2;
    }

    public final String toString() {
        return "DeferredDeeplinkState{mParameters=" + this.f163339a + ", mDeeplink='" + this.f163340b + "', mUnparsedReferrer='" + this.f163341c + "'}";
    }
}
