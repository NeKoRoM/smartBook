package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oo */
/* JADX INFO: loaded from: classes9.dex */
public final class C22199oo<T extends View> implements InterfaceC21596fc<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<InterfaceC21596fc<T>> f156406a;

    /* JADX WARN: Multi-variable type inference failed */
    public C22199oo(@NotNull List<? extends InterfaceC21596fc<T>> animators) {
        Intrinsics.m151744j(animators, "animators");
        this.f156406a = animators;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21596fc
    /* JADX INFO: renamed from: a */
    public final void mo136133a(@NotNull T view) {
        Intrinsics.m151744j(view, "view");
        Iterator<InterfaceC21596fc<T>> it = this.f156406a.iterator();
        while (it.hasNext()) {
            it.next().mo136133a(view);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21596fc
    public final void cancel() {
        Iterator<InterfaceC21596fc<T>> it = this.f156406a.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }
}
