package com.yandex.mobile.ads.impl;

import android.util.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vf */
/* JADX INFO: loaded from: classes10.dex */
public final class C22627vf {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m141995a() {
        byte[] bArrDecode = Base64.decode("QW1hem9u", 0);
        Intrinsics.m151743i(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m141996b() {
        byte[] bArrDecode = Base64.decode("ZnVndQ==", 0);
        Intrinsics.m151743i(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m141997c() {
        byte[] bArrDecode = Base64.decode("WGlhb21p", 0);
        Intrinsics.m151743i(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }
}
