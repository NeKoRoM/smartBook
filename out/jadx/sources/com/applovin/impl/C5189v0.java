package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.v0 */
/* JADX INFO: loaded from: classes12.dex */
public final class C5189v0 extends AbstractC5273xa {
    public static final Parcelable.Creator<C5189v0> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f59781b;

    /* JADX INFO: renamed from: c */
    public final String f59782c;

    /* JADX INFO: renamed from: d */
    public final int f59783d;

    /* JADX INFO: renamed from: f */
    public final byte[] f59784f;

    /* JADX INFO: renamed from: com.applovin.impl.v0$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5189v0 createFromParcel(Parcel parcel) {
            return new C5189v0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5189v0[] newArray(int i3) {
            return new C5189v0[i3];
        }
    }

    C5189v0(Parcel parcel) {
        super(ApicFrame.f124978ID);
        this.f59781b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f59782c = parcel.readString();
        this.f59783d = parcel.readInt();
        this.f59784f = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
    }

    public C5189v0(String str, String str2, int i3, byte[] bArr) {
        super(ApicFrame.f124978ID);
        this.f59781b = str;
        this.f59782c = str2;
        this.f59783d = i3;
        this.f59784f = bArr;
    }

    @Override // com.applovin.impl.AbstractC5273xa, com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public void mo46064a(C5165ud.b bVar) {
        bVar.m52969a(this.f59784f, this.f59783d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5189v0.class != obj.getClass()) {
            return false;
        }
        C5189v0 c5189v0 = (C5189v0) obj;
        return this.f59783d == c5189v0.f59783d && AbstractC5288xp.m53949a((Object) this.f59781b, (Object) c5189v0.f59781b) && AbstractC5288xp.m53949a((Object) this.f59782c, (Object) c5189v0.f59782c) && Arrays.equals(this.f59784f, c5189v0.f59784f);
    }

    public int hashCode() {
        int i3 = (this.f59783d + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f59781b;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f59782c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f59784f);
    }

    @Override // com.applovin.impl.AbstractC5273xa
    public String toString() {
        return this.f60293a + ": mimeType=" + this.f59781b + ", description=" + this.f59782c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f59781b);
        parcel.writeString(this.f59782c);
        parcel.writeInt(this.f59783d);
        parcel.writeByteArray(this.f59784f);
    }
}
