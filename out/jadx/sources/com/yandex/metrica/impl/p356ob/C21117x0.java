package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x0 */
/* JADX INFO: loaded from: classes9.dex */
public class C21117x0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final Map<String, String> f149174a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f149175b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f149176c;

    public C21117x0(@Nullable String str, @Nullable Map<String, String> map, @Nullable String str2) {
        this.f149175b = str;
        this.f149174a = map;
        this.f149176c = str2;
    }

    public String toString() {
        return "DeferredDeeplinkState{mParameters=" + this.f149174a + ", mDeeplink='" + this.f149175b + "', mUnparsedReferrer='" + this.f149176c + "'}";
    }
}
