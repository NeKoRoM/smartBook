package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new C17620a();

    /* JADX INFO: renamed from: c */
    public final String f127541c;

    /* JADX INFO: renamed from: d */
    public final String f127542d;

    /* JADX INFO: renamed from: e */
    public final String f127543e;

    /* JADX INFO: renamed from: f */
    public final byte[] f127544f;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.GeobFrame$a */
    /* JADX INFO: loaded from: classes4.dex */
    final class C17620a implements Parcelable.Creator<GeobFrame> {
        C17620a() {
        }

        @Override // android.os.Parcelable.Creator
        public final GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final GeobFrame[] newArray(int i3) {
            return new GeobFrame[i3];
        }
    }

    GeobFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame.f124982ID);
        this.f127541c = (String) u12.m141291a(parcel.readString());
        this.f127542d = (String) u12.m141291a(parcel.readString());
        this.f127543e = (String) u12.m141291a(parcel.readString());
        this.f127544f = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame.f124982ID);
        this.f127541c = str;
        this.f127542d = str2;
        this.f127543e = str3;
        this.f127544f = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return u12.m141302a(this.f127541c, geobFrame.f127541c) && u12.m141302a(this.f127542d, geobFrame.f127542d) && u12.m141302a(this.f127543e, geobFrame.f127543e) && Arrays.equals(this.f127544f, geobFrame.f127544f);
    }

    public final int hashCode() {
        String str = this.f127541c;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f127542d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f127543e;
        return Arrays.hashCode(this.f127544f) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame
    public final String toString() {
        return this.f127545b + ": mimeType=" + this.f127541c + ", filename=" + this.f127542d + ", description=" + this.f127543e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127541c);
        parcel.writeString(this.f127542d);
        parcel.writeString(this.f127543e);
        parcel.writeByteArray(this.f127544f);
    }
}
