package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new C17615a();

    /* JADX INFO: renamed from: c */
    public final String f127522c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f127523d;

    /* JADX INFO: renamed from: e */
    public final int f127524e;

    /* JADX INFO: renamed from: f */
    public final byte[] f127525f;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.ApicFrame$a */
    final class C17615a implements Parcelable.Creator<ApicFrame> {
        C17615a() {
        }

        @Override // android.os.Parcelable.Creator
        public final ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ApicFrame[] newArray(int i3) {
            return new ApicFrame[i3];
        }
    }

    ApicFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.f124978ID);
        this.f127522c = (String) u12.m141291a(parcel.readString());
        this.f127523d = parcel.readString();
        this.f127524e = parcel.readInt();
        this.f127525f = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    public ApicFrame(String str, @Nullable String str2, int i3, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.f124978ID);
        this.f127522c = str;
        this.f127523d = str2;
        this.f127524e = i3;
        this.f127525f = bArr;
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame, com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public final void mo116248a(ur0.C22579a c22579a) {
        c22579a.m141735a(this.f127524e, this.f127525f);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f127524e == apicFrame.f127524e && u12.m141302a(this.f127522c, apicFrame.f127522c) && u12.m141302a(this.f127523d, apicFrame.f127523d) && Arrays.equals(this.f127525f, apicFrame.f127525f);
    }

    public final int hashCode() {
        int i3 = (this.f127524e + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f127522c;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f127523d;
        return Arrays.hashCode(this.f127525f) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame
    public final String toString() {
        return this.f127545b + ": mimeType=" + this.f127522c + ", description=" + this.f127523d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127522c);
        parcel.writeString(this.f127523d);
        parcel.writeInt(this.f127524e);
        parcel.writeByteArray(this.f127525f);
    }
}
