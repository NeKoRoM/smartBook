package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ac */
/* JADX INFO: loaded from: classes14.dex */
public class C20505ac {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final a f146998a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f146999b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Boolean f147000c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ac$a */
    /* JADX INFO: loaded from: classes9.dex */
    public enum a {
        GOOGLE,
        HMS,
        YANDEX
    }

    public C20505ac(@NonNull a aVar, @Nullable String str, @Nullable Boolean bool) {
        this.f146998a = aVar;
        this.f146999b = str;
        this.f147000c = bool;
    }

    public String toString() {
        return "AdTrackingInfo{provider=" + this.f146998a + ", advId='" + this.f146999b + "', limitedAdTracking=" + this.f147000c + '}';
    }
}
