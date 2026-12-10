package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class i52 implements h52, j52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashSet f153471a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final LinkedHashSet f153472b = new LinkedHashSet();

    @Override // com.yandex.mobile.ads.impl.j52
    /* JADX INFO: renamed from: a */
    public final void mo134280a() {
        Iterator it = this.f153472b.iterator();
        while (it.hasNext()) {
            ((j52) it.next()).mo134280a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        Iterator it = this.f153471a.iterator();
        while (it.hasNext()) {
            ((h52) it.next()).mo134281a(j3, j4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137232a(@NotNull h52... newProgressChangeListeners) {
        Intrinsics.m151744j(newProgressChangeListeners, "newProgressChangeListeners");
        CollectionsKt.m151062G(this.f153471a, newProgressChangeListeners);
    }

    /* JADX INFO: renamed from: a */
    public final void m137233a(@NotNull j52... newProgressLifecycleListeners) {
        Intrinsics.m151744j(newProgressLifecycleListeners, "newProgressLifecycleListeners");
        CollectionsKt.m151062G(this.f153472b, newProgressLifecycleListeners);
    }

    @Override // com.yandex.mobile.ads.impl.j52
    /* JADX INFO: renamed from: b */
    public final void mo134282b() {
        Iterator it = this.f153472b.iterator();
        while (it.hasNext()) {
            ((j52) it.next()).mo134282b();
        }
    }
}
