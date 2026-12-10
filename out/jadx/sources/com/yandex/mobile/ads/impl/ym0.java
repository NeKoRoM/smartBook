package com.yandex.mobile.ads.impl;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public final class ym0 implements InterfaceC22564uk {

    /* JADX INFO: renamed from: a */
    private final long f161470a;

    /* JADX INFO: renamed from: b */
    private final TreeSet<C21281al> f161471b = new TreeSet<>(new Comparator() { // from class: com.yandex.mobile.ads.impl.zy2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ym0.m143268a((C21281al) obj, (C21281al) obj2);
        }
    });

    /* JADX INFO: renamed from: c */
    private long f161472c;

    public ym0(long j3) {
        this.f161470a = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m143268a(C21281al c21281al, C21281al c21281al2) {
        long j3 = c21281al.f149988g;
        long j4 = c21281al2.f149988g;
        if (j3 - j4 != 0) {
            return j3 < j4 ? -1 : 1;
        }
        if (!c21281al.f149983b.equals(c21281al2.f149983b)) {
            return c21281al.f149983b.compareTo(c21281al2.f149983b);
        }
        long j5 = c21281al.f149984c - c21281al2.f149984c;
        if (j5 == 0) {
            return 0;
        }
        return j5 < 0 ? -1 : 1;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk.b
    /* JADX INFO: renamed from: a */
    public final void mo139184a(C21281al c21281al) {
        this.f161471b.remove(c21281al);
        this.f161472c -= c21281al.f149985d;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22564uk
    /* JADX INFO: renamed from: a */
    public final void mo141449a(InterfaceC22134nk interfaceC22134nk, long j3) {
        if (j3 != -1) {
            while (this.f161472c + j3 > this.f161470a && !this.f161471b.isEmpty()) {
                interfaceC22134nk.mo139174a(this.f161471b.first());
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk.b
    /* JADX INFO: renamed from: a */
    public final void mo139185a(InterfaceC22134nk interfaceC22134nk, C21281al c21281al) {
        this.f161471b.add(c21281al);
        this.f161472c += c21281al.f149985d;
        while (this.f161472c > this.f161470a && !this.f161471b.isEmpty()) {
            interfaceC22134nk.mo139174a(this.f161471b.first());
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk.b
    /* JADX INFO: renamed from: a */
    public final void mo139186a(InterfaceC22134nk interfaceC22134nk, C21281al c21281al, C21281al c21281al2) {
        mo139184a(c21281al);
        mo139185a(interfaceC22134nk, c21281al2);
    }
}
