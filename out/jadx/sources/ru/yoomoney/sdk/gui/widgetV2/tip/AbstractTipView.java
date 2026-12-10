package ru.yoomoney.sdk.gui.widgetV2.tip;

import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.BaseCardView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR(\u0010(\u001a\u0004\u0018\u00010#2\b\u0010\u0017\u001a\u0004\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/tip/AbstractTipView;", "Lru/yoomoney/sdk/gui/widget/BaseCardView;", "", "bg", "ripple", "", "i", "(II)V", "", "enabled", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", C13832nb.f102296q, "Lkotlin/Lazy;", "getMessageView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "messageView", "Landroid/widget/FrameLayout;", "o", "getIconContainer", "()Landroid/widget/FrameLayout;", "iconContainer", "value", TtmlNode.TAG_P, "I", "getBackground", "()I", "setBackground", "(I)V", C23480G2.f163257g, CampaignEx.JSON_KEY_AD_Q, "getMessageAppearance", "setMessageAppearance", "messageAppearance", "", "getMessage", "()Ljava/lang/CharSequence;", "setMessage", "(Ljava/lang/CharSequence;)V", PglCryptUtils.KEY_MESSAGE, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class AbstractTipView extends BaseCardView {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy messageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy iconContainer;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int background;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int messageAppearance;

    private final TextBodyView getMessageView() {
        Object value = this.messageView.getValue();
        Intrinsics.m151743i(value, "<get-messageView>(...)");
        return (TextBodyView) value;
    }

    /* JADX INFO: renamed from: i */
    private final void m166904i(int bg, int ripple) {
        setCardBackgroundColor(bg);
        ViewExtensions.m166271a(this, Integer.valueOf(ripple));
    }

    @Override // android.view.View
    public final int getBackground() {
        return this.background;
    }

    @NotNull
    protected final FrameLayout getIconContainer() {
        Object value = this.iconContainer.getValue();
        Intrinsics.m151743i(value, "<get-iconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public final CharSequence getMessage() {
        return getMessageView().getText();
    }

    public final int getMessageAppearance() {
        return this.messageAppearance;
    }

    public final void setBackground(int i3) {
        this.background = i3;
        m166904i(i3, ContextCompat.getColor(getContext(), R.color.f189812d));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        getMessageView().setEnabled(enabled);
    }

    public final void setMessage(@Nullable CharSequence charSequence) {
        getMessageView().setText(charSequence);
    }

    public final void setMessageAppearance(int i3) {
        if (i3 != 0) {
            TextViewCompat.m28767o(getMessageView(), i3);
        }
    }
}
