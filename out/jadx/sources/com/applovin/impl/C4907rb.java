package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame;

/* JADX INFO: renamed from: com.applovin.impl.rb */
/* JADX INFO: loaded from: classes3.dex */
public final class C4907rb extends AbstractC5273xa {
    public static final Parcelable.Creator<C4907rb> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f57780b;

    /* JADX INFO: renamed from: c */
    public final String f57781c;

    /* JADX INFO: renamed from: d */
    public final String f57782d;

    /* JADX INFO: renamed from: com.applovin.impl.rb$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4907rb createFromParcel(Parcel parcel) {
            return new C4907rb(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4907rb[] newArray(int i3) {
            return new C4907rb[i3];
        }
    }

    C4907rb(Parcel parcel) {
        super(InternalFrame.f124984ID);
        this.f57780b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f57781c = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f57782d = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
    }

    public C4907rb(String str, String str2, String str3) {
        super(InternalFrame.f124984ID);
        this.f57780b = str;
        this.f57781c = str2;
        this.f57782d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4907rb.class != obj.getClass()) {
            return false;
        }
        C4907rb c4907rb = (C4907rb) obj;
        return AbstractC5288xp.m53949a((Object) this.f57781c, (Object) c4907rb.f57781c) && AbstractC5288xp.m53949a((Object) this.f57780b, (Object) c4907rb.f57780b) && AbstractC5288xp.m53949a((Object) this.f57782d, (Object) c4907rb.f57782d);
    }

    public int hashCode() {
        String str = this.f57780b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f57781c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f57782d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.applovin.impl.AbstractC5273xa
    public String toString() {
        return this.f60293a + ": domain=" + this.f57780b + ", description=" + this.f57781c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60293a);
        parcel.writeString(this.f57780b);
        parcel.writeString(this.f57782d);
    }
}
