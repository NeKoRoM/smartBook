package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.mf */
/* JADX INFO: loaded from: classes9.dex */
public final class C4720mf implements C4175af.b {
    public static final Parcelable.Creator<C4720mf> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final long f56779a;

    /* JADX INFO: renamed from: b */
    public final long f56780b;

    /* JADX INFO: renamed from: c */
    public final long f56781c;

    /* JADX INFO: renamed from: d */
    public final long f56782d;

    /* JADX INFO: renamed from: f */
    public final long f56783f;

    /* JADX INFO: renamed from: com.applovin.impl.mf$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4720mf createFromParcel(Parcel parcel) {
            return new C4720mf(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4720mf[] newArray(int i3) {
            return new C4720mf[i3];
        }
    }

    public C4720mf(long j3, long j4, long j5, long j6, long j7) {
        this.f56779a = j3;
        this.f56780b = j4;
        this.f56781c = j5;
        this.f56782d = j6;
        this.f56783f = j7;
    }

    private C4720mf(Parcel parcel) {
        this.f56779a = parcel.readLong();
        this.f56780b = parcel.readLong();
        this.f56781c = parcel.readLong();
        this.f56782d = parcel.readLong();
        this.f56783f = parcel.readLong();
    }

    /* synthetic */ C4720mf(Parcel parcel, a aVar) {
        this(parcel);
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
        if (obj == null || C4720mf.class != obj.getClass()) {
            return false;
        }
        C4720mf c4720mf = (C4720mf) obj;
        return this.f56779a == c4720mf.f56779a && this.f56780b == c4720mf.f56780b && this.f56781c == c4720mf.f56781c && this.f56782d == c4720mf.f56782d && this.f56783f == c4720mf.f56783f;
    }

    public int hashCode() {
        return ((((((((AbstractC4908rc.m51214a(this.f56779a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + AbstractC4908rc.m51214a(this.f56780b)) * 31) + AbstractC4908rc.m51214a(this.f56781c)) * 31) + AbstractC4908rc.m51214a(this.f56782d)) * 31) + AbstractC4908rc.m51214a(this.f56783f);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f56779a + ", photoSize=" + this.f56780b + ", photoPresentationTimestampUs=" + this.f56781c + ", videoStartPosition=" + this.f56782d + ", videoSize=" + this.f56783f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f56779a);
        parcel.writeLong(this.f56780b);
        parcel.writeLong(this.f56781c);
        parcel.writeLong(this.f56782d);
        parcel.writeLong(this.f56783f);
    }
}
