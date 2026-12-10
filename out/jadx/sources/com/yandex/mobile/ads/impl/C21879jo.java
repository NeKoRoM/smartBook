package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jo */
/* JADX INFO: loaded from: classes10.dex */
public final class C21879jo {

    /* JADX INFO: renamed from: a */
    @NotNull
    private b20 f154258a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private C22737xa f154259b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<String> f154260c;

    public /* synthetic */ C21879jo() {
        this(new C22737xa(), new b20());
    }

    public C21879jo(@NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration) {
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        this.f154258a = environmentConfiguration;
        this.f154259b = advertisingConfiguration;
        this.f154260c = CollectionsKt.m151045q("small", "medium", "large");
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22737xa m137808a() {
        return this.f154259b;
    }

    /* JADX INFO: renamed from: a */
    public final void m137809a(@NotNull b20 b20Var) {
        Intrinsics.m151744j(b20Var, "<set-?>");
        this.f154258a = b20Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m137810a(@NotNull C22737xa c22737xa) {
        Intrinsics.m151744j(c22737xa, "<set-?>");
        this.f154259b = c22737xa;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final b20 m137811b() {
        return this.f154258a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<String> m137812c() {
        return this.f154260c;
    }
}
