package com.arkivanov.decompose.router.pages;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/pages/PagesNavState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/arkivanov/decompose/router/pages/PagesNavState;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildPagesFactoryKt$childPages$6 extends Lambda implements Function0<PagesNavState<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f61592g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function2 f61593h;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final PagesNavState invoke() {
        return new PagesNavState((Pages) this.f61592g.invoke(), this.f61593h);
    }
}
