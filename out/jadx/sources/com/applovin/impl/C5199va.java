package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.va */
/* JADX INFO: loaded from: classes12.dex */
public final class C5199va implements C4175af.b {
    public static final Parcelable.Creator<C5199va> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final byte[] f59824a;

    /* JADX INFO: renamed from: b */
    public final String f59825b;

    /* JADX INFO: renamed from: c */
    public final String f59826c;

    /* JADX INFO: renamed from: com.applovin.impl.va$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5199va createFromParcel(Parcel parcel) {
            return new C5199va(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5199va[] newArray(int i3) {
            return new C5199va[i3];
        }
    }

    C5199va(Parcel parcel) {
        this.f59824a = (byte[]) AbstractC4198b1.m46363a(parcel.createByteArray());
        this.f59825b = parcel.readString();
        this.f59826c = parcel.readString();
    }

    public C5199va(byte[] bArr, String str, String str2) {
        this.f59824a = bArr;
        this.f59825b = str;
        this.f59826c = str2;
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public void mo46064a(C5165ud.b bVar) {
        String str = this.f59825b;
        if (str != null) {
            bVar.m52992k(str);
        }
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
        if (obj == null || C5199va.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f59824a, ((C5199va) obj).f59824a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f59824a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f59825b, this.f59826c, Integer.valueOf(this.f59824a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByteArray(this.f59824a);
        parcel.writeString(this.f59825b);
        parcel.writeString(this.f59826c);
    }
}
