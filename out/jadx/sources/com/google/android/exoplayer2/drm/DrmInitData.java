package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new Parcelable.Creator<DrmInitData>() { // from class: com.google.android.exoplayer2.drm.DrmInitData.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i3) {
            return new DrmInitData[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final SchemeData[] f75150b;

    /* JADX INFO: renamed from: c */
    private int f75151c;

    /* JADX INFO: renamed from: d */
    public final String f75152d;

    /* JADX INFO: renamed from: f */
    public final int f75153f;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Parcelable.Creator<SchemeData>() { // from class: com.google.android.exoplayer2.drm.DrmInitData.SchemeData.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i3) {
                return new SchemeData[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        private int f75154b;

        /* JADX INFO: renamed from: c */
        public final UUID f75155c;

        /* JADX INFO: renamed from: d */
        public final String f75156d;

        /* JADX INFO: renamed from: f */
        public final String f75157f;

        /* JADX INFO: renamed from: g */
        public final byte[] f75158g;

        SchemeData(Parcel parcel) {
            this.f75155c = new UUID(parcel.readLong(), parcel.readLong());
            this.f75156d = parcel.readString();
            this.f75157f = (String) Util.m74036j(parcel.readString());
            this.f75158g = parcel.createByteArray();
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f75155c = (UUID) Assertions.m73586e(uuid);
            this.f75156d = str;
            this.f75157f = (String) Assertions.m73586e(str2);
            this.f75158g = bArr;
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* JADX INFO: renamed from: a */
        public boolean m69183a(SchemeData schemeData) {
            return m69185c() && !schemeData.m69185c() && m69186d(schemeData.f75155c);
        }

        /* JADX INFO: renamed from: b */
        public SchemeData m69184b(byte[] bArr) {
            return new SchemeData(this.f75155c, this.f75156d, this.f75157f, bArr);
        }

        /* JADX INFO: renamed from: c */
        public boolean m69185c() {
            return this.f75158g != null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m69186d(UUID uuid) {
            return C9702C.f73342a.equals(this.f75155c) || uuid.equals(this.f75155c);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return Util.m74015c(this.f75156d, schemeData.f75156d) && Util.m74015c(this.f75157f, schemeData.f75157f) && Util.m74015c(this.f75155c, schemeData.f75155c) && Arrays.equals(this.f75158g, schemeData.f75158g);
        }

        public int hashCode() {
            if (this.f75154b == 0) {
                int iHashCode = this.f75155c.hashCode() * 31;
                String str = this.f75156d;
                this.f75154b = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f75157f.hashCode()) * 31) + Arrays.hashCode(this.f75158g);
            }
            return this.f75154b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f75155c.getMostSignificantBits());
            parcel.writeLong(this.f75155c.getLeastSignificantBits());
            parcel.writeString(this.f75156d);
            parcel.writeString(this.f75157f);
            parcel.writeByteArray(this.f75158g);
        }
    }

    DrmInitData(Parcel parcel) {
        this.f75152d = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) Util.m74036j((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f75150b = schemeDataArr;
        this.f75153f = schemeDataArr.length;
    }

    public DrmInitData(String str, List list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private DrmInitData(String str, boolean z2, SchemeData... schemeDataArr) {
        this.f75152d = str;
        schemeDataArr = z2 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f75150b = schemeDataArr;
        this.f75153f = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(List list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m69175b(ArrayList arrayList, int i3, UUID uuid) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (((SchemeData) arrayList.get(i4)).f75155c.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static DrmInitData m69176d(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f75152d;
            for (SchemeData schemeData : drmInitData.f75150b) {
                if (schemeData.m69185c()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f75152d;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f75150b) {
                if (schemeData2.m69185c() && !m69175b(arrayList, size, schemeData2.f75155c)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = C9702C.f73342a;
        if (uuid.equals(schemeData.f75155c)) {
            return uuid.equals(schemeData2.f75155c) ? 0 : 1;
        }
        return schemeData.f75155c.compareTo(schemeData2.f75155c);
    }

    /* JADX INFO: renamed from: c */
    public DrmInitData m69178c(String str) {
        return Util.m74015c(this.f75152d, str) ? this : new DrmInitData(str, false, this.f75150b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public SchemeData m69179e(int i3) {
        return this.f75150b[i3];
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return Util.m74015c(this.f75152d, drmInitData.f75152d) && Arrays.equals(this.f75150b, drmInitData.f75150b);
    }

    /* JADX INFO: renamed from: f */
    public DrmInitData m69180f(DrmInitData drmInitData) {
        String str;
        String str2 = this.f75152d;
        Assertions.m73588g(str2 == null || (str = drmInitData.f75152d) == null || TextUtils.equals(str2, str));
        String str3 = this.f75152d;
        if (str3 == null) {
            str3 = drmInitData.f75152d;
        }
        return new DrmInitData(str3, (SchemeData[]) Util.m73968F0(this.f75150b, drmInitData.f75150b));
    }

    public int hashCode() {
        if (this.f75151c == 0) {
            String str = this.f75152d;
            this.f75151c = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f75150b);
        }
        return this.f75151c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f75152d);
        parcel.writeTypedArray(this.f75150b, 0);
    }
}
