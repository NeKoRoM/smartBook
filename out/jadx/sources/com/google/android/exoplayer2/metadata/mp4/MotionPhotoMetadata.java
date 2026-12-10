package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.Longs;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new Parcelable.Creator<MotionPhotoMetadata>() { // from class: com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i3) {
            return new MotionPhotoMetadata[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final long f76640b;

    /* JADX INFO: renamed from: c */
    public final long f76641c;

    /* JADX INFO: renamed from: d */
    public final long f76642d;

    /* JADX INFO: renamed from: f */
    public final long f76643f;

    /* JADX INFO: renamed from: g */
    public final long f76644g;

    public MotionPhotoMetadata(long j3, long j4, long j5, long j6, long j7) {
        this.f76640b = j3;
        this.f76641c = j4;
        this.f76642d = j5;
        this.f76643f = j6;
        this.f76644g = j7;
    }

    private MotionPhotoMetadata(Parcel parcel) {
        this.f76640b = parcel.readLong();
        this.f76641c = parcel.readLong();
        this.f76642d = parcel.readLong();
        this.f76643f = parcel.readLong();
        this.f76644g = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f76640b == motionPhotoMetadata.f76640b && this.f76641c == motionPhotoMetadata.f76641c && this.f76642d == motionPhotoMetadata.f76642d && this.f76643f == motionPhotoMetadata.f76643f && this.f76644g == motionPhotoMetadata.f76644g;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Longs.m81732e(this.f76640b)) * 31) + Longs.m81732e(this.f76641c)) * 31) + Longs.m81732e(this.f76642d)) * 31) + Longs.m81732e(this.f76643f)) * 31) + Longs.m81732e(this.f76644g);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f76640b + ", photoSize=" + this.f76641c + ", photoPresentationTimestampUs=" + this.f76642d + ", videoStartPosition=" + this.f76643f + ", videoSize=" + this.f76644g;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo69029u() {
        return AbstractC9953a.m70285a(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo69030v() {
        return AbstractC9953a.m70286b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f76640b);
        parcel.writeLong(this.f76641c);
        parcel.writeLong(this.f76642d);
        parcel.writeLong(this.f76643f);
        parcel.writeLong(this.f76644g);
    }
}
