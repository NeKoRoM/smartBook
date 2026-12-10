package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em */
/* JADX INFO: loaded from: classes10.dex */
public class C20626em implements Parcelable {
    public static final Parcelable.Creator<C20626em> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    @NonNull
    public final b f147332a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f147333b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements Parcelable.Creator<C20626em> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20626em createFromParcel(Parcel parcel) {
            return new C20626em(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C20626em[] newArray(int i3) {
            return new C20626em[i3];
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em$b */
    /* JADX INFO: loaded from: classes5.dex */
    public enum b {
        EQUALS(0),
        CONTAINS(1),
        MATCHES(2),
        DOES_NOT_MATCH(3);


        /* JADX INFO: renamed from: a */
        public final int f147339a;

        b(int i3) {
            this.f147339a = i3;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public static b m132042a(int i3) {
            b[] bVarArrValues = values();
            for (int i4 = 0; i4 < 4; i4++) {
                b bVar = bVarArrValues[i4];
                if (bVar.f147339a == i3) {
                    return bVar;
                }
            }
            return EQUALS;
        }
    }

    protected C20626em(Parcel parcel) {
        this.f147332a = b.m132042a(parcel.readInt());
        this.f147333b = (String) C21166ym.m133468a(parcel.readString(), "");
    }

    public C20626em(@NonNull b bVar, @NonNull String str) {
        this.f147332a = bVar;
        this.f147333b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20626em.class != obj.getClass()) {
            return false;
        }
        C20626em c20626em = (C20626em) obj;
        if (this.f147332a != c20626em.f147332a) {
            return false;
        }
        return this.f147333b.equals(c20626em.f147333b);
    }

    public int hashCode() {
        return (this.f147332a.hashCode() * 31) + this.f147333b.hashCode();
    }

    public String toString() {
        return "UiParsingFilter{type=" + this.f147332a + ", value='" + this.f147333b + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f147332a.f147339a);
        parcel.writeString(this.f147333b);
    }
}
