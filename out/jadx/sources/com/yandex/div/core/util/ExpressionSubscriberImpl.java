package com.yandex.div.core.util;

import com.android.billingclient.api.BillingClient;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.Disposable;
import com.yandex.div.internal.core.AbstractC19027a;
import com.yandex.div.internal.core.ExpressionSubscriber;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/util/ExpressionSubscriberImpl;", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "<init>", "()V", "", "Lcom/yandex/div/core/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getSubscriptions", "()Ljava/util/List;", BillingClient.FeatureType.SUBSCRIPTIONS, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class ExpressionSubscriberImpl implements ExpressionSubscriber {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List subscriptions = new ArrayList();

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo120776c(Disposable disposable) {
        AbstractC19027a.m123293a(this, disposable);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo120777f() {
        AbstractC19027a.m123294b(this);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    public List getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.yandex.div.core.view2.Releasable
    public /* synthetic */ void release() {
        AbstractC19027a.m123295c(this);
    }
}
