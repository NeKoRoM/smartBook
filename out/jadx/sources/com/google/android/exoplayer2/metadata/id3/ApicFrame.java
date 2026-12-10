package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new Parcelable.Creator<ApicFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ApicFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i3) {
            return new ApicFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f76592c;

    /* JADX INFO: renamed from: d */
    public final String f76593d;

    /* JADX INFO: renamed from: f */
    public final int f76594f;

    /* JADX INFO: renamed from: g */
    public final byte[] f76595g;

    ApicFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.f124978ID);
        this.f76592c = (String) Util.m74036j(parcel.readString());
        this.f76593d = parcel.readString();
        this.f76594f = parcel.readInt();
        this.f76595g = (byte[]) Util.m74036j(parcel.createByteArray());
    }

    public ApicFrame(String str, String str2, int i3, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.f124978ID);
        this.f76592c = str;
        this.f76593d = str2;
        this.f76594f = i3;
        this.f76595g = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f76594f == apicFrame.f76594f && Util.m74015c(this.f76592c, apicFrame.f76592c) && Util.m74015c(this.f76593d, apicFrame.f76593d) && Arrays.equals(this.f76595g, apicFrame.f76595g);
    }

    public int hashCode() {
        int i3 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76594f) * 31;
        String str = this.f76592c;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76593d;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f76595g);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public void mo69028p(MediaMetadata.Builder builder) {
        builder.m67785I(this.f76595g, this.f76594f);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f76620b + ": mimeType=" + this.f76592c + ", description=" + this.f76593d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76592c);
        parcel.writeString(this.f76593d);
        parcel.writeInt(this.f76594f);
        parcel.writeByteArray(this.f76595g);
    }
}
