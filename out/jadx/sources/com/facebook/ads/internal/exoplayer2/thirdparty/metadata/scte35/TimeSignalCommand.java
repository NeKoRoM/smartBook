package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.core.C7914E0;
import com.facebook.ads.redexgen.core.C8145I4;
import com.facebook.ads.redexgen.core.C8157IG;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C7914E0();
    public final long A00;
    public final long A01;

    public TimeSignalCommand(long j3, long j4) {
        this.A01 = j3;
        this.A00 = j4;
    }

    public /* synthetic */ TimeSignalCommand(long j3, long j4, C7914E0 c7914e0) {
        this(j3, j4);
    }

    public static long A00(C8145I4 c8145i4, long j3) {
        long jA0E = c8145i4.A0E();
        if ((128 & jA0E) == 0) {
            return C16907C.TIME_UNSET;
        }
        long ptsTime = 1 & jA0E;
        long firstByte = c8145i4.A0M();
        return (((ptsTime << 32) | firstByte) + j3) & 8589934591L;
    }

    public static TimeSignalCommand A01(C8145I4 c8145i4, long j3, C8157IG c8157ig) {
        long jA00 = A00(c8145i4, j3);
        return new TimeSignalCommand(jA00, c8157ig.A07(jA00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
    }
}
