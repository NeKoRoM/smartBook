package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new Parcelable.Creator<MlltFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.MlltFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int i3) {
            return new MlltFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final int f76624c;

    /* JADX INFO: renamed from: d */
    public final int f76625d;

    /* JADX INFO: renamed from: f */
    public final int f76626f;

    /* JADX INFO: renamed from: g */
    public final int[] f76627g;

    /* JADX INFO: renamed from: h */
    public final int[] f76628h;

    public MlltFrame(int i3, int i4, int i5, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f76624c = i3;
        this.f76625d = i4;
        this.f76626f = i5;
        this.f76627g = iArr;
        this.f76628h = iArr2;
    }

    MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f76624c = parcel.readInt();
        this.f76625d = parcel.readInt();
        this.f76626f = parcel.readInt();
        this.f76627g = (int[]) Util.m74036j(parcel.createIntArray());
        this.f76628h = (int[]) Util.m74036j(parcel.createIntArray());
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.f76624c == mlltFrame.f76624c && this.f76625d == mlltFrame.f76625d && this.f76626f == mlltFrame.f76626f && Arrays.equals(this.f76627g, mlltFrame.f76627g) && Arrays.equals(this.f76628h, mlltFrame.f76628h);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76624c) * 31) + this.f76625d) * 31) + this.f76626f) * 31) + Arrays.hashCode(this.f76627g)) * 31) + Arrays.hashCode(this.f76628h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f76624c);
        parcel.writeInt(this.f76625d);
        parcel.writeInt(this.f76626f);
        parcel.writeIntArray(this.f76627g);
        parcel.writeIntArray(this.f76628h);
    }
}
