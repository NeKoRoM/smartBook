package com.yandex.mobile.ads.impl;

import android.app.Dialog;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn */
/* JADX INFO: loaded from: classes7.dex */
public final class C22382rn implements InterfaceC22569un {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Dialog f157826a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f157827b;

    public C22382rn(@NotNull Dialog dialog, @NotNull InterfaceC22140np contentCloseListener) {
        Intrinsics.m151744j(dialog, "dialog");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        this.f157826a = dialog;
        this.f157827b = contentCloseListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22569un
    /* JADX INFO: renamed from: a */
    public final void mo140391a() {
        C22592uy.m141798a(this.f157826a);
        this.f157827b.mo135197f();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22569un
    /* JADX INFO: renamed from: b */
    public final void mo140392b() {
        C22592uy.m141798a(this.f157826a);
    }
}
