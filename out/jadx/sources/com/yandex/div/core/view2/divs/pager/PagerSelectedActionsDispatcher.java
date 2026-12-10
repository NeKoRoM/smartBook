package com.yandex.div.core.view2.divs.pager;

import androidx.viewpager2.widget.ViewPager2;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.logging.Severity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001!B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/PagerSelectedActionsDispatcher;", "", "Lcom/yandex/div/core/view2/Div2View;", "divView", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "items", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "<init>", "(Lcom/yandex/div/core/view2/Div2View;Ljava/util/List;Lcom/yandex/div/core/view2/divs/DivActionBinder;)V", "item", "", "g", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "e", "(Landroidx/viewpager2/widget/ViewPager2;)V", "f", "a", "Lcom/yandex/div/core/view2/Div2View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "c", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "getPageSelectionTracker", "()Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "pageSelectionTracker", "PageSelectionTracker", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class PagerSelectedActionsDispatcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2View divView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ViewPager2.OnPageChangeCallback pageSelectionTracker;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\nR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/PagerSelectedActionsDispatcher$PageSelectionTracker;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "<init>", "(Lcom/yandex/div/core/view2/divs/pager/PagerSelectedActionsDispatcher;)V", "", "a", "()V", "", C14170v8.h.f104147L, "onPageSelected", "(I)V", "state", "onPageScrollStateChanged", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "currentPage", "Lkotlin/collections/ArrayDeque;", "e", "Lkotlin/collections/ArrayDeque;", "selectedPages", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private final class PageSelectionTracker extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int currentPage = -1;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final ArrayDeque selectedPages = new ArrayDeque();

        public PageSelectionTracker() {
        }

        /* JADX INFO: renamed from: a */
        private final void m122165a() {
            while (!this.selectedPages.isEmpty()) {
                int iIntValue = ((Number) this.selectedPages.removeFirst()).intValue();
                KLog kLog = KLog.f135483a;
                if (kLog.m123249a(Severity.DEBUG)) {
                    kLog.m123250b(3, "Ya:PagerSelectedActionsTracker", "dispatch selected actions for page " + iIntValue);
                }
                PagerSelectedActionsDispatcher pagerSelectedActionsDispatcher = PagerSelectedActionsDispatcher.this;
                pagerSelectedActionsDispatcher.m122162g((DivItemBuilderResult) pagerSelectedActionsDispatcher.items.get(iIntValue));
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
            if (state == 0) {
                m122165a();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.DEBUG)) {
                kLog.m123250b(3, "Ya:PagerSelectedActionsTracker", "onPageSelected(" + position + ')');
            }
            if (this.currentPage == position) {
                return;
            }
            this.selectedPages.add(Integer.valueOf(position));
            if (this.currentPage == -1) {
                m122165a();
            }
            this.currentPage = position;
        }
    }

    public PagerSelectedActionsDispatcher(Div2View divView, List items, DivActionBinder divActionBinder) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        this.divView = divView;
        this.items = items;
        this.divActionBinder = divActionBinder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m122162g(final DivItemBuilderResult item) {
        final List selectedActions = item.m123281c().m124531d().getSelectedActions();
        if (selectedActions != null) {
            this.divView.m120991O(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.pager.PagerSelectedActionsDispatcher$dispatchSelectedActions$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168503invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168503invoke() {
                    DivActionBinder.m121413B(this.f133807g.divActionBinder, this.f133807g.divView, item.m123282d(), selectedActions, "selection", null, 16, null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m122163e(ViewPager2 viewPager) {
        Intrinsics.m151744j(viewPager, "viewPager");
        PageSelectionTracker pageSelectionTracker = new PageSelectionTracker();
        viewPager.m41398h(pageSelectionTracker);
        this.pageSelectionTracker = pageSelectionTracker;
    }

    /* JADX INFO: renamed from: f */
    public final void m122164f(ViewPager2 viewPager) {
        Intrinsics.m151744j(viewPager, "viewPager");
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.pageSelectionTracker;
        if (onPageChangeCallback != null) {
            viewPager.m41403p(onPageChangeCallback);
        }
        this.pageSelectionTracker = null;
    }
}
