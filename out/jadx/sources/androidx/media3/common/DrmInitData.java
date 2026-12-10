package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new Parcelable.Creator<DrmInitData>() { // from class: androidx.media3.common.DrmInitData.1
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
    private final SchemeData[] f38879b;

    /* JADX INFO: renamed from: c */
    private int f38880c;

    /* JADX INFO: renamed from: d */
    public final String f38881d;

    /* JADX INFO: renamed from: f */
    public final int f38882f;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Parcelable.Creator<SchemeData>() { // from class: androidx.media3.common.DrmInitData.SchemeData.1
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
        private int f38883b;

        /* JADX INFO: renamed from: c */
        public final UUID f38884c;

        /* JADX INFO: renamed from: d */
        public final String f38885d;

        /* JADX INFO: renamed from: f */
        public final String f38886f;

        /* JADX INFO: renamed from: g */
        public final byte[] f38887g;

        SchemeData(Parcel parcel) {
            this.f38884c = new UUID(parcel.readLong(), parcel.readLong());
            this.f38885d = parcel.readString();
            this.f38886f = (String) Util.m32999i(parcel.readString());
            this.f38887g = parcel.createByteArray();
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f38884c = (UUID) Assertions.m32644e(uuid);
            this.f38885d = str;
            this.f38886f = (String) Assertions.m32644e(str2);
            this.f38887g = bArr;
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* JADX INFO: renamed from: a */
        public SchemeData m31822a(byte[] bArr) {
            return new SchemeData(this.f38884c, this.f38885d, this.f38886f, bArr);
        }

        /* JADX INFO: renamed from: c */
        public boolean m31823c() {
            return this.f38887g != null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m31824d(UUID uuid) {
            return C2433C.f38837a.equals(this.f38884c) || uuid.equals(this.f38884c);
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
            return Util.m32981c(this.f38885d, schemeData.f38885d) && Util.m32981c(this.f38886f, schemeData.f38886f) && Util.m32981c(this.f38884c, schemeData.f38884c) && Arrays.equals(this.f38887g, schemeData.f38887g);
        }

        public int hashCode() {
            if (this.f38883b == 0) {
                int iHashCode = this.f38884c.hashCode() * 31;
                String str = this.f38885d;
                this.f38883b = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f38886f.hashCode()) * 31) + Arrays.hashCode(this.f38887g);
            }
            return this.f38883b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f38884c.getMostSignificantBits());
            parcel.writeLong(this.f38884c.getLeastSignificantBits());
            parcel.writeString(this.f38885d);
            parcel.writeString(this.f38886f);
            parcel.writeByteArray(this.f38887g);
        }
    }

    DrmInitData(Parcel parcel) {
        this.f38881d = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) Util.m32999i((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f38879b = schemeDataArr;
        this.f38882f = schemeDataArr.length;
    }

    public DrmInitData(String str, List list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private DrmInitData(String str, boolean z2, SchemeData... schemeDataArr) {
        this.f38881d = str;
        schemeDataArr = z2 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f38879b = schemeDataArr;
        this.f38882f = schemeDataArr.length;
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
    private static boolean m31814b(ArrayList arrayList, int i3, UUID uuid) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (((SchemeData) arrayList.get(i4)).f38884c.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static DrmInitData m31815d(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f38881d;
            for (SchemeData schemeData : drmInitData.f38879b) {
                if (schemeData.m31823c()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f38881d;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f38879b) {
                if (schemeData2.m31823c() && !m31814b(arrayList, size, schemeData2.f38884c)) {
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
        UUID uuid = C2433C.f38837a;
        if (uuid.equals(schemeData.f38884c)) {
            return uuid.equals(schemeData2.f38884c) ? 0 : 1;
        }
        return schemeData.f38884c.compareTo(schemeData2.f38884c);
    }

    /* JADX INFO: renamed from: c */
    public DrmInitData m31817c(String str) {
        return Util.m32981c(this.f38881d, str) ? this : new DrmInitData(str, false, this.f38879b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public SchemeData m31818e(int i3) {
        return this.f38879b[i3];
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
        return Util.m32981c(this.f38881d, drmInitData.f38881d) && Arrays.equals(this.f38879b, drmInitData.f38879b);
    }

    /* JADX INFO: renamed from: f */
    public DrmInitData m31819f(DrmInitData drmInitData) {
        String str;
        String str2 = this.f38881d;
        Assertions.m32646g(str2 == null || (str = drmInitData.f38881d) == null || TextUtils.equals(str2, str));
        String str3 = this.f38881d;
        if (str3 == null) {
            str3 = drmInitData.f38881d;
        }
        return new DrmInitData(str3, (SchemeData[]) Util.m32944K0(this.f38879b, drmInitData.f38879b));
    }

    public int hashCode() {
        if (this.f38880c == 0) {
            String str = this.f38881d;
            this.f38880c = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f38879b);
        }
        return this.f38880c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f38881d);
        parcel.writeTypedArray(this.f38879b, 0);
    }
}
