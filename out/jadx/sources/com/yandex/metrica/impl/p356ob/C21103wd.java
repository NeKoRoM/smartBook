package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.location.LocationManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wd */
/* JADX INFO: loaded from: classes6.dex */
public class C21103wd {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final LocationManager f149134a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20524b3 f149135b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C21164yk f149136c = C20219P0.m130902i().m130926w();

    public C21103wd(@NonNull Context context) {
        this.f149134a = (LocationManager) context.getSystemService("location");
        this.f149135b = C20524b3.m131844a(context);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public LocationManager m133325a() {
        return this.f149134a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C21164yk m133326b() {
        return this.f149136c;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20524b3 m133327c() {
        return this.f149135b;
    }
}
