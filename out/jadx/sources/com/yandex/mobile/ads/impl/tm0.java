package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class tm0<V extends ViewGroup> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<pm0<V>> f158846a;

    public tm0(@NotNull List<pm0<V>> layoutDesigns) {
        Intrinsics.m151744j(layoutDesigns, "layoutDesigns");
        this.f158846a = layoutDesigns;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final pm0<V> m141132a(@NotNull Context context) {
        Object next;
        Intrinsics.m151744j(context, "context");
        Iterator<T> it = this.f158846a.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((pm0) next).m139839b().mo136505a(context)) {
                return (pm0) next;
            }
        }
        next = null;
        return (pm0) next;
    }
}
