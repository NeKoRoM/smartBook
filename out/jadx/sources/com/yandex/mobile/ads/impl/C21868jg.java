package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jg */
/* JADX INFO: loaded from: classes3.dex */
public final class C21868jg implements InterfaceC21733hg {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21671gg f154191a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21931kg f154192b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Object f154193c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ArrayList f154194d;

    public C21868jg(@NotNull rq1 sensitiveModeChecker, @NotNull C21671gg autograbCollectionEnabledValidator, @NotNull InterfaceC21931kg autograbProvider) {
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        Intrinsics.m151744j(autograbCollectionEnabledValidator, "autograbCollectionEnabledValidator");
        Intrinsics.m151744j(autograbProvider, "autograbProvider");
        this.f154191a = autograbCollectionEnabledValidator;
        this.f154192b = autograbProvider;
        this.f154193c = new Object();
        this.f154194d = new ArrayList();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21733hg
    /* JADX INFO: renamed from: a */
    public final void mo136989a() {
        HashSet hashSet;
        synchronized (this.f154193c) {
            hashSet = new HashSet(this.f154194d);
            this.f154194d.clear();
            Unit unit = Unit.f175455a;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.f154192b.mo135766b((InterfaceC22003lg) it.next());
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21733hg
    /* JADX INFO: renamed from: a */
    public final void mo136990a(@NotNull Context context, @NotNull InterfaceC22003lg autograbRequestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(autograbRequestListener, "autograbRequestListener");
        if (!this.f154191a.m136685a(context)) {
            autograbRequestListener.mo138230a(null);
            return;
        }
        synchronized (this.f154193c) {
            this.f154194d.add(autograbRequestListener);
            this.f154192b.mo135765a(autograbRequestListener);
            Unit unit = Unit.f175455a;
        }
    }
}
