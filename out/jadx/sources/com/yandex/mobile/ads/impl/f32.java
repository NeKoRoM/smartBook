package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.models.p345ad.JavaScriptResource;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class f32 implements k82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152273a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final JavaScriptResource f152274b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f152275c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Map<String, List<String>> f152276d;

    public f32(@NotNull String vendor, @Nullable JavaScriptResource javaScriptResource, @Nullable String str, @NotNull HashMap events) {
        Intrinsics.m151744j(vendor, "vendor");
        Intrinsics.m151744j(events, "events");
        this.f152273a = vendor;
        this.f152274b = javaScriptResource;
        this.f152275c = str;
        this.f152276d = events;
    }

    @Override // com.yandex.mobile.ads.impl.k82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, List<String>> mo136078a() {
        Map<String, List<String>> mapUnmodifiableMap = Collections.unmodifiableMap(this.f152276d);
        Intrinsics.m151743i(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final JavaScriptResource m136079b() {
        return this.f152274b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m136080c() {
        return this.f152275c;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m136081d() {
        return this.f152273a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f32)) {
            return false;
        }
        f32 f32Var = (f32) obj;
        return Intrinsics.m151739e(this.f152273a, f32Var.f152273a) && Intrinsics.m151739e(this.f152274b, f32Var.f152274b) && Intrinsics.m151739e(this.f152275c, f32Var.f152275c) && Intrinsics.m151739e(this.f152276d, f32Var.f152276d);
    }

    public final int hashCode() {
        int iHashCode = this.f152273a.hashCode() * 31;
        JavaScriptResource javaScriptResource = this.f152274b;
        int iHashCode2 = (iHashCode + (javaScriptResource == null ? 0 : javaScriptResource.hashCode())) * 31;
        String str = this.f152275c;
        return this.f152276d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "Verification(vendor=" + this.f152273a + ", javaScriptResource=" + this.f152274b + ", parameters=" + this.f152275c + ", events=" + this.f152276d + ")";
    }
}
