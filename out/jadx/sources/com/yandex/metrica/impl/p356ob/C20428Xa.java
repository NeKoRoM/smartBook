package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xa */
/* JADX INFO: loaded from: classes4.dex */
public class C20428Xa implements Parcelable {
    public static final Parcelable.Creator<C20428Xa> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    @Nullable
    public final C20403Wa f146739a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final C20403Wa f146740b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final C20403Wa f146741c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xa$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements Parcelable.Creator<C20428Xa> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20428Xa createFromParcel(Parcel parcel) {
            return new C20428Xa(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C20428Xa[] newArray(int i3) {
            return new C20428Xa[i3];
        }
    }

    public C20428Xa() {
        this(null, null, null);
    }

    protected C20428Xa(Parcel parcel) {
        this.f146739a = (C20403Wa) parcel.readParcelable(C20403Wa.class.getClassLoader());
        this.f146740b = (C20403Wa) parcel.readParcelable(C20403Wa.class.getClassLoader());
        this.f146741c = (C20403Wa) parcel.readParcelable(C20403Wa.class.getClassLoader());
    }

    public C20428Xa(@Nullable C20403Wa c20403Wa, @Nullable C20403Wa c20403Wa2, @Nullable C20403Wa c20403Wa3) {
        this.f146739a = c20403Wa;
        this.f146740b = c20403Wa2;
        this.f146741c = c20403Wa3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "DiagnosticsConfigsHolder{activationConfig=" + this.f146739a + ", clidsInfoConfig=" + this.f146740b + ", preloadInfoConfig=" + this.f146741c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f146739a, i3);
        parcel.writeParcelable(this.f146740b, i3);
        parcel.writeParcelable(this.f146741c, i3);
    }
}
