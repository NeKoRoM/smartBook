package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public final class sz1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: c */
    public static final sz1 f158529c = new sz1(yf0.m143224h());

    /* JADX INFO: renamed from: b */
    private final yf0<C22472a> f158530b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sz1$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C22472a implements InterfaceC21614fk {

        /* JADX INFO: renamed from: g */
        public static final InterfaceC21614fk.a<C22472a> f158531g = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ft2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return sz1.C22472a.m140902a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final int f158532b;

        /* JADX INFO: renamed from: c */
        private final ry1 f158533c;

        /* JADX INFO: renamed from: d */
        private final boolean f158534d;

        /* JADX INFO: renamed from: e */
        private final int[] f158535e;

        /* JADX INFO: renamed from: f */
        private final boolean[] f158536f;

        public C22472a(ry1 ry1Var, boolean z2, int[] iArr, boolean[] zArr) {
            int i3 = ry1Var.f158134b;
            this.f158532b = i3;
            boolean z3 = false;
            C21988le.m138531a(i3 == iArr.length && i3 == zArr.length);
            this.f158533c = ry1Var;
            if (z2 && i3 > 1) {
                z3 = true;
            }
            this.f158534d = z3;
            this.f158535e = (int[]) iArr.clone();
            this.f158536f = (boolean[]) zArr.clone();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C22472a m140902a(Bundle bundle) {
            InterfaceC21614fk.a<ry1> aVar = ry1.f158133g;
            Bundle bundle2 = bundle.getBundle(Integer.toString(0, 36));
            bundle2.getClass();
            ry1 ry1Var = (ry1) aVar.fromBundle(bundle2);
            int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
            int[] iArr = new int[ry1Var.f158134b];
            if (intArray == null) {
                intArray = iArr;
            }
            boolean[] booleanArray = bundle.getBooleanArray(Integer.toString(3, 36));
            boolean[] zArr = new boolean[ry1Var.f158134b];
            if (booleanArray == null) {
                booleanArray = zArr;
            }
            return new C22472a(ry1Var, bundle.getBoolean(Integer.toString(4, 36), false), intArray, booleanArray);
        }

        /* JADX INFO: renamed from: a */
        public final int m140904a() {
            return this.f158533c.f158136d;
        }

        /* JADX INFO: renamed from: a */
        public final k80 m140905a(int i3) {
            return this.f158533c.m140585a(i3);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m140906b() {
            for (boolean z2 : this.f158536f) {
                if (z2) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m140907b(int i3) {
            return this.f158536f[i3];
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C22472a.class != obj.getClass()) {
                return false;
            }
            C22472a c22472a = (C22472a) obj;
            return this.f158534d == c22472a.f158534d && this.f158533c.equals(c22472a.f158533c) && Arrays.equals(this.f158535e, c22472a.f158535e) && Arrays.equals(this.f158536f, c22472a.f158536f);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f158536f) + ((Arrays.hashCode(this.f158535e) + (((this.f158533c.hashCode() * 31) + (this.f158534d ? 1 : 0)) * 31)) * 31);
        }
    }

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.et2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return sz1.m140898a(bundle);
            }
        };
    }

    public sz1(yf0 yf0Var) {
        this.f158530b = yf0.m143219a((Collection) yf0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static sz1 m140898a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
        return new sz1(parcelableArrayList == null ? yf0.m143224h() : C21677gk.m136727a(C22472a.f158531g, parcelableArrayList));
    }

    /* JADX INFO: renamed from: a */
    public final yf0<C22472a> m140900a() {
        return this.f158530b;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m140901a(int i3) {
        for (int i4 = 0; i4 < this.f158530b.size(); i4++) {
            C22472a c22472a = this.f158530b.get(i4);
            if (c22472a.m140906b() && c22472a.m140904a() == i3) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sz1.class != obj.getClass()) {
            return false;
        }
        return this.f158530b.equals(((sz1) obj).f158530b);
    }

    public final int hashCode() {
        return this.f158530b.hashCode();
    }
}
