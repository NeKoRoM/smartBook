package com.facebook.ads.internal.exoplayer2.thirdparty.source;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.core.C7984FQ;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TrackGroupArray implements Parcelable {
    public static String[] A03 = {"", "Nsz3HOVG8K47", "9B0MFxoFwbiIxNv", "l4kItkL2rgGo3pW1X7LioUN1Ht", "8fyYvbIPnXp9ayPzd2rq2NXGd", "tQKmiB4adr0mBFsiSe1mIorsQq1f29kZ", "yFO4r3Iibj8MWWU2s3y3PrCR5g5ClbcE", "iBPKumYfmLb65bhUzcw7T4vxhwf25kYO"};
    public static final TrackGroupArray A04 = new TrackGroupArray(new TrackGroup[0]);
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = new C7984FQ();
    public int A00;
    public final int A01;
    public final TrackGroup[] A02;

    public TrackGroupArray(Parcel parcel) {
        this.A01 = parcel.readInt();
        this.A02 = new TrackGroup[this.A01];
        for (int i3 = 0; i3 < i; i3++) {
            this.A02[i3] = (TrackGroup) parcel.readParcelable(TrackGroup.class.getClassLoader());
        }
    }

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.A02 = trackGroupArr;
        this.A01 = trackGroupArr.length;
    }

    public final int A00(TrackGroup trackGroup) {
        int i3 = 0;
        while (true) {
            int i4 = this.A01;
            String[] strArr = A03;
            String str = strArr[3];
            String str2 = strArr[4];
            int length = str.length();
            int i5 = str2.length();
            if (length == i5) {
                throw new RuntimeException();
            }
            A03[7] = "4PF46ait35IDhLYsteRaFKZRZtm75ANA";
            if (i3 < i4) {
                if (this.A02[i3] == trackGroup) {
                    return i3;
                }
                i3++;
            } else {
                return -1;
            }
        }
    }

    public final TrackGroup A01(int i3) {
        return this.A02[i3];
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        if (this.A01 == trackGroupArray.A01) {
            boolean zEquals = Arrays.equals(this.A02, trackGroupArray.A02);
            if (A03[7].charAt(28) != '5') {
                throw new RuntimeException();
            }
            A03[1] = "3D";
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            this.A00 = Arrays.hashCode(this.A02);
        }
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.A01);
        for (int i4 = 0; i4 < i; i4++) {
            parcel.writeParcelable(this.A02[i4], 0);
        }
    }
}
