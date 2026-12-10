package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.Child;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u0007H\n¢\u0006\u0004\b\u000b\u0010\f"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/pages/PagesNavState;", "state", "", "Lcom/arkivanov/decompose/Child;", "children", "Lcom/arkivanov/decompose/router/pages/ChildPages;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/pages/PagesNavState;Ljava/util/List;)Lcom/arkivanov/decompose/router/pages/ChildPages;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildPagesFactoryKt$childPages$10 extends Lambda implements Function2<PagesNavState<Object>, List<? extends Child<Object, Object>>, ChildPages<Object, Object>> {

    /* JADX INFO: renamed from: g */
    public static final ChildPagesFactoryKt$childPages$10 f61583g = new ChildPagesFactoryKt$childPages$10();

    ChildPagesFactoryKt$childPages$10() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ChildPages invoke(PagesNavState state, List children) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(children, "children");
        return new ChildPages(children, state.getPages().getSelectedIndex());
    }
}
