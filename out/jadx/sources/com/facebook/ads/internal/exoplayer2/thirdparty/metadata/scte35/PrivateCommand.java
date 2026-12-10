package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.core.C7907Dt;
import com.facebook.ads.redexgen.core.C8145I4;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new C7907Dt();
    public final long A00;
    public final long A01;
    public final byte[] A02;

    public PrivateCommand(long j3, byte[] bArr, long j4) {
        this.A01 = j4;
        this.A00 = j3;
        this.A02 = bArr;
    }

    public PrivateCommand(Parcel parcel) {
        this.A01 = parcel.readLong();
        this.A00 = parcel.readLong();
        this.A02 = new byte[parcel.readInt()];
        parcel.readByteArray(this.A02);
    }

    public /* synthetic */ PrivateCommand(Parcel parcel, C7907Dt c7907Dt) {
        this(parcel);
    }

    public static PrivateCommand A00(C8145I4 c8145i4, int i3, long j3) {
        long jA0M = c8145i4.A0M();
        byte[] bArr = new byte[i3 - 4];
        c8145i4.A0c(bArr, 0, bArr.length);
        return new PrivateCommand(jA0M, bArr, j3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A02.length);
        parcel.writeByteArray(this.A02);
    }
}
