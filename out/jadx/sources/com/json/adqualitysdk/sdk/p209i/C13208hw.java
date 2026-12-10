package com.json.adqualitysdk.sdk.p209i;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hw */
/* JADX INFO: loaded from: classes11.dex */
public final class C13208hw<T> {

    /* JADX INFO: renamed from: ﻛ */
    private C13206hu f98494;

    /* JADX INFO: renamed from: ｋ */
    private boolean f98495;

    /* JADX INFO: renamed from: ﾇ */
    private C13201hp f98496 = new C13201hp();

    /* JADX INFO: renamed from: ﾒ */
    private Set<Object> f98497 = new HashSet();

    /* JADX INFO: renamed from: ﻐ */
    private Set<T> f98493 = new HashSet();

    /* JADX INFO: renamed from: ﱟ */
    private Set<InterfaceC13204hs> f98492 = new HashSet();

    public C13208hw(C13206hu c13206hu) {
        this.f98494 = c13206hu;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final Set<InterfaceC13204hs> m92822() {
        return this.f98492;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final Set<T> m92823() {
        return this.f98493;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final C13201hp m92824() {
        return this.f98496;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m92825(InterfaceC13204hs interfaceC13204hs) {
        this.f98492.add(interfaceC13204hs);
    }

    /* JADX INFO: renamed from: ﻛ */
    public final Set<Object> m92826() {
        return this.f98497;
    }

    /* JADX INFO: renamed from: ｋ */
    public final C13206hu m92827() {
        return this.f98494;
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m92828(T t2) {
        this.f98493.add(t2);
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13208hw m92829() {
        this.f98495 = true;
        return this;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final boolean m92830() {
        return this.f98495;
    }
}
