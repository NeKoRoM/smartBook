package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame;

/* JADX INFO: renamed from: com.applovin.impl.u3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C5155u3 extends AbstractC5273xa {
    public static final Parcelable.Creator<C5155u3> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f59387b;

    /* JADX INFO: renamed from: c */
    public final String f59388c;

    /* JADX INFO: renamed from: d */
    public final String f59389d;

    /* JADX INFO: renamed from: com.applovin.impl.u3$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5155u3 createFromParcel(Parcel parcel) {
            return new C5155u3(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5155u3[] newArray(int i3) {
            return new C5155u3[i3];
        }
    }

    C5155u3(Parcel parcel) {
        super(CommentFrame.f124981ID);
        this.f59387b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f59388c = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f59389d = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
    }

    public C5155u3(String str, String str2, String str3) {
        super(CommentFrame.f124981ID);
        this.f59387b = str;
        this.f59388c = str2;
        this.f59389d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5155u3.class != obj.getClass()) {
            return false;
        }
        C5155u3 c5155u3 = (C5155u3) obj;
        return AbstractC5288xp.m53949a((Object) this.f59388c, (Object) c5155u3.f59388c) && AbstractC5288xp.m53949a((Object) this.f59387b, (Object) c5155u3.f59387b) && AbstractC5288xp.m53949a((Object) this.f59389d, (Object) c5155u3.f59389d);
    }

    public int hashCode() {
        String str = this.f59387b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f59388c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f59389d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.applovin.impl.AbstractC5273xa
    public String toString() {
        return this.f60293a + ": language=" + this.f59387b + ", description=" + this.f59388c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60293a);
        parcel.writeString(this.f59387b);
        parcel.writeString(this.f59389d);
    }
}
