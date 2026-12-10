package com.yandex.div.core.view2.divs.widgets;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.android.billingclient.api.BillingClient;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.actions.DivActionTypedUtilsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.internal.widget.SuperLineHeightEditText;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBorder;
import com.yandex.div2.DivInput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0010\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u001d\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u0011J*\u0010!\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096\u0001¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096\u0001¢\u0006\u0004\b%\u0010$J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J/\u00102\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u0015H\u0014¢\u0006\u0004\b2\u00103J)\u00109\u001a\u00020\r2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u00152\b\u00108\u001a\u0004\u0018\u000107H\u0014¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\r2\u0006\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b?\u0010>J\u0017\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u000204H\u0016¢\u0006\u0004\bA\u0010BJ%\u0010F\u001a\u00020\r2\u0014\u0010E\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0004\u0012\u00020\r0CH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\rH\u0016¢\u0006\u0004\bH\u0010\u0011R\u001c\u0010N\u001a\u0004\u0018\u00010I8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR(\u0010Y\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0004\u0012\u00020\r0C0W8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bF\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Z8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010&8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bH\u0010]R\u0016\u0010a\u001a\u0002048\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b_\u0010`R*\u0010g\u001a\u0002042\u0006\u0010b\u001a\u0002048\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010`\u001a\u0004\bd\u0010e\"\u0004\bf\u0010BR*\u0010k\u001a\u0002042\u0006\u0010b\u001a\u0002048\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\bh\u0010`\u001a\u0004\bi\u0010e\"\u0004\bj\u0010BR\u0014\u0010n\u001a\u00020\u00158SX\u0092\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u001e\u0010t\u001a\u0004\u0018\u00010o8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001e\u0010y\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u001c\u0010{\u001a\u0002048\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b/\u0010e\"\u0004\bz\u0010BR\u0014\u0010}\u001a\u0002048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b|\u0010eR\u001d\u0010\u0080\u0001\u001a\u0002048\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b~\u0010e\"\u0004\b\u007f\u0010BR\u001d\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0W8\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivInputView;", "Lcom/yandex/div/internal/widget/SuperLineHeightEditText;", "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", "Lcom/yandex/div2/DivInput;", "Lcom/yandex/div/core/view2/divs/widgets/DivAnimator;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/yandex/div/core/Disposable;", "subscription", "", "c", "(Lcom/yandex/div/core/Disposable;)V", "f", "()V", "Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;", "getDivBorderDrawer", "()Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;", "", "width", "height", TtmlNode.TAG_P, "(II)V", "release", "Lcom/yandex/div2/DivBorder;", "border", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "e", "(Lcom/yandex/div2/DivBorder;Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "j", "(Landroid/view/View;)V", "i", "", "hint", "setInputHint", "(Ljava/lang/String;)V", "", "contentDescription", "setContentDescription", "(Ljava/lang/CharSequence;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "", "focused", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "dispatchDraw", "focusable", "setFocusable", "(Z)V", "Lkotlin/Function1;", "Landroid/text/Editable;", "action", "o", "(Lkotlin/jvm/functions/Function1;)V", CampaignEx.JSON_KEY_AD_Q, "Landroid/graphics/drawable/Drawable;", "m", "Landroid/graphics/drawable/Drawable;", "getNativeBackground$div_release", "()Landroid/graphics/drawable/Drawable;", "nativeBackground", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", C13832nb.f102296q, "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "getFocusTracker$div_release", "()Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "setFocusTracker$div_release", "(Lcom/yandex/div/core/view2/reuse/InputFocusTracker;)V", "focusTracker", "", "Ljava/util/List;", "onTextChangedActions", "Landroid/text/TextWatcher;", "Landroid/text/TextWatcher;", "textChangeWatcher", "Ljava/lang/String;", "_hint", "r", "Z", "_isFocusable", "value", "s", "getEnabled", "()Z", "setEnabled$div_release", "enabled", "t", "getAccessibilityEnabled$div_release", "setAccessibilityEnabled$div_release", "accessibilityEnabled", "getNativeBackgroundResId", "()I", "nativeBackgroundResId", "Lcom/yandex/div/core/view2/BindingContext;", "getBindingContext", "()Lcom/yandex/div/core/view2/BindingContext;", "setBindingContext", "(Lcom/yandex/div/core/view2/BindingContext;)V", "bindingContext", "getDiv", "()Lcom/yandex/div2/DivInput;", "setDiv", "(Lcom/yandex/div2/DivInput;)V", TtmlNode.TAG_DIV, "setDrawing", "isDrawing", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isTransient", "getNeedClipping", "setNeedClipping", "needClipping", "getSubscriptions", "()Ljava/util/List;", BillingClient.FeatureType.SUBSCRIPTIONS, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivInputView extends SuperLineHeightEditText implements DivHolderView<DivInput>, DivAnimator {

    /* JADX INFO: renamed from: l */
    private final /* synthetic */ DivHolderViewMixin f133968l;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Drawable nativeBackground;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private InputFocusTracker focusTracker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final List onTextChangedActions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private TextWatcher textChangeWatcher;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String _hint;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean _isFocusable;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean accessibilityEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
        this.f133968l = new DivHolderViewMixin();
        this.nativeBackground = ContextCompat.getDrawable(context, getNativeBackgroundResId());
        this.onTextChangedActions = new ArrayList();
        this._isFocusable = true;
        this.enabled = true;
    }

    public /* synthetic */ DivInputView(Context context, AttributeSet attributeSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet);
    }

    @DrawableRes
    private int getNativeBackgroundResId() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.editTextBackground, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: b */
    public boolean mo122295b() {
        return this.f133968l.mo122295b();
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: c */
    public void mo120776c(Disposable subscription) {
        this.f133968l.mo120776c(subscription);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Unit unit;
        Intrinsics.m151744j(canvas, "canvas");
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (!getIsDrawing()) {
            DivBorderDrawer borderDrawer = getBorderDrawer();
            if (borderDrawer != null) {
                float f3 = scrollX;
                float f4 = scrollY;
                int iSave = canvas.save();
                try {
                    canvas.translate(f3, f4);
                    borderDrawer.m122267k(canvas);
                    canvas.translate(-f3, -f4);
                    super.dispatchDraw(canvas);
                    canvas.translate(f3, f4);
                    borderDrawer.m122268l(canvas);
                    canvas.restoreToCount(iSave);
                    unit = Unit.f175455a;
                } catch (Throwable th) {
                    canvas.restoreToCount(iSave);
                    throw th;
                }
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Unit unit;
        Intrinsics.m151744j(canvas, "canvas");
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        setDrawing(true);
        DivBorderDrawer borderDrawer = getBorderDrawer();
        if (borderDrawer != null) {
            float f3 = scrollX;
            float f4 = scrollY;
            int iSave = canvas.save();
            try {
                canvas.translate(f3, f4);
                borderDrawer.m122267k(canvas);
                canvas.translate(-f3, -f4);
                super.draw(canvas);
                canvas.translate(f3, f4);
                borderDrawer.m122268l(canvas);
                canvas.restoreToCount(iSave);
                unit = Unit.f175455a;
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            super.draw(canvas);
        }
        setDrawing(false);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    /* JADX INFO: renamed from: e */
    public void mo122291e(DivBorder border, View view, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        this.f133968l.mo122291e(border, view, resolver);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: f */
    public void mo120777f() {
        this.f133968l.mo120777f();
    }

    /* JADX INFO: renamed from: getAccessibilityEnabled$div_release, reason: from getter */
    public boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    @Nullable
    public BindingContext getBindingContext() {
        return this.f133968l.getBindingContext();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    @Nullable
    public DivInput getDiv() {
        return (DivInput) this.f133968l.getDiv();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    @Nullable
    /* JADX INFO: renamed from: getDivBorderDrawer */
    public DivBorderDrawer getBorderDrawer() {
        return this.f133968l.getBorderDrawer();
    }

    public boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* JADX INFO: renamed from: getFocusTracker$div_release, reason: from getter */
    public InputFocusTracker getFocusTracker() {
        return this.focusTracker;
    }

    @Nullable
    /* JADX INFO: renamed from: getNativeBackground$div_release, reason: from getter */
    public Drawable getNativeBackground() {
        return this.nativeBackground;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public boolean getNeedClipping() {
        return this.f133968l.getNeedClipping();
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    @NotNull
    /* JADX INFO: renamed from: getSubscriptions */
    public List<Disposable> getCom.android.billingclient.api.BillingClient.FeatureType.SUBSCRIPTIONS java.lang.String() {
        return this.f133968l.getCom.android.billingclient.api.BillingClient.FeatureType.SUBSCRIPTIONS java.lang.String();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    /* JADX INFO: renamed from: h */
    public boolean getIsDrawing() {
        return this.f133968l.getIsDrawing();
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: i */
    public void mo122296i(View view) {
        Intrinsics.m151744j(view, "view");
        this.f133968l.mo122296i(view);
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: j */
    public void mo122297j(View view) {
        Intrinsics.m151744j(view, "view");
        this.f133968l.mo122297j(view);
    }

    /* JADX INFO: renamed from: o */
    public void m122308o(Function1 action) {
        Intrinsics.m151744j(action, "action");
        if (this.textChangeWatcher == null) {
            TextWatcher textWatcher = new TextWatcher() { // from class: com.yandex.div.core.view2.divs.widgets.DivInputView$addAfterTextChangeAction$$inlined$doAfterTextChanged$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s2) {
                    Iterator it = this.f133977b.onTextChangedActions.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(s2);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }
            };
            addTextChangedListener(textWatcher);
            this.textChangeWatcher = textWatcher;
        }
        this.onTextChangedActions.add(action);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        InputFocusTracker focusTracker = getFocusTracker();
        if (focusTracker != null) {
            focusTracker.m122515c(getTag(), this, focused);
        }
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        if (focused) {
            DivActionTypedUtilsKt.m120137e(this);
        } else {
            DivActionTypedUtilsKt.m120133a(this);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w2, int h3, int oldw, int oldh) {
        super.onSizeChanged(w2, h3, oldw, oldh);
        m122309p(w2, h3);
    }

    /* JADX INFO: renamed from: p */
    public void m122309p(int width, int height) {
        this.f133968l.m122303a(width, height);
    }

    /* JADX INFO: renamed from: q */
    public void m122310q() {
        removeTextChangedListener(this.textChangeWatcher);
        this.onTextChangedActions.clear();
        this.textChangeWatcher = null;
    }

    @Override // com.yandex.div.core.view2.Releasable
    public void release() {
        this.f133968l.release();
    }

    public void setAccessibilityEnabled$div_release(boolean z2) {
        this.accessibilityEnabled = z2;
        setInputHint(this._hint);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public void setBindingContext(@Nullable BindingContext bindingContext) {
        this.f133968l.setBindingContext(bindingContext);
    }

    @Override // android.view.View
    public void setContentDescription(@Nullable CharSequence contentDescription) {
        super.setContentDescription(contentDescription);
        setInputHint(this._hint);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public void setDiv(@Nullable DivInput divInput) {
        this.f133968l.setDiv(divInput);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public void setDrawing(boolean z2) {
        this.f133968l.setDrawing(z2);
    }

    public void setEnabled$div_release(boolean z2) {
        this.enabled = z2;
        setFocusable(this._isFocusable);
    }

    public void setFocusTracker$div_release(@Nullable InputFocusTracker inputFocusTracker) {
        this.focusTracker = inputFocusTracker;
    }

    @Override // android.view.View
    public void setFocusable(boolean focusable) {
        this._isFocusable = focusable;
        boolean z2 = focusable && getEnabled();
        super.setFocusable(z2);
        setFocusableInTouchMode(z2);
    }

    public void setInputHint(@Nullable String hint) {
        CharSequence contentDescription;
        this._hint = hint;
        CharSequence contentDescription2 = hint;
        if (getAccessibilityEnabled()) {
            if ((hint == null || hint.length() == 0) && ((contentDescription = getContentDescription()) == null || contentDescription.length() == 0)) {
                contentDescription2 = null;
            } else if (hint == null || hint.length() == 0) {
                contentDescription2 = getContentDescription();
            } else {
                CharSequence contentDescription3 = getContentDescription();
                contentDescription2 = hint;
                if (contentDescription3 != null) {
                    contentDescription2 = hint;
                    if (contentDescription3.length() != 0) {
                        contentDescription2 = StringsKt.m158050r1(hint, '.') + ". " + ((Object) getContentDescription());
                    }
                }
            }
        }
        setHint(contentDescription2);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public void setNeedClipping(boolean z2) {
        this.f133968l.setNeedClipping(z2);
    }
}
