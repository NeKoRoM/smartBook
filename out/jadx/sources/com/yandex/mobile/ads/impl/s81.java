package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class s81 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f158260a = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakHashMap<l32, Object> f158261b = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    public final void m140668a(@NotNull l32 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f158260a) {
            this.f158261b.put(listener, null);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m140669a() {
        boolean z2;
        synchronized (this.f158260a) {
            z2 = !this.f158261b.isEmpty();
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m140670b() {
        ArrayList<l32> arrayList;
        synchronized (this.f158260a) {
            arrayList = new ArrayList(this.f158261b.keySet());
            this.f158261b.clear();
            Unit unit = Unit.f175455a;
        }
        for (l32 l32Var : arrayList) {
            if (l32Var != null) {
                l32Var.mo135689b();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m140671b(@NotNull l32 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f158260a) {
            this.f158261b.remove(listener);
        }
    }
}
