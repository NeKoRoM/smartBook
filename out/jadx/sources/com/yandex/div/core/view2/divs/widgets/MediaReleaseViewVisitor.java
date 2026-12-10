package com.yandex.div.core.view2.divs.widgets;

import com.mbridge.msdk.MBridgeConstans;
import com.yandex.div.core.dagger.DivViewScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/MediaReleaseViewVisitor;", "Lcom/yandex/div/core/view2/divs/widgets/DivViewVisitor;", "<init>", "()V", "Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "r", "(Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class MediaReleaseViewVisitor extends DivViewVisitor {
    @Override // com.yandex.div.core.view2.divs.widgets.DivViewVisitor
    /* JADX INFO: renamed from: r */
    public void mo122355r(DivVideoView view) {
        Intrinsics.m151744j(view, "view");
        view.release();
    }
}
