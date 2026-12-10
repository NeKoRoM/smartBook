package androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Longs;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new Parcelable.Creator<MotionPhotoMetadata>() { // from class: androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata.1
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
    public final long f44356b;

    /* JADX INFO: renamed from: c */
    public final long f44357c;

    /* JADX INFO: renamed from: d */
    public final long f44358d;

    /* JADX INFO: renamed from: f */
    public final long f44359f;

    /* JADX INFO: renamed from: g */
    public final long f44360g;

    public MotionPhotoMetadata(long j3, long j4, long j5, long j6, long j7) {
        this.f44356b = j3;
        this.f44357c = j4;
        this.f44358d = j5;
        this.f44359f = j6;
        this.f44360g = j7;
    }

    private MotionPhotoMetadata(Parcel parcel) {
        this.f44356b = parcel.readLong();
        this.f44357c = parcel.readLong();
        this.f44358d = parcel.readLong();
        this.f44359f = parcel.readLong();
        this.f44360g = parcel.readLong();
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public /* synthetic */ void mo32110K1(MediaMetadata.Builder builder) {
        AbstractC2541x.m33062c(this, builder);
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
        return this.f44356b == motionPhotoMetadata.f44356b && this.f44357c == motionPhotoMetadata.f44357c && this.f44358d == motionPhotoMetadata.f44358d && this.f44359f == motionPhotoMetadata.f44359f && this.f44360g == motionPhotoMetadata.f44360g;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Longs.m81732e(this.f44356b)) * 31) + Longs.m81732e(this.f44357c)) * 31) + Longs.m81732e(this.f44358d)) * 31) + Longs.m81732e(this.f44359f)) * 31) + Longs.m81732e(this.f44360g);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f44356b + ", photoSize=" + this.f44357c + ", photoPresentationTimestampUs=" + this.f44358d + ", videoStartPosition=" + this.f44359f + ", videoSize=" + this.f44360g;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo32111u() {
        return AbstractC2541x.m33060a(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo32112v() {
        return AbstractC2541x.m33061b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f44356b);
        parcel.writeLong(this.f44357c);
        parcel.writeLong(this.f44358d);
        parcel.writeLong(this.f44359f);
        parcel.writeLong(this.f44360g);
    }
}
