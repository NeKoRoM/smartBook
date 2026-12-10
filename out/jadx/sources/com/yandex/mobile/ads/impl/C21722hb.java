package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hb */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C21722hb {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f153130a = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakHashMap<InterfaceC21853jb, Object> f153131b = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    private final void m136938a(C21320bb c21320bb) {
        ArrayList<InterfaceC21853jb> arrayList;
        synchronized (this.f153130a) {
            arrayList = new ArrayList(this.f153131b.keySet());
            this.f153131b.clear();
            Unit unit = Unit.f175455a;
        }
        for (InterfaceC21853jb interfaceC21853jb : arrayList) {
            if (interfaceC21853jb != null) {
                interfaceC21853jb.mo135313a(c21320bb);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136939a() {
        m136938a((C21320bb) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m136940a(@NotNull InterfaceC21853jb listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f153130a) {
            this.f153131b.put(listener, null);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m136941b(@NotNull C21320bb advertisingInfoHolder) {
        Intrinsics.m151744j(advertisingInfoHolder, "advertisingInfoHolder");
        m136938a(advertisingInfoHolder);
    }

    /* JADX INFO: renamed from: b */
    public final void m136942b(@NotNull InterfaceC21853jb listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f153130a) {
            this.f153131b.remove(listener);
        }
    }
}
