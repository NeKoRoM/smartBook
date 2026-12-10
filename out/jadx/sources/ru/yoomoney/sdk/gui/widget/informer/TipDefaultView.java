package ru.yoomoney.sdk.gui.widget.informer;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R,\u0010\u001d\u001a\u00020\u00132\b\b\u0001\u0010\u0017\u001a\u00020\u00138\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010%\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0015R\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0015R$\u0010/\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R&\u00102\u001a\u00020\u00132\b\b\u0001\u0010\u0017\u001a\u00020\u00138G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\u001cR(\u00108\u001a\u0004\u0018\u0001032\b\u0010\u0017\u001a\u0004\u0018\u0001038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010;\u001a\u0004\u0018\u0001032\b\u0010\u0017\u001a\u0004\u0018\u0001038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u00105\"\u0004\b:\u00107R(\u0010>\u001a\u0004\u0018\u0001032\b\u0010\u0017\u001a\u0004\u0018\u0001038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00105\"\u0004\b=\u00107R$\u0010A\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010$¨\u0006B"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/informer/TipDefaultView;", "Landroidx/cardview/widget/CardView;", "", "onAttachedToWindow", "()V", "Landroid/view/View;", "child", "addView", "(Landroid/view/View;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "l", "Landroidx/appcompat/widget/AppCompatImageView;", "leftIconView", "Landroidx/appcompat/widget/AppCompatTextView;", "m", "Landroidx/appcompat/widget/AppCompatTextView;", "messageView", C13832nb.f102296q, "rightIconView", "", "o", "I", "leftIconShapeColor", "value", TtmlNode.TAG_P, "getRightIconColor", "()I", "setRightIconColor", "(I)V", "rightIconColor", "", CampaignEx.JSON_KEY_AD_Q, "Z", "getRightIconVisibility", "()Z", "setRightIconVisibility", "(Z)V", "rightIconVisibility", "r", "horizontalExtraMargin", "s", "verticalExtraMargin", "", "getMessage", "()Ljava/lang/CharSequence;", "setMessage", "(Ljava/lang/CharSequence;)V", PglCryptUtils.KEY_MESSAGE, "getFontColor", "setFontColor", "fontColor", "Landroid/graphics/drawable/Drawable;", "getRightIcon", "()Landroid/graphics/drawable/Drawable;", "setRightIcon", "(Landroid/graphics/drawable/Drawable;)V", "rightIcon", "getLeftIcon", "setLeftIcon", "leftIcon", "getLeftIconShape", "setLeftIconShape", "leftIconShape", "getLeftIconVisibility", "setLeftIconVisibility", "leftIconVisibility", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class TipDefaultView extends CardView {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AppCompatImageView leftIconView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final AppCompatTextView messageView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final AppCompatImageView rightIconView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int leftIconShapeColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int rightIconColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean rightIconVisibility;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int horizontalExtraMargin;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int verticalExtraMargin;

    @Override // android.view.ViewGroup
    public final void addView(View child) {
        super.addView(child);
    }

    @ColorInt
    public final int getFontColor() {
        return this.messageView.getCurrentTextColor();
    }

    @Nullable
    public final Drawable getLeftIcon() {
        return this.leftIconView.getDrawable();
    }

    @Nullable
    public final Drawable getLeftIconShape() {
        return this.leftIconView.getBackground();
    }

    public final boolean getLeftIconVisibility() {
        return this.leftIconView.getVisibility() == 0;
    }

    @NotNull
    public final CharSequence getMessage() {
        CharSequence text = this.messageView.getText();
        Intrinsics.m151743i(text, "messageView.text");
        return text;
    }

    @Nullable
    public final Drawable getRightIcon() {
        return this.rightIconView.getDrawable();
    }

    public final int getRightIconColor() {
        return this.rightIconColor;
    }

    public final boolean getRightIconVisibility() {
        return this.rightIconVisibility;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.horizontalExtraMargin == 0 && this.verticalExtraMargin == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int i3 = marginLayoutParams.leftMargin;
            int i4 = this.horizontalExtraMargin;
            int i5 = i3 - i4;
            int i6 = marginLayoutParams.rightMargin - i4;
            int i7 = marginLayoutParams.topMargin;
            int i8 = this.verticalExtraMargin;
            marginLayoutParams.setMargins(i5, i7 - i8, i6, marginLayoutParams.bottomMargin - i8);
            this.horizontalExtraMargin = 0;
            this.verticalExtraMargin = 0;
        }
    }

    public final void setFontColor(@ColorInt int i3) {
        this.messageView.setTextColor(i3);
    }

    public final void setLeftIcon(@Nullable Drawable drawable) {
        this.leftIconView.setImageDrawable(drawable != null ? DrawableExtensions.m166259a(drawable, ContextCompat.getColor(getContext(), R.color.f189819k)) : null);
    }

    public final void setLeftIconShape(@Nullable Drawable drawable) {
        this.leftIconView.setBackground(drawable != null ? DrawableExtensions.m166259a(drawable, this.leftIconShapeColor) : null);
    }

    public final void setLeftIconVisibility(boolean z2) {
        ViewExtensions.m166278h(this.leftIconView, z2);
    }

    public final void setMessage(@NotNull CharSequence value) {
        Intrinsics.m151744j(value, "value");
        this.messageView.setText(value);
    }

    public final void setRightIcon(@Nullable Drawable drawable) {
        this.rightIconView.setImageDrawable(drawable != null ? DrawableExtensions.m166259a(drawable, this.rightIconColor) : null);
    }

    public final void setRightIconColor(@ColorInt int i3) {
        this.rightIconColor = i3;
        setRightIcon(getRightIcon());
    }

    public final void setRightIconVisibility(boolean z2) {
        this.rightIconVisibility = z2;
        ViewExtensions.m166278h(this.rightIconView, z2);
    }
}
