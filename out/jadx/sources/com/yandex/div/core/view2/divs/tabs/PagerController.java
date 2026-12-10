package com.yandex.div.core.view2.divs.tabs;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.widget.tabs.ScrollableViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/tabs/PagerController;", "", "Lcom/yandex/div/internal/widget/tabs/ScrollableViewPager;", "scrollableViewPager", "<init>", "(Lcom/yandex/div/internal/widget/tabs/ScrollableViewPager;)V", "", "itemIndex", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "a", "Lcom/yandex/div/internal/widget/tabs/ScrollableViewPager;", "()I", "currentItemIndex", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class PagerController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ScrollableViewPager scrollableViewPager;

    public PagerController(ScrollableViewPager scrollableViewPager) {
        Intrinsics.m151744j(scrollableViewPager, "scrollableViewPager");
        this.scrollableViewPager = scrollableViewPager;
    }

    /* JADX INFO: renamed from: a */
    public final int m122243a() {
        return this.scrollableViewPager.getCurrentItem();
    }

    /* JADX INFO: renamed from: b */
    public final void m122244b(int itemIndex) {
        this.scrollableViewPager.mo41294O(itemIndex, true);
    }
}
