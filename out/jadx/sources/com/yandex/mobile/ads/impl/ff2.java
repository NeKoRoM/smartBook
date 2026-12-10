package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ff2 implements k32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v81 f152386a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Object f152387b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ArrayList f152388c;

    public ff2(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f152386a = v81.f159803g.m141951a(context);
        this.f152387b = new Object();
        this.f152388c = new ArrayList();
    }

    @Override // com.yandex.mobile.ads.impl.k32
    /* JADX INFO: renamed from: a */
    public final void mo136170a() {
        List listO1;
        synchronized (this.f152387b) {
            listO1 = CollectionsKt.m151137o1(this.f152388c);
            this.f152388c.clear();
            Unit unit = Unit.f175455a;
        }
        Iterator it = listO1.iterator();
        while (it.hasNext()) {
            this.f152386a.m141949a((l32) it.next());
        }
    }

    @Override // com.yandex.mobile.ads.impl.k32
    /* JADX INFO: renamed from: a */
    public final void mo136171a(@NotNull l32 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f152387b) {
            this.f152388c.add(listener);
            this.f152386a.m141950b(listener);
            Unit unit = Unit.f175455a;
        }
    }
}
