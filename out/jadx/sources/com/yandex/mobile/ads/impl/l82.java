package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class l82 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final List<String> f155019c = CollectionsKt.m151045q("clickTracking", "impression");

    /* JADX INFO: renamed from: a */
    @NotNull
    private final t62 f155020a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i12 f155021b;

    public l82(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f155020a = new t62(context);
        this.f155021b = new i12(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m138497a(@NotNull k82 trackable, @NotNull String eventName) {
        Intrinsics.m151744j(trackable, "trackable");
        Intrinsics.m151744j(eventName, "eventName");
        List<String> list = trackable.mo136078a().get(eventName);
        if (f155019c.contains(eventName)) {
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.f155021b.m137182a((String) it.next()));
                }
                list = arrayList;
            } else {
                list = null;
            }
        }
        if (list != null) {
            this.f155020a.m141022a(list, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138498a(@NotNull k82 trackable, @NotNull String eventName, @NotNull Map<String, String> macros) {
        Intrinsics.m151744j(trackable, "trackable");
        Intrinsics.m151744j(eventName, "eventName");
        Intrinsics.m151744j(macros, "macros");
        List<String> list = trackable.mo136078a().get(eventName);
        if (list != null) {
            this.f155020a.m141022a(list, macros);
        }
    }
}
