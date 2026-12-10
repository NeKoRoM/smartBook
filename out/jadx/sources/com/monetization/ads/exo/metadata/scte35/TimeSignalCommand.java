package com.monetization.ads.exo.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.mobile.ads.impl.ca1;
import com.yandex.mobile.ads.impl.jy1;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C17642a();

    /* JADX INFO: renamed from: b */
    public final long f127608b;

    /* JADX INFO: renamed from: c */
    public final long f127609c;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.TimeSignalCommand$a */
    /* JADX INFO: loaded from: classes8.dex */
    final class C17642a implements Parcelable.Creator<TimeSignalCommand> {
        C17642a() {
        }

        @Override // android.os.Parcelable.Creator
        public final TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final TimeSignalCommand[] newArray(int i3) {
            return new TimeSignalCommand[i3];
        }
    }

    private TimeSignalCommand(long j3, long j4) {
        this.f127608b = j3;
        this.f127609c = j4;
    }

    /* JADX INFO: renamed from: a */
    static long m116274a(long j3, ca1 ca1Var) {
        long jM134782t = ca1Var.m134782t();
        return (128 & jM134782t) != 0 ? 8589934591L & ((((jM134782t & 1) << 32) | ca1Var.m134784v()) + j3) : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    static TimeSignalCommand m116275a(ca1 ca1Var, long j3, jy1 jy1Var) {
        long jM116274a = m116274a(j3, ca1Var);
        return new TimeSignalCommand(jM116274a, jy1Var.m137878b(jM116274a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f127608b);
        parcel.writeLong(this.f127609c);
    }
}
