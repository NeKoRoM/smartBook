package com.afollestad.materialdialogs.internal.main;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.afollestad.materialdialogs.LayoutMode;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayoutKt;
import com.afollestad.materialdialogs.internal.message.DialogContentLayout;
import com.afollestad.materialdialogs.utils.DimensKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.materialdialogs.utils.ViewsKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0014\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0015\u001a\u00020\u0014*\u00020\u000f2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\u0017\u001a\u00020\u0014*\u00020\u000f2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001b\u001a\u00020\u0014*\u00020\u000f2\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u00020\u0014*\u00020\u000f2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0014H\u0014¢\u0006\u0004\b*\u0010 J\u001f\u0010-\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0014¢\u0006\u0004\b-\u0010.J7\u00100\u001a\u00020\u00142\u0006\u0010/\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u000fH\u0014¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u000fH\u0014¢\u0006\u0004\b5\u00104R\"\u0010;\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010B\u001a\u00020%2\u0006\u0010<\u001a\u00020%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010J\u001a\u00020C2\u0006\u0010<\u001a\u00020C8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010KR\u001a\u0010N\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\bM\u00108R\u001a\u0010Q\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u00106\u001a\u0004\bP\u00108R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010$R\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010m\u001a\u0004\u0018\u00010f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010=R\u0016\u0010y\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u00106R\u0014\u0010}\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0082\u0001"}, m150671d2 = {"Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "color", "", "alpha", "Landroid/graphics/Paint;", "g", "(IF)Landroid/graphics/Paint;", "Landroid/graphics/Canvas;", TtmlNode.LEFT, TtmlNode.RIGHT, "top", "bottom", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;IFFFFF)V", "f", "(Landroid/graphics/Canvas;IFFFF)V", "start", "width", "i", "(Landroid/graphics/Canvas;IFF)V", "height", "c", "onFinishInflate", "()V", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "a", "(Lcom/afollestad/materialdialogs/MaterialDialog;)V", "", "showTop", "showBottom", "e", "(ZZ)V", "onAttachedToWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "onLayout", "(ZIIII)V", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "dispatchDraw", "I", "getMaxHeight", "()I", "setMaxHeight", "(I)V", "maxHeight", "value", "Z", "getDebugMode", "()Z", "setDebugMode", "(Z)V", "debugMode", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "[F", "getCornerRadii", "()[F", "setCornerRadii", "([F)V", "cornerRadii", "Landroid/graphics/Paint;", "debugPaint", "getFrameMarginVertical$core", "frameMarginVertical", "h", "getFrameMarginVerticalLess$core", "frameMarginVerticalLess", "Lcom/afollestad/materialdialogs/MaterialDialog;", "getDialog", "()Lcom/afollestad/materialdialogs/MaterialDialog;", "setDialog", "Lcom/afollestad/materialdialogs/internal/main/DialogTitleLayout;", "j", "Lcom/afollestad/materialdialogs/internal/main/DialogTitleLayout;", "getTitleLayout", "()Lcom/afollestad/materialdialogs/internal/main/DialogTitleLayout;", "setTitleLayout", "(Lcom/afollestad/materialdialogs/internal/main/DialogTitleLayout;)V", "titleLayout", "Lcom/afollestad/materialdialogs/internal/message/DialogContentLayout;", CampaignEx.JSON_KEY_AD_K, "Lcom/afollestad/materialdialogs/internal/message/DialogContentLayout;", "getContentLayout", "()Lcom/afollestad/materialdialogs/internal/message/DialogContentLayout;", "setContentLayout", "(Lcom/afollestad/materialdialogs/internal/message/DialogContentLayout;)V", "contentLayout", "Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;", "l", "Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;", "getButtonsLayout", "()Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;", "setButtonsLayout", "(Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;)V", "buttonsLayout", "Lcom/afollestad/materialdialogs/LayoutMode;", "m", "Lcom/afollestad/materialdialogs/LayoutMode;", "getLayoutMode", "()Lcom/afollestad/materialdialogs/LayoutMode;", "setLayoutMode", "(Lcom/afollestad/materialdialogs/LayoutMode;)V", "layoutMode", C13832nb.f102296q, "isButtonsLayoutAChild", "o", "windowHeight", "Landroid/graphics/Path;", TtmlNode.TAG_P, "Landroid/graphics/Path;", "cornerRadiusPath", "Landroid/graphics/RectF;", CampaignEx.JSON_KEY_AD_Q, "Landroid/graphics/RectF;", "cornerRadiusRect", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class DialogLayout extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int maxHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean debugMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float[] cornerRadii;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Paint debugPaint;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int frameMarginVertical;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int frameMarginVerticalLess;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public MaterialDialog dialog;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public DialogTitleLayout titleLayout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DialogContentLayout contentLayout;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private DialogActionButtonLayout buttonsLayout;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private LayoutMode layoutMode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isButtonsLayoutAChild;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int windowHeight;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Path cornerRadiusPath;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final RectF cornerRadiusRect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151745k(context, "context");
        this.cornerRadii = new float[0];
        MDUtil mDUtil = MDUtil.f50860a;
        this.frameMarginVertical = mDUtil.m43543d(this, R.dimen.f50577i);
        this.frameMarginVerticalLess = mDUtil.m43543d(this, R.dimen.f50578j);
        this.layoutMode = LayoutMode.WRAP_CONTENT;
        this.isButtonsLayoutAChild = true;
        this.windowHeight = -1;
        this.cornerRadiusPath = new Path();
        this.cornerRadiusRect = new RectF();
    }

    /* JADX INFO: renamed from: b */
    private final void m43489b(Canvas canvas, int i3, float f3, float f4, float f5, float f6, float f7) {
        canvas.drawRect(f4, f6, f5, f7, m43493g(i3, f3));
    }

    /* JADX INFO: renamed from: c */
    private final void m43490c(Canvas canvas, int i3, float f3, float f4) {
        m43492f(canvas, i3, 0.0f, getMeasuredWidth(), f3, f4);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m43491d(DialogLayout dialogLayout, Canvas canvas, int i3, float f3, float f4, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            f3 = dialogLayout.getMeasuredHeight();
        }
        if ((i4 & 4) != 0) {
            f4 = f3;
        }
        dialogLayout.m43490c(canvas, i3, f3, f4);
    }

    /* JADX INFO: renamed from: f */
    private final void m43492f(Canvas canvas, int i3, float f3, float f4, float f5, float f6) {
        canvas.drawLine(f3, f5, f4, f6, m43494h(this, i3, 0.0f, 2, null));
    }

    /* JADX INFO: renamed from: g */
    private final Paint m43493g(int color, float alpha) {
        if (this.debugPaint == null) {
            Paint paint = new Paint();
            paint.setStrokeWidth(DimensKt.m43529a(this, 1));
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            this.debugPaint = paint;
        }
        Paint paint2 = this.debugPaint;
        if (paint2 == null) {
            Intrinsics.m151756v();
        }
        paint2.setColor(color);
        setAlpha(alpha);
        return paint2;
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ Paint m43494h(DialogLayout dialogLayout, int i3, float f3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            f3 = 1.0f;
        }
        return dialogLayout.m43493g(i3, f3);
    }

    /* JADX INFO: renamed from: i */
    private final void m43495i(Canvas canvas, int i3, float f3, float f4) {
        m43492f(canvas, i3, f3, f4, 0.0f, getMeasuredHeight());
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ void m43496j(DialogLayout dialogLayout, Canvas canvas, int i3, float f3, float f4, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            f4 = f3;
        }
        dialogLayout.m43495i(canvas, i3, f3, f4);
    }

    /* JADX INFO: renamed from: a */
    public final void m43497a(MaterialDialog dialog) {
        Intrinsics.m151745k(dialog, "dialog");
        DialogTitleLayout dialogTitleLayout = this.titleLayout;
        if (dialogTitleLayout == null) {
            Intrinsics.m151734B("titleLayout");
        }
        dialogTitleLayout.setDialog(dialog);
        DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
        if (dialogActionButtonLayout != null) {
            dialogActionButtonLayout.setDialog(dialog);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.m151745k(canvas, "canvas");
        if (!(this.cornerRadii.length == 0)) {
            canvas.clipPath(this.cornerRadiusPath);
        }
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public final void m43498e(boolean showTop, boolean showBottom) {
        DialogTitleLayout dialogTitleLayout = this.titleLayout;
        if (dialogTitleLayout == null) {
            Intrinsics.m151734B("titleLayout");
        }
        dialogTitleLayout.setDrawDivider(showTop);
        DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
        if (dialogActionButtonLayout != null) {
            dialogActionButtonLayout.setDrawDivider(showBottom);
        }
    }

    @Nullable
    public final DialogActionButtonLayout getButtonsLayout() {
        return this.buttonsLayout;
    }

    @NotNull
    public final DialogContentLayout getContentLayout() {
        DialogContentLayout dialogContentLayout = this.contentLayout;
        if (dialogContentLayout == null) {
            Intrinsics.m151734B("contentLayout");
        }
        return dialogContentLayout;
    }

    @NotNull
    public final float[] getCornerRadii() {
        return this.cornerRadii;
    }

    public final boolean getDebugMode() {
        return this.debugMode;
    }

    @NotNull
    public final MaterialDialog getDialog() {
        MaterialDialog materialDialog = this.dialog;
        if (materialDialog == null) {
            Intrinsics.m151734B("dialog");
        }
        return materialDialog;
    }

    /* JADX INFO: renamed from: getFrameMarginVertical$core, reason: from getter */
    public final int getFrameMarginVertical() {
        return this.frameMarginVertical;
    }

    /* JADX INFO: renamed from: getFrameMarginVerticalLess$core, reason: from getter */
    public final int getFrameMarginVerticalLess() {
        return this.frameMarginVerticalLess;
    }

    @Override // android.view.ViewGroup
    @NotNull
    public final LayoutMode getLayoutMode() {
        return this.layoutMode;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    @NotNull
    public final DialogTitleLayout getTitleLayout() {
        DialogTitleLayout dialogTitleLayout = this.titleLayout;
        if (dialogTitleLayout == null) {
            Intrinsics.m151734B("titleLayout");
        }
        return dialogTitleLayout;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object systemService = getContext().getSystemService("window");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
        }
        this.windowHeight = ((Number) MDUtil.f50860a.m43544e((WindowManager) systemService).getSecond()).intValue();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151745k(canvas, "canvas");
        super.onDraw(canvas);
        if (this.debugMode) {
            m43496j(this, canvas, -16776961, DimensKt.m43529a(this, 24), 0.0f, 4, null);
            m43491d(this, canvas, -16776961, DimensKt.m43529a(this, 24), 0.0f, 4, null);
            m43496j(this, canvas, -16776961, getMeasuredWidth() - DimensKt.m43529a(this, 24), 0.0f, 4, null);
            DialogTitleLayout dialogTitleLayout = this.titleLayout;
            if (dialogTitleLayout == null) {
                Intrinsics.m151734B("titleLayout");
            }
            if (ViewsKt.m43563e(dialogTitleLayout)) {
                DialogTitleLayout dialogTitleLayout2 = this.titleLayout;
                if (dialogTitleLayout2 == null) {
                    Intrinsics.m151734B("titleLayout");
                }
                m43491d(this, canvas, -65536, dialogTitleLayout2.getBottom(), 0.0f, 4, null);
            }
            DialogContentLayout dialogContentLayout = this.contentLayout;
            if (dialogContentLayout == null) {
                Intrinsics.m151734B("contentLayout");
            }
            if (ViewsKt.m43563e(dialogContentLayout)) {
                DialogContentLayout dialogContentLayout2 = this.contentLayout;
                if (dialogContentLayout2 == null) {
                    Intrinsics.m151734B("contentLayout");
                }
                m43491d(this, canvas, -256, dialogContentLayout2.getTop(), 0.0f, 4, null);
            }
            if (DialogActionButtonLayoutKt.m43458a(this.buttonsLayout)) {
                m43496j(this, canvas, -16711681, ViewsKt.m43562d(this) ? DimensKt.m43529a(this, 8) : getMeasuredWidth() - DimensKt.m43529a(this, 8), 0.0f, 4, null);
                DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
                if (dialogActionButtonLayout == null || !dialogActionButtonLayout.getStackButtons()) {
                    DialogActionButtonLayout dialogActionButtonLayout2 = this.buttonsLayout;
                    if (dialogActionButtonLayout2 != null) {
                        if (dialogActionButtonLayout2 == null) {
                            Intrinsics.m151756v();
                        }
                        for (DialogActionButton dialogActionButton : dialogActionButtonLayout2.getVisibleButtons()) {
                            DialogActionButtonLayout dialogActionButtonLayout3 = this.buttonsLayout;
                            if (dialogActionButtonLayout3 == null) {
                                Intrinsics.m151756v();
                            }
                            float top = dialogActionButtonLayout3.getTop() + dialogActionButton.getTop() + DimensKt.m43529a(this, 8);
                            DialogActionButtonLayout dialogActionButtonLayout4 = this.buttonsLayout;
                            if (dialogActionButtonLayout4 == null) {
                                Intrinsics.m151756v();
                            }
                            m43489b(canvas, -16711681, 0.4f, dialogActionButton.getLeft() + DimensKt.m43529a(this, 4), dialogActionButton.getRight() - DimensKt.m43529a(this, 4), top, dialogActionButtonLayout4.getBottom() - DimensKt.m43529a(this, 8));
                        }
                        DialogActionButtonLayout dialogActionButtonLayout5 = this.buttonsLayout;
                        if (dialogActionButtonLayout5 == null) {
                            Intrinsics.m151756v();
                        }
                        m43491d(this, canvas, -65281, dialogActionButtonLayout5.getTop(), 0.0f, 4, null);
                        float measuredHeight = getMeasuredHeight() - (DimensKt.m43529a(this, 52) - DimensKt.m43529a(this, 8));
                        float measuredHeight2 = getMeasuredHeight() - DimensKt.m43529a(this, 8);
                        m43491d(this, canvas, -65536, measuredHeight, 0.0f, 4, null);
                        m43491d(this, canvas, -65536, measuredHeight2, 0.0f, 4, null);
                        m43491d(this, canvas, -16776961, measuredHeight - DimensKt.m43529a(this, 8), 0.0f, 4, null);
                        return;
                    }
                    return;
                }
                DialogActionButtonLayout dialogActionButtonLayout6 = this.buttonsLayout;
                if (dialogActionButtonLayout6 == null) {
                    Intrinsics.m151756v();
                }
                float top2 = dialogActionButtonLayout6.getTop() + DimensKt.m43529a(this, 8);
                DialogActionButtonLayout dialogActionButtonLayout7 = this.buttonsLayout;
                if (dialogActionButtonLayout7 == null) {
                    Intrinsics.m151756v();
                }
                float fM43529a = top2;
                for (DialogActionButton dialogActionButton2 : dialogActionButtonLayout7.getVisibleButtons()) {
                    float fM43529a2 = fM43529a + DimensKt.m43529a(this, 36);
                    m43489b(canvas, -16711681, 0.4f, dialogActionButton2.getLeft(), getMeasuredWidth() - DimensKt.m43529a(this, 8), fM43529a, fM43529a2);
                    fM43529a = fM43529a2 + DimensKt.m43529a(this, 16);
                }
                DialogActionButtonLayout dialogActionButtonLayout8 = this.buttonsLayout;
                if (dialogActionButtonLayout8 == null) {
                    Intrinsics.m151756v();
                }
                m43491d(this, canvas, -16776961, dialogActionButtonLayout8.getTop(), 0.0f, 4, null);
                DialogActionButtonLayout dialogActionButtonLayout9 = this.buttonsLayout;
                if (dialogActionButtonLayout9 == null) {
                    Intrinsics.m151756v();
                }
                float top3 = dialogActionButtonLayout9.getTop() + DimensKt.m43529a(this, 8);
                float measuredHeight3 = getMeasuredHeight() - DimensKt.m43529a(this, 8);
                m43491d(this, canvas, -65536, top3, 0.0f, 4, null);
                m43491d(this, canvas, -65536, measuredHeight3, 0.0f, 4, null);
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.f50596k);
        Intrinsics.m151740f(viewFindViewById, "findViewById(R.id.md_title_layout)");
        this.titleLayout = (DialogTitleLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f50591f);
        Intrinsics.m151740f(viewFindViewById2, "findViewById(R.id.md_content_layout)");
        this.contentLayout = (DialogContentLayout) viewFindViewById2;
        this.buttonsLayout = (DialogActionButtonLayout) findViewById(R.id.f50586a);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int measuredHeight;
        int measuredWidth = getMeasuredWidth();
        DialogTitleLayout dialogTitleLayout = this.titleLayout;
        if (dialogTitleLayout == null) {
            Intrinsics.m151734B("titleLayout");
        }
        int measuredHeight2 = dialogTitleLayout.getMeasuredHeight();
        DialogTitleLayout dialogTitleLayout2 = this.titleLayout;
        if (dialogTitleLayout2 == null) {
            Intrinsics.m151734B("titleLayout");
        }
        dialogTitleLayout2.layout(0, 0, measuredWidth, measuredHeight2);
        if (this.isButtonsLayoutAChild) {
            int measuredHeight3 = getMeasuredHeight();
            DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
            measuredHeight = measuredHeight3 - (dialogActionButtonLayout != null ? dialogActionButtonLayout.getMeasuredHeight() : 0);
            if (DialogActionButtonLayoutKt.m43458a(this.buttonsLayout)) {
                int measuredWidth2 = getMeasuredWidth();
                int measuredHeight4 = getMeasuredHeight();
                DialogActionButtonLayout dialogActionButtonLayout2 = this.buttonsLayout;
                if (dialogActionButtonLayout2 == null) {
                    Intrinsics.m151756v();
                }
                dialogActionButtonLayout2.layout(0, measuredHeight, measuredWidth2, measuredHeight4);
            }
        } else {
            measuredHeight = getMeasuredHeight();
        }
        int measuredWidth3 = getMeasuredWidth();
        DialogContentLayout dialogContentLayout = this.contentLayout;
        if (dialogContentLayout == null) {
            Intrinsics.m151734B("contentLayout");
        }
        dialogContentLayout.layout(0, measuredHeight2, measuredWidth3, measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int i3 = this.maxHeight;
        if (1 <= i3 && size2 > i3) {
            size2 = i3;
        }
        DialogTitleLayout dialogTitleLayout = this.titleLayout;
        if (dialogTitleLayout == null) {
            Intrinsics.m151734B("titleLayout");
        }
        dialogTitleLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (DialogActionButtonLayoutKt.m43458a(this.buttonsLayout)) {
            DialogActionButtonLayout dialogActionButtonLayout = this.buttonsLayout;
            if (dialogActionButtonLayout == null) {
                Intrinsics.m151756v();
            }
            dialogActionButtonLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        DialogTitleLayout dialogTitleLayout2 = this.titleLayout;
        if (dialogTitleLayout2 == null) {
            Intrinsics.m151734B("titleLayout");
        }
        int measuredHeight = dialogTitleLayout2.getMeasuredHeight();
        DialogActionButtonLayout dialogActionButtonLayout2 = this.buttonsLayout;
        int measuredHeight2 = size2 - (measuredHeight + (dialogActionButtonLayout2 != null ? dialogActionButtonLayout2.getMeasuredHeight() : 0));
        DialogContentLayout dialogContentLayout = this.contentLayout;
        if (dialogContentLayout == null) {
            Intrinsics.m151734B("contentLayout");
        }
        dialogContentLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2, Integer.MIN_VALUE));
        if (this.layoutMode == LayoutMode.WRAP_CONTENT) {
            DialogTitleLayout dialogTitleLayout3 = this.titleLayout;
            if (dialogTitleLayout3 == null) {
                Intrinsics.m151734B("titleLayout");
            }
            int measuredHeight3 = dialogTitleLayout3.getMeasuredHeight();
            DialogContentLayout dialogContentLayout2 = this.contentLayout;
            if (dialogContentLayout2 == null) {
                Intrinsics.m151734B("contentLayout");
            }
            int measuredHeight4 = measuredHeight3 + dialogContentLayout2.getMeasuredHeight();
            DialogActionButtonLayout dialogActionButtonLayout3 = this.buttonsLayout;
            setMeasuredDimension(size, measuredHeight4 + (dialogActionButtonLayout3 != null ? dialogActionButtonLayout3.getMeasuredHeight() : 0));
        } else {
            setMeasuredDimension(size, this.windowHeight);
        }
        if (this.cornerRadii.length == 0) {
            return;
        }
        RectF rectF = this.cornerRadiusRect;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        rectF.bottom = getMeasuredHeight();
        this.cornerRadiusPath.addRoundRect(this.cornerRadiusRect, this.cornerRadii, Path.Direction.CW);
    }

    public final void setButtonsLayout(@Nullable DialogActionButtonLayout dialogActionButtonLayout) {
        this.buttonsLayout = dialogActionButtonLayout;
    }

    public final void setContentLayout(@NotNull DialogContentLayout dialogContentLayout) {
        Intrinsics.m151745k(dialogContentLayout, "<set-?>");
        this.contentLayout = dialogContentLayout;
    }

    public final void setCornerRadii(@NotNull float[] value) {
        Intrinsics.m151745k(value, "value");
        this.cornerRadii = value;
        if (!this.cornerRadiusPath.isEmpty()) {
            this.cornerRadiusPath.reset();
        }
        invalidate();
    }

    public final void setDebugMode(boolean z2) {
        this.debugMode = z2;
        setWillNotDraw(!z2);
    }

    public final void setDialog(@NotNull MaterialDialog materialDialog) {
        Intrinsics.m151745k(materialDialog, "<set-?>");
        this.dialog = materialDialog;
    }

    public final void setLayoutMode(@NotNull LayoutMode layoutMode) {
        Intrinsics.m151745k(layoutMode, "<set-?>");
        this.layoutMode = layoutMode;
    }

    public final void setMaxHeight(int i3) {
        this.maxHeight = i3;
    }

    public final void setTitleLayout(@NotNull DialogTitleLayout dialogTitleLayout) {
        Intrinsics.m151745k(dialogTitleLayout, "<set-?>");
        this.titleLayout = dialogTitleLayout;
    }
}
