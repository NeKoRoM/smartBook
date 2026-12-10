package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.ua */
/* JADX INFO: loaded from: classes4.dex */
public final class C5162ua implements C4175af.b {
    public static final Parcelable.Creator<C5162ua> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f59485a;

    /* JADX INFO: renamed from: b */
    public final String f59486b;

    /* JADX INFO: renamed from: c */
    public final String f59487c;

    /* JADX INFO: renamed from: d */
    public final String f59488d;

    /* JADX INFO: renamed from: f */
    public final boolean f59489f;

    /* JADX INFO: renamed from: g */
    public final int f59490g;

    /* JADX INFO: renamed from: com.applovin.impl.ua$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5162ua createFromParcel(Parcel parcel) {
            return new C5162ua(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5162ua[] newArray(int i3) {
            return new C5162ua[i3];
        }
    }

    public C5162ua(int i3, String str, String str2, String str3, boolean z2, int i4) {
        AbstractC4198b1.m46366a(i4 == -1 || i4 > 0);
        this.f59485a = i3;
        this.f59486b = str;
        this.f59487c = str2;
        this.f59488d = str3;
        this.f59489f = z2;
        this.f59490g = i4;
    }

    C5162ua(Parcel parcel) {
        this.f59485a = parcel.readInt();
        this.f59486b = parcel.readString();
        this.f59487c = parcel.readString();
        this.f59488d = parcel.readString();
        this.f59489f = AbstractC5288xp.m53947a(parcel);
        this.f59490g = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public static C5162ua m52900a(Map map) {
        boolean z2;
        int i3;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i4;
        int i5;
        List list = (List) map.get("icy-br");
        boolean z3 = true;
        int i6 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i5 = Integer.parseInt(str4) * 1000;
                if (i5 > 0) {
                    i3 = i5;
                    z2 = true;
                } else {
                    try {
                        AbstractC4791oc.m50452d("IcyHeaders", "Invalid bitrate: " + str4);
                        z2 = false;
                        i3 = -1;
                    } catch (NumberFormatException unused) {
                        AbstractC4791oc.m50452d("IcyHeaders", "Invalid bitrate header: " + str4);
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
                int i7 = Integer.parseInt(str5);
                if (i7 > 0) {
                    i4 = i7;
                } else {
                    try {
                        AbstractC4791oc.m50452d("IcyHeaders", "Invalid metadata interval: " + str5);
                        z3 = z2;
                        i4 = -1;
                    } catch (NumberFormatException unused3) {
                        i6 = i7;
                        AbstractC4791oc.m50452d("IcyHeaders", "Invalid metadata interval: " + str5);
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
            return new C5162ua(i3, str, str2, str3, zEquals, i4);
        }
        return null;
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
        if (obj == null || C5162ua.class != obj.getClass()) {
            return false;
        }
        C5162ua c5162ua = (C5162ua) obj;
        return this.f59485a == c5162ua.f59485a && AbstractC5288xp.m53949a((Object) this.f59486b, (Object) c5162ua.f59486b) && AbstractC5288xp.m53949a((Object) this.f59487c, (Object) c5162ua.f59487c) && AbstractC5288xp.m53949a((Object) this.f59488d, (Object) c5162ua.f59488d) && this.f59489f == c5162ua.f59489f && this.f59490g == c5162ua.f59490g;
    }

    public int hashCode() {
        int i3 = (this.f59485a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f59486b;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f59487c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f59488d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f59489f ? 1 : 0)) * 31) + this.f59490g;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f59487c + "\", genre=\"" + this.f59486b + "\", bitrate=" + this.f59485a + ", metadataInterval=" + this.f59490g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f59485a);
        parcel.writeString(this.f59486b);
        parcel.writeString(this.f59487c);
        parcel.writeString(this.f59488d);
        AbstractC5288xp.m53940a(parcel, this.f59489f);
        parcel.writeInt(this.f59490g);
    }
}
