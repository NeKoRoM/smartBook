package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new Parcelable.Creator<IcyHeaders>() { // from class: com.google.android.exoplayer2.metadata.icy.IcyHeaders.1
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
    public final int f76583b;

    /* JADX INFO: renamed from: c */
    public final String f76584c;

    /* JADX INFO: renamed from: d */
    public final String f76585d;

    /* JADX INFO: renamed from: f */
    public final String f76586f;

    /* JADX INFO: renamed from: g */
    public final boolean f76587g;

    /* JADX INFO: renamed from: h */
    public final int f76588h;

    public IcyHeaders(int i3, String str, String str2, String str3, boolean z2, int i4) {
        Assertions.m73582a(i4 == -1 || i4 > 0);
        this.f76583b = i3;
        this.f76584c = str;
        this.f76585d = str2;
        this.f76586f = str3;
        this.f76587g = z2;
        this.f76588h = i4;
    }

    IcyHeaders(Parcel parcel) {
        this.f76583b = parcel.readInt();
        this.f76584c = parcel.readString();
        this.f76585d = parcel.readString();
        this.f76586f = parcel.readString();
        this.f76587g = Util.m73980L0(parcel);
        this.f76588h = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public static IcyHeaders m70302a(Map map) {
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
                        Log.m73742i("IcyHeaders", "Invalid bitrate: " + str4);
                        z2 = false;
                        i4 = -1;
                    } catch (NumberFormatException unused) {
                        Log.m73742i("IcyHeaders", "Invalid bitrate header: " + str4);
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
                        Log.m73742i("IcyHeaders", "Invalid metadata interval: " + str5);
                        z3 = z2;
                    } catch (NumberFormatException unused3) {
                        i5 = i6;
                        Log.m73742i("IcyHeaders", "Invalid metadata interval: " + str5);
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
        return this.f76583b == icyHeaders.f76583b && Util.m74015c(this.f76584c, icyHeaders.f76584c) && Util.m74015c(this.f76585d, icyHeaders.f76585d) && Util.m74015c(this.f76586f, icyHeaders.f76586f) && this.f76587g == icyHeaders.f76587g && this.f76588h == icyHeaders.f76588h;
    }

    public int hashCode() {
        int i3 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76583b) * 31;
        String str = this.f76584c;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76585d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76586f;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f76587g ? 1 : 0)) * 31) + this.f76588h;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public void mo69028p(MediaMetadata.Builder builder) {
        String str = this.f76585d;
        if (str != null) {
            builder.m67813k0(str);
        }
        String str2 = this.f76584c;
        if (str2 != null) {
            builder.m67802Z(str2);
        }
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f76585d + "\", genre=\"" + this.f76584c + "\", bitrate=" + this.f76583b + ", metadataInterval=" + this.f76588h;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo69029u() {
        return AbstractC9953a.m70285a(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo69030v() {
        return AbstractC9953a.m70286b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f76583b);
        parcel.writeString(this.f76584c);
        parcel.writeString(this.f76585d);
        parcel.writeString(this.f76586f);
        Util.m74035i1(parcel, this.f76587g);
        parcel.writeInt(this.f76588h);
    }
}
