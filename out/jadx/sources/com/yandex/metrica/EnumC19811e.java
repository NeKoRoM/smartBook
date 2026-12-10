package com.yandex.metrica;

/* JADX INFO: renamed from: com.yandex.metrica.e */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public enum EnumC19811e {
    PHONE("phone"),
    TABLET("tablet"),
    TV("tv");


    /* JADX INFO: renamed from: b */
    private final String f144702b;

    EnumC19811e(String str) {
        this.f144702b = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC19811e m129978a(String str) {
        EnumC19811e[] enumC19811eArrValues = values();
        for (int i3 = 0; i3 < 3; i3++) {
            EnumC19811e enumC19811e = enumC19811eArrValues[i3];
            if (enumC19811e.f144702b.equals(str)) {
                return enumC19811e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public String m129979b() {
        return this.f144702b;
    }
}
