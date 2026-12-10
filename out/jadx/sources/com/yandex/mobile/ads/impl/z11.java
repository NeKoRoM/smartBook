package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class z11 implements a51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u21 f161747a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f161748b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ib1 f161749c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private a21 f161750d;

    public /* synthetic */ z11(Context context, nz0 nz0Var, C21976l7 c21976l7) {
        this(context, nz0Var, c21976l7, ib1.f153703g.m137412a(context));
    }

    @JvmOverloads
    public z11(@NotNull Context context, @NotNull nz0 nativeAdAssetsValidator, @NotNull C21976l7 adResponse, @NotNull ib1 phoneStateTracker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdAssetsValidator, "nativeAdAssetsValidator");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(phoneStateTracker, "phoneStateTracker");
        this.f161747a = nativeAdAssetsValidator;
        this.f161748b = adResponse;
        this.f161749c = phoneStateTracker;
    }

    @Override // com.yandex.mobile.ads.impl.a51
    @NotNull
    /* JADX INFO: renamed from: a */
    public final c22 mo133834a(@NotNull Context context, int i3) {
        Intrinsics.m151744j(context, "context");
        Pair<c22.EnumC21385a, String> pairMo137596a = mo137596a(context, i3, !this.f161749c.m137411b(), false);
        c22 c22VarMo137595a = mo137595a(context, (c22.EnumC21385a) pairMo137596a.m150681e(), false, i3);
        c22VarMo137595a.m134692a((String) pairMo137596a.m150682f());
        return c22VarMo137595a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public c22 mo137595a(@NotNull Context context, @NotNull c22.EnumC21385a status, boolean z2, int i3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(status, "status");
        return new c22(status);
    }

    @Override // com.yandex.mobile.ads.impl.a51
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ek1 mo133835a() {
        return this.f161747a.mo139287a();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: a */
    public Pair<c22.EnumC21385a, String> mo137596a(@NotNull Context context, int i3, boolean z2, boolean z3) {
        c22.EnumC21385a enumC21385aM140941b;
        Intrinsics.m151744j(context, "context");
        String strM138434w = this.f161748b.m138434w();
        String strM140940a = null;
        if (z2 && !z3) {
            enumC21385aM140941b = c22.EnumC21385a.f150743d;
        } else if (mo133838b()) {
            enumC21385aM140941b = c22.EnumC21385a.f150752m;
        } else {
            a21 a21Var = this.f161750d;
            View view = a21Var != null ? a21Var.m133697e() : null;
            if (view != null) {
                int i4 = w92.f160460b;
                Intrinsics.m151744j(view, "view");
                if (view.getWidth() < 10 || view.getHeight() < 10) {
                    enumC21385aM140941b = c22.EnumC21385a.f150753n;
                } else {
                    a21 a21Var2 = this.f161750d;
                    View viewM133697e = a21Var2 != null ? a21Var2.m133697e() : null;
                    if (viewM133697e == null || w92.m142372b(viewM133697e) < 1) {
                        enumC21385aM140941b = c22.EnumC21385a.f150754o;
                    } else {
                        a21 a21Var3 = this.f161750d;
                        View viewM133697e2 = a21Var3 != null ? a21Var3.m133697e() : null;
                        if ((viewM133697e2 == null || !w92.m142370a(viewM133697e2, i3)) && !z3) {
                            enumC21385aM140941b = c22.EnumC21385a.f150749j;
                        } else if (Intrinsics.m151739e(EnumC22152ny.DIV_KIT.m139264a(), strM138434w)) {
                            enumC21385aM140941b = c22.EnumC21385a.f150742c;
                        } else {
                            t21 t21VarMo139288a = this.f161747a.mo139288a(z3);
                            strM140940a = t21VarMo139288a.m140940a();
                            enumC21385aM140941b = t21VarMo139288a.m140941b();
                        }
                    }
                }
            } else {
                enumC21385aM140941b = c22.EnumC21385a.f150753n;
            }
        }
        return new Pair<>(enumC21385aM140941b, strM140940a);
    }

    @Override // com.yandex.mobile.ads.impl.a51
    /* JADX INFO: renamed from: a */
    public final void mo133836a(@Nullable a21 a21Var) {
        this.f161747a.mo139289a(a21Var);
        this.f161750d = a21Var;
    }

    @Override // com.yandex.mobile.ads.impl.a51
    @NotNull
    /* JADX INFO: renamed from: b */
    public final c22 mo133837b(@NotNull Context context, int i3) {
        Intrinsics.m151744j(context, "context");
        Pair<c22.EnumC21385a, String> pairMo137596a = mo137596a(context, i3, !this.f161749c.m137411b(), true);
        c22 c22VarMo137595a = mo137595a(context, (c22.EnumC21385a) pairMo137596a.m150681e(), true, i3);
        c22VarMo137595a.m134692a((String) pairMo137596a.m150682f());
        return c22VarMo137595a;
    }

    @Override // com.yandex.mobile.ads.impl.a51
    /* JADX INFO: renamed from: b */
    public final boolean mo133838b() {
        a21 a21Var = this.f161750d;
        View viewM133697e = a21Var != null ? a21Var.m133697e() : null;
        if (viewM133697e != null) {
            return w92.m142375d(viewM133697e);
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.a51
    /* JADX INFO: renamed from: c */
    public final boolean mo133839c() {
        a21 a21Var = this.f161750d;
        View viewM133697e = a21Var != null ? a21Var.m133697e() : null;
        return viewM133697e != null && w92.m142372b(viewM133697e) >= 1;
    }
}
