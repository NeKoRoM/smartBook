package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class fw0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f152555a = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArrayList f152556b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m136471a() {
        ArrayList<ug0> arrayList;
        synchronized (this.f152555a) {
            arrayList = new ArrayList(this.f152556b);
            this.f152556b.clear();
            Unit unit = Unit.f175455a;
        }
        for (ug0 ug0Var : arrayList) {
            if (ug0Var != null) {
                ug0Var.m141413a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136472a(@NotNull ug0 initializationObserver) {
        Intrinsics.m151744j(initializationObserver, "initializationObserver");
        synchronized (this.f152555a) {
            this.f152556b.add(initializationObserver);
        }
    }
}
