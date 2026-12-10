package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Longs;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class Mp4TimestampData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4TimestampData> CREATOR = new Parcelable.Creator<Mp4TimestampData>() { // from class: androidx.media3.container.Mp4TimestampData.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mp4TimestampData createFromParcel(Parcel parcel) {
            return new Mp4TimestampData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mp4TimestampData[] newArray(int i3) {
            return new Mp4TimestampData[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final long f39978b;

    /* JADX INFO: renamed from: c */
    public final long f39979c;

    /* JADX INFO: renamed from: d */
    public final long f39980d;

    public Mp4TimestampData(long j3, long j4, long j5) {
        this.f39978b = j3;
        this.f39979c = j4;
        this.f39980d = j5;
    }

    private Mp4TimestampData(Parcel parcel) {
        this.f39978b = parcel.readLong();
        this.f39979c = parcel.readLong();
        this.f39980d = parcel.readLong();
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
        if (!(obj instanceof Mp4TimestampData)) {
            return false;
        }
        Mp4TimestampData mp4TimestampData = (Mp4TimestampData) obj;
        return this.f39978b == mp4TimestampData.f39978b && this.f39979c == mp4TimestampData.f39979c && this.f39980d == mp4TimestampData.f39980d;
    }

    public int hashCode() {
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Longs.m81732e(this.f39978b)) * 31) + Longs.m81732e(this.f39979c)) * 31) + Longs.m81732e(this.f39980d);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f39978b + ", modification time=" + this.f39979c + ", timescale=" + this.f39980d;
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
        parcel.writeLong(this.f39978b);
        parcel.writeLong(this.f39979c);
        parcel.writeLong(this.f39980d);
    }
}
