package androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import com.google.common.collect.ComparisonChain;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new Parcelable.Creator<SlowMotionData>() { // from class: androidx.media3.extractor.metadata.mp4.SlowMotionData.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SlowMotionData[] newArray(int i3) {
            return new SlowMotionData[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final List f44361b;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Segment implements Parcelable {

        /* JADX INFO: renamed from: b */
        public final long f44363b;

        /* JADX INFO: renamed from: c */
        public final long f44364c;

        /* JADX INFO: renamed from: d */
        public final int f44365d;

        /* JADX INFO: renamed from: f */
        public static final Comparator f44362f = new Comparator() { // from class: androidx.media3.extractor.metadata.mp4.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SlowMotionData.Segment.m37546b((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
            }
        };
        public static final Parcelable.Creator<Segment> CREATOR = new Parcelable.Creator<Segment>() { // from class: androidx.media3.extractor.metadata.mp4.SlowMotionData.Segment.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Segment createFromParcel(Parcel parcel) {
                return new Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Segment[] newArray(int i3) {
                return new Segment[i3];
            }
        };

        public Segment(long j3, long j4, int i3) {
            Assertions.m32640a(j3 < j4);
            this.f44363b = j3;
            this.f44364c = j4;
            this.f44365d = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ int m37546b(Segment segment, Segment segment2) {
            return ComparisonChain.m79904k().mo79906e(segment.f44363b, segment2.f44363b).mo79906e(segment.f44364c, segment2.f44364c).mo79905d(segment.f44365d, segment2.f44365d).mo79911j();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Segment.class != obj.getClass()) {
                return false;
            }
            Segment segment = (Segment) obj;
            return this.f44363b == segment.f44363b && this.f44364c == segment.f44364c && this.f44365d == segment.f44365d;
        }

        public int hashCode() {
            return Objects.m79273b(Long.valueOf(this.f44363b), Long.valueOf(this.f44364c), Integer.valueOf(this.f44365d));
        }

        public String toString() {
            return Util.m32927C("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f44363b), Long.valueOf(this.f44364c), Integer.valueOf(this.f44365d));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f44363b);
            parcel.writeLong(this.f44364c);
            parcel.writeInt(this.f44365d);
        }
    }

    public SlowMotionData(List list) {
        this.f44361b = list;
        Assertions.m32640a(!m37542a(list));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m37542a(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j3 = ((Segment) list.get(0)).f44364c;
        for (int i3 = 1; i3 < list.size(); i3++) {
            if (((Segment) list.get(i3)).f44363b < j3) {
                return true;
            }
            j3 = ((Segment) list.get(i3)).f44364c;
        }
        return false;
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
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f44361b.equals(((SlowMotionData) obj).f44361b);
    }

    public int hashCode() {
        return this.f44361b.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f44361b;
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
        parcel.writeList(this.f44361b);
    }
}
