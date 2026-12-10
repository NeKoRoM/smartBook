package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class s91 implements ms1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f158270a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ms1 f158271b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ms1 f158272c;

    public s91(@NotNull Context appContext, @NotNull t70 portraitSizeInfo, @NotNull t70 landscapeSizeInfo) {
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(portraitSizeInfo, "portraitSizeInfo");
        Intrinsics.m151744j(landscapeSizeInfo, "landscapeSizeInfo");
        this.f158270a = appContext;
        this.f158271b = portraitSizeInfo;
        this.f158272c = landscapeSizeInfo;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: a */
    public final int mo138964a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return C22853yp.m143307a(context) == n91.f155838c ? this.f158272c.mo138964a(context) : this.f158271b.mo138964a(context);
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ms1.EnumC22089a mo138965a() {
        return C22853yp.m143307a(this.f158270a) == n91.f155838c ? this.f158272c.mo138965a() : this.f158271b.mo138965a();
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: b */
    public final int mo138966b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return C22853yp.m143307a(context) == n91.f155838c ? this.f158272c.mo138966b(context) : this.f158271b.mo138966b(context);
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: c */
    public final int mo138967c(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return C22853yp.m143307a(context) == n91.f155838c ? this.f158272c.mo138967c(context) : this.f158271b.mo138967c(context);
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: d */
    public final int mo138968d(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return C22853yp.m143307a(context) == n91.f155838c ? this.f158272c.mo138968d(context) : this.f158271b.mo138968d(context);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s91)) {
            return false;
        }
        s91 s91Var = (s91) obj;
        return Intrinsics.m151739e(this.f158270a, s91Var.f158270a) && Intrinsics.m151739e(this.f158271b, s91Var.f158271b) && Intrinsics.m151739e(this.f158272c, s91Var.f158272c);
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    public final int getHeight() {
        return C22853yp.m143307a(this.f158270a) == n91.f155838c ? this.f158272c.getHeight() : this.f158271b.getHeight();
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    public final int getWidth() {
        return C22853yp.m143307a(this.f158270a) == n91.f155838c ? this.f158272c.getWidth() : this.f158271b.getWidth();
    }

    public final int hashCode() {
        return this.f158272c.hashCode() + ((this.f158271b.hashCode() + (this.f158270a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return C22853yp.m143307a(this.f158270a) == n91.f155838c ? this.f158272c.toString() : this.f158271b.toString();
    }
}
