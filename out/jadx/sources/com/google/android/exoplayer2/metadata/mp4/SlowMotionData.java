package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import com.google.common.collect.ComparisonChain;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new Parcelable.Creator<SlowMotionData>() { // from class: com.google.android.exoplayer2.metadata.mp4.SlowMotionData.1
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
    public final List f76645b;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Segment implements Parcelable {

        /* JADX INFO: renamed from: b */
        public final long f76647b;

        /* JADX INFO: renamed from: c */
        public final long f76648c;

        /* JADX INFO: renamed from: d */
        public final int f76649d;

        /* JADX INFO: renamed from: f */
        public static final Comparator f76646f = new Comparator() { // from class: com.google.android.exoplayer2.metadata.mp4.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SlowMotionData.Segment.m70368b((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
            }
        };
        public static final Parcelable.Creator<Segment> CREATOR = new Parcelable.Creator<Segment>() { // from class: com.google.android.exoplayer2.metadata.mp4.SlowMotionData.Segment.1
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
            Assertions.m73582a(j3 < j4);
            this.f76647b = j3;
            this.f76648c = j4;
            this.f76649d = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ int m70368b(Segment segment, Segment segment2) {
            return ComparisonChain.m79904k().mo79906e(segment.f76647b, segment2.f76647b).mo79906e(segment.f76648c, segment2.f76648c).mo79905d(segment.f76649d, segment2.f76649d).mo79911j();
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
            return this.f76647b == segment.f76647b && this.f76648c == segment.f76648c && this.f76649d == segment.f76649d;
        }

        public int hashCode() {
            return Objects.m79273b(Long.valueOf(this.f76647b), Long.valueOf(this.f76648c), Integer.valueOf(this.f76649d));
        }

        public String toString() {
            return Util.m73963D("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f76647b), Long.valueOf(this.f76648c), Integer.valueOf(this.f76649d));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f76647b);
            parcel.writeLong(this.f76648c);
            parcel.writeInt(this.f76649d);
        }
    }

    public SlowMotionData(List list) {
        this.f76645b = list;
        Assertions.m73582a(!m70364a(list));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m70364a(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j3 = ((Segment) list.get(0)).f76648c;
        for (int i3 = 1; i3 < list.size(); i3++) {
            if (((Segment) list.get(i3)).f76647b < j3) {
                return true;
            }
            j3 = ((Segment) list.get(i3)).f76648c;
        }
        return false;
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
        return this.f76645b.equals(((SlowMotionData) obj).f76645b);
    }

    public int hashCode() {
        return this.f76645b.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f76645b;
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
        parcel.writeList(this.f76645b);
    }
}
