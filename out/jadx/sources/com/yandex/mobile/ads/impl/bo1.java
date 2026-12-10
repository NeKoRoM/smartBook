package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
final class bo1 extends Lambda implements Function1<xg1, CharSequence> {

    /* JADX INFO: renamed from: b */
    public static final bo1 f150491b = new bo1();

    bo1() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m134545a(@NotNull xg1 it) {
        Intrinsics.m151744j(it, "it");
        return it.getKey() + C14170v8.i.f104242b + it.getValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m134545a((xg1) obj);
    }
}
