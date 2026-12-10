package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.applovin.impl.yh */
/* JADX INFO: loaded from: classes14.dex */
public final class C5317yh extends AbstractC5098sk {
    public static final Parcelable.Creator<C5317yh> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final long f60679a;

    /* JADX INFO: renamed from: b */
    public final long f60680b;

    /* JADX INFO: renamed from: c */
    public final byte[] f60681c;

    /* JADX INFO: renamed from: com.applovin.impl.yh$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5317yh createFromParcel(Parcel parcel) {
            return new C5317yh(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5317yh[] newArray(int i3) {
            return new C5317yh[i3];
        }
    }

    private C5317yh(long j3, byte[] bArr, long j4) {
        this.f60679a = j4;
        this.f60680b = j3;
        this.f60681c = bArr;
    }

    private C5317yh(Parcel parcel) {
        this.f60679a = parcel.readLong();
        this.f60680b = parcel.readLong();
        this.f60681c = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
    }

    /* synthetic */ C5317yh(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: renamed from: a */
    static C5317yh m54166a(C4177ah c4177ah, int i3, long j3) {
        long jM46113y = c4177ah.m46113y();
        int i4 = i3 - 4;
        byte[] bArr = new byte[i4];
        c4177ah.m46083a(bArr, 0, i4);
        return new C5317yh(jM46113y, bArr, j3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f60679a);
        parcel.writeLong(this.f60680b);
        parcel.writeByteArray(this.f60681c);
    }
}
