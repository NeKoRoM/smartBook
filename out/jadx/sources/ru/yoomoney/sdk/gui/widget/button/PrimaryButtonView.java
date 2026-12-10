package ru.yoomoney.sdk.gui.widget.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DeviceUtilKt;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.TypedArrayExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001aH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\n2\b\b\u0001\u0010-\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u001a¢\u0006\u0004\b1\u0010,J\u0017\u00103\u001a\u00020\n2\b\b\u0001\u00102\u001a\u00020\u0006¢\u0006\u0004\b3\u0010/J\u0015\u00103\u001a\u00020\n2\u0006\u00105\u001a\u000204¢\u0006\u0004\b3\u00106J\u0015\u00107\u001a\u00020\n2\u0006\u00102\u001a\u000204¢\u0006\u0004\b7\u00106J-\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR.\u0010F\u001a\u0004\u0018\u0001042\b\u0010E\u001a\u0004\u0018\u0001048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u00106R.\u0010L\u001a\u0004\u0018\u00010K2\b\u0010E\u001a\u0004\u0018\u00010K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR(\u0010V\u001a\u0004\u0018\u00010R2\b\u0010E\u001a\u0004\u0018\u00010R8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\b.\u0010UR$\u0010Y\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010X\"\u0004\b7\u0010/¨\u0006Z"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/button/PrimaryButtonView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Landroid/content/res/TypedArray;", "typedArray", "Landroid/widget/ProgressBar;", "a", "(Landroid/content/res/TypedArray;)Landroid/widget/ProgressBar;", "Landroid/view/View;", "child", "addView", "(Landroid/view/View;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "onLayout", "(ZIIII)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/View$OnLongClickListener;", "setOnLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "hasOnClickListeners", "()Z", "enabled", "setEnabled", "(Z)V", "textRes", "setText", "(I)V", C13467f5.f100134u, "showProgress", "color", "setSchemeColor", "Landroid/content/res/ColorStateList;", "colorStateList", "(Landroid/content/res/ColorStateList;)V", "setTextColor", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setButtonPadding", "(IIII)V", "Landroidx/appcompat/widget/AppCompatButton;", "button", "Landroidx/appcompat/widget/AppCompatButton;", NotificationCompat.CATEGORY_PROGRESS, "Landroid/widget/ProgressBar;", "progressSize", "I", "value", "iconStateColor", "Landroid/content/res/ColorStateList;", "getIconStateColor", "()Landroid/content/res/ColorStateList;", "setIconStateColor", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "", "getText", "()Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", "text", "getTextColor", "()I", "textColor", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class PrimaryButtonView extends ViewGroup {

    @NotNull
    private final AppCompatButton button;

    @Nullable
    private Drawable icon;

    @Nullable
    private ColorStateList iconStateColor;

    @NotNull
    private final ProgressBar progress;
    private final int progressSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PrimaryButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryButtonView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190072W1, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…,\n            0\n        )");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f190084Z1, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f190089a2, 0);
        this.progressSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f190114f2, -2);
        if (getBackground() == null) {
            setBackground(ButtonUtilsKt.m166397k(context, null, 2, null));
        }
        AppCompatButton appCompatButton = new AppCompatButton(context);
        appCompatButton.setSingleLine();
        appCompatButton.setGravity(17);
        appCompatButton.setEllipsize(TextUtils.TruncateAt.END);
        appCompatButton.setTransformationMethod(null);
        appCompatButton.setCompoundDrawablePadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f190076X1, 0));
        appCompatButton.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        appCompatButton.setBackground(null);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f190080Y1, 0);
        if (resourceId != 0) {
            TextViewCompat.m28767o(appCompatButton, resourceId);
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.f190124h2);
        if (colorStateList != null) {
            appCompatButton.setTextColor(colorStateList);
        }
        this.button = appCompatButton;
        ProgressBar progressBarM166411a = m166411a(typedArrayObtainStyledAttributes);
        this.progress = progressBarM166411a;
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f190094b2, true));
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.f190119g2);
        if (text != null) {
            setText(text);
        }
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.f190104d2);
        if (colorStateList2 != null) {
            setIconStateColor(colorStateList2);
        }
        Drawable drawableM166270a = TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190099c2);
        if (drawableM166270a != null) {
            setIcon(drawableM166270a);
        }
        addView(appCompatButton);
        addView(progressBarM166411a);
        typedArrayObtainStyledAttributes.recycle();
        setAddStatesFromChildren(true);
    }

    public /* synthetic */ PrimaryButtonView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189769A : i3);
    }

    /* JADX INFO: renamed from: a */
    private final ProgressBar m166411a(TypedArray typedArray) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f189936i, (ViewGroup) this, false);
        Intrinsics.m151742h(viewInflate, "null cannot be cast to non-null type android.widget.ProgressBar");
        ProgressBar progressBar = (ProgressBar) viewInflate;
        int color = typedArray.getColor(R.styleable.f190109e2, ContextCompat.getColor(progressBar.getContext(), R.color.f189819k));
        if (DeviceUtilKt.m166256a()) {
            progressBar.setIndeterminateTintList(ColorStateList.valueOf(color));
        } else {
            Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
            Intrinsics.m151743i(indeterminateDrawable, "indeterminateDrawable");
            DrawableExtensions.m166259a(indeterminateDrawable, color);
        }
        ViewExtensions.m166275e(progressBar);
        return progressBar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: b */
    private final void m166412b() {
        Drawable drawableM166260b;
        ColorStateList colorStateList = this.iconStateColor;
        if (colorStateList == null) {
            drawableM166260b = this.icon;
        } else {
            Drawable drawable = this.icon;
            drawableM166260b = drawable != null ? DrawableExtensions.m166260b(drawable, colorStateList) : null;
            if (drawableM166260b == null) {
                drawableM166260b = this.icon;
            }
        }
        this.button.setCompoundDrawablesWithIntrinsicBounds(drawableM166260b, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.view.ViewGroup
    public final void addView(@Nullable View child) {
        super.addView(child);
    }

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    @Nullable
    public final ColorStateList getIconStateColor() {
        return this.iconStateColor;
    }

    @Nullable
    public final CharSequence getText() {
        return this.button.getText();
    }

    public final int getTextColor() {
        return this.button.getCurrentTextColor();
    }

    @Override // android.view.View
    public boolean hasOnClickListeners() {
        return this.button.hasOnClickListeners();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
        this.button.layout(0, 0, getWidth(), getHeight());
        int width = (getWidth() - this.progress.getMeasuredWidth()) / 2;
        int height = (getHeight() - this.progress.getMeasuredHeight()) / 2;
        ProgressBar progressBar = this.progress;
        progressBar.layout(width, height, progressBar.getMeasuredWidth() + width, this.progress.getMeasuredHeight() + height);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.button.measure(widthMeasureSpec, heightMeasureSpec);
        this.progress.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, getPaddingLeft() + getPaddingRight(), this.progressSize), ViewGroup.getChildMeasureSpec(heightMeasureSpec, getPaddingTop() + getPaddingBottom(), this.progressSize));
        setMeasuredDimension(View.resolveSize(Math.max(this.button.getMeasuredWidth(), this.progress.getMeasuredWidth()), widthMeasureSpec), View.resolveSize(Math.max(this.button.getMeasuredHeight(), this.progress.getMeasuredHeight()), heightMeasureSpec));
    }

    public final void setButtonPadding(int left, int top, int right, int bottom) {
        this.button.setPadding(left, top, right, bottom);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.button.setEnabled(enabled);
        this.progress.setEnabled(enabled);
    }

    public final void setIcon(@Nullable Drawable drawable) {
        this.icon = drawable;
        m166412b();
    }

    public final void setIconStateColor(@Nullable ColorStateList colorStateList) {
        this.iconStateColor = colorStateList;
        m166412b();
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener listener) {
        this.button.setOnClickListener(listener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(@Nullable View.OnLongClickListener listener) {
        this.button.setOnLongClickListener(listener);
    }

    public final void setSchemeColor(@ColorInt int color) {
        this.button.setTextColor(color);
        Drawable indeterminateDrawable = this.progress.getIndeterminateDrawable();
        Intrinsics.m151743i(indeterminateDrawable, "progress.indeterminateDrawable");
        DrawableExtensions.m166259a(indeterminateDrawable, color);
    }

    public final void setSchemeColor(@NotNull ColorStateList colorStateList) {
        Intrinsics.m151744j(colorStateList, "colorStateList");
        this.button.setTextColor(colorStateList);
        Drawable indeterminateDrawable = this.progress.getIndeterminateDrawable();
        Intrinsics.m151743i(indeterminateDrawable, "progress.indeterminateDrawable");
        DrawableExtensions.m166260b(indeterminateDrawable, colorStateList);
    }

    public final void setText(@StringRes int textRes) {
        setText(getContext().getResources().getText(textRes));
    }

    public final void setText(@Nullable CharSequence charSequence) {
        this.button.setText(charSequence);
    }

    public final void setTextColor(int i3) {
        this.button.setTextColor(i3);
    }

    public final void setTextColor(@NotNull ColorStateList color) {
        Intrinsics.m151744j(color, "color");
        this.button.setTextColor(color);
    }

    public final void showProgress(boolean show) {
        ViewExtensions.m166278h(this.progress, show);
        ViewExtensions.m166278h(this.button, !show);
    }
}
