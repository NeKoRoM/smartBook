package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.v7 */
/* JADX INFO: loaded from: classes13.dex */
public final class C5196v7 implements C4175af.b {

    /* JADX INFO: renamed from: a */
    public final String f59812a;

    /* JADX INFO: renamed from: b */
    public final String f59813b;

    /* JADX INFO: renamed from: c */
    public final long f59814c;

    /* JADX INFO: renamed from: d */
    public final long f59815d;

    /* JADX INFO: renamed from: f */
    public final byte[] f59816f;

    /* JADX INFO: renamed from: g */
    private int f59817g;

    /* JADX INFO: renamed from: h */
    private static final C4318e9 f59810h = new C4318e9.b().m47560f(MimeTypes.APPLICATION_ID3).m47549a();

    /* JADX INFO: renamed from: i */
    private static final C4318e9 f59811i = new C4318e9.b().m47560f(MimeTypes.APPLICATION_SCTE35).m47549a();
    public static final Parcelable.Creator<C5196v7> CREATOR = new a();

    /* JADX INFO: renamed from: com.applovin.impl.v7$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5196v7 createFromParcel(Parcel parcel) {
            return new C5196v7(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5196v7[] newArray(int i3) {
            return new C5196v7[i3];
        }
    }

    C5196v7(Parcel parcel) {
        this.f59812a = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f59813b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f59814c = parcel.readLong();
        this.f59815d = parcel.readLong();
        this.f59816f = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
    }

    public C5196v7(String str, String str2, long j3, long j4, byte[] bArr) {
        this.f59812a = str;
        this.f59813b = str2;
        this.f59814c = j3;
        this.f59815d = j4;
        this.f59816f = bArr;
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo46064a(C5165ud.b bVar) {
        AbstractC4850ps.m50748a(this, bVar);
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public byte[] mo46065a() {
        if (mo46066b() != null) {
            return this.f59816f;
        }
        return null;
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: b */
    public C4318e9 mo46066b() {
        String str = this.f59812a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f59811i;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f59810h;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5196v7.class != obj.getClass()) {
            return false;
        }
        C5196v7 c5196v7 = (C5196v7) obj;
        return this.f59814c == c5196v7.f59814c && this.f59815d == c5196v7.f59815d && AbstractC5288xp.m53949a((Object) this.f59812a, (Object) c5196v7.f59812a) && AbstractC5288xp.m53949a((Object) this.f59813b, (Object) c5196v7.f59813b) && Arrays.equals(this.f59816f, c5196v7.f59816f);
    }

    public int hashCode() {
        if (this.f59817g == 0) {
            String str = this.f59812a;
            int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.f59813b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j3 = this.f59814c;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f59815d;
            this.f59817g = ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + Arrays.hashCode(this.f59816f);
        }
        return this.f59817g;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f59812a + ", id=" + this.f59815d + ", durationMs=" + this.f59814c + ", value=" + this.f59813b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f59812a);
        parcel.writeString(this.f59813b);
        parcel.writeLong(this.f59814c);
        parcel.writeLong(this.f59815d);
        parcel.writeByteArray(this.f59816f);
    }
}
