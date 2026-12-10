package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class wl1 implements InterfaceC22140np {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160579a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22509tn f160580b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22140np f160581c;

    /* JADX INFO: renamed from: d */
    private boolean f160582d;

    public wl1(@NotNull Context context, @NotNull c00 closeVerificationDialogController, @NotNull InterfaceC22140np contentCloseListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(closeVerificationDialogController, "closeVerificationDialogController");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        this.f160579a = context;
        this.f160580b = closeVerificationDialogController;
        this.f160581c = contentCloseListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m142466a() {
        this.f160582d = true;
        this.f160580b.mo134663a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22140np
    /* JADX INFO: renamed from: f */
    public final void mo135197f() {
        if (this.f160582d) {
            this.f160581c.mo135197f();
        } else {
            this.f160580b.mo134664a(this.f160579a);
        }
    }
}
