package ru.yoomoney.sdk.gui.widget.tooltip;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 \"2\u00020\u0001:\u00012J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0017R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0017R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0017R\u0016\u00100\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u00063"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/tooltip/TooltipDefaultView;", "Landroid/widget/PopupWindow;", "Landroid/graphics/PointF;", "j", "()Landroid/graphics/PointF;", "", "i", "()F", "", "x", "y", "width", "height", "", "force", "", "update", "(IIIIZ)V", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "gravity", "Landroid/widget/LinearLayout;", "c", "Landroid/widget/LinearLayout;", "l", "()Landroid/widget/LinearLayout;", "containerView", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/View;", CampaignEx.JSON_KEY_AD_K, "()Landroid/view/View;", "setAnchorView", "(Landroid/view/View;)V", "anchorView", "e", "Landroid/graphics/PointF;", "calculatedLocation", "f", "arrowHeight", "g", "arrowWidth", "h", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "cornerRadius", "horizontalPadding", "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class TooltipDefaultView extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int gravity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LinearLayout containerView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View anchorView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private PointF calculatedLocation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int arrowHeight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int arrowWidth;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int backgroundColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int cornerRadius;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int horizontalPadding;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final float m166538i() {
        if (this.containerView.getWidth() <= m166540k().getWidth()) {
            return 0.0f;
        }
        RectF rectFM166272b = ViewExtensions.m166272b(m166540k());
        View contentView = getContentView();
        Intrinsics.m151743i(contentView, "contentView");
        RectF rectFM166272b2 = ViewExtensions.m166272b(contentView);
        int i3 = GuiContextExtensions.m166263c(this.context).widthPixels;
        if (rectFM166272b.centerX() - (rectFM166272b2.width() / 2.0f) < 0.0f) {
            return (rectFM166272b.centerX() - (rectFM166272b2.width() / 2.0f)) - this.horizontalPadding;
        }
        float f3 = i3;
        if (rectFM166272b.centerX() + (rectFM166272b2.width() / 2.0f) > f3) {
            return ((rectFM166272b.centerX() + (rectFM166272b2.width() / 2.0f)) - f3) + this.horizontalPadding;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final PointF m166539j() {
        PointF pointF = new PointF();
        RectF rectFM166272b = ViewExtensions.m166272b(m166540k());
        this.containerView.measure(-2, -2);
        int measuredHeight = this.containerView.getMeasuredHeight();
        int i3 = GuiContextExtensions.m166263c(this.context).widthPixels;
        int i4 = this.gravity;
        if (i4 == 48) {
            pointF.x = rectFM166272b.centerX() - (this.containerView.getWidth() / 2.0f);
            pointF.y = rectFM166272b.top - measuredHeight;
        } else if (i4 == 80) {
            pointF.x = rectFM166272b.centerX() - (this.containerView.getWidth() / 2.0f);
            pointF.y = rectFM166272b.bottom;
        }
        float f3 = pointF.x;
        int i5 = this.horizontalPadding;
        if (f3 <= i5) {
            pointF.x = i5;
        }
        if (pointF.x + this.containerView.getWidth() >= i3) {
            pointF.x = (i3 - this.containerView.getWidth()) - this.horizontalPadding;
        }
        return pointF;
    }

    /* JADX INFO: renamed from: k */
    public View m166540k() {
        View view = this.anchorView;
        if (view != null) {
            return view;
        }
        Intrinsics.m151734B("anchorView");
        return null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final LinearLayout getContainerView() {
        return this.containerView;
    }

    @Override // android.widget.PopupWindow
    public void update(int x2, int y2, int width, int height, boolean force) {
        PointF pointF = this.calculatedLocation;
        if (pointF != null) {
            super.update((int) pointF.x, (int) pointF.y, width, height, force);
        }
    }
}
