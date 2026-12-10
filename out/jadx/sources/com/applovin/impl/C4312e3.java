package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.e3 */
/* JADX INFO: loaded from: classes13.dex */
public final class C4312e3 extends AbstractC5273xa {
    public static final Parcelable.Creator<C4312e3> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f54088b;

    /* JADX INFO: renamed from: c */
    public final int f54089c;

    /* JADX INFO: renamed from: d */
    public final int f54090d;

    /* JADX INFO: renamed from: f */
    public final long f54091f;

    /* JADX INFO: renamed from: g */
    public final long f54092g;

    /* JADX INFO: renamed from: h */
    private final AbstractC5273xa[] f54093h;

    /* JADX INFO: renamed from: com.applovin.impl.e3$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4312e3 createFromParcel(Parcel parcel) {
            return new C4312e3(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4312e3[] newArray(int i3) {
            return new C4312e3[i3];
        }
    }

    C4312e3(Parcel parcel) {
        super(ChapterFrame.f124979ID);
        this.f54088b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f54089c = parcel.readInt();
        this.f54090d = parcel.readInt();
        this.f54091f = parcel.readLong();
        this.f54092g = parcel.readLong();
        int i3 = parcel.readInt();
        this.f54093h = new AbstractC5273xa[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f54093h[i4] = (AbstractC5273xa) parcel.readParcelable(AbstractC5273xa.class.getClassLoader());
        }
    }

    public C4312e3(String str, int i3, int i4, long j3, long j4, AbstractC5273xa[] abstractC5273xaArr) {
        super(ChapterFrame.f124979ID);
        this.f54088b = str;
        this.f54089c = i3;
        this.f54090d = i4;
        this.f54091f = j3;
        this.f54092g = j4;
        this.f54093h = abstractC5273xaArr;
    }

    @Override // com.applovin.impl.AbstractC5273xa, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4312e3.class != obj.getClass()) {
            return false;
        }
        C4312e3 c4312e3 = (C4312e3) obj;
        return this.f54089c == c4312e3.f54089c && this.f54090d == c4312e3.f54090d && this.f54091f == c4312e3.f54091f && this.f54092g == c4312e3.f54092g && AbstractC5288xp.m53949a((Object) this.f54088b, (Object) c4312e3.f54088b) && Arrays.equals(this.f54093h, c4312e3.f54093h);
    }

    public int hashCode() {
        int i3 = (((((((this.f54089c + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f54090d) * 31) + ((int) this.f54091f)) * 31) + ((int) this.f54092g)) * 31;
        String str = this.f54088b;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f54088b);
        parcel.writeInt(this.f54089c);
        parcel.writeInt(this.f54090d);
        parcel.writeLong(this.f54091f);
        parcel.writeLong(this.f54092g);
        parcel.writeInt(this.f54093h.length);
        for (AbstractC5273xa abstractC5273xa : this.f54093h) {
            parcel.writeParcelable(abstractC5273xa, 0);
        }
    }
}
