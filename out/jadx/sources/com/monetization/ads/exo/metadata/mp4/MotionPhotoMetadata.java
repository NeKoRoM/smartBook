package com.monetization.ads.exo.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.ur0;

/* JADX INFO: loaded from: classes4.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new C17627a();

    /* JADX INFO: renamed from: b */
    public final long f127564b;

    /* JADX INFO: renamed from: c */
    public final long f127565c;

    /* JADX INFO: renamed from: d */
    public final long f127566d;

    /* JADX INFO: renamed from: e */
    public final long f127567e;

    /* JADX INFO: renamed from: f */
    public final long f127568f;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.mp4.MotionPhotoMetadata$a */
    /* JADX INFO: loaded from: classes10.dex */
    final class C17627a implements Parcelable.Creator<MotionPhotoMetadata> {
        C17627a() {
        }

        @Override // android.os.Parcelable.Creator
        public final MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final MotionPhotoMetadata[] newArray(int i3) {
            return new MotionPhotoMetadata[i3];
        }
    }

    public MotionPhotoMetadata(long j3, long j4, long j5, long j6, long j7) {
        this.f127564b = j3;
        this.f127565c = j4;
        this.f127566d = j5;
        this.f127567e = j6;
        this.f127568f = j7;
    }

    private MotionPhotoMetadata(Parcel parcel) {
        this.f127564b = parcel.readLong();
        this.f127565c = parcel.readLong();
        this.f127566d = parcel.readLong();
        this.f127567e = parcel.readLong();
        this.f127568f = parcel.readLong();
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ k80 mo116247a() {
        return AbstractC17608b.m116258a(this);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo116248a(ur0.C22579a c22579a) {
        AbstractC17608b.m116259b(this, c22579a);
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
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f127564b == motionPhotoMetadata.f127564b && this.f127565c == motionPhotoMetadata.f127565c && this.f127566d == motionPhotoMetadata.f127566d && this.f127567e == motionPhotoMetadata.f127567e && this.f127568f == motionPhotoMetadata.f127568f;
    }

    public final int hashCode() {
        long j3 = this.f127564b;
        int i3 = (((int) (j3 ^ (j3 >>> 32))) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        long j4 = this.f127565c;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f127566d;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f127567e;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f127568f;
        return i6 + ((int) (j7 ^ (j7 >>> 32)));
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f127564b + ", photoSize=" + this.f127565c + ", photoPresentationTimestampUs=" + this.f127566d + ", videoStartPosition=" + this.f127567e + ", videoSize=" + this.f127568f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f127564b);
        parcel.writeLong(this.f127565c);
        parcel.writeLong(this.f127566d);
        parcel.writeLong(this.f127567e);
        parcel.writeLong(this.f127568f);
    }
}
