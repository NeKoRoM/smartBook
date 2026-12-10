package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class a90 implements mz1, p12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22574up f149833a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Map<String, String> f149834b;

    /* JADX INFO: renamed from: c */
    private boolean f149835c;

    public a90(@NotNull InterfaceC22574up contentPresenter) {
        Intrinsics.m151744j(contentPresenter, "contentPresenter");
        this.f149833a = contentPresenter;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final z80 m133868a() {
        return new z80(this.f149835c, this.f149834b);
    }

    @Override // com.yandex.mobile.ads.impl.mz1
    /* JADX INFO: renamed from: a */
    public final void mo133869a(@Nullable Map<String, String> map) {
        this.f149834b = map;
    }

    @Override // com.yandex.mobile.ads.impl.p12
    /* JADX INFO: renamed from: a */
    public final void mo133870a(boolean z2) {
        this.f149835c = z2;
        this.f149833a.mo134255a(z2);
    }
}
