package com.kursx.smartbook.shared;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class EncrDataImplKt$isPurchased$1 implements Function1<PurchasesChecker, Boolean> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ EncrDataImpl f117305b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Product f117306c;

    public EncrDataImplKt$isPurchased$1(EncrDataImpl encrDataImpl, Product product) {
        this.f117305b = encrDataImpl;
        this.f117306c = product;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(PurchasesChecker purchasesChecker) {
        Intrinsics.m151744j(purchasesChecker, "<this>");
        return Boolean.valueOf(this.f117305b.getPreferences().m119168p(this.f117306c.mo108387e(), false));
    }
}
