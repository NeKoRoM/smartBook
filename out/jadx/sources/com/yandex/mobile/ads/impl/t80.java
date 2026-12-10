package com.yandex.mobile.ads.impl;

import android.util.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class t80 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m141030a() {
        byte[] bArrDecode = Base64.decode("QVNVU19aMDBBRA==", 0);
        Intrinsics.m151743i(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }
}
