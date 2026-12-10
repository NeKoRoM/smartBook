package com.monetization.ads.exo.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.ar0;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.oo0;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new C17613a();

    /* JADX INFO: renamed from: b */
    public final int f127513b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f127514c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f127515d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final String f127516e;

    /* JADX INFO: renamed from: f */
    public final boolean f127517f;

    /* JADX INFO: renamed from: g */
    public final int f127518g;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.icy.IcyHeaders$a */
    final class C17613a implements Parcelable.Creator<IcyHeaders> {
        C17613a() {
        }

        @Override // android.os.Parcelable.Creator
        public final IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final IcyHeaders[] newArray(int i3) {
            return new IcyHeaders[i3];
        }
    }

    public IcyHeaders(int i3, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z2, int i4) {
        C21988le.m138531a(i4 == -1 || i4 > 0);
        this.f127513b = i3;
        this.f127514c = str;
        this.f127515d = str2;
        this.f127516e = str3;
        this.f127517f = z2;
        this.f127518g = i4;
    }

    IcyHeaders(Parcel parcel) {
        this.f127513b = parcel.readInt();
        this.f127514c = parcel.readString();
        this.f127515d = parcel.readString();
        this.f127516e = parcel.readString();
        this.f127517f = u12.m141300a(parcel);
        this.f127518g = parcel.readInt();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static IcyHeaders m116261a(Map<String, List<String>> map) {
        boolean z2;
        int i3;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i4;
        int i5;
        List<String> list = map.get("icy-br");
        boolean z3 = true;
        int i6 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i5 = Integer.parseInt(str4) * 1000;
                if (i5 > 0) {
                    i3 = i5;
                    z2 = true;
                } else {
                    try {
                        oo0.m139506d("IcyHeaders", "Invalid bitrate: " + str4);
                        z2 = false;
                        i3 = -1;
                    } catch (NumberFormatException unused) {
                        ar0.m134080a("Invalid bitrate header: ", str4, "IcyHeaders");
                        i3 = i5;
                        z2 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i5 = -1;
            }
        } else {
            z2 = false;
            i3 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z2 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z2 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z2 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z2 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i7 = Integer.parseInt(str5);
                if (i7 > 0) {
                    i4 = i7;
                } else {
                    try {
                        oo0.m139506d("IcyHeaders", "Invalid metadata interval: " + str5);
                        z3 = z2;
                        i4 = -1;
                    } catch (NumberFormatException unused3) {
                        i6 = i7;
                        ar0.m134080a("Invalid metadata interval: ", str5, "IcyHeaders");
                        z3 = z2;
                        i4 = i6;
                    }
                }
            } catch (NumberFormatException unused4) {
            }
        } else {
            z3 = z2;
            i4 = -1;
        }
        if (z3) {
            return new IcyHeaders(i3, str, str2, str3, zEquals, i4);
        }
        return null;
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ k80 mo116247a() {
        return AbstractC17608b.m116258a(this);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public final void mo116248a(ur0.C22579a c22579a) {
        String str = this.f127515d;
        if (str != null) {
            c22579a.m141751h(str);
        }
        String str2 = this.f127514c;
        if (str2 != null) {
            c22579a.m141749g(str2);
        }
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: b */
    public /* synthetic */ byte[] mo116249b() {
        return AbstractC17608b.m116260c(this);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.f127513b == icyHeaders.f127513b && u12.m141302a(this.f127514c, icyHeaders.f127514c) && u12.m141302a(this.f127515d, icyHeaders.f127515d) && u12.m141302a(this.f127516e, icyHeaders.f127516e) && this.f127517f == icyHeaders.f127517f && this.f127518g == icyHeaders.f127518g;
    }

    public final int hashCode() {
        int i3 = (this.f127513b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f127514c;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f127515d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f127516e;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f127517f ? 1 : 0)) * 31) + this.f127518g;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f127515d + "\", genre=\"" + this.f127514c + "\", bitrate=" + this.f127513b + ", metadataInterval=" + this.f127518g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f127513b);
        parcel.writeString(this.f127514c);
        parcel.writeString(this.f127515d);
        parcel.writeString(this.f127516e);
        boolean z2 = this.f127517f;
        int i4 = u12.f159069a;
        parcel.writeInt(z2 ? 1 : 0);
        parcel.writeInt(this.f127518g);
    }
}
