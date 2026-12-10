package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.x6 */
/* JADX INFO: loaded from: classes9.dex */
public final class C5269x6 implements Comparator, Parcelable {
    public static final Parcelable.Creator<C5269x6> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final b[] f60273a;

    /* JADX INFO: renamed from: b */
    private int f60274b;

    /* JADX INFO: renamed from: c */
    public final String f60275c;

    /* JADX INFO: renamed from: d */
    public final int f60276d;

    /* JADX INFO: renamed from: com.applovin.impl.x6$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5269x6 createFromParcel(Parcel parcel) {
            return new C5269x6(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5269x6[] newArray(int i3) {
            return new C5269x6[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.x6$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        private int f60277a;

        /* JADX INFO: renamed from: b */
        public final UUID f60278b;

        /* JADX INFO: renamed from: c */
        public final String f60279c;

        /* JADX INFO: renamed from: d */
        public final String f60280d;

        /* JADX INFO: renamed from: f */
        public final byte[] f60281f;

        /* JADX INFO: renamed from: com.applovin.impl.x6$b$a */
        /* JADX INFO: loaded from: classes10.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i3) {
                return new b[i3];
            }
        }

        b(Parcel parcel) {
            this.f60278b = new UUID(parcel.readLong(), parcel.readLong());
            this.f60279c = parcel.readString();
            this.f60280d = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
            this.f60281f = parcel.createByteArray();
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f60278b = (UUID) AbstractC4198b1.m46363a(uuid);
            this.f60279c = str;
            this.f60280d = (String) AbstractC4198b1.m46363a((Object) str2);
            this.f60281f = bArr;
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* JADX INFO: renamed from: a */
        public b m53758a(byte[] bArr) {
            return new b(this.f60278b, this.f60279c, this.f60280d, bArr);
        }

        /* JADX INFO: renamed from: a */
        public boolean m53759a(UUID uuid) {
            return AbstractC5117t2.f59159a.equals(this.f60278b) || uuid.equals(this.f60278b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return AbstractC5288xp.m53949a((Object) this.f60279c, (Object) bVar.f60279c) && AbstractC5288xp.m53949a((Object) this.f60280d, (Object) bVar.f60280d) && AbstractC5288xp.m53949a(this.f60278b, bVar.f60278b) && Arrays.equals(this.f60281f, bVar.f60281f);
        }

        public int hashCode() {
            if (this.f60277a == 0) {
                int iHashCode = this.f60278b.hashCode() * 31;
                String str = this.f60279c;
                this.f60277a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f60280d.hashCode()) * 31) + Arrays.hashCode(this.f60281f);
            }
            return this.f60277a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f60278b.getMostSignificantBits());
            parcel.writeLong(this.f60278b.getLeastSignificantBits());
            parcel.writeString(this.f60279c);
            parcel.writeString(this.f60280d);
            parcel.writeByteArray(this.f60281f);
        }
    }

    C5269x6(Parcel parcel) {
        this.f60275c = parcel.readString();
        b[] bVarArr = (b[]) AbstractC5288xp.m53932a(parcel.createTypedArray(b.CREATOR));
        this.f60273a = bVarArr;
        this.f60276d = bVarArr.length;
    }

    private C5269x6(String str, boolean z2, b... bVarArr) {
        this.f60275c = str;
        bVarArr = z2 ? (b[]) bVarArr.clone() : bVarArr;
        this.f60273a = bVarArr;
        this.f60276d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    public C5269x6(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    public C5269x6(List list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    public C5269x6(b... bVarArr) {
        this(null, bVarArr);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = AbstractC5117t2.f59159a;
        if (uuid.equals(bVar.f60278b)) {
            return uuid.equals(bVar2.f60278b) ? 0 : 1;
        }
        return bVar.f60278b.compareTo(bVar2.f60278b);
    }

    /* JADX INFO: renamed from: a */
    public b m53754a(int i3) {
        return this.f60273a[i3];
    }

    /* JADX INFO: renamed from: a */
    public C5269x6 m53755a(String str) {
        return AbstractC5288xp.m53949a((Object) this.f60275c, (Object) str) ? this : new C5269x6(str, false, this.f60273a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5269x6.class != obj.getClass()) {
            return false;
        }
        C5269x6 c5269x6 = (C5269x6) obj;
        return AbstractC5288xp.m53949a((Object) this.f60275c, (Object) c5269x6.f60275c) && Arrays.equals(this.f60273a, c5269x6.f60273a);
    }

    public int hashCode() {
        if (this.f60274b == 0) {
            String str = this.f60275c;
            this.f60274b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f60273a);
        }
        return this.f60274b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60275c);
        parcel.writeTypedArray(this.f60273a, 0);
    }
}
