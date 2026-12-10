package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bm */
/* JADX INFO: loaded from: classes12.dex */
public class C20543bm implements Parcelable {
    public static final Parcelable.Creator<C20543bm> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f147106a;

    /* JADX INFO: renamed from: b */
    public final int f147107b;

    /* JADX INFO: renamed from: c */
    public final int f147108c;

    /* JADX INFO: renamed from: d */
    public final long f147109d;

    /* JADX INFO: renamed from: e */
    public final boolean f147110e;

    /* JADX INFO: renamed from: f */
    public final boolean f147111f;

    /* JADX INFO: renamed from: g */
    public final boolean f147112g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final List<C20626em> f147113h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bm$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements Parcelable.Creator<C20543bm> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20543bm createFromParcel(Parcel parcel) {
            return new C20543bm(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C20543bm[] newArray(int i3) {
            return new C20543bm[i3];
        }
    }

    public C20543bm(int i3, int i4, int i5, long j3, boolean z2, boolean z3, boolean z4, @NonNull List<C20626em> list) {
        this.f147106a = i3;
        this.f147107b = i4;
        this.f147108c = i5;
        this.f147109d = j3;
        this.f147110e = z2;
        this.f147111f = z3;
        this.f147112g = z4;
        this.f147113h = list;
    }

    protected C20543bm(Parcel parcel) {
        this.f147106a = parcel.readInt();
        this.f147107b = parcel.readInt();
        this.f147108c = parcel.readInt();
        this.f147109d = parcel.readLong();
        this.f147110e = parcel.readByte() != 0;
        this.f147111f = parcel.readByte() != 0;
        this.f147112g = parcel.readByte() != 0;
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, C20626em.class.getClassLoader());
        this.f147113h = arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20543bm.class != obj.getClass()) {
            return false;
        }
        C20543bm c20543bm = (C20543bm) obj;
        if (this.f147106a == c20543bm.f147106a && this.f147107b == c20543bm.f147107b && this.f147108c == c20543bm.f147108c && this.f147109d == c20543bm.f147109d && this.f147110e == c20543bm.f147110e && this.f147111f == c20543bm.f147111f && this.f147112g == c20543bm.f147112g) {
            return this.f147113h.equals(c20543bm.f147113h);
        }
        return false;
    }

    public int hashCode() {
        int i3 = ((((this.f147106a * 31) + this.f147107b) * 31) + this.f147108c) * 31;
        long j3 = this.f147109d;
        return ((((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f147110e ? 1 : 0)) * 31) + (this.f147111f ? 1 : 0)) * 31) + (this.f147112g ? 1 : 0)) * 31) + this.f147113h.hashCode();
    }

    public String toString() {
        return "UiParsingConfig{tooLongTextBound=" + this.f147106a + ", truncatedTextBound=" + this.f147107b + ", maxVisitedChildrenInLevel=" + this.f147108c + ", afterCreateTimeout=" + this.f147109d + ", relativeTextSizeCalculation=" + this.f147110e + ", errorReporting=" + this.f147111f + ", parsingAllowedByDefault=" + this.f147112g + ", filters=" + this.f147113h + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f147106a);
        parcel.writeInt(this.f147107b);
        parcel.writeInt(this.f147108c);
        parcel.writeLong(this.f147109d);
        parcel.writeByte(this.f147110e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f147111f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f147112g ? (byte) 1 : (byte) 0);
        parcel.writeList(this.f147113h);
    }
}
