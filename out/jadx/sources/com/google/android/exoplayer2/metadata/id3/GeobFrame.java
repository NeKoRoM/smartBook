package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new Parcelable.Creator<GeobFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.GeobFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int i3) {
            return new GeobFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f76611c;

    /* JADX INFO: renamed from: d */
    public final String f76612d;

    /* JADX INFO: renamed from: f */
    public final String f76613f;

    /* JADX INFO: renamed from: g */
    public final byte[] f76614g;

    GeobFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame.f124982ID);
        this.f76611c = (String) Util.m74036j(parcel.readString());
        this.f76612d = (String) Util.m74036j(parcel.readString());
        this.f76613f = (String) Util.m74036j(parcel.readString());
        this.f76614g = (byte[]) Util.m74036j(parcel.createByteArray());
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame.f124982ID);
        this.f76611c = str;
        this.f76612d = str2;
        this.f76613f = str3;
        this.f76614g = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return Util.m74015c(this.f76611c, geobFrame.f76611c) && Util.m74015c(this.f76612d, geobFrame.f76612d) && Util.m74015c(this.f76613f, geobFrame.f76613f) && Arrays.equals(this.f76614g, geobFrame.f76614g);
    }

    public int hashCode() {
        String str = this.f76611c;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76612d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76613f;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f76614g);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f76620b + ": mimeType=" + this.f76611c + ", filename=" + this.f76612d + ", description=" + this.f76613f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76611c);
        parcel.writeString(this.f76612d);
        parcel.writeString(this.f76613f);
        parcel.writeByteArray(this.f76614g);
    }
}
