package com.yandex.div.core.state;

import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.view2.Div2View;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/core/state/DefaultDivStateChangeListener;", "Lcom/yandex/div/core/state/DivStateChangeListener;", "Lcom/yandex/div/core/view2/Div2View;", "divView", "", "a", "(Lcom/yandex/div/core/view2/Div2View;)V", "Ljavax/inject/Provider;", "Landroid/view/ViewGroup;", "c", "Ljavax/inject/Provider;", "rootViewProvider", "Landroid/view/animation/Interpolator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/animation/Interpolator;", "interpolator", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DefaultDivStateChangeListener implements DivStateChangeListener {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider rootViewProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Interpolator interpolator;

    @Override // com.yandex.div.core.state.DivStateChangeListener
    /* JADX INFO: renamed from: a */
    public void mo120550a(Div2View divView) {
        Intrinsics.m151744j(divView, "divView");
        ViewGroup viewGroup = (ViewGroup) this.rootViewProvider.get();
        if (viewGroup == null) {
            return;
        }
        Transition transitionMo41014m0 = new DivStateTransition(divView, false, 2, null).mo41014m0(this.interpolator);
        Intrinsics.m151743i(transitionMo41014m0, "DivStateTransition(divVi…nterpolator(interpolator)");
        TransitionManager.m41043d(viewGroup);
        TransitionManager.m41041b(viewGroup, transitionMo41014m0);
    }
}
