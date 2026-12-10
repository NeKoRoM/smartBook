package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m4 */
/* JADX INFO: loaded from: classes7.dex */
public final class C22040m4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21902k4 f155373a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21969l4 f155374b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C22040m4(InterfaceC21902k4 interfaceC21902k4) {
        this(interfaceC21902k4, C21969l4.a.m138378a());
        int i3 = C21969l4.f154875e;
    }

    @JvmOverloads
    public C22040m4(@NotNull InterfaceC21902k4 adIdProvider, @NotNull C21969l4 adIdStorage) {
        Intrinsics.m151744j(adIdProvider, "adIdProvider");
        Intrinsics.m151744j(adIdStorage, "adIdStorage");
        this.f155373a = adIdProvider;
        this.f155374b = adIdStorage;
    }

    /* JADX INFO: renamed from: a */
    public final void m138799a() {
        String strMo137730a = this.f155373a.mo137730a();
        if (strMo137730a == null || strMo137730a.length() == 0) {
            return;
        }
        this.f155374b.m138374a(strMo137730a);
    }

    /* JADX INFO: renamed from: b */
    public final void m138800b() {
        String strMo137730a = this.f155373a.mo137730a();
        if (strMo137730a == null || strMo137730a.length() == 0) {
            return;
        }
        this.f155374b.m138375b(strMo137730a);
    }
}
