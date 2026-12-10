package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.af */
/* JADX INFO: loaded from: classes12.dex */
public final class C4175af implements Parcelable {
    public static final Parcelable.Creator<C4175af> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final b[] f53052a;

    /* JADX INFO: renamed from: com.applovin.impl.af$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4175af createFromParcel(Parcel parcel) {
            return new C4175af(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4175af[] newArray(int i3) {
            return new C4175af[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.af$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b extends Parcelable {
        /* JADX INFO: renamed from: a */
        void mo46064a(C5165ud.b bVar);

        /* JADX INFO: renamed from: a */
        byte[] mo46065a();

        /* JADX INFO: renamed from: b */
        C4318e9 mo46066b();
    }

    C4175af(Parcel parcel) {
        this.f53052a = new b[parcel.readInt()];
        int i3 = 0;
        while (true) {
            b[] bVarArr = this.f53052a;
            if (i3 >= bVarArr.length) {
                return;
            }
            bVarArr[i3] = (b) parcel.readParcelable(b.class.getClassLoader());
            i3++;
        }
    }

    public C4175af(List list) {
        this.f53052a = (b[]) list.toArray(new b[0]);
    }

    public C4175af(b... bVarArr) {
        this.f53052a = bVarArr;
    }

    /* JADX INFO: renamed from: a */
    public b m46058a(int i3) {
        return this.f53052a[i3];
    }

    /* JADX INFO: renamed from: a */
    public C4175af m46059a(C4175af c4175af) {
        return c4175af == null ? this : m46060a(c4175af.f53052a);
    }

    /* JADX INFO: renamed from: a */
    public C4175af m46060a(b... bVarArr) {
        return bVarArr.length == 0 ? this : new C4175af((b[]) AbstractC5288xp.m53954a((Object[]) this.f53052a, (Object[]) bVarArr));
    }

    /* JADX INFO: renamed from: c */
    public int m46061c() {
        return this.f53052a.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4175af.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f53052a, ((C4175af) obj).f53052a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f53052a);
    }

    public String toString() {
        return "entries=" + Arrays.toString(this.f53052a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f53052a.length);
        for (b bVar : this.f53052a) {
            parcel.writeParcelable(bVar, 0);
        }
    }
}
