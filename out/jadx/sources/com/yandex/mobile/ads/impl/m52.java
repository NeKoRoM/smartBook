package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class m52 extends ObservableProperty<q52.InterfaceC22294b> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ o52 f155389a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m52(o52 o52Var) {
        super(null);
        this.f155389a = o52Var;
    }

    @Override // kotlin.properties.ObservableProperty
    protected final void afterChange(@NotNull KProperty<?> property, q52.InterfaceC22294b interfaceC22294b, q52.InterfaceC22294b interfaceC22294b2) {
        Intrinsics.m151744j(property, "property");
        this.f155389a.f156179f.m139966a(interfaceC22294b2);
    }
}
