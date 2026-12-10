package com.yandex.div.core.view2.divs.widgets;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.annotations.PublicApi;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/LoadableImage;", "", "Ljava/util/concurrent/Future;", "task", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/concurrent/Future;)V", "getLoadingTask", "()Ljava/util/concurrent/Future;", "g", "()V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface LoadableImage {
    /* JADX INFO: renamed from: g */
    void mo122359g();

    Future getLoadingTask();

    /* JADX INFO: renamed from: k */
    void mo122360k(Future task);
}
