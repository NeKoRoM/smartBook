package com.yandex.div.core.timer;

import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.errors.ErrorCollector;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%¨\u0006'"}, m150671d2 = {"Lcom/yandex/div/core/timer/DivTimerEventDispatcher;", "", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "<init>", "(Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "", "id", "Lcom/yandex/div/core/timer/TimerController;", "c", "(Ljava/lang/String;)Lcom/yandex/div/core/timer/TimerController;", "timerController", "", "a", "(Lcom/yandex/div/core/timer/TimerController;)V", "", "ids", "f", "(Ljava/util/List;)V", InterfaceC14040f.b.COMMAND, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/yandex/div/core/view2/Div2View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/Div2View;)V", "e", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "", "Ljava/util/Map;", "timerControllers", "", "Ljava/util/Set;", "activeTimerIds", "Ljava/util/Timer;", "Ljava/util/Timer;", "parentTimer", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivTimerEventDispatcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ErrorCollector errorCollector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map timerControllers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set activeTimerIds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Timer parentTimer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Div2View div2View;

    public DivTimerEventDispatcher(ErrorCollector errorCollector) {
        Intrinsics.m151744j(errorCollector, "errorCollector");
        this.errorCollector = errorCollector;
        this.timerControllers = new LinkedHashMap();
        this.activeTimerIds = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public final void m120606a(TimerController timerController) {
        Intrinsics.m151744j(timerController, "timerController");
        String str = timerController.getDivTimer().id;
        if (this.timerControllers.containsKey(str)) {
            return;
        }
        this.timerControllers.put(str, timerController);
    }

    /* JADX INFO: renamed from: b */
    public final void m120607b(String id, String command) {
        Unit unit;
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(command, "command");
        TimerController timerControllerM120608c = m120608c(id);
        if (timerControllerM120608c != null) {
            timerControllerM120608c.m120659j(command);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.errorCollector.m122380e(new IllegalArgumentException("Timer with id '" + id + "' does not exist!"));
        }
    }

    /* JADX INFO: renamed from: c */
    public final TimerController m120608c(String id) {
        Intrinsics.m151744j(id, "id");
        if (this.activeTimerIds.contains(id)) {
            return (TimerController) this.timerControllers.get(id);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m120609d(Div2View view) {
        Intrinsics.m151744j(view, "view");
        Timer timer = new Timer();
        this.parentTimer = timer;
        this.div2View = view;
        Iterator it = this.activeTimerIds.iterator();
        while (it.hasNext()) {
            TimerController timerController = (TimerController) this.timerControllers.get((String) it.next());
            if (timerController != null) {
                timerController.m120661l(view, timer);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m120610e(Div2View view) {
        Intrinsics.m151744j(view, "view");
        if (Intrinsics.m151739e(this.div2View, view)) {
            Iterator it = this.timerControllers.values().iterator();
            while (it.hasNext()) {
                ((TimerController) it.next()).m120662m();
            }
            Timer timer = this.parentTimer;
            if (timer != null) {
                timer.cancel();
            }
            this.parentTimer = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m120611f(List ids) {
        Intrinsics.m151744j(ids, "ids");
        Map map = this.timerControllers;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!ids.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((TimerController) it.next()).m120662m();
        }
        this.activeTimerIds.clear();
        this.activeTimerIds.addAll(ids);
    }
}
