package com.yandex.div.core.view2.divs.pager;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.divs.widgets.DivPagerIndicatorView;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0003R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;", "", "<init>", "()V", "", "pagerId", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "divPagerView", "", "c", "(Ljava/lang/String;Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;", "divPagerIndicatorView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;)V", "a", "", "Ljava/util/Map;", "divPagers", "", "divIndicators", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class PagerIndicatorConnector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map divPagers = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map divIndicators = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m122155a() {
        for (Map.Entry entry : this.divPagers.entrySet()) {
            String str = (String) entry.getKey();
            DivPagerView divPagerView = (DivPagerView) entry.getValue();
            divPagerView.m122315g();
            List list = (List) this.divIndicators.get(str);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((DivPagerIndicatorView) it.next()).m123845g(divPagerView);
                }
            }
        }
        this.divPagers.clear();
        this.divIndicators.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m122156b(String pagerId, DivPagerIndicatorView divPagerIndicatorView) {
        Intrinsics.m151744j(pagerId, "pagerId");
        Intrinsics.m151744j(divPagerIndicatorView, "divPagerIndicatorView");
        Map map = this.divIndicators;
        Object arrayList = map.get(pagerId);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(pagerId, arrayList);
        }
        ((List) arrayList).add(divPagerIndicatorView);
    }

    /* JADX INFO: renamed from: c */
    public final void m122157c(String pagerId, DivPagerView divPagerView) {
        Intrinsics.m151744j(pagerId, "pagerId");
        Intrinsics.m151744j(divPagerView, "divPagerView");
        this.divPagers.put(pagerId, divPagerView);
    }
}
