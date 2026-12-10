package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new Parcelable.Creator<IcyHeaders>() { // from class: androidx.media3.extractor.metadata.icy.IcyHeaders.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int i3) {
            return new IcyHeaders[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f44303b;

    /* JADX INFO: renamed from: c */
    public final String f44304c;

    /* JADX INFO: renamed from: d */
    public final String f44305d;

    /* JADX INFO: renamed from: f */
    public final String f44306f;

    /* JADX INFO: renamed from: g */
    public final boolean f44307g;

    /* JADX INFO: renamed from: h */
    public final int f44308h;

    public IcyHeaders(int i3, String str, String str2, String str3, boolean z2, int i4) {
        Assertions.m32640a(i4 == -1 || i4 > 0);
        this.f44303b = i3;
        this.f44304c = str;
        this.f44305d = str2;
        this.f44306f = str3;
        this.f44307g = z2;
        this.f44308h = i4;
    }

    IcyHeaders(Parcel parcel) {
        this.f44303b = parcel.readInt();
        this.f44304c = parcel.readString();
        this.f44305d = parcel.readString();
        this.f44306f = parcel.readString();
        this.f44307g = Util.m32954P0(parcel);
        this.f44308h = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public static IcyHeaders m37482a(Map map) {
        boolean z2;
        int i3;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i4;
        List list = (List) map.get("icy-br");
        boolean z3 = true;
        int i5 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i4 = Integer.parseInt(str4) * 1000;
                if (i4 > 0) {
                    z2 = true;
                } else {
                    try {
                        Log.m32767i("IcyHeaders", "Invalid bitrate: " + str4);
                        z2 = false;
                        i4 = -1;
                    } catch (NumberFormatException unused) {
                        Log.m32767i("IcyHeaders", "Invalid bitrate header: " + str4);
                        i3 = i4;
                        z2 = false;
                    }
                }
                i3 = i4;
            } catch (NumberFormatException unused2) {
                i4 = -1;
            }
        } else {
            z2 = false;
            i3 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        if (list2 != null) {
            str = (String) list2.get(0);
            z2 = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z2 = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z2 = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z2 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i6 = Integer.parseInt(str5);
                if (i6 > 0) {
                    i5 = i6;
                } else {
                    try {
                        Log.m32767i("IcyHeaders", "Invalid metadata interval: " + str5);
                        z3 = z2;
                    } catch (NumberFormatException unused3) {
                        i5 = i6;
                        Log.m32767i("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z2 = z3;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z2) {
            return new IcyHeaders(i3, str, str2, str3, zEquals, i5);
        }
        return null;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public void mo32110K1(MediaMetadata.Builder builder) {
        String str = this.f44305d;
        if (str != null) {
            builder.m32095k0(str);
        }
        String str2 = this.f44304c;
        if (str2 != null) {
            builder.m32084Z(str2);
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
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.f44303b == icyHeaders.f44303b && Util.m32981c(this.f44304c, icyHeaders.f44304c) && Util.m32981c(this.f44305d, icyHeaders.f44305d) && Util.m32981c(this.f44306f, icyHeaders.f44306f) && this.f44307g == icyHeaders.f44307g && this.f44308h == icyHeaders.f44308h;
    }

    public int hashCode() {
        int i3 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f44303b) * 31;
        String str = this.f44304c;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44305d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44306f;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f44307g ? 1 : 0)) * 31) + this.f44308h;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f44305d + "\", genre=\"" + this.f44304c + "\", bitrate=" + this.f44303b + ", metadataInterval=" + this.f44308h;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo32111u() {
        return AbstractC2541x.m33060a(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo32112v() {
        return AbstractC2541x.m33061b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f44303b);
        parcel.writeString(this.f44304c);
        parcel.writeString(this.f44305d);
        parcel.writeString(this.f44306f);
        Util.m33019o1(parcel, this.f44307g);
        parcel.writeInt(this.f44308h);
    }
}
