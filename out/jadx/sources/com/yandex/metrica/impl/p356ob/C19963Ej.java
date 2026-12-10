package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ej */
/* JADX INFO: loaded from: classes3.dex */
public class C19963Ej {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC19913Cj f145090a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20516an f145091b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20013Gj f145092c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC19938Dj f145093d;

    @VisibleForTesting
    C19963Ej(@NonNull InterfaceC19913Cj interfaceC19913Cj, @NonNull InterfaceC19938Dj interfaceC19938Dj, @NonNull C20516an c20516an, @NonNull C20013Gj c20013Gj) {
        this.f145090a = interfaceC19913Cj;
        this.f145093d = interfaceC19938Dj;
        this.f145091b = c20516an;
        this.f145092c = c20013Gj;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20659g1 m130220a() {
        String strM130379a;
        try {
            this.f145091b.m131796a();
            strM130379a = this.f145092c.m130379a();
            try {
                if (TextUtils.isEmpty(strM130379a)) {
                    strM130379a = this.f145090a.mo130145a();
                    if (!TextUtils.isEmpty(strM130379a) || this.f145093d.mo130111a()) {
                        strM130379a = this.f145092c.m130380a(strM130379a);
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strM130379a = null;
        }
        this.f145091b.m131797b();
        return strM130379a == null ? new C20659g1(null, EnumC20605e1.UNKNOWN, "Uuid must be obtained via async API YandexMetricaInternal#requestStartupIdentifiers(@NonNull Context context, @NonNull IIdentifierCallback callback,@NonNull String... identifiers)") : new C20659g1(strM130379a, EnumC20605e1.OK, null);
    }
}
