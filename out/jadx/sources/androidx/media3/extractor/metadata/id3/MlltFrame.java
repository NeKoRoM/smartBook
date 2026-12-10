package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new Parcelable.Creator<MlltFrame>() { // from class: androidx.media3.extractor.metadata.id3.MlltFrame.1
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
    public final int f44344c;

    /* JADX INFO: renamed from: d */
    public final int f44345d;

    /* JADX INFO: renamed from: f */
    public final int f44346f;

    /* JADX INFO: renamed from: g */
    public final int[] f44347g;

    /* JADX INFO: renamed from: h */
    public final int[] f44348h;

    public MlltFrame(int i3, int i4, int i5, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f44344c = i3;
        this.f44345d = i4;
        this.f44346f = i5;
        this.f44347g = iArr;
        this.f44348h = iArr2;
    }

    MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f44344c = parcel.readInt();
        this.f44345d = parcel.readInt();
        this.f44346f = parcel.readInt();
        this.f44347g = (int[]) Util.m32999i(parcel.createIntArray());
        this.f44348h = (int[]) Util.m32999i(parcel.createIntArray());
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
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
        return this.f44344c == mlltFrame.f44344c && this.f44345d == mlltFrame.f44345d && this.f44346f == mlltFrame.f44346f && Arrays.equals(this.f44347g, mlltFrame.f44347g) && Arrays.equals(this.f44348h, mlltFrame.f44348h);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f44344c) * 31) + this.f44345d) * 31) + this.f44346f) * 31) + Arrays.hashCode(this.f44347g)) * 31) + Arrays.hashCode(this.f44348h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f44344c);
        parcel.writeInt(this.f44345d);
        parcel.writeInt(this.f44346f);
        parcel.writeIntArray(this.f44347g);
        parcel.writeIntArray(this.f44348h);
    }
}
