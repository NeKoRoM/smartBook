package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uv */
/* JADX INFO: loaded from: classes13.dex */
public final class C22585uv {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final String f159612b = "https://mobile.yandexadexchange.net";

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b20 f159613a;

    public C22585uv(@NotNull b20 environmentConfiguration) {
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        this.f159613a = environmentConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m141789a() {
        StringBuilder sb = new StringBuilder();
        String strM134157a = this.f159613a.m134157a();
        if (strM134157a == null) {
            strM134157a = f159612b;
        }
        sb.append(strM134157a);
        Character chB1 = StringsKt.m158066B1(sb);
        if (chB1 == null || chB1.charValue() != '/') {
            sb.append('/');
        }
        sb.append("v1/debugpanel");
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
