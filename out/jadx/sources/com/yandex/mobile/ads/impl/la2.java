package com.yandex.mobile.ads.impl;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
public final class la2 extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la2() {
        super("Empty version attribute");
        Intrinsics.m151744j("Empty version attribute", PglCryptUtils.KEY_MESSAGE);
    }
}
