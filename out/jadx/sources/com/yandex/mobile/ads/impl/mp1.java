package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class mp1 extends ObservableProperty<ps0> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ kp1 f155614a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp1(jp1 jp1Var, kp1 kp1Var) {
        super(jp1Var);
        this.f155614a = kp1Var;
    }

    @Override // kotlin.properties.ObservableProperty
    protected final void afterChange(@NotNull KProperty<?> property, ps0 ps0Var, ps0 ps0Var2) {
        CustomizableMediaView customizableMediaViewM138304d;
        ms0 ms0VarM138303c;
        Intrinsics.m151744j(property, "property");
        ps0 ps0Var3 = ps0Var2;
        ps0 ps0Var4 = ps0Var;
        if (Intrinsics.m151739e(ps0Var3, ps0Var4) || (customizableMediaViewM138304d = kp1.m138304d(this.f155614a)) == null || (ms0VarM138303c = kp1.m138303c(this.f155614a)) == null) {
            return;
        }
        ps0Var4.mo136780a(customizableMediaViewM138304d);
        customizableMediaViewM138304d.post(new lp1(ps0Var3, customizableMediaViewM138304d, ms0VarM138303c));
    }
}
