package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new Parcelable.Creator<PrivateCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.PrivateCommand.1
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
    public final long f76652b;

    /* JADX INFO: renamed from: c */
    public final long f76653c;

    /* JADX INFO: renamed from: d */
    public final byte[] f76654d;

    private PrivateCommand(long j3, byte[] bArr, long j4) {
        this.f76652b = j4;
        this.f76653c = j3;
        this.f76654d = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f76652b = parcel.readLong();
        this.f76653c = parcel.readLong();
        this.f76654d = (byte[]) Util.m74036j(parcel.createByteArray());
    }

    /* JADX INFO: renamed from: a */
    static PrivateCommand m70373a(ParsableByteArray parsableByteArray, int i3, long j3) {
        long jM73842J = parsableByteArray.m73842J();
        int i4 = i3 - 4;
        byte[] bArr = new byte[i4];
        parsableByteArray.m73864l(bArr, 0, i4);
        return new PrivateCommand(jM73842J, bArr, j3);
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f76652b + ", identifier= " + this.f76653c + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f76652b);
        parcel.writeLong(this.f76653c);
        parcel.writeByteArray(this.f76654d);
    }
}
