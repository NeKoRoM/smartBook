package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new Parcelable.Creator<PrivateCommand>() { // from class: androidx.media3.extractor.metadata.scte35.PrivateCommand.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int i3) {
            return new PrivateCommand[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final long f44368b;

    /* JADX INFO: renamed from: c */
    public final long f44369c;

    /* JADX INFO: renamed from: d */
    public final byte[] f44370d;

    private PrivateCommand(long j3, byte[] bArr, long j4) {
        this.f44368b = j4;
        this.f44369c = j3;
        this.f44370d = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f44368b = parcel.readLong();
        this.f44369c = parcel.readLong();
        this.f44370d = (byte[]) Util.m32999i(parcel.createByteArray());
    }

    /* JADX INFO: renamed from: a */
    static PrivateCommand m37551a(ParsableByteArray parsableByteArray, int i3, long j3) {
        long jM32841J = parsableByteArray.m32841J();
        int i4 = i3 - 4;
        byte[] bArr = new byte[i4];
        parsableByteArray.m32863l(bArr, 0, i4);
        return new PrivateCommand(jM32841J, bArr, j3);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f44368b + ", identifier= " + this.f44369c + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f44368b);
        parcel.writeLong(this.f44369c);
        parcel.writeByteArray(this.f44370d);
    }
}
