package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.up */
/* JADX INFO: loaded from: classes13.dex */
public final class C5177up extends AbstractC5273xa {
    public static final Parcelable.Creator<C5177up> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f59761b;

    /* JADX INFO: renamed from: c */
    public final String f59762c;

    /* JADX INFO: renamed from: com.applovin.impl.up$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5177up createFromParcel(Parcel parcel) {
            return new C5177up(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5177up[] newArray(int i3) {
            return new C5177up[i3];
        }
    }

    C5177up(Parcel parcel) {
        super((String) AbstractC5288xp.m53932a((Object) parcel.readString()));
        this.f59761b = parcel.readString();
        this.f59762c = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
    }

    public C5177up(String str, String str2, String str3) {
        super(str);
        this.f59761b = str2;
        this.f59762c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5177up.class != obj.getClass()) {
            return false;
        }
        C5177up c5177up = (C5177up) obj;
        return this.f60293a.equals(c5177up.f60293a) && AbstractC5288xp.m53949a((Object) this.f59761b, (Object) c5177up.f59761b) && AbstractC5288xp.m53949a((Object) this.f59762c, (Object) c5177up.f59762c);
    }

    public int hashCode() {
        int iHashCode = (this.f60293a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f59761b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f59762c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.applovin.impl.AbstractC5273xa
    public String toString() {
        return this.f60293a + ": url=" + this.f59762c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60293a);
        parcel.writeString(this.f59761b);
        parcel.writeString(this.f59762c);
    }
}
