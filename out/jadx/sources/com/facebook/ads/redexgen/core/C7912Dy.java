package com.facebook.ads.redexgen.core;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dy */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7912Dy {
    public final int A00;
    public final long A01;

    public C7912Dy(int i3, long j3) {
        this.A00 = i3;
        this.A01 = j3;
    }

    public /* synthetic */ C7912Dy(int i3, long j3, C7911Dx c7911Dx) {
        this(i3, j3);
    }

    public static C7912Dy A00(Parcel parcel) {
        return new C7912Dy(parcel.readInt(), parcel.readLong());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
