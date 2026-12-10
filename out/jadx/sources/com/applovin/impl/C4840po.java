package com.applovin.impl;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.po */
/* JADX INFO: loaded from: classes3.dex */
public final class C4840po implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: d */
    public static final C4840po f57407d = new C4840po(new C4803oo[0]);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4781o2.a f57408f = new InterfaceC4781o2.a() { // from class: com.applovin.impl.e10
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4840po.m50719a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f57409a;

    /* JADX INFO: renamed from: b */
    private final C4803oo[] f57410b;

    /* JADX INFO: renamed from: c */
    private int f57411c;

    public C4840po(C4803oo... c4803ooArr) {
        this.f57410b = c4803ooArr;
        this.f57409a = c4803ooArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4840po m50719a(Bundle bundle) {
        return new C4840po((C4803oo[]) AbstractC4818p2.m50630a(C4803oo.f57278d, bundle.getParcelableArrayList(m50721b(0)), AbstractC4283db.m47271h()).toArray(new C4803oo[0]));
    }

    /* JADX INFO: renamed from: b */
    private static String m50721b(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public int m50722a(C4803oo c4803oo) {
        for (int i3 = 0; i3 < this.f57409a; i3++) {
            if (this.f57410b[i3] == c4803oo) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public C4803oo m50723a(int i3) {
        return this.f57410b[i3];
    }

    /* JADX INFO: renamed from: a */
    public boolean m50724a() {
        return this.f57409a == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4840po.class != obj.getClass()) {
            return false;
        }
        C4840po c4840po = (C4840po) obj;
        return this.f57409a == c4840po.f57409a && Arrays.equals(this.f57410b, c4840po.f57410b);
    }

    public int hashCode() {
        if (this.f57411c == 0) {
            this.f57411c = Arrays.hashCode(this.f57410b);
        }
        return this.f57411c;
    }
}
