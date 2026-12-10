package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.if */
/* JADX INFO: loaded from: classes10.dex */
public final class C4472if extends AbstractC5273xa {
    public static final Parcelable.Creator<C4472if> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final int f55211b;

    /* JADX INFO: renamed from: c */
    public final int f55212c;

    /* JADX INFO: renamed from: d */
    public final int f55213d;

    /* JADX INFO: renamed from: f */
    public final int[] f55214f;

    /* JADX INFO: renamed from: g */
    public final int[] f55215g;

    /* JADX INFO: renamed from: com.applovin.impl.if$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4472if createFromParcel(Parcel parcel) {
            return new C4472if(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4472if[] newArray(int i3) {
            return new C4472if[i3];
        }
    }

    public C4472if(int i3, int i4, int i5, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f55211b = i3;
        this.f55212c = i4;
        this.f55213d = i5;
        this.f55214f = iArr;
        this.f55215g = iArr2;
    }

    C4472if(Parcel parcel) {
        super("MLLT");
        this.f55211b = parcel.readInt();
        this.f55212c = parcel.readInt();
        this.f55213d = parcel.readInt();
        this.f55214f = (int[]) AbstractC5288xp.m53932a(parcel.createIntArray());
        this.f55215g = (int[]) AbstractC5288xp.m53932a(parcel.createIntArray());
    }

    @Override // com.applovin.impl.AbstractC5273xa, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4472if.class != obj.getClass()) {
            return false;
        }
        C4472if c4472if = (C4472if) obj;
        return this.f55211b == c4472if.f55211b && this.f55212c == c4472if.f55212c && this.f55213d == c4472if.f55213d && Arrays.equals(this.f55214f, c4472if.f55214f) && Arrays.equals(this.f55215g, c4472if.f55215g);
    }

    public int hashCode() {
        return ((((((((this.f55211b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f55212c) * 31) + this.f55213d) * 31) + Arrays.hashCode(this.f55214f)) * 31) + Arrays.hashCode(this.f55215g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f55211b);
        parcel.writeInt(this.f55212c);
        parcel.writeInt(this.f55213d);
        parcel.writeIntArray(this.f55214f);
        parcel.writeIntArray(this.f55215g);
    }
}
