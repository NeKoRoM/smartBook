package com.arkivanov.decompose.router.pages;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\n¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/pages/PagesNavState;", "state", "Lcom/arkivanov/decompose/router/pages/PagesNavigation$Event;", NotificationCompat.CATEGORY_EVENT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/pages/PagesNavState;Lcom/arkivanov/decompose/router/pages/PagesNavigation$Event;)Lcom/arkivanov/decompose/router/pages/PagesNavState;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildPagesFactoryKt$childPages$9 extends Lambda implements Function2<PagesNavState<Object>, PagesNavigation.Event<Object>, PagesNavState<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f61598g;

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final PagesNavState invoke(PagesNavState state, PagesNavigation.Event event) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(event, "event");
        return new PagesNavState((Pages) event.getTransformer().invoke(state.getPages()), this.f61598g);
    }
}
