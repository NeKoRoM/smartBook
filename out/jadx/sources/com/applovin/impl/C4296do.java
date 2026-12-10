package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.do */
/* JADX INFO: loaded from: classes3.dex */
public final class C4296do extends AbstractC5098sk {
    public static final Parcelable.Creator<C4296do> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final long f54023a;

    /* JADX INFO: renamed from: b */
    public final long f54024b;

    /* JADX INFO: renamed from: com.applovin.impl.do$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4296do createFromParcel(Parcel parcel) {
            return new C4296do(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4296do[] newArray(int i3) {
            return new C4296do[i3];
        }
    }

    private C4296do(long j3, long j4) {
        this.f54023a = j3;
        this.f54024b = j4;
    }

    /* synthetic */ C4296do(long j3, long j4, a aVar) {
        this(j3, j4);
    }

    /* JADX INFO: renamed from: a */
    static long m47373a(C4177ah c4177ah, long j3) {
        long jM46111w = c4177ah.m46111w();
        return (128 & jM46111w) != 0 ? 8589934591L & ((((jM46111w & 1) << 32) | c4177ah.m46113y()) + j3) : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    static C4296do m47374a(C4177ah c4177ah, long j3, C4444ho c4444ho) {
        long jM47373a = m47373a(c4177ah, j3);
        return new C4296do(jM47373a, c4444ho.m48597b(jM47373a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f54023a);
        parcel.writeLong(this.f54024b);
    }
}
