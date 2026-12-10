package com.yandex.div.core.view2.state;

import androidx.core.view.OneShotPreDrawListener;
import androidx.transition.Transition;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div.core.view2.Div2View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0012¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/state/DivStateTransitionHolder;", "", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "<init>", "(Lcom/yandex/div/core/view2/Div2View;)V", "", "c", "()V", "Landroidx/transition/Transition;", "transition", "a", "(Landroidx/transition/Transition;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/Div2View;", "", "Ljava/util/List;", "transitions", "", "Z", "cleanScheduled", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivStateTransitionHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2View div2View;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List transitions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean cleanScheduled;

    public DivStateTransitionHolder(Div2View div2View) {
        Intrinsics.m151744j(div2View, "div2View");
        this.div2View = div2View;
        this.transitions = new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    private void m122558c() {
        if (this.cleanScheduled) {
            return;
        }
        final Div2View div2View = this.div2View;
        Intrinsics.m151743i(OneShotPreDrawListener.m27830a(div2View, new Runnable() { // from class: com.yandex.div.core.view2.state.DivStateTransitionHolder$scheduleClean$$inlined$doOnPreDraw$1
            @Override // java.lang.Runnable
            public final void run() {
                this.m122560b();
            }
        }), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
        this.cleanScheduled = true;
    }

    /* JADX INFO: renamed from: a */
    public void m122559a(Transition transition) {
        Intrinsics.m151744j(transition, "transition");
        this.transitions.add(transition);
        m122558c();
    }

    /* JADX INFO: renamed from: b */
    public void m122560b() {
        this.transitions.clear();
    }
}
