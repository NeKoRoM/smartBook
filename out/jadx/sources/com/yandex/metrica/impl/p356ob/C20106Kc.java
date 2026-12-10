package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.gpllibrary.C19814a;
import com.yandex.metrica.gpllibrary.InterfaceC19815b;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kc */
/* JADX INFO: loaded from: classes4.dex */
public class C20106Kc extends AbstractC20806ld<C20081Jc> {

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC19815b f145541f;

    @VisibleForTesting
    C20106Kc(@NonNull Context context, @NonNull Looper looper, @NonNull LocationListener locationListener, @NonNull InterfaceC20672ge interfaceC20672ge, @NonNull InterfaceC19815b interfaceC19815b) {
        super(context, locationListener, interfaceC20672ge, looper);
        this.f145541f = interfaceC19815b;
    }

    @VisibleForTesting
    C20106Kc(@NonNull Context context, @NonNull C20978rn c20978rn, @NonNull LocationListener locationListener, @NonNull InterfaceC20672ge interfaceC20672ge) {
        this(context, c20978rn.m132900b(), locationListener, interfaceC20672ge, m130649a(context, locationListener, c20978rn));
    }

    public C20106Kc(@NonNull Context context, @NonNull C21130xd c21130xd, @NonNull C20978rn c20978rn, @NonNull C20645fe c20645fe) {
        this(context, c21130xd, c20978rn, c20645fe, new C20495a2());
    }

    private C20106Kc(@NonNull Context context, @NonNull C21130xd c21130xd, @NonNull C20978rn c20978rn, @NonNull C20645fe c20645fe, @NonNull C20495a2 c20495a2) {
        this(context, c20978rn, new C20698hd(c21130xd), c20495a2.m131769a(c20645fe));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static InterfaceC19815b m130649a(@NonNull Context context, @NonNull LocationListener locationListener, @NonNull C20978rn c20978rn) {
        if (C19871B2.m130085a("com.google.android.gms.location.LocationRequest")) {
            try {
                return new C19814a(context, locationListener, c20978rn.m132900b(), c20978rn, AbstractC20806ld.f148143e);
            } catch (Throwable unused) {
            }
        }
        return new C19856Ac();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20806ld
    /* JADX INFO: renamed from: a */
    public void mo130104a() {
        try {
            this.f145541f.stopLocationUpdates();
        } catch (Throwable unused) {
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20806ld
    /* JADX INFO: renamed from: a */
    public boolean mo130105a(@NonNull C20081Jc c20081Jc) {
        C20081Jc c20081Jc2 = c20081Jc;
        if (c20081Jc2.f145508b != null && this.f148145b.mo131607a(this.f148144a)) {
            try {
                this.f145541f.startLocationUpdates(c20081Jc2.f145508b.f145317a);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20806ld
    /* JADX INFO: renamed from: b */
    public void mo130106b() {
        if (this.f148145b.mo131607a(this.f148144a)) {
            try {
                this.f145541f.updateLastKnownLocation();
            } catch (Throwable unused) {
            }
        }
    }
}
