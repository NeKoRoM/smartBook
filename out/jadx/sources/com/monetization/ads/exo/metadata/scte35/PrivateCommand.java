package com.monetization.ads.exo.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.mobile.ads.impl.ca1;
import com.yandex.mobile.ads.impl.u12;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new C17635a();

    /* JADX INFO: renamed from: b */
    public final long f127575b;

    /* JADX INFO: renamed from: c */
    public final long f127576c;

    /* JADX INFO: renamed from: d */
    public final byte[] f127577d;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.PrivateCommand$a */
    /* JADX INFO: loaded from: classes13.dex */
    final class C17635a implements Parcelable.Creator<PrivateCommand> {
        C17635a() {
        }

        @Override // android.os.Parcelable.Creator
        public final PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PrivateCommand[] newArray(int i3) {
            return new PrivateCommand[i3];
        }
    }

    private PrivateCommand(long j3, byte[] bArr, long j4) {
        this.f127575b = j4;
        this.f127576c = j3;
        this.f127577d = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f127575b = parcel.readLong();
        this.f127576c = parcel.readLong();
        this.f127577d = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    /* JADX INFO: renamed from: a */
    static PrivateCommand m116266a(ca1 ca1Var, int i3, long j3) {
        long jM134784v = ca1Var.m134784v();
        int i4 = i3 - 4;
        byte[] bArr = new byte[i4];
        ca1Var.m134758a(bArr, 0, i4);
        return new PrivateCommand(jM134784v, bArr, j3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f127575b);
        parcel.writeLong(this.f127576c);
        parcel.writeByteArray(this.f127577d);
    }
}
