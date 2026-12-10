package com.arkivanov.decompose.router.pages;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0018\u00010\u0007\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/pages/PagesNavState;", "state", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/pages/PagesNavState;)Lkotlin/jvm/functions/Function0;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildPagesFactoryKt$childPages$12 extends Lambda implements Function1<PagesNavState<Object>, Function0<? extends PagesNavState<Object>>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ boolean f61585g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Function0 invoke(final PagesNavState state) {
        Intrinsics.m151744j(state, "state");
        final int selectedIndex = state.getPages().getSelectedIndex();
        if (!this.f61585g || state.getPages().getItems().isEmpty() || selectedIndex <= 0) {
            return null;
        }
        return new Function0<PagesNavState<Object>>() { // from class: com.arkivanov.decompose.router.pages.ChildPagesFactoryKt$childPages$12.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PagesNavState invoke() {
                PagesNavState pagesNavState = state;
                return PagesNavState.m54965c(pagesNavState, Pages.m54961b(pagesNavState.getPages(), null, selectedIndex - 1, 1, null), null, 2, null);
            }
        };
    }
}
