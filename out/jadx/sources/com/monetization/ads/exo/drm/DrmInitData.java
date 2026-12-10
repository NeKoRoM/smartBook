package com.monetization.ads.exo.drm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.C22074mk;
import com.yandex.mobile.ads.impl.C22159o3;
import com.yandex.mobile.ads.impl.u12;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new C17566a();

    /* JADX INFO: renamed from: b */
    private final SchemeData[] f127354b;

    /* JADX INFO: renamed from: c */
    private int f127355c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f127356d;

    /* JADX INFO: renamed from: e */
    public final int f127357e;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new C17565a();

        /* JADX INFO: renamed from: b */
        private int f127358b;

        /* JADX INFO: renamed from: c */
        public final UUID f127359c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public final String f127360d;

        /* JADX INFO: renamed from: e */
        public final String f127361e;

        /* JADX INFO: renamed from: f */
        @Nullable
        public final byte[] f127362f;

        /* JADX INFO: renamed from: com.monetization.ads.exo.drm.DrmInitData$SchemeData$a */
        /* JADX INFO: loaded from: classes2.dex */
        final class C17565a implements Parcelable.Creator<SchemeData> {
            C17565a() {
            }

            @Override // android.os.Parcelable.Creator
            public final SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SchemeData[] newArray(int i3) {
                return new SchemeData[i3];
            }
        }

        SchemeData(Parcel parcel) {
            this.f127359c = new UUID(parcel.readLong(), parcel.readLong());
            this.f127360d = parcel.readString();
            this.f127361e = (String) u12.m141291a(parcel.readString());
            this.f127362f = parcel.createByteArray();
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, @Nullable byte[] bArr) {
            this.f127359c = (UUID) C21988le.m138527a(uuid);
            this.f127360d = str;
            this.f127361e = (String) C21988le.m138527a(str2);
            this.f127362f = bArr;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return u12.m141302a(this.f127360d, schemeData.f127360d) && u12.m141302a(this.f127361e, schemeData.f127361e) && u12.m141302a(this.f127359c, schemeData.f127359c) && Arrays.equals(this.f127362f, schemeData.f127362f);
        }

        public final int hashCode() {
            if (this.f127358b == 0) {
                int iHashCode = this.f127359c.hashCode() * 31;
                String str = this.f127360d;
                this.f127358b = Arrays.hashCode(this.f127362f) + C22159o3.m139341a(this.f127361e, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
            }
            return this.f127358b;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            parcel.writeLong(this.f127359c.getMostSignificantBits());
            parcel.writeLong(this.f127359c.getLeastSignificantBits());
            parcel.writeString(this.f127360d);
            parcel.writeString(this.f127361e);
            parcel.writeByteArray(this.f127362f);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.DrmInitData$a */
    /* JADX INFO: loaded from: classes12.dex */
    final class C17566a implements Parcelable.Creator<DrmInitData> {
        C17566a() {
        }

        @Override // android.os.Parcelable.Creator
        public final DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DrmInitData[] newArray(int i3) {
            return new DrmInitData[i3];
        }
    }

    DrmInitData(Parcel parcel) {
        this.f127356d = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) u12.m141291a((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f127354b = schemeDataArr;
        this.f127357e = schemeDataArr.length;
    }

    private DrmInitData(@Nullable String str, boolean z2, SchemeData... schemeDataArr) {
        this.f127356d = str;
        schemeDataArr = z2 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f127354b = schemeDataArr;
        this.f127357e = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(ArrayList arrayList) {
        this(null, false, (SchemeData[]) arrayList.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this(null, true, schemeDataArr);
    }

    /* JADX INFO: renamed from: a */
    public final SchemeData m116088a(int i3) {
        return this.f127354b[i3];
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public final DrmInitData m116089a(@Nullable String str) {
        return u12.m141302a(this.f127356d, str) ? this : new DrmInitData(str, false, this.f127354b);
    }

    @Override // java.util.Comparator
    public final int compare(SchemeData schemeData, SchemeData schemeData2) {
        SchemeData schemeData3 = schemeData;
        SchemeData schemeData4 = schemeData2;
        UUID uuid = C22074mk.f155557a;
        if (uuid.equals(schemeData3.f127359c)) {
            return uuid.equals(schemeData4.f127359c) ? 0 : 1;
        }
        return schemeData3.f127359c.compareTo(schemeData4.f127359c);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return u12.m141302a(this.f127356d, drmInitData.f127356d) && Arrays.equals(this.f127354b, drmInitData.f127354b);
    }

    public final int hashCode() {
        if (this.f127355c == 0) {
            String str = this.f127356d;
            this.f127355c = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f127354b);
        }
        return this.f127355c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127356d);
        parcel.writeTypedArray(this.f127354b, 0);
    }
}
