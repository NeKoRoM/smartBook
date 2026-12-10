package com.monetization.ads.exo.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.C22159o3;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new C17611a();

    /* JADX INFO: renamed from: b */
    public final int f127503b;

    /* JADX INFO: renamed from: c */
    public final String f127504c;

    /* JADX INFO: renamed from: d */
    public final String f127505d;

    /* JADX INFO: renamed from: e */
    public final int f127506e;

    /* JADX INFO: renamed from: f */
    public final int f127507f;

    /* JADX INFO: renamed from: g */
    public final int f127508g;

    /* JADX INFO: renamed from: h */
    public final int f127509h;

    /* JADX INFO: renamed from: i */
    public final byte[] f127510i;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.flac.PictureFrame$a */
    /* JADX INFO: loaded from: classes11.dex */
    final class C17611a implements Parcelable.Creator<PictureFrame> {
        C17611a() {
        }

        @Override // android.os.Parcelable.Creator
        public final PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PictureFrame[] newArray(int i3) {
            return new PictureFrame[i3];
        }
    }

    public PictureFrame(int i3, String str, String str2, int i4, int i5, int i6, int i7, byte[] bArr) {
        this.f127503b = i3;
        this.f127504c = str;
        this.f127505d = str2;
        this.f127506e = i4;
        this.f127507f = i5;
        this.f127508g = i6;
        this.f127509h = i7;
        this.f127510i = bArr;
    }

    PictureFrame(Parcel parcel) {
        this.f127503b = parcel.readInt();
        this.f127504c = (String) u12.m141291a(parcel.readString());
        this.f127505d = (String) u12.m141291a(parcel.readString());
        this.f127506e = parcel.readInt();
        this.f127507f = parcel.readInt();
        this.f127508g = parcel.readInt();
        this.f127509h = parcel.readInt();
        this.f127510i = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ k80 mo116247a() {
        return AbstractC17608b.m116258a(this);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public final void mo116248a(ur0.C22579a c22579a) {
        c22579a.m141735a(this.f127503b, this.f127510i);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: b */
    public /* synthetic */ byte[] mo116249b() {
        return AbstractC17608b.m116260c(this);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f127503b == pictureFrame.f127503b && this.f127504c.equals(pictureFrame.f127504c) && this.f127505d.equals(pictureFrame.f127505d) && this.f127506e == pictureFrame.f127506e && this.f127507f == pictureFrame.f127507f && this.f127508g == pictureFrame.f127508g && this.f127509h == pictureFrame.f127509h && Arrays.equals(this.f127510i, pictureFrame.f127510i);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f127510i) + ((((((((C22159o3.m139341a(this.f127505d, C22159o3.m139341a(this.f127504c, (this.f127503b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31, 31), 31) + this.f127506e) * 31) + this.f127507f) * 31) + this.f127508g) * 31) + this.f127509h) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f127504c + ", description=" + this.f127505d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f127503b);
        parcel.writeString(this.f127504c);
        parcel.writeString(this.f127505d);
        parcel.writeInt(this.f127506e);
        parcel.writeInt(this.f127507f);
        parcel.writeInt(this.f127508g);
        parcel.writeInt(this.f127509h);
        parcel.writeByteArray(this.f127510i);
    }
}
