package com.yandex.metrica.impl.p356ob;

import android.location.LocationManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kd */
/* JADX INFO: loaded from: classes8.dex */
public class C20779kd {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C21183zc f147876a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final LocationManager f147877b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final C20355Uc f147878c;

    @VisibleForTesting
    C20779kd(@NonNull C21183zc c21183zc, @NonNull C20262Qi c20262Qi, @Nullable C20355Uc c20355Uc, @Nullable LocationManager locationManager, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc) {
        this.f147876a = c21183zc;
        this.f147878c = c20355Uc;
        this.f147877b = locationManager;
    }

    /* JADX INFO: renamed from: a */
    public static C20779kd m132454a(@NonNull C21076vd c21076vd, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc, @Nullable LocationManager locationManager) {
        return new C20779kd(c21076vd.f148965a, c21076vd.f148966b, c21076vd.f148967c, locationManager, c19857Ad, c21156yc);
    }
}
