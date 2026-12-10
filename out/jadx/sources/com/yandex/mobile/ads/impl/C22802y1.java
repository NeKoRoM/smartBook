package com.yandex.mobile.ads.impl;

import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y1 */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C22802y1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f161175a = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakHashMap<InterfaceC22725x1, Object> f161176b = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    public final void m142946a() {
        HashSet hashSet;
        synchronized (this.f161175a) {
            hashSet = new HashSet(this.f161176b.keySet());
            this.f161176b.clear();
            Unit unit = Unit.f175455a;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC22725x1) it.next()).mo141272a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142947a(@NotNull InterfaceC22725x1 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f161175a) {
            this.f161176b.put(listener, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m142948b(@NotNull InterfaceC22725x1 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f161175a) {
            this.f161176b.remove(listener);
        }
    }
}
