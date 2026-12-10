package com.kursx.smartbook.shared;

import com.kursx.smartbook.common.UserDto;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class ProfileKt$isPurchased$1 implements Function1<PurchasesChecker, Boolean> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Profile f117397b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Product f117398c;

    public ProfileKt$isPurchased$1(Profile profile, Product product) {
        this.f117397b = profile;
        this.f117398c = product;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(PurchasesChecker purchasesChecker) {
        String purchases;
        List listO0;
        Intrinsics.m151744j(purchasesChecker, "<this>");
        UserDto userDto = (UserDto) this.f117397b.getUser().getValue();
        return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(this.f117398c.mo108386d()));
    }
}
