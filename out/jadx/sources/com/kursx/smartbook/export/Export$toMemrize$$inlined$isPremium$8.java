package com.kursx.smartbook.export;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Export$toMemrize$$inlined$isPremium$8 implements Function1<PurchasesChecker, Boolean> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Profile f109193b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Product f109194c;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(PurchasesChecker purchasesChecker) {
        String purchases;
        List listO0;
        Intrinsics.m151744j(purchasesChecker, "<this>");
        UserDto userDto = (UserDto) this.f109193b.getUser().getValue();
        return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(this.f109194c.mo108386d()));
    }
}
