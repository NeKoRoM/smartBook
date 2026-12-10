package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.ed */
/* JADX INFO: loaded from: classes9.dex */
public final class C4322ed implements C4175af.b {
    public static final Parcelable.Creator<C4322ed> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final String f54215a;

    /* JADX INFO: renamed from: b */
    public final byte[] f54216b;

    /* JADX INFO: renamed from: c */
    public final int f54217c;

    /* JADX INFO: renamed from: d */
    public final int f54218d;

    /* JADX INFO: renamed from: com.applovin.impl.ed$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4322ed createFromParcel(Parcel parcel) {
            return new C4322ed(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4322ed[] newArray(int i3) {
            return new C4322ed[i3];
        }
    }

    private C4322ed(Parcel parcel) {
        this.f54215a = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f54216b = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
        this.f54217c = parcel.readInt();
        this.f54218d = parcel.readInt();
    }

    /* synthetic */ C4322ed(Parcel parcel, a aVar) {
        this(parcel);
    }

    public C4322ed(String str, byte[] bArr, int i3, int i4) {
        this.f54215a = str;
        this.f54216b = bArr;
        this.f54217c = i3;
        this.f54218d = i4;
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo46064a(C5165ud.b bVar) {
        AbstractC4850ps.m50748a(this, bVar);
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
        if (obj == null || C4322ed.class != obj.getClass()) {
            return false;
        }
        C4322ed c4322ed = (C4322ed) obj;
        return this.f54215a.equals(c4322ed.f54215a) && Arrays.equals(this.f54216b, c4322ed.f54216b) && this.f54217c == c4322ed.f54217c && this.f54218d == c4322ed.f54218d;
    }

    public int hashCode() {
        return ((((((this.f54215a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.f54216b)) * 31) + this.f54217c) * 31) + this.f54218d;
    }

    public String toString() {
        return "mdta: key=" + this.f54215a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f54215a);
        parcel.writeByteArray(this.f54216b);
        parcel.writeInt(this.f54217c);
        parcel.writeInt(this.f54218d);
    }
}
