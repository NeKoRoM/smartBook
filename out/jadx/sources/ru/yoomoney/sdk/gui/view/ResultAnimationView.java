package ru.yoomoney.sdk.gui.view;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.core.content.ContextCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010 \u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010)\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u001c\u0010/\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00101\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00107\u001a\n ,*\u0004\u0018\u000102028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010(R\u0016\u0010?\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010(R\u0016\u0010A\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010(R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, m150671d2 = {"Lru/yoomoney/sdk/gui/view/ResultAnimationView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "a", "", "g", "(Landroid/content/res/TypedArray;)V", "Landroid/graphics/Canvas;", "canvas", "", TtmlNode.CENTER, "c", "(Landroid/graphics/Canvas;F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "onDraw", "(Landroid/graphics/Canvas;)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getBackgroundTint", "()I", "setBackgroundTint", "(I)V", "backgroundTint", "getIconTint", "setIconTint", "iconTint", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "f", "F", "iconSizeDefault", "circleSizeDefault", "Landroid/animation/PropertyValuesHolder;", "kotlin.jvm.PlatformType", "h", "Landroid/animation/PropertyValuesHolder;", "iconSizeHolder", "i", "circleSizeHolder", "Landroid/animation/ValueAnimator;", "j", "Landroid/animation/ValueAnimator;", "iconAnimator", CampaignEx.JSON_KEY_AD_K, "overlapAnimator", "Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat;", "l", "Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat;", "icon", "m", "circleRadius", C13832nb.f102296q, "iconSize", "o", "overlapSize", "", TtmlNode.TAG_P, "Z", "drawIcon", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ResultAnimationView extends View {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int backgroundTint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int iconTint;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Paint paint;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float iconSizeDefault;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float circleSizeDefault;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final PropertyValuesHolder iconSizeHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final PropertyValuesHolder circleSizeHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ValueAnimator iconAnimator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ValueAnimator overlapAnimator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private VectorDrawableCompat icon;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float circleRadius;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float iconSize;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float overlapSize;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean drawIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ResultAnimationView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultAnimationView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.backgroundTint = GuiContextExtensions.m166265e(context, R.attr.f189788f);
        this.iconTint = ContextCompat.getColor(context, R.color.f189821m);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.paint = paint;
        float fM166261a = GuiContextExtensions.m166261a(context, 18.0f);
        this.iconSizeDefault = fM166261a;
        float fM166261a2 = GuiContextExtensions.m166261a(context, 60.0f);
        this.circleSizeDefault = fM166261a2;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("iconSize", 0.0f, fM166261a);
        this.iconSizeHolder = propertyValuesHolderOfFloat;
        float f3 = 2;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("circleSize", 0.0f, fM166261a2 / f3);
        this.circleSizeHolder = propertyValuesHolderOfFloat2;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setValues(propertyValuesHolderOfFloat2, propertyValuesHolderOfFloat);
        valueAnimator.setInterpolator(new OvershootInterpolator());
        valueAnimator.setDuration(300L);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.yoomoney.sdk.gui.view.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ResultAnimationView.m166297f(this.f190316a, valueAnimator2);
            }
        });
        this.iconAnimator = valueAnimator;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fM166261a / f3, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.yoomoney.sdk.gui.view.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ResultAnimationView.m166299h(this.f190317a, valueAnimator2);
            }
        });
        this.overlapAnimator = valueAnimatorOfFloat;
        TypedArray it = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190185t3, i3, 0);
        Intrinsics.m151743i(it, "it");
        m166298g(it);
    }

    public /* synthetic */ ResultAnimationView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189771C : i3);
    }

    /* JADX INFO: renamed from: c */
    private final void m166294c(Canvas canvas, float center) {
        canvas.drawCircle(center, center, this.circleRadius, this.paint);
    }

    /* JADX INFO: renamed from: d */
    private final void m166295d(Canvas canvas, float center) {
        VectorDrawableCompat vectorDrawableCompat;
        if (!this.drawIcon || (vectorDrawableCompat = this.icon) == null) {
            return;
        }
        float f3 = this.iconSize;
        int i3 = (int) (center - f3);
        int i4 = (int) (center + f3);
        vectorDrawableCompat.setBounds(i3, i3, i4, i4);
        DrawableExtensions.m166259a(vectorDrawableCompat, this.iconTint);
        vectorDrawableCompat.draw(canvas);
    }

    /* JADX INFO: renamed from: e */
    private final void m166296e(Canvas canvas, float center) {
        float f3 = (this.iconSize / 2) + 15;
        float f4 = center + f3;
        canvas.drawRect(f4 - this.overlapSize, center - f3, f4, f4, this.paint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m166297f(ResultAnimationView this$0, ValueAnimator it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(it, "it");
        Object animatedValue = it.getAnimatedValue("circleSize");
        Intrinsics.m151742h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.circleRadius = ((Float) animatedValue).floatValue();
        Object animatedValue2 = it.getAnimatedValue("iconSize");
        Intrinsics.m151742h(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        this$0.iconSize = ((Float) animatedValue2).floatValue();
        this$0.invalidate();
    }

    /* JADX INFO: renamed from: g */
    private final void m166298g(TypedArray a3) {
        setBackgroundTint(a3.getColor(R.styleable.f190190u3, this.backgroundTint));
        this.iconTint = a3.getColor(R.styleable.f190195v3, this.iconTint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m166299h(ResultAnimationView this$0, ValueAnimator it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.m151742h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.overlapSize = ((Float) animatedValue).floatValue();
    }

    public final int getBackgroundTint() {
        return this.backgroundTint;
    }

    public final int getIconTint() {
        return this.iconTint;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas == null || this.icon == null) {
            return;
        }
        float width = getWidth() / 2;
        m166294c(canvas, width);
        m166295d(canvas, width);
        m166296e(canvas, width);
    }

    public final void setBackgroundTint(int i3) {
        this.backgroundTint = i3;
        this.paint.setColor(i3);
    }

    public final void setIconTint(int i3) {
        this.iconTint = i3;
    }
}
