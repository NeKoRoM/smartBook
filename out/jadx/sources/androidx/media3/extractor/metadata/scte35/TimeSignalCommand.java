package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new Parcelable.Creator<TimeSignalCommand>() { // from class: androidx.media3.extractor.metadata.scte35.TimeSignalCommand.1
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
    public final long f44404b;

    /* JADX INFO: renamed from: c */
    public final long f44405c;

    private TimeSignalCommand(long j3, long j4) {
        this.f44404b = j3;
        this.f44405c = j4;
    }

    /* JADX INFO: renamed from: a */
    static TimeSignalCommand m37574a(ParsableByteArray parsableByteArray, long j3, TimestampAdjuster timestampAdjuster) {
        long jM37575b = m37575b(parsableByteArray, j3);
        return new TimeSignalCommand(jM37575b, timestampAdjuster.m32906b(jM37575b));
    }

    /* JADX INFO: renamed from: b */
    static long m37575b(ParsableByteArray parsableByteArray, long j3) {
        long jM32839H = parsableByteArray.m32839H();
        return (128 & jM32839H) != 0 ? 8589934591L & ((((jM32839H & 1) << 32) | parsableByteArray.m32841J()) + j3) : C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f44404b + ", playbackPositionUs= " + this.f44405c + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f44404b);
        parcel.writeLong(this.f44405c);
    }
}
