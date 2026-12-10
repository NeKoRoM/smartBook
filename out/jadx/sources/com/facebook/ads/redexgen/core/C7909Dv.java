package com.facebook.ads.redexgen.core;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dv */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7909Dv {
    public final int A00;
    public final long A01;
    public final long A02;

    public C7909Dv(int i3, long j3, long j4) {
        this.A00 = i3;
        this.A02 = j3;
        this.A01 = j4;
    }

    public /* synthetic */ C7909Dv(int i3, long j3, long j4, C7908Du c7908Du) {
        this(i3, j3, j4);
    }

    public static C7909Dv A00(Parcel parcel) {
        return new C7909Dv(parcel.readInt(), parcel.readLong(), parcel.readLong());
    }

    public final void A01(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
    }
}
