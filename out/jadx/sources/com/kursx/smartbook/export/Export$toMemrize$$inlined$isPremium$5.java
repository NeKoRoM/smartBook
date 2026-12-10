package com.kursx.smartbook.export;

import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.PurchasesChecker;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Export$toMemrize$$inlined$isPremium$5 implements Function1<PurchasesChecker, Boolean> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ EncrDataImpl f109187b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Product f109188c;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(PurchasesChecker purchasesChecker) {
        Intrinsics.m151744j(purchasesChecker, "<this>");
        return Boolean.valueOf(this.f109187b.getPreferences().m119168p(this.f109188c.mo108387e(), false));
    }
}
