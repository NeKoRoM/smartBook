package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g1 */
/* JADX INFO: loaded from: classes10.dex */
public class C20659g1 implements Parcelable {
    public static final Parcelable.Creator<C20659g1> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f147420a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final EnumC20605e1 f147421b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f147422c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g1$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Parcelable.Creator<C20659g1> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20659g1 createFromParcel(Parcel parcel) {
            return new C20659g1(parcel.readString(), EnumC20605e1.m131991a(parcel.readString()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public C20659g1[] newArray(int i3) {
            return new C20659g1[i3];
        }
    }

    public C20659g1(@Nullable String str, @NonNull EnumC20605e1 enumC20605e1, @Nullable String str2) {
        this.f147420a = str;
        this.f147421b = enumC20605e1;
        this.f147422c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20659g1.class != obj.getClass()) {
            return false;
        }
        C20659g1 c20659g1 = (C20659g1) obj;
        String str = this.f147420a;
        if (str == null ? c20659g1.f147420a != null : !str.equals(c20659g1.f147420a)) {
            return false;
        }
        if (this.f147421b != c20659g1.f147421b) {
            return false;
        }
        String str2 = this.f147422c;
        if (str2 != null) {
            return str2.equals(c20659g1.f147422c);
        }
        return c20659g1.f147422c == null;
    }

    public int hashCode() {
        String str = this.f147420a;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f147421b.hashCode()) * 31;
        String str2 = this.f147422c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "IdentifiersResultInternal{mId='" + this.f147420a + "', mStatus=" + this.f147421b + ", mErrorExplanation='" + this.f147422c + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f147420a);
        parcel.writeString(this.f147421b.m131992a());
        parcel.writeString(this.f147422c);
    }
}
