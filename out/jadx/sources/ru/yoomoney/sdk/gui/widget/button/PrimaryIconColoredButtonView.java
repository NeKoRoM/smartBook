package ru.yoomoney.sdk.gui.widget.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00022\b\b\u0001\u0010\"\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00022\b\b\u0001\u0010%\u001a\u00020\t¢\u0006\u0004\b&\u0010$J\u0015\u0010&\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b&\u0010)J\u0015\u0010*\u001a\u00020\u00022\u0006\u0010%\u001a\u00020'¢\u0006\u0004\b*\u0010)J\u0015\u0010+\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\t¢\u0006\u0004\b+\u0010$R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R.\u0010@\u001a\u0004\u0018\u00010'2\b\u0010:\u001a\u0004\u0018\u00010'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010)R.\u0010H\u001a\u0004\u0018\u00010A2\b\u0010:\u001a\u0004\u0018\u00010A8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010M\u001a\u0004\u0018\u00010I2\b\u0010:\u001a\u0004\u0018\u00010I8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\b#\u0010LR$\u0010P\u001a\u00020\t2\u0006\u0010:\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\b*\u0010$¨\u0006Q"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/button/PrimaryIconColoredButtonView;", "Landroid/view/ViewGroup;", "", "a", "()V", "Landroid/view/View;", "child", "addView", "(Landroid/view/View;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/View$OnLongClickListener;", "setOnLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "hasOnClickListeners", "()Z", "enabled", "setEnabled", "(Z)V", "textRes", "setText", "(I)V", "color", "setSchemeColor", "Landroid/content/res/ColorStateList;", "colorStateList", "(Landroid/content/res/ColorStateList;)V", "setTextColor", "setCustomBackgroundColor", "Landroidx/appcompat/widget/AppCompatButton;", "Landroidx/appcompat/widget/AppCompatButton;", "button", "Landroid/widget/ProgressBar;", "c", "Landroid/widget/ProgressBar;", NotificationCompat.CATEGORY_PROGRESS, "Landroid/widget/TextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/TextView;", "textView", "f", "I", "progressSize", "value", "g", "Landroid/content/res/ColorStateList;", "getIconStateColor", "()Landroid/content/res/ColorStateList;", "setIconStateColor", "iconStateColor", "Landroid/graphics/drawable/Drawable;", "h", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "", "getText", "()Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", "text", "getTextColor", "()I", "textColor", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PrimaryIconColoredButtonView extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AppCompatButton button;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ProgressBar progress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextView textView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int progressSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private ColorStateList iconStateColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Drawable icon;

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: a */
    private final void m166413a() {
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
    public final void addView(View child) {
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
        return this.textView.getText();
    }

    public final int getTextColor() {
        return this.textView.getCurrentTextColor();
    }

    @Override // android.view.View
    public boolean hasOnClickListeners() {
        return this.button.hasOnClickListeners();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
        this.button.layout(0, 0, getWidth(), getHeight());
        this.textView.layout(0, 0, getWidth(), getHeight());
        int width = (getWidth() - this.progress.getMeasuredWidth()) / 2;
        int height = (getHeight() - this.progress.getMeasuredHeight()) / 2;
        ProgressBar progressBar = this.progress;
        progressBar.layout(width, height, progressBar.getMeasuredWidth() + width, this.progress.getMeasuredHeight() + height);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.button.measure(widthMeasureSpec, heightMeasureSpec);
        this.progress.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, getPaddingLeft() + getPaddingRight(), this.progressSize), ViewGroup.getChildMeasureSpec(heightMeasureSpec, getPaddingTop() + getPaddingBottom(), this.progressSize));
        this.textView.measure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(View.resolveSize(Math.max(this.button.getMeasuredWidth(), this.progress.getMeasuredWidth()), widthMeasureSpec), View.resolveSize(Math.max(this.button.getMeasuredHeight(), this.progress.getMeasuredHeight()), heightMeasureSpec));
    }

    public final void setCustomBackgroundColor(int color) {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        setBackground(ButtonUtilsKt.m166399m(context, null, Integer.valueOf(color), 2, null));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.button.setEnabled(enabled);
        this.textView.setEnabled(enabled);
        this.progress.setEnabled(enabled);
    }

    public final void setIcon(@Nullable Drawable drawable) {
        this.icon = drawable;
        m166413a();
    }

    public final void setIconStateColor(@Nullable ColorStateList colorStateList) {
        this.iconStateColor = colorStateList;
        m166413a();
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
        this.textView.setTextColor(color);
        Drawable indeterminateDrawable = this.progress.getIndeterminateDrawable();
        Intrinsics.m151743i(indeterminateDrawable, "progress.indeterminateDrawable");
        DrawableExtensions.m166259a(indeterminateDrawable, color);
    }

    public final void setSchemeColor(@NotNull ColorStateList colorStateList) {
        Intrinsics.m151744j(colorStateList, "colorStateList");
        this.button.setTextColor(colorStateList);
        this.textView.setTextColor(colorStateList);
        Drawable indeterminateDrawable = this.progress.getIndeterminateDrawable();
        Intrinsics.m151743i(indeterminateDrawable, "progress.indeterminateDrawable");
        DrawableExtensions.m166260b(indeterminateDrawable, colorStateList);
    }

    public final void setText(@StringRes int textRes) {
        setText(getContext().getResources().getText(textRes));
    }

    public final void setText(@Nullable CharSequence charSequence) {
        this.textView.setText(charSequence);
    }

    public final void setTextColor(int i3) {
        this.textView.setTextColor(i3);
    }

    public final void setTextColor(@NotNull ColorStateList color) {
        Intrinsics.m151744j(color, "color");
        this.textView.setTextColor(color);
    }
}
