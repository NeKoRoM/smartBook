package ru.yoomoney.sdk.gui.widget.tooltip;

import android.graphics.PointF;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"ru/yoomoney/sdk/gui/widget/tooltip/TooltipDefaultView$mLocationLayoutListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TooltipDefaultView$mLocationLayoutListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TooltipDefaultView f190606b;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewExtensions.m166277g(this.f190606b.getContainerView(), this);
        PointF pointFM166539j = this.f190606b.m166539j();
        this.f190606b.calculatedLocation = pointFM166539j;
        TooltipDefaultView tooltipDefaultView = this.f190606b;
        tooltipDefaultView.update((int) pointFM166539j.x, (int) pointFM166539j.y, tooltipDefaultView.getWidth(), this.f190606b.getHeight());
        this.f190606b.getContainerView().setBackground(new TooltipDrawable(this.f190606b.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String, this.f190606b.gravity, this.f190606b.arrowHeight, this.f190606b.arrowWidth, this.f190606b.m166538i(), this.f190606b.cornerRadius));
    }
}
