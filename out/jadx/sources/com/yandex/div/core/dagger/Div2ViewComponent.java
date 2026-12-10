package com.yandex.div.core.dagger;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivTransitionBuilder;
import com.yandex.div.core.view2.DivViewIdProvider;
import com.yandex.div.core.view2.ViewBindingProvider;
import com.yandex.div.core.view2.divs.widgets.MediaReleaseViewVisitor;
import com.yandex.div.core.view2.divs.widgets.ReleaseViewVisitor;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.core.view2.errors.ErrorVisualMonitor;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.core.view2.state.DivStateSwitcher;
import com.yandex.div.core.view2.state.DivStateTransitionHolder;
import com.yandex.yatagan.Component;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\ba\u0018\u00002\u00020\u0001:\u0001*R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006+À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/dagger/Div2ViewComponent;", "", "Lcom/yandex/div/core/view2/DivViewIdProvider;", "g", "()Lcom/yandex/div/core/view2/DivViewIdProvider;", "viewIdProvider", "Lcom/yandex/div/core/view2/DivTransitionBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/core/view2/DivTransitionBuilder;", "transitionBuilder", "Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;", "h", "()Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;", "releaseViewVisitor", "Lcom/yandex/div/core/view2/divs/widgets/MediaReleaseViewVisitor;", "j", "()Lcom/yandex/div/core/view2/divs/widgets/MediaReleaseViewVisitor;", "mediaReleaseViewVisitor", "Lcom/yandex/div/core/view2/state/DivStateSwitcher;", "f", "()Lcom/yandex/div/core/view2/state/DivStateSwitcher;", "stateSwitcher", "Lcom/yandex/div/core/view2/state/DivStateTransitionHolder;", "c", "()Lcom/yandex/div/core/view2/state/DivStateTransitionHolder;", "stateTransitionHolder", "Lcom/yandex/div/core/view2/errors/ErrorVisualMonitor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/yandex/div/core/view2/errors/ErrorVisualMonitor;", "errorMonitor", "Lcom/yandex/div/core/view2/ViewBindingProvider;", "i", "()Lcom/yandex/div/core/view2/ViewBindingProvider;", "bindingProvider", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "a", "()Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "e", "()Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "inputFocusTracker", "Builder", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Component
public interface Div2ViewComponent {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/dagger/Div2ViewComponent$Builder;", "", "Lcom/yandex/div/core/view2/Div2View;", "divView", "a", "(Lcom/yandex/div/core/view2/Div2View;)Lcom/yandex/div/core/dagger/Div2ViewComponent$Builder;", "Lcom/yandex/div/core/dagger/Div2ViewComponent;", "build", "()Lcom/yandex/div/core/dagger/Div2ViewComponent;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @Component.Builder
    public interface Builder {
        /* JADX INFO: renamed from: a */
        Builder mo120216a(Div2View divView);

        Div2ViewComponent build();
    }

    /* JADX INFO: renamed from: a */
    ErrorCollectors mo120206a();

    /* JADX INFO: renamed from: b */
    DivTransitionBuilder mo120207b();

    /* JADX INFO: renamed from: c */
    DivStateTransitionHolder mo120208c();

    /* JADX INFO: renamed from: d */
    ErrorVisualMonitor mo120209d();

    /* JADX INFO: renamed from: e */
    InputFocusTracker mo120210e();

    /* JADX INFO: renamed from: f */
    DivStateSwitcher mo120211f();

    /* JADX INFO: renamed from: g */
    DivViewIdProvider mo120212g();

    /* JADX INFO: renamed from: h */
    ReleaseViewVisitor mo120213h();

    /* JADX INFO: renamed from: i */
    ViewBindingProvider mo120214i();

    /* JADX INFO: renamed from: j */
    MediaReleaseViewVisitor mo120215j();
}
