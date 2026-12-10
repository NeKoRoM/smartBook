package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Floats;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class Mp4LocationData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4LocationData> CREATOR = new Parcelable.Creator<Mp4LocationData>() { // from class: androidx.media3.container.Mp4LocationData.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mp4LocationData createFromParcel(Parcel parcel) {
            return new Mp4LocationData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mp4LocationData[] newArray(int i3) {
            return new Mp4LocationData[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final float f39976b;

    /* JADX INFO: renamed from: c */
    public final float f39977c;

    public Mp4LocationData(float f3, float f4) {
        Assertions.m32641b(f3 >= -90.0f && f3 <= 90.0f && f4 >= -180.0f && f4 <= 180.0f, "Invalid latitude or longitude");
        this.f39976b = f3;
        this.f39977c = f4;
    }

    private Mp4LocationData(Parcel parcel) {
        this.f39976b = parcel.readFloat();
        this.f39977c = parcel.readFloat();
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
        if (obj == null || Mp4LocationData.class != obj.getClass()) {
            return false;
        }
        Mp4LocationData mp4LocationData = (Mp4LocationData) obj;
        return this.f39976b == mp4LocationData.f39976b && this.f39977c == mp4LocationData.f39977c;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Floats.m81666c(this.f39976b)) * 31) + Floats.m81666c(this.f39977c);
    }

    public String toString() {
        return "xyz: latitude=" + this.f39976b + ", longitude=" + this.f39977c;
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
        parcel.writeFloat(this.f39976b);
        parcel.writeFloat(this.f39977c);
    }
}
