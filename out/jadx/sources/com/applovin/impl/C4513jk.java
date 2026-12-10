package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.common.base.Objects;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.jk */
/* JADX INFO: loaded from: classes2.dex */
public final class C4513jk implements C4175af.b {
    public static final Parcelable.Creator<C4513jk> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final List f55546a;

    /* JADX INFO: renamed from: com.applovin.impl.jk$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4513jk createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, b.class.getClassLoader());
            return new C4513jk(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4513jk[] newArray(int i3) {
            return new C4513jk[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.jk$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b implements Parcelable {

        /* JADX INFO: renamed from: a */
        public final long f55548a;

        /* JADX INFO: renamed from: b */
        public final long f55549b;

        /* JADX INFO: renamed from: c */
        public final int f55550c;

        /* JADX INFO: renamed from: d */
        public static final Comparator f55547d = new Comparator() { // from class: com.applovin.impl.zy
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C4513jk.b.m49084a((C4513jk.b) obj, (C4513jk.b) obj2);
            }
        };
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: com.applovin.impl.jk$b$a */
        /* JADX INFO: loaded from: classes9.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i3) {
                return new b[i3];
            }
        }

        public b(long j3, long j4, int i3) {
            AbstractC4198b1.m46366a(j3 < j4);
            this.f55548a = j3;
            this.f55549b = j4;
            this.f55550c = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m49084a(b bVar, b bVar2) {
            return AbstractC5303y3.m54111e().mo54113a(bVar.f55548a, bVar2.f55548a).mo54113a(bVar.f55549b, bVar2.f55549b).mo54112a(bVar.f55550c, bVar2.f55550c).mo54117d();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f55548a == bVar.f55548a && this.f55549b == bVar.f55549b && this.f55550c == bVar.f55550c;
        }

        public int hashCode() {
            return Objects.hashCode(Long.valueOf(this.f55548a), Long.valueOf(this.f55549b), Integer.valueOf(this.f55550c));
        }

        public String toString() {
            return AbstractC5288xp.m53934a("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f55548a), Long.valueOf(this.f55549b), Integer.valueOf(this.f55550c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f55548a);
            parcel.writeLong(this.f55549b);
            parcel.writeInt(this.f55550c);
        }
    }

    public C4513jk(List list) {
        this.f55546a = list;
        AbstractC4198b1.m46366a(!m49081a(list));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49081a(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j3 = ((b) list.get(0)).f55549b;
        for (int i3 = 1; i3 < list.size(); i3++) {
            if (((b) list.get(i3)).f55548a < j3) {
                return true;
            }
            j3 = ((b) list.get(i3)).f55549b;
        }
        return false;
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo46064a(C5165ud.b bVar) {
        AbstractC4850ps.m50748a(this, bVar);
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ byte[] mo46065a() {
        return AbstractC4850ps.m50749b(this);
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: b */
    public /* synthetic */ C4318e9 mo46066b() {
        return AbstractC4850ps.m50750c(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4513jk.class != obj.getClass()) {
            return false;
        }
        return this.f55546a.equals(((C4513jk) obj).f55546a);
    }

    public int hashCode() {
        return this.f55546a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f55546a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeList(this.f55546a);
    }
}
