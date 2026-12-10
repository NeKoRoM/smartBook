package com.yandex.mobile.ads.impl;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
final class i61 extends Lambda implements Function1<i42<v51>, String> {

    /* JADX INFO: renamed from: b */
    public static final i61 f153486b = new i61();

    i61() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        i42 it = (i42) obj;
        Intrinsics.m151744j(it, "it");
        return ((v51) it.m137222d()).getUrl();
    }
}
