package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wa */
/* JADX INFO: loaded from: classes13.dex */
public class C20403Wa implements Parcelable {
    public static final Parcelable.Creator<C20403Wa> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final long f146639a;

    /* JADX INFO: renamed from: b */
    public final int f146640b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wa$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Parcelable.Creator<C20403Wa> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20403Wa createFromParcel(Parcel parcel) {
            return new C20403Wa(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C20403Wa[] newArray(int i3) {
            return new C20403Wa[i3];
        }
    }

    public C20403Wa(long j3, int i3) {
        this.f146639a = j3;
        this.f146640b = i3;
    }

    protected C20403Wa(Parcel parcel) {
        this.f146639a = parcel.readLong();
        this.f146640b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "DiagnosticsConfig{expirationTimestampSeconds=" + this.f146639a + ", intervalSeconds=" + this.f146640b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f146639a);
        parcel.writeInt(this.f146640b);
    }
}
