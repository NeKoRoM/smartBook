package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.kk */
/* JADX INFO: loaded from: classes4.dex */
public final class C4550kk implements C4175af.b {
    public static final Parcelable.Creator<C4550kk> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final float f55888a;

    /* JADX INFO: renamed from: b */
    public final int f55889b;

    /* JADX INFO: renamed from: com.applovin.impl.kk$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4550kk createFromParcel(Parcel parcel) {
            return new C4550kk(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4550kk[] newArray(int i3) {
            return new C4550kk[i3];
        }
    }

    public C4550kk(float f3, int i3) {
        this.f55888a = f3;
        this.f55889b = i3;
    }

    private C4550kk(Parcel parcel) {
        this.f55888a = parcel.readFloat();
        this.f55889b = parcel.readInt();
    }

    /* synthetic */ C4550kk(Parcel parcel, a aVar) {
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
        if (obj == null || C4550kk.class != obj.getClass()) {
            return false;
        }
        C4550kk c4550kk = (C4550kk) obj;
        return this.f55888a == c4550kk.f55888a && this.f55889b == c4550kk.f55889b;
    }

    public int hashCode() {
        return ((AbstractC4242c9.m46800a(this.f55888a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f55889b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f55888a + ", svcTemporalLayerCount=" + this.f55889b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(this.f55888a);
        parcel.writeInt(this.f55889b);
    }
}
