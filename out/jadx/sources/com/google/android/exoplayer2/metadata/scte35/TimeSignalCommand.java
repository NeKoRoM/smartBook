package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new Parcelable.Creator<TimeSignalCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i3) {
            return new TimeSignalCommand[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final long f76688b;

    /* JADX INFO: renamed from: c */
    public final long f76689c;

    private TimeSignalCommand(long j3, long j4) {
        this.f76688b = j3;
        this.f76689c = j4;
    }

    /* JADX INFO: renamed from: a */
    static TimeSignalCommand m70396a(ParsableByteArray parsableByteArray, long j3, TimestampAdjuster timestampAdjuster) {
        long jM70397b = m70397b(parsableByteArray, j3);
        return new TimeSignalCommand(jM70397b, timestampAdjuster.m73941b(jM70397b));
    }

    /* JADX INFO: renamed from: b */
    static long m70397b(ParsableByteArray parsableByteArray, long j3) {
        long jM73840H = parsableByteArray.m73840H();
        return (128 & jM73840H) != 0 ? 8589934591L & ((((jM73840H & 1) << 32) | parsableByteArray.m73842J()) + j3) : C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f76688b + ", playbackPositionUs= " + this.f76689c + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f76688b);
        parcel.writeLong(this.f76689c);
    }
}
