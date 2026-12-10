package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class t70 implements ms1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ms1.EnumC22089a f158687a;

    /* JADX INFO: renamed from: b */
    private final int f158688b;

    /* JADX INFO: renamed from: c */
    private final int f158689c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f158690d;

    public t70(int i3, int i4, @NotNull ms1.EnumC22089a sizeType) {
        Intrinsics.m151744j(sizeType, "sizeType");
        this.f158687a = sizeType;
        this.f158688b = (i3 >= 0 || -1 == i3) ? i3 : 0;
        this.f158689c = (i4 >= 0 || -2 == i4) ? i4 : 0;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.US, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4)}, 2));
        Intrinsics.m151743i(str, "format(...)");
        this.f158690d = str;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: a */
    public final int mo138964a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = this.f158689c;
        return -2 == i3 ? w92.m142371b(context) : i3;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ms1.EnumC22089a mo138965a() {
        return this.f158687a;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: b */
    public final int mo138966b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = this.f158689c;
        if (-2 != i3) {
            return w92.m142364a(context, i3);
        }
        int i4 = w92.f160460b;
        Intrinsics.m151744j(context, "context");
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: c */
    public final int mo138967c(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = this.f158688b;
        return -1 == i3 ? w92.m142373c(context) : i3;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    /* JADX INFO: renamed from: d */
    public final int mo138968d(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = this.f158688b;
        if (-1 != i3) {
            return w92.m142364a(context, i3);
        }
        int i4 = w92.f160460b;
        Intrinsics.m151744j(context, "context");
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.m151739e(t70.class, obj.getClass())) {
            return false;
        }
        t70 t70Var = (t70) obj;
        return this.f158688b == t70Var.f158688b && this.f158689c == t70Var.f158689c && this.f158687a == t70Var.f158687a;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    public final int getHeight() {
        return this.f158689c;
    }

    @Override // com.yandex.mobile.ads.impl.ms1
    public final int getWidth() {
        return this.f158688b;
    }

    public final int hashCode() {
        return this.f158687a.hashCode() + C22159o3.m139341a(this.f158690d, ((this.f158688b * 31) + this.f158689c) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return this.f158690d;
    }
}
