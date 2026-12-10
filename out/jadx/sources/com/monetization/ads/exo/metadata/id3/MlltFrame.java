package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new C17622a();

    /* JADX INFO: renamed from: c */
    public final int f127549c;

    /* JADX INFO: renamed from: d */
    public final int f127550d;

    /* JADX INFO: renamed from: e */
    public final int f127551e;

    /* JADX INFO: renamed from: f */
    public final int[] f127552f;

    /* JADX INFO: renamed from: g */
    public final int[] f127553g;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.MlltFrame$a */
    /* JADX INFO: loaded from: classes10.dex */
    final class C17622a implements Parcelable.Creator<MlltFrame> {
        C17622a() {
        }

        @Override // android.os.Parcelable.Creator
        public final MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final MlltFrame[] newArray(int i3) {
            return new MlltFrame[i3];
        }
    }

    public MlltFrame(int i3, int i4, int i5, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f127549c = i3;
        this.f127550d = i4;
        this.f127551e = i5;
        this.f127552f = iArr;
        this.f127553g = iArr2;
    }

    MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f127549c = parcel.readInt();
        this.f127550d = parcel.readInt();
        this.f127551e = parcel.readInt();
        this.f127552f = (int[]) u12.m141291a(parcel.createIntArray());
        this.f127553g = (int[]) u12.m141291a(parcel.createIntArray());
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.f127549c == mlltFrame.f127549c && this.f127550d == mlltFrame.f127550d && this.f127551e == mlltFrame.f127551e && Arrays.equals(this.f127552f, mlltFrame.f127552f) && Arrays.equals(this.f127553g, mlltFrame.f127553g);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f127553g) + ((Arrays.hashCode(this.f127552f) + ((((((this.f127549c + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f127550d) * 31) + this.f127551e) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f127549c);
        parcel.writeInt(this.f127550d);
        parcel.writeInt(this.f127551e);
        parcel.writeIntArray(this.f127552f);
        parcel.writeIntArray(this.f127553g);
    }
}
