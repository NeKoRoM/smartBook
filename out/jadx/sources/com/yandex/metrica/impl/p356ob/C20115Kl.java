package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kl */
/* JADX INFO: loaded from: classes8.dex */
public class C20115Kl implements Parcelable {
    public static final Parcelable.Creator<C20115Kl> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final boolean f145550a;

    /* JADX INFO: renamed from: b */
    public final boolean f145551b;

    /* JADX INFO: renamed from: c */
    public final boolean f145552c;

    /* JADX INFO: renamed from: d */
    public final boolean f145553d;

    /* JADX INFO: renamed from: e */
    public final boolean f145554e;

    /* JADX INFO: renamed from: f */
    public final boolean f145555f;

    /* JADX INFO: renamed from: g */
    public final boolean f145556g;

    /* JADX INFO: renamed from: h */
    public final boolean f145557h;

    /* JADX INFO: renamed from: i */
    public final boolean f145558i;

    /* JADX INFO: renamed from: j */
    public final boolean f145559j;

    /* JADX INFO: renamed from: k */
    public final int f145560k;

    /* JADX INFO: renamed from: l */
    public final int f145561l;

    /* JADX INFO: renamed from: m */
    public final int f145562m;

    /* JADX INFO: renamed from: n */
    public final int f145563n;

    /* JADX INFO: renamed from: o */
    public final int f145564o;

    /* JADX INFO: renamed from: p */
    @NonNull
    public final List<C20626em> f145565p;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kl$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements Parcelable.Creator<C20115Kl> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20115Kl createFromParcel(Parcel parcel) {
            return new C20115Kl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C20115Kl[] newArray(int i3) {
            return new C20115Kl[i3];
        }
    }

    protected C20115Kl(Parcel parcel) {
        this.f145550a = parcel.readByte() != 0;
        this.f145551b = parcel.readByte() != 0;
        this.f145552c = parcel.readByte() != 0;
        this.f145553d = parcel.readByte() != 0;
        this.f145554e = parcel.readByte() != 0;
        this.f145555f = parcel.readByte() != 0;
        this.f145556g = parcel.readByte() != 0;
        this.f145557h = parcel.readByte() != 0;
        this.f145558i = parcel.readByte() != 0;
        this.f145559j = parcel.readByte() != 0;
        this.f145560k = parcel.readInt();
        this.f145561l = parcel.readInt();
        this.f145562m = parcel.readInt();
        this.f145563n = parcel.readInt();
        this.f145564o = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, C20626em.class.getClassLoader());
        this.f145565p = arrayList;
    }

    public C20115Kl(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i3, int i4, int i5, int i6, int i7, @NonNull List<C20626em> list) {
        this.f145550a = z2;
        this.f145551b = z3;
        this.f145552c = z4;
        this.f145553d = z5;
        this.f145554e = z6;
        this.f145555f = z7;
        this.f145556g = z8;
        this.f145557h = z9;
        this.f145558i = z10;
        this.f145559j = z11;
        this.f145560k = i3;
        this.f145561l = i4;
        this.f145562m = i5;
        this.f145563n = i6;
        this.f145564o = i7;
        this.f145565p = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20115Kl.class != obj.getClass()) {
            return false;
        }
        C20115Kl c20115Kl = (C20115Kl) obj;
        if (this.f145550a == c20115Kl.f145550a && this.f145551b == c20115Kl.f145551b && this.f145552c == c20115Kl.f145552c && this.f145553d == c20115Kl.f145553d && this.f145554e == c20115Kl.f145554e && this.f145555f == c20115Kl.f145555f && this.f145556g == c20115Kl.f145556g && this.f145557h == c20115Kl.f145557h && this.f145558i == c20115Kl.f145558i && this.f145559j == c20115Kl.f145559j && this.f145560k == c20115Kl.f145560k && this.f145561l == c20115Kl.f145561l && this.f145562m == c20115Kl.f145562m && this.f145563n == c20115Kl.f145563n && this.f145564o == c20115Kl.f145564o) {
            return this.f145565p.equals(c20115Kl.f145565p);
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((this.f145550a ? 1 : 0) * 31) + (this.f145551b ? 1 : 0)) * 31) + (this.f145552c ? 1 : 0)) * 31) + (this.f145553d ? 1 : 0)) * 31) + (this.f145554e ? 1 : 0)) * 31) + (this.f145555f ? 1 : 0)) * 31) + (this.f145556g ? 1 : 0)) * 31) + (this.f145557h ? 1 : 0)) * 31) + (this.f145558i ? 1 : 0)) * 31) + (this.f145559j ? 1 : 0)) * 31) + this.f145560k) * 31) + this.f145561l) * 31) + this.f145562m) * 31) + this.f145563n) * 31) + this.f145564o) * 31) + this.f145565p.hashCode();
    }

    public String toString() {
        return "UiCollectingConfig{textSizeCollecting=" + this.f145550a + ", relativeTextSizeCollecting=" + this.f145551b + ", textVisibilityCollecting=" + this.f145552c + ", textStyleCollecting=" + this.f145553d + ", infoCollecting=" + this.f145554e + ", nonContentViewCollecting=" + this.f145555f + ", textLengthCollecting=" + this.f145556g + ", viewHierarchical=" + this.f145557h + ", ignoreFiltered=" + this.f145558i + ", webViewUrlsCollecting=" + this.f145559j + ", tooLongTextBound=" + this.f145560k + ", truncatedTextBound=" + this.f145561l + ", maxEntitiesCount=" + this.f145562m + ", maxFullContentLength=" + this.f145563n + ", webViewUrlLimit=" + this.f145564o + ", filters=" + this.f145565p + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f145550a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145551b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145552c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145553d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145554e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145555f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145556g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145557h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145558i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f145559j ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f145560k);
        parcel.writeInt(this.f145561l);
        parcel.writeInt(this.f145562m);
        parcel.writeInt(this.f145563n);
        parcel.writeInt(this.f145564o);
        parcel.writeList(this.f145565p);
    }
}
