package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class gx0 implements InterfaceC22325qm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fn0 f153019a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22508tm f153020b;

    public gx0(@NotNull fn0 link, @NotNull C22508tm clickListenerCreator) {
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(clickListenerCreator, "clickListenerCreator");
        this.f153019a = link;
        this.f153020b = clickListenerCreator;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22325qm
    /* JADX INFO: renamed from: a */
    public final void mo136857a(@NotNull vx0 view, @NotNull String url) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(url, "url");
        this.f153020b.m141131a(new fn0(this.f153019a.m136246a(), this.f153019a.m136248c(), this.f153019a.m136249d(), url, this.f153019a.m136247b())).onClick(view);
    }
}
