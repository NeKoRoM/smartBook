package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.location.LocationManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F */
/* JADX INFO: loaded from: classes2.dex */
public class C19968F {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final LocationManager f145117a;

    public C19968F(@NonNull Context context) {
        this((LocationManager) context.getSystemService("location"));
    }

    @VisibleForTesting
    C19968F(@Nullable LocationManager locationManager) {
        this.f145117a = locationManager;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public List<String> m130227a() {
        List<String> providers;
        LocationManager locationManager = this.f145117a;
        List<String> listEmptyList = Collections.emptyList();
        if (locationManager != null) {
            try {
                providers = locationManager.getProviders(true);
            } catch (Throwable unused) {
                providers = null;
            }
        } else {
            providers = null;
        }
        return providers == null ? listEmptyList : providers;
    }
}
