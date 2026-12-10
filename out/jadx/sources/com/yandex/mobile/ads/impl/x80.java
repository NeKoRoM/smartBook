package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x80 implements e91 {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ KProperty<Object>[] f160796c = {Reflection.m151771f(new MutablePropertyReference1Impl(x80.class, "contentCloseListener", "getContentCloseListener()Lcom/monetization/ads/fullscreen/content/ContentCloseListener;", 0))};

    /* JADX INFO: renamed from: a */
    @Nullable
    private p12 f160797a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh1 f160798b = wh1.m142437a();

    /* JADX INFO: renamed from: a */
    public final void m142678a(@NotNull a90 useCustomCloseListener) {
        Intrinsics.m151744j(useCustomCloseListener, "useCustomCloseListener");
        this.f160797a = useCustomCloseListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m142679a(@Nullable InterfaceC22140np interfaceC22140np) {
        this.f160798b.setValue(this, f160796c[0], interfaceC22140np);
    }

    @Override // com.yandex.mobile.ads.impl.e91
    /* JADX INFO: renamed from: a */
    public final void mo135732a(boolean z2) {
        p12 p12Var = this.f160797a;
        if (p12Var != null) {
            p12Var.mo133870a(z2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.e91
    /* JADX INFO: renamed from: c */
    public final void mo135733c() {
        InterfaceC22140np interfaceC22140np = (InterfaceC22140np) this.f160798b.getValue(this, f160796c[0]);
        if (interfaceC22140np != null) {
            interfaceC22140np.mo135197f();
        }
    }
}
