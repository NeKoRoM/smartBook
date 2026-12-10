package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gd */
/* JADX INFO: loaded from: classes11.dex */
public final class C21666gd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21726hd f152755a = new C21726hd();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m136669a() {
        return m136670a("Connection timeout");
    }

    /* JADX INFO: renamed from: a */
    private static String m136670a(String str) {
        return "Internal state wasn't completely configured. " + str + ".";
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static String m136671b() {
        return m136670a("Incorrect integration");
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m136672a(@NotNull EnumC22311qd reason) {
        Intrinsics.m151744j(reason, "reason");
        this.f152755a.getClass();
        return m136670a(C21726hd.m136967a(reason));
    }
}
