package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fa */
/* JADX INFO: loaded from: classes5.dex */
public final class C21592fa implements InterfaceC22867z<C21530ea> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22048ma f152330a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22428s8 f152331b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ij1 f152332c;

    public C21592fa(@NotNull C22048ma adtuneRenderer, @NotNull C22428s8 adTracker, @NotNull ij1 reporter) {
        Intrinsics.m151744j(adtuneRenderer, "adtuneRenderer");
        Intrinsics.m151744j(adTracker, "adTracker");
        Intrinsics.m151744j(reporter, "reporter");
        this.f152330a = adtuneRenderer;
        this.f152331b = adTracker;
        this.f152332c = reporter;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22867z
    /* JADX INFO: renamed from: a */
    public final void mo134624a(View view, InterfaceC22723x interfaceC22723x) {
        C21530ea action = (C21530ea) interfaceC22723x;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        Iterator<String> it = action.mo135734b().iterator();
        while (it.hasNext()) {
            this.f152331b.m140665a(it.next());
        }
        this.f152330a.m138822a(view, action);
        this.f152332c.mo137494a(dj1.EnumC21483b.f151560j);
    }
}
