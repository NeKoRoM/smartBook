package com.kursx.smartbook.sharing;

import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinMediationProvider;
import com.kursx.smartbook.shared.Product;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\n\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/sharing/SharingItem;", "", "Lcom/kursx/smartbook/shared/Product;", AppLovinEventTypes.USER_VIEWED_PRODUCT, "", "nameRes", "imageRes", AppLovinMediationProvider.MAX, "<init>", "(Lcom/kursx/smartbook/shared/Product;III)V", "a", "Lcom/kursx/smartbook/shared/Product;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/Product;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "()I", "sharing_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SharingItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Product product;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int nameRes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int imageRes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int max;

    public SharingItem(Product product, int i3, int i4, int i5) {
        Intrinsics.m151744j(product, "product");
        this.product = product;
        this.nameRes = i3;
        this.imageRes = i4;
        this.max = i5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getImageRes() {
        return this.imageRes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getNameRes() {
        return this.nameRes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }
}
