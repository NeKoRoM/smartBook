package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class sy1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: e */
    public static final sy1 f158520e = new sy1(new ry1[0]);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC21614fk.a<sy1> f158521f = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.dt2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return sy1.m140892a(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f158522b;

    /* JADX INFO: renamed from: c */
    private final yf0<ry1> f158523c;

    /* JADX INFO: renamed from: d */
    private int f158524d;

    public sy1(ry1... ry1VarArr) {
        this.f158523c = yf0.m143222b(ry1VarArr);
        this.f158522b = ry1VarArr.length;
        m140893a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static sy1 m140892a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
        return parcelableArrayList == null ? new sy1(new ry1[0]) : new sy1((ry1[]) C21677gk.m136727a(ry1.f158133g, parcelableArrayList).toArray(new ry1[0]));
    }

    /* JADX INFO: renamed from: a */
    private void m140893a() {
        int i3 = 0;
        while (i3 < this.f158523c.size()) {
            int i4 = i3 + 1;
            for (int i5 = i4; i5 < this.f158523c.size(); i5++) {
                if (this.f158523c.get(i3).equals(this.f158523c.get(i5))) {
                    oo0.m139502a("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m140895a(ry1 ry1Var) {
        int iIndexOf = this.f158523c.indexOf(ry1Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final ry1 m140896a(int i3) {
        return this.f158523c.get(i3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sy1.class != obj.getClass()) {
            return false;
        }
        sy1 sy1Var = (sy1) obj;
        return this.f158522b == sy1Var.f158522b && this.f158523c.equals(sy1Var.f158523c);
    }

    public final int hashCode() {
        if (this.f158524d == 0) {
            this.f158524d = this.f158523c.hashCode();
        }
        return this.f158524d;
    }
}
