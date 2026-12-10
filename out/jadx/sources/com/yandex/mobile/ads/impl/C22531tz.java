package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tz */
/* JADX INFO: loaded from: classes13.dex */
public final class C22531tz implements InterfaceC21547ei {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f159032a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final d00 f159033b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<String> f159034c;

    public C22531tz(@NotNull String actionType, @NotNull d00 design, @NotNull ArrayList trackingUrls) {
        Intrinsics.m151744j(actionType, "actionType");
        Intrinsics.m151744j(design, "design");
        Intrinsics.m151744j(trackingUrls, "trackingUrls");
        this.f159032a = actionType;
        this.f159033b = design;
        this.f159034c = trackingUrls;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22723x
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134098a() {
        return this.f159032a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21547ei
    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<String> mo135734b() {
        return this.f159034c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final d00 m141256c() {
        return this.f159033b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22531tz)) {
            return false;
        }
        C22531tz c22531tz = (C22531tz) obj;
        return Intrinsics.m151739e(this.f159032a, c22531tz.f159032a) && Intrinsics.m151739e(this.f159033b, c22531tz.f159033b) && Intrinsics.m151739e(this.f159034c, c22531tz.f159034c);
    }

    public final int hashCode() {
        return this.f159034c.hashCode() + ((this.f159033b.hashCode() + (this.f159032a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DivKitAdtuneAction(actionType=" + this.f159032a + ", design=" + this.f159033b + ", trackingUrls=" + this.f159034c + ")";
    }
}
