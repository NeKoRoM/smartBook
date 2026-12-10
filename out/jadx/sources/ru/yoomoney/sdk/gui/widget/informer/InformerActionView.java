package ru.yoomoney.sdk.gui.widget.informer;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.widget.BaseCardView;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonView;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001%J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/informer/InformerActionView;", "Lru/yoomoney/sdk/gui/widget/BaseCardView;", "Landroid/view/View;", "child", "", "addView", "(Landroid/view/View;)V", "Lru/yoomoney/sdk/gui/widget/informer/InformerActionView$OnActionClickListener;", "actionClickListener", "setActionListener", "(Lru/yoomoney/sdk/gui/widget/informer/InformerActionView$OnActionClickListener;)V", "Landroidx/appcompat/widget/AppCompatTextView;", C13832nb.f102296q, "Landroidx/appcompat/widget/AppCompatTextView;", "messageView", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "o", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "actionView", TtmlNode.TAG_P, "Lru/yoomoney/sdk/gui/widget/informer/InformerActionView$OnActionClickListener;", "", "value", "getMessage", "()Ljava/lang/CharSequence;", "setMessage", "(Ljava/lang/CharSequence;)V", PglCryptUtils.KEY_MESSAGE, "getAction", "setAction", "action", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "OnActionClickListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class InformerActionView extends BaseCardView {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final AppCompatTextView messageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private FlatButtonView actionView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private OnActionClickListener actionClickListener;

    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/informer/InformerActionView$OnActionClickListener;", "", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface OnActionClickListener {
    }

    @Override // android.view.ViewGroup
    public final void addView(View child) {
        super.addView(child);
    }

    @Nullable
    public final CharSequence getAction() {
        FlatButtonView flatButtonView = this.actionView;
        if (flatButtonView != null) {
            return flatButtonView.getText();
        }
        return null;
    }

    @Nullable
    public final Drawable getIcon() {
        return null;
    }

    @NotNull
    public final CharSequence getMessage() {
        CharSequence text = this.messageView.getText();
        return text == null ? "" : text;
    }

    public final void setAction(@Nullable CharSequence charSequence) {
        FlatButtonView flatButtonView = this.actionView;
        if (flatButtonView == null) {
            return;
        }
        flatButtonView.setText(charSequence);
    }

    public final void setActionListener(@NotNull OnActionClickListener actionClickListener) {
        Intrinsics.m151744j(actionClickListener, "actionClickListener");
        this.actionClickListener = actionClickListener;
    }

    public final void setIcon(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new ColorDrawable(0);
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.messageView.setCompoundDrawables(drawable, null, null, null);
    }

    public final void setMessage(@NotNull CharSequence value) {
        Intrinsics.m151744j(value, "value");
        this.messageView.setText(value);
    }
}
