package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.lh */
/* JADX INFO: loaded from: classes12.dex */
public final class C4584lh implements C4175af.b {
    public static final Parcelable.Creator<C4584lh> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f56098a;

    /* JADX INFO: renamed from: b */
    public final String f56099b;

    /* JADX INFO: renamed from: c */
    public final String f56100c;

    /* JADX INFO: renamed from: d */
    public final int f56101d;

    /* JADX INFO: renamed from: f */
    public final int f56102f;

    /* JADX INFO: renamed from: g */
    public final int f56103g;

    /* JADX INFO: renamed from: h */
    public final int f56104h;

    /* JADX INFO: renamed from: i */
    public final byte[] f56105i;

    /* JADX INFO: renamed from: com.applovin.impl.lh$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4584lh createFromParcel(Parcel parcel) {
            return new C4584lh(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4584lh[] newArray(int i3) {
            return new C4584lh[i3];
        }
    }

    public C4584lh(int i3, String str, String str2, int i4, int i5, int i6, int i7, byte[] bArr) {
        this.f56098a = i3;
        this.f56099b = str;
        this.f56100c = str2;
        this.f56101d = i4;
        this.f56102f = i5;
        this.f56103g = i6;
        this.f56104h = i7;
        this.f56105i = bArr;
    }

    C4584lh(Parcel parcel) {
        this.f56098a = parcel.readInt();
        this.f56099b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f56100c = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f56101d = parcel.readInt();
        this.f56102f = parcel.readInt();
        this.f56103g = parcel.readInt();
        this.f56104h = parcel.readInt();
        this.f56105i = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public void mo46064a(C5165ud.b bVar) {
        bVar.m52969a(this.f56105i, this.f56098a);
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
        if (obj == null || C4584lh.class != obj.getClass()) {
            return false;
        }
        C4584lh c4584lh = (C4584lh) obj;
        return this.f56098a == c4584lh.f56098a && this.f56099b.equals(c4584lh.f56099b) && this.f56100c.equals(c4584lh.f56100c) && this.f56101d == c4584lh.f56101d && this.f56102f == c4584lh.f56102f && this.f56103g == c4584lh.f56103g && this.f56104h == c4584lh.f56104h && Arrays.equals(this.f56105i, c4584lh.f56105i);
    }

    public int hashCode() {
        return ((((((((((((((this.f56098a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f56099b.hashCode()) * 31) + this.f56100c.hashCode()) * 31) + this.f56101d) * 31) + this.f56102f) * 31) + this.f56103g) * 31) + this.f56104h) * 31) + Arrays.hashCode(this.f56105i);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f56099b + ", description=" + this.f56100c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f56098a);
        parcel.writeString(this.f56099b);
        parcel.writeString(this.f56100c);
        parcel.writeInt(this.f56101d);
        parcel.writeInt(this.f56102f);
        parcel.writeInt(this.f56103g);
        parcel.writeInt(this.f56104h);
        parcel.writeByteArray(this.f56105i);
    }
}
