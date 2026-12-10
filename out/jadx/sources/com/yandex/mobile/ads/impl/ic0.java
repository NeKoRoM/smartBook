package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ic0 extends AbstractC22762xh<String> implements InterfaceC21837j3 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22296q7 f153724d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ic0(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        this(context, adResponse, new C22296q7());
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic0(@NotNull Context context, @NotNull C21976l7<String> adResponse, @NotNull C22296q7 adResultReceiver) {
        super(context, adResponse);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adResultReceiver, "adResultReceiver");
        this.f153724d = adResultReceiver;
        adResultReceiver.m139981a(this);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22762xh
    /* JADX INFO: renamed from: b */
    public synchronized void mo134133b() {
        this.f153724d.m139981a(null);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final C22296q7 m137422i() {
        return this.f153724d;
    }
}
