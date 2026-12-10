package ru.yoomoney.sdk.gui.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonInverseView;
import ru.yoomoney.sdk.gui.widget.tooltip.TooltipOnboardingActionView;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\f\u0018\u0000 I2\u00020\u0001:\u0004JKLMJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\tJ/\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\"\u0010'\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010-\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR(\u0010H\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010B8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006N"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/OverlayHighlightView;", "Landroid/widget/FrameLayout;", "Landroid/view/ViewGroup;", "getContent", "()Landroid/view/ViewGroup;", "Landroid/graphics/Canvas;", "canvas", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Canvas;)V", "", "w", "h", "Landroid/graphics/Bitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)Landroid/graphics/Bitmap;", "onDraw", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "c", "()V", "e", "Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Holder;", "target", "setTarget", "(Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Holder;)V", "Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$GuideListener;", "Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$GuideListener;", "getGuideListener", "()Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$GuideListener;", "setGuideListener", "(Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$GuideListener;)V", "guideListener", "Z", "getClicked", "()Z", "setClicked", "(Z)V", "clicked", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonInverseView;", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonInverseView;", "button", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "targetPaint", "g", "emptyPaint", "Landroid/graphics/PorterDuffXfermode;", "Landroid/graphics/PorterDuffXfermode;", "xfermode", "i", "Landroid/graphics/Bitmap;", "currentBitmap", "j", "Landroid/graphics/Canvas;", "currentCanvas", CampaignEx.JSON_KEY_AD_K, "Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Holder;", "", "value", "getAction", "()Ljava/lang/CharSequence;", "setAction", "(Ljava/lang/CharSequence;)V", "action", "l", "Companion", "GuideListener", "Holder", "Shape", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OverlayHighlightView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public GuideListener guideListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean clicked;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FlatButtonInverseView button;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Paint targetPaint;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Paint emptyPaint;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final PorterDuffXfermode xfermode;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Bitmap currentBitmap;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Canvas currentCanvas;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Holder target;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$GuideListener;", "", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Landroid/view/View;)V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface GuideListener {
        /* JADX INFO: renamed from: a */
        void m166320a(View view);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Holder;", "", "Landroid/view/View;", "a", "Landroid/view/View;", "()Landroid/view/View;", "anchor", "Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Shape;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Shape;", "()Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Shape;", "shape", "Lru/yoomoney/sdk/gui/widget/tooltip/TooltipOnboardingActionView;", "c", "Lru/yoomoney/sdk/gui/widget/tooltip/TooltipOnboardingActionView;", "()Lru/yoomoney/sdk/gui/widget/tooltip/TooltipOnboardingActionView;", "tooltip", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Holder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final View anchor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Shape shape;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final TooltipOnboardingActionView tooltip;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final View getAnchor() {
            return this.anchor;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Shape getShape() {
            return this.shape;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TooltipOnboardingActionView getTooltip() {
            return this.tooltip;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/OverlayHighlightView$Shape;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public enum Shape {
        OVAL,
        CIRCLE,
        RECTANGLE
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f190350a;

        static {
            int[] iArr = new int[Shape.values().length];
            iArr[Shape.OVAL.ordinal()] = 1;
            iArr[Shape.RECTANGLE.ordinal()] = 2;
            iArr[Shape.CIRCLE.ordinal()] = 3;
            f190350a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    private final Bitmap m166315b(int w2, int h3) {
        Bitmap bitmap = this.currentBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        try {
            return Bitmap.createBitmap(w2, h3, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m166316d(Canvas canvas) {
        Holder holder = this.target;
        if (holder != null) {
            int i3 = WhenMappings.f190350a[holder.getShape().ordinal()];
            if (i3 == 1) {
                float fHeight = canvas.getClipBounds().height() / 2.0f;
                canvas.drawRoundRect(ViewExtensions.m166273c(holder.getAnchor()), fHeight, fHeight, this.targetPaint);
            } else {
                if (i3 == 2) {
                    canvas.drawRect(ViewExtensions.m166273c(holder.getAnchor()), this.targetPaint);
                    return;
                }
                if (i3 != 3) {
                    return;
                }
                RectF rectFM166273c = ViewExtensions.m166273c(holder.getAnchor());
                double d3 = 2;
                canvas.drawCircle(rectFM166273c.left + (rectFM166273c.width() / 2.0f), rectFM166273c.top + (rectFM166273c.height() / 2.0f), (float) Math.sqrt(((float) Math.pow(rectFM166273c.width() / 2.0f, d3)) + ((float) Math.pow(rectFM166273c.height() / 2.0f, d3))), this.targetPaint);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m166317f(OverlayHighlightView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m166318c();
    }

    private final ViewGroup getContent() {
        Context context = getContext();
        Intrinsics.m151742h(context, "null cannot be cast to non-null type android.app.Activity");
        View decorView = ((Activity) context).getWindow().getDecorView();
        Intrinsics.m151742h(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) decorView;
    }

    /* JADX INFO: renamed from: c */
    public final void m166318c() {
        m166319e();
        Holder holder = this.target;
        if (holder != null) {
            getGuideListener().m166320a(holder.getAnchor());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m166319e() {
        Holder holder = this.target;
        if (holder != null) {
            holder.getTooltip().dismiss();
            getContent().removeView(this);
        }
    }

    @Nullable
    public final CharSequence getAction() {
        return this.button.getText();
    }

    public final boolean getClicked() {
        return this.clicked;
    }

    @NotNull
    public final GuideListener getGuideListener() {
        GuideListener guideListener = this.guideListener;
        if (guideListener != null) {
            return guideListener;
        }
        Intrinsics.m151734B("guideListener");
        return null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        Canvas canvas2 = this.currentCanvas;
        if (canvas2 != null) {
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        this.targetPaint.setXfermode(null);
        Canvas canvas3 = this.currentCanvas;
        if (canvas3 != null) {
            canvas3.drawPaint(this.targetPaint);
        }
        this.targetPaint.setXfermode(this.xfermode);
        Canvas canvas4 = this.currentCanvas;
        if (canvas4 != null) {
            m166316d(canvas4);
        }
        Bitmap bitmap = this.currentBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.emptyPaint);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w2, int h3, int oldw, int oldh) {
        super.onSizeChanged(w2, h3, oldw, oldh);
        Bitmap bitmapM166315b = m166315b(w2, h3);
        if (bitmapM166315b != null) {
            this.currentCanvas = new Canvas(bitmapM166315b);
        } else {
            bitmapM166315b = null;
        }
        this.currentBitmap = bitmapM166315b;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.clicked) {
            m166319e();
        }
        return !this.clicked;
    }

    public final void setAction(@Nullable CharSequence charSequence) {
        this.button.setText(charSequence);
    }

    public final void setClicked(boolean z2) {
        this.clicked = z2;
    }

    public final void setGuideListener(@NotNull GuideListener guideListener) {
        Intrinsics.m151744j(guideListener, "<set-?>");
        this.guideListener = guideListener;
    }

    public final void setTarget(@NotNull Holder target) {
        Intrinsics.m151744j(target, "target");
        target.getTooltip().m166542m(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OverlayHighlightView.m166317f(this.f190392b, view);
            }
        });
        this.target = target;
    }
}
