package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new C17623a();

    /* JADX INFO: renamed from: c */
    public final String f127554c;

    /* JADX INFO: renamed from: d */
    public final byte[] f127555d;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.PrivFrame$a */
    /* JADX INFO: loaded from: classes4.dex */
    final class C17623a implements Parcelable.Creator<PrivFrame> {
        C17623a() {
        }

        @Override // android.os.Parcelable.Creator
        public final PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PrivFrame[] newArray(int i3) {
            return new PrivFrame[i3];
        }
    }

    PrivFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame.f124985ID);
        this.f127554c = (String) u12.m141291a(parcel.readString());
        this.f127555d = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    public PrivFrame(String str, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame.f124985ID);
        this.f127554c = str;
        this.f127555d = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PrivFrame.class != obj.getClass()) {
            return false;
        }
        PrivFrame privFrame = (PrivFrame) obj;
        return u12.m141302a(this.f127554c, privFrame.f127554c) && Arrays.equals(this.f127555d, privFrame.f127555d);
    }

    public final int hashCode() {
        String str = this.f127554c;
        return Arrays.hashCode(this.f127555d) + (((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame
    public final String toString() {
        return this.f127545b + ": owner=" + this.f127554c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127554c);
        parcel.writeByteArray(this.f127555d);
    }
}
