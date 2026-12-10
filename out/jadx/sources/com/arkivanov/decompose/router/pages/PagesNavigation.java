package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.ExperimentalDecomposeApi;
import com.arkivanov.decompose.router.children.NavigationSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00050\u0004:\u0001\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/arkivanov/decompose/router/pages/PagesNavigation;", "C", "", "Lcom/arkivanov/decompose/router/pages/PagesNavigator;", "Lcom/arkivanov/decompose/router/children/NavigationSource;", "Lcom/arkivanov/decompose/router/pages/PagesNavigation$Event;", "Event", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
public interface PagesNavigation<C> extends PagesNavigator<C>, NavigationSource<Event<C>> {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001R/\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bRS\u0010\u0012\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/arkivanov/decompose/router/pages/PagesNavigation$Event;", "", "C", "Lkotlin/Function1;", "Lcom/arkivanov/decompose/router/pages/Pages;", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function1;", "transformer", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "newPages", "oldPages", "", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "onComplete", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Event<C> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function1 transformer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function2 onComplete;

        /* JADX INFO: renamed from: com.arkivanov.decompose.router.pages.PagesNavigation$Event$1 */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", "C", "Lcom/arkivanov/decompose/router/pages/Pages;", "<anonymous parameter 0>", "<anonymous parameter 1>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/pages/Pages;Lcom/arkivanov/decompose/router/pages/Pages;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
        final class C54131 extends Lambda implements Function2<Pages<Object>, Pages<Object>, Unit> {

            /* JADX INFO: renamed from: g */
            public static final C54131 f61607g = new C54131();

            C54131() {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m54970b(Pages pages, Pages pages2) {
                Intrinsics.m151744j(pages, "<anonymous parameter 0>");
                Intrinsics.m151744j(pages2, "<anonymous parameter 1>");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m54970b((Pages) obj, (Pages) obj2);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Function2 getOnComplete() {
            return this.onComplete;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getTransformer() {
            return this.transformer;
        }
    }
}
