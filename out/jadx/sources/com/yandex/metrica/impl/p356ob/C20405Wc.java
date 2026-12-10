package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wc */
/* JADX INFO: loaded from: classes3.dex */
public class C20405Wc {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C20355Uc f146641a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C20725id f146642b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wc$a */
    /* JADX INFO: loaded from: classes.dex */
    public enum a {
        UNKNOWN("unknown"),
        FOREGROUND("fg"),
        BACKGROUND("bg"),
        VISIBLE("visible");


        /* JADX INFO: renamed from: a */
        private final String f146648a;

        a(String str) {
            this.f146648a = str;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public static a m131560a(@Nullable C19943E.a aVar) {
            a aVar2 = UNKNOWN;
            if (aVar == null) {
                return aVar2;
            }
            int iOrdinal = aVar.ordinal();
            if (iOrdinal != 1) {
                return iOrdinal != 2 ? aVar2 : VISIBLE;
            }
            return BACKGROUND;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public static a m131561a(@Nullable String str) {
            a aVar = UNKNOWN;
            a[] aVarArrValues = values();
            for (int i3 = 0; i3 < 4; i3++) {
                a aVar2 = aVarArrValues[i3];
                if (aVar2.f146648a.equals(str)) {
                    aVar = aVar2;
                }
            }
            return aVar;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public String m131562a() {
            return this.f146648a;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f146648a;
        }
    }

    public C20405Wc(@NonNull C20355Uc c20355Uc, @NonNull C20725id c20725id) {
        this.f146641a = c20355Uc;
        this.f146642b = c20725id;
    }

    public String toString() {
        return "LocationCollectionConfig{arguments=" + this.f146641a + ", preconditions=" + this.f146642b + '}';
    }
}
