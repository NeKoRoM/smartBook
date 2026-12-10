package com.yandex.div.core.timer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivData;
import com.yandex.div2.DivTimer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dRT\u0010#\u001aB\u0012\f\u0012\n  *\u0004\u0018\u00010\u001f0\u001f\u0012\f\u0012\n  *\u0004\u0018\u00010\u00100\u0010  * \u0012\f\u0012\n  *\u0004\u0018\u00010\u001f0\u001f\u0012\f\u0012\n  *\u0004\u0018\u00010\u00100\u0010\u0018\u00010!0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/core/timer/DivTimerEventDispatcherProvider;", "", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "<init>", "(Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/view2/errors/ErrorCollectors;)V", "Lcom/yandex/div2/DivTimer;", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "expressionResolver", "Lcom/yandex/div/core/timer/TimerController;", "c", "(Lcom/yandex/div2/DivTimer;Lcom/yandex/div/core/view2/errors/ErrorCollector;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/timer/TimerController;", "Lcom/yandex/div/core/timer/DivTimerEventDispatcher;", "", "timers", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/timer/DivTimerEventDispatcher;Ljava/util/List;Lcom/yandex/div/core/view2/errors/ErrorCollector;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div/DivDataTag;", "dataTag", "Lcom/yandex/div2/DivData;", "data", "a", "(Lcom/yandex/div/DivDataTag;Lcom/yandex/div2/DivData;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/timer/DivTimerEventDispatcher;", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Map;", "controllers", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivTimerEventDispatcherProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map controllers;

    public DivTimerEventDispatcherProvider(DivActionBinder divActionBinder, ErrorCollectors errorCollectors) {
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        this.divActionBinder = divActionBinder;
        this.errorCollectors = errorCollectors;
        this.controllers = Collections.synchronizedMap(new LinkedHashMap());
    }

    /* JADX INFO: renamed from: b */
    private final void m120612b(DivTimerEventDispatcher divTimerEventDispatcher, List list, ErrorCollector errorCollector, ExpressionResolver expressionResolver) {
        List<DivTimer> list2 = list;
        for (DivTimer divTimer : list2) {
            if (divTimerEventDispatcher.m120608c(divTimer.id) == null) {
                divTimerEventDispatcher.m120606a(m120613c(divTimer, errorCollector, expressionResolver));
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((DivTimer) it.next()).id);
        }
        divTimerEventDispatcher.m120611f(arrayList);
    }

    /* JADX INFO: renamed from: c */
    private final TimerController m120613c(DivTimer divTimer, ErrorCollector errorCollector, ExpressionResolver expressionResolver) {
        return new TimerController(divTimer, this.divActionBinder, errorCollector, expressionResolver);
    }

    /* JADX INFO: renamed from: a */
    public final DivTimerEventDispatcher m120614a(DivDataTag dataTag, DivData data, ExpressionResolver expressionResolver) {
        Intrinsics.m151744j(dataTag, "dataTag");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        List list = data.timers;
        if (list == null) {
            return null;
        }
        ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(dataTag, data);
        Map controllers = this.controllers;
        Intrinsics.m151743i(controllers, "controllers");
        String strM119933a = dataTag.m119933a();
        Object obj = controllers.get(strM119933a);
        Object obj2 = obj;
        if (obj == null) {
            DivTimerEventDispatcher divTimerEventDispatcher = new DivTimerEventDispatcher(errorCollectorM122383a);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                divTimerEventDispatcher.m120606a(m120613c((DivTimer) it.next(), errorCollectorM122383a, expressionResolver));
            }
            controllers.put(strM119933a, divTimerEventDispatcher);
            obj2 = divTimerEventDispatcher;
        }
        DivTimerEventDispatcher divTimerEventDispatcher2 = (DivTimerEventDispatcher) obj2;
        m120612b(divTimerEventDispatcher2, list, errorCollectorM122383a, expressionResolver);
        return divTimerEventDispatcher2;
    }
}
