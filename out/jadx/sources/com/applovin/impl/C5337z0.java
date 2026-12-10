package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.applovin.impl.z0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5337z0 implements C4175af.b {
    public static final Parcelable.Creator<C5337z0> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f60743a;

    /* JADX INFO: renamed from: b */
    public final String f60744b;

    /* JADX INFO: renamed from: com.applovin.impl.z0$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5337z0 createFromParcel(Parcel parcel) {
            return new C5337z0(parcel.readInt(), (String) AbstractC4198b1.m46363a((Object) parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5337z0[] newArray(int i3) {
            return new C5337z0[i3];
        }
    }

    public C5337z0(int i3, String str) {
        this.f60743a = i3;
        this.f60744b = str;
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

    public String toString() {
        return "Ait(controlCode=" + this.f60743a + ",url=" + this.f60744b + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60744b);
        parcel.writeInt(this.f60743a);
    }
}
