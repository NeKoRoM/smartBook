package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class n52 extends ObservableProperty<q52.InterfaceC22293a> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ o52 f155805a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(o52 o52Var) {
        super(null);
        this.f155805a = o52Var;
    }

    @Override // kotlin.properties.ObservableProperty
    protected final void afterChange(@NotNull KProperty<?> property, q52.InterfaceC22293a interfaceC22293a, q52.InterfaceC22293a interfaceC22293a2) {
        Intrinsics.m151744j(property, "property");
        this.f155805a.f156179f.m139965a(interfaceC22293a2);
    }
}
