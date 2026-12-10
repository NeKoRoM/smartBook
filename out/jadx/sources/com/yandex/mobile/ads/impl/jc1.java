package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class jc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22113n8 f154154a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22353r5 f154155b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22820y9 f154156c;

    @JvmOverloads
    public jc1(@NotNull C22113n8 adStateHolder, @NotNull C22353r5 adPlayerEventsController, @NotNull C22820y9 adsLoaderPlaybackErrorConverter) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(adsLoaderPlaybackErrorConverter, "adsLoaderPlaybackErrorConverter");
        this.f154154a = adStateHolder;
        this.f154155b = adPlayerEventsController;
        this.f154156c = adsLoaderPlaybackErrorConverter;
    }

    /* JADX INFO: renamed from: a */
    public final void m137731a(@Nullable Exception exc) {
        c52 c52Var;
        ad1 ad1VarM139077c = this.f154154a.m139077c();
        tj0 tj0VarM133924d = ad1VarM139077c != null ? ad1VarM139077c.m133924d() : null;
        li0 li0VarM139072a = tj0VarM133924d != null ? this.f154154a.m139072a(tj0VarM133924d) : null;
        if (li0VarM139072a == null || li0.f155133b == li0VarM139072a) {
            return;
        }
        if (exc != null) {
            this.f154156c.getClass();
            c52Var = C22820y9.m143110c(exc);
        } else {
            c52Var = new c52(c52.EnumC21389a.f150781D, new C21436cy());
        }
        this.f154155b.mo133983a(tj0VarM133924d, c52Var);
    }
}
