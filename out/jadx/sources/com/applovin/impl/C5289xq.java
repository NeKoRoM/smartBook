package com.applovin.impl;

import android.os.Bundle;

/* JADX INFO: renamed from: com.applovin.impl.xq */
/* JADX INFO: loaded from: classes12.dex */
public final class C5289xq implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: f */
    public static final C5289xq f60502f = new C5289xq(0, 0);

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4781o2.a f60503g = new InterfaceC4781o2.a() { // from class: com.applovin.impl.p90
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C5289xq.m53997a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f60504a;

    /* JADX INFO: renamed from: b */
    public final int f60505b;

    /* JADX INFO: renamed from: c */
    public final int f60506c;

    /* JADX INFO: renamed from: d */
    public final float f60507d;

    public C5289xq(int i3, int i4) {
        this(i3, i4, 0, 1.0f);
    }

    public C5289xq(int i3, int i4, int i5, float f3) {
        this.f60504a = i3;
        this.f60505b = i4;
        this.f60506c = i5;
        this.f60507d = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5289xq m53997a(Bundle bundle) {
        return new C5289xq(bundle.getInt(m53998a(0), 0), bundle.getInt(m53998a(1), 0), bundle.getInt(m53998a(2), 0), bundle.getFloat(m53998a(3), 1.0f));
    }

    /* JADX INFO: renamed from: a */
    private static String m53998a(int i3) {
        return Integer.toString(i3, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5289xq)) {
            return false;
        }
        C5289xq c5289xq = (C5289xq) obj;
        return this.f60504a == c5289xq.f60504a && this.f60505b == c5289xq.f60505b && this.f60506c == c5289xq.f60506c && this.f60507d == c5289xq.f60507d;
    }

    public int hashCode() {
        return ((((((this.f60504a + 217) * 31) + this.f60505b) * 31) + this.f60506c) * 31) + Float.floatToRawIntBits(this.f60507d);
    }
}
