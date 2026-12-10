package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Il */
/* JADX INFO: loaded from: classes4.dex */
public class C20065Il implements Parcelable {
    public static final Parcelable.Creator<C20065Il> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final boolean f145406a;

    /* JADX INFO: renamed from: b */
    public final boolean f145407b;

    /* JADX INFO: renamed from: c */
    public final boolean f145408c;

    /* JADX INFO: renamed from: d */
    public final boolean f145409d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final C20543bm f145410e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final C20115Kl f145411f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final C20115Kl f145412g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final C20115Kl f145413h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Il$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Parcelable.Creator<C20065Il> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20065Il createFromParcel(Parcel parcel) {
            return new C20065Il(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C20065Il[] newArray(int i3) {
            return new C20065Il[i3];
        }
    }

    protected C20065Il(Parcel parcel) {
        this.f145406a = parcel.readByte() != 0;
        this.f145407b = parcel.readByte() != 0;
        this.f145408c = parcel.readByte() != 0;
        this.f145409d = parcel.readByte() != 0;
        this.f145410e = (C20543bm) parcel.readParcelable(C20543bm.class.getClassLoader());
        this.f145411f = (C20115Kl) parcel.readParcelable(C20115Kl.class.getClassLoader());
        this.f145412g = (C20115Kl) parcel.readParcelable(C20115Kl.class.getClassLoader());
        this.f145413h = (C20115Kl) parcel.readParcelable(C20115Kl.class.getClassLoader());
    }

    public C20065Il(@NonNull C20262Qi c20262Qi) {
        this(c20262Qi.m131054f().f148676k, c20262Qi.m131054f().f148678m, c20262Qi.m131054f().f148677l, c20262Qi.m131054f().f148679n, c20262Qi.m131045T(), c20262Qi.m131044S(), c20262Qi.m131043R(), c20262Qi.m131046U());
    }

    public C20065Il(boolean z2, boolean z3, boolean z4, boolean z5, @Nullable C20543bm c20543bm, @Nullable C20115Kl c20115Kl, @Nullable C20115Kl c20115Kl2, @Nullable C20115Kl c20115Kl3) {
        this.f145406a = z2;
        this.f145407b = z3;
        this.f145408c = z4;
        this.f145409d = z5;
        this.f145410e = c20543bm;
        this.f145411f = c20115Kl;
        this.f145412g = c20115Kl2;
        this.f145413h = c20115Kl3;
    }

    /* JADX INFO: renamed from: a */
    public boolean m130543a() {
        return (this.f145410e == null || this.f145411f == null || this.f145412g == null || this.f145413h == null) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20065Il.class != obj.getClass()) {
            return false;
        }
        C20065Il c20065Il = (C20065Il) obj;
        if (this.f145406a != c20065Il.f145406a || this.f145407b != c20065Il.f145407b || this.f145408c != c20065Il.f145408c || this.f145409d != c20065Il.f145409d) {
            return false;
        }
        C20543bm c20543bm = this.f145410e;
        if (c20543bm == null ? c20065Il.f145410e != null : !c20543bm.equals(c20065Il.f145410e)) {
            return false;
        }
        C20115Kl c20115Kl = this.f145411f;
        if (c20115Kl == null ? c20065Il.f145411f != null : !c20115Kl.equals(c20065Il.f145411f)) {
            return false;
        }
        C20115Kl c20115Kl2 = this.f145412g;
        if (c20115Kl2 == null ? c20065Il.f145412g != null : !c20115Kl2.equals(c20065Il.f145412g)) {
            return false;
        }
        C20115Kl c20115Kl3 = this.f145413h;
        if (c20115Kl3 != null) {
            return c20115Kl3.equals(c20065Il.f145413h);
        }
        return c20065Il.f145413h == null;
    }

    public int hashCode() {
        int i3 = (((((((this.f145406a ? 1 : 0) * 31) + (this.f145407b ? 1 : 0)) * 31) + (this.f145408c ? 1 : 0)) * 31) + (this.f145409d ? 1 : 0)) * 31;
        C20543bm c20543bm = this.f145410e;
        int iHashCode = (i3 + (c20543bm != null ? c20543bm.hashCode() : 0)) * 31;
        C20115Kl c20115Kl = this.f145411f;
        int iHashCode2 = (iHashCode + (c20115Kl != null ? c20115Kl.hashCode() : 0)) * 31;
        C20115Kl c20115Kl2 = this.f145412g;
        int iHashCode3 = (iHashCode2 + (c20115Kl2 != null ? c20115Kl2.hashCode() : 0)) * 31;
        C20115Kl c20115Kl3 = this.f145413h;
        return iHashCode3 + (c20115Kl3 != null ? c20115Kl3.hashCode() : 0);
    }

    public String toString() {
        return "UiAccessConfig{uiParsingEnabled=" + this.f145406a + ", uiEventSendingEnabled=" + this.f145407b + ", uiCollectingForBridgeEnabled=" + this.f145408c + ", uiRawEventSendingEnabled=" + this.f145409d + ", uiParsingConfig=" + this.f145410e + ", uiEventSendingConfig=" + this.f145411f + ", uiCollectingForBridgeConfig=" + this.f145412g + ", uiRawEventSendingConfig=" + this.f145413h + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f145406a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145407b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145408c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145409d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f145410e, i3);
        parcel.writeParcelable(this.f145411f, i3);
        parcel.writeParcelable(this.f145412g, i3);
        parcel.writeParcelable(this.f145413h, i3);
    }
}
