package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.z9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5346z9 extends AbstractC5273xa {
    public static final Parcelable.Creator<C5346z9> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f60871b;

    /* JADX INFO: renamed from: c */
    public final String f60872c;

    /* JADX INFO: renamed from: d */
    public final String f60873d;

    /* JADX INFO: renamed from: f */
    public final byte[] f60874f;

    /* JADX INFO: renamed from: com.applovin.impl.z9$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5346z9 createFromParcel(Parcel parcel) {
            return new C5346z9(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5346z9[] newArray(int i3) {
            return new C5346z9[i3];
        }
    }

    C5346z9(Parcel parcel) {
        super(GeobFrame.f124982ID);
        this.f60871b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f60872c = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f60873d = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f60874f = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
    }

    public C5346z9(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.f124982ID);
        this.f60871b = str;
        this.f60872c = str2;
        this.f60873d = str3;
        this.f60874f = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5346z9.class != obj.getClass()) {
            return false;
        }
        C5346z9 c5346z9 = (C5346z9) obj;
        return AbstractC5288xp.m53949a((Object) this.f60871b, (Object) c5346z9.f60871b) && AbstractC5288xp.m53949a((Object) this.f60872c, (Object) c5346z9.f60872c) && AbstractC5288xp.m53949a((Object) this.f60873d, (Object) c5346z9.f60873d) && Arrays.equals(this.f60874f, c5346z9.f60874f);
    }

    public int hashCode() {
        String str = this.f60871b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f60872c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f60873d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f60874f);
    }

    @Override // com.applovin.impl.AbstractC5273xa
    public String toString() {
        return this.f60293a + ": mimeType=" + this.f60871b + ", filename=" + this.f60872c + ", description=" + this.f60873d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60871b);
        parcel.writeString(this.f60872c);
        parcel.writeString(this.f60873d);
        parcel.writeByteArray(this.f60874f);
    }
}
