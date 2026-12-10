package com.kursx.smartbook.shared;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Product;", "", "c", "(Lcom/kursx/smartbook/shared/Product;)Z", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ProductKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m108391a(Product product) {
        Intrinsics.m151744j(product, "<this>");
        return product == Product.SUBSCRIPTION;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m108392b(Product product) {
        Intrinsics.m151744j(product, "<this>");
        return m108393c(product) || m108391a(product) || product == Product.HALF_YEAR_SUBSCRIPTION;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m108393c(Product product) {
        Intrinsics.m151744j(product, "<this>");
        return product == Product.YEAR_SUBSCRIPTION || product == Product.YEAR_SUBSCRIPTION_1;
    }
}
