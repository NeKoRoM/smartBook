package com.monetization.ads.exo.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.AbstractC22139no;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new C17629a();

    /* JADX INFO: renamed from: b */
    public final List<Segment> f127569b;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Segment implements Parcelable {
        public static final Parcelable.Creator<Segment> CREATOR;

        /* JADX INFO: renamed from: b */
        public final long f127570b;

        /* JADX INFO: renamed from: c */
        public final long f127571c;

        /* JADX INFO: renamed from: d */
        public final int f127572d;

        /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.mp4.SlowMotionData$Segment$a */
        final class C17628a implements Parcelable.Creator<Segment> {
            C17628a() {
            }

            @Override // android.os.Parcelable.Creator
            public final Segment createFromParcel(Parcel parcel) {
                return new Segment(parcel.readInt(), parcel.readLong(), parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final Segment[] newArray(int i3) {
                return new Segment[i3];
            }
        }

        static {
            new Comparator() { // from class: com.monetization.ads.exo.metadata.mp4.c
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return SlowMotionData.Segment.m116264a((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
                }
            };
            CREATOR = new C17628a();
        }

        public Segment(int i3, long j3, long j4) {
            C21988le.m138531a(j3 < j4);
            this.f127570b = j3;
            this.f127571c = j4;
            this.f127572d = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m116264a(Segment segment, Segment segment2) {
            return AbstractC22139no.m139201b().mo139207a(segment.f127570b, segment2.f127570b).mo139207a(segment.f127571c, segment2.f127571c).mo139206a(segment.f127572d, segment2.f127572d).mo139205a();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Segment.class != obj.getClass()) {
                return false;
            }
            Segment segment = (Segment) obj;
            return this.f127570b == segment.f127570b && this.f127571c == segment.f127571c && this.f127572d == segment.f127572d;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.f127570b), Long.valueOf(this.f127571c), Integer.valueOf(this.f127572d)});
        }

        public final String toString() {
            long j3 = this.f127570b;
            long j4 = this.f127571c;
            int i3 = this.f127572d;
            int i4 = u12.f159069a;
            Locale locale = Locale.US;
            return "Segment: startTimeMs=" + j3 + ", endTimeMs=" + j4 + ", speedDivisor=" + i3;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f127570b);
            parcel.writeLong(this.f127571c);
            parcel.writeInt(this.f127572d);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.mp4.SlowMotionData$a */
    final class C17629a implements Parcelable.Creator<SlowMotionData> {
        C17629a() {
        }

        @Override // android.os.Parcelable.Creator
        public final SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final SlowMotionData[] newArray(int i3) {
            return new SlowMotionData[i3];
        }
    }

    public SlowMotionData(ArrayList arrayList) {
        this.f127569b = arrayList;
        C21988le.m138531a(!m116263a(arrayList));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m116263a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return false;
        }
        long j3 = ((Segment) arrayList.get(0)).f127571c;
        for (int i3 = 1; i3 < arrayList.size(); i3++) {
            if (((Segment) arrayList.get(i3)).f127570b < j3) {
                return true;
            }
            j3 = ((Segment) arrayList.get(i3)).f127571c;
        }
        return false;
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
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f127569b.equals(((SlowMotionData) obj).f127569b);
    }

    public final int hashCode() {
        return this.f127569b.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f127569b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeList(this.f127569b);
    }
}
