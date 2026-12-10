package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class bu1 implements InterfaceC22867z<au1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nr1 f150645a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ju1 f150646b;

    public bu1(@NotNull nr1 showSocialActionsReporter, @NotNull ju1 socialActionRenderer) {
        Intrinsics.m151744j(showSocialActionsReporter, "showSocialActionsReporter");
        Intrinsics.m151744j(socialActionRenderer, "socialActionRenderer");
        this.f150645a = showSocialActionsReporter;
        this.f150646b = socialActionRenderer;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22867z
    /* JADX INFO: renamed from: a */
    public final void mo134624a(View view, InterfaceC22723x interfaceC22723x) {
        au1 action = (au1) interfaceC22723x;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        this.f150645a.m139219a(action.m134099c());
        this.f150646b.m137853a(view, action);
    }
}
