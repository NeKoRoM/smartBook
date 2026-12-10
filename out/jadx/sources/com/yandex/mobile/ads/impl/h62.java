package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class h62 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fn0 f153091a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22508tm f153092b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final C21625fs f153093c;

    public h62(@NotNull fn0 link, @NotNull C22508tm clickListenerCreator, @Nullable C21625fs c21625fs) {
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(clickListenerCreator, "clickListenerCreator");
        this.f153091a = link;
        this.f153092b = clickListenerCreator;
        this.f153093c = c21625fs;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        this.f153092b.m141131a(this.f153093c != null ? new fn0(this.f153091a.m136246a(), this.f153091a.m136248c(), this.f153091a.m136249d(), this.f153093c.m136442b(), this.f153091a.m136247b()) : this.f153091a).onClick(view);
    }
}
