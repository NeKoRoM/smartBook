package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.dr */
/* JADX INFO: loaded from: classes6.dex */
public final class C4299dr implements C4175af.b {
    public static final Parcelable.Creator<C4299dr> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final String f54043a;

    /* JADX INFO: renamed from: b */
    public final String f54044b;

    /* JADX INFO: renamed from: com.applovin.impl.dr$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4299dr createFromParcel(Parcel parcel) {
            return new C4299dr(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4299dr[] newArray(int i3) {
            return new C4299dr[i3];
        }
    }

    C4299dr(Parcel parcel) {
        this.f54043a = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f54044b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
    }

    public C4299dr(String str, String str2) {
        this.f54043a = str;
        this.f54044b = str2;
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public void mo46064a(C5165ud.b bVar) {
        String str = this.f54043a;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                bVar.m52974b(this.f54044b);
                break;
            case "TITLE":
                bVar.m52992k(this.f54044b);
                break;
            case "DESCRIPTION":
                bVar.m52984g(this.f54044b);
                break;
            case "ALBUMARTIST":
                bVar.m52966a(this.f54044b);
                break;
            case "ARTIST":
                bVar.m52976c(this.f54044b);
                break;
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
        if (obj == null || C4299dr.class != obj.getClass()) {
            return false;
        }
        C4299dr c4299dr = (C4299dr) obj;
        return this.f54043a.equals(c4299dr.f54043a) && this.f54044b.equals(c4299dr.f54044b);
    }

    public int hashCode() {
        return ((this.f54043a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f54044b.hashCode();
    }

    public String toString() {
        return "VC: " + this.f54043a + C14170v8.i.f104242b + this.f54044b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f54043a);
        parcel.writeString(this.f54044b);
    }
}
