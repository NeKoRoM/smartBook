package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;

/* JADX INFO: loaded from: classes6.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new C17621a();

    /* JADX INFO: renamed from: c */
    public final String f127546c;

    /* JADX INFO: renamed from: d */
    public final String f127547d;

    /* JADX INFO: renamed from: e */
    public final String f127548e;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.InternalFrame$a */
    /* JADX INFO: loaded from: classes5.dex */
    final class C17621a implements Parcelable.Creator<InternalFrame> {
        C17621a() {
        }

        @Override // android.os.Parcelable.Creator
        public final InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final InternalFrame[] newArray(int i3) {
            return new InternalFrame[i3];
        }
    }

    InternalFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame.f124984ID);
        this.f127546c = (String) u12.m141291a(parcel.readString());
        this.f127547d = (String) u12.m141291a(parcel.readString());
        this.f127548e = (String) u12.m141291a(parcel.readString());
    }

    public InternalFrame(String str, String str2, String str3) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame.f124984ID);
        this.f127546c = str;
        this.f127547d = str2;
        this.f127548e = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return u12.m141302a(this.f127547d, internalFrame.f127547d) && u12.m141302a(this.f127546c, internalFrame.f127546c) && u12.m141302a(this.f127548e, internalFrame.f127548e);
    }

    public final int hashCode() {
        String str = this.f127546c;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f127547d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f127548e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame
    public final String toString() {
        return this.f127545b + ": domain=" + this.f127546c + ", description=" + this.f127547d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127545b);
        parcel.writeString(this.f127546c);
        parcel.writeString(this.f127548e);
    }
}
