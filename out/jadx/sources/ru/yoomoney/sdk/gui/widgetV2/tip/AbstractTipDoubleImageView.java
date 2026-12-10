package ru.yoomoney.sdk.gui.widgetV2.tip;

import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.BaseCardView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\r\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00178DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u001aR*\u0010&\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010*\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R(\u00100\u001a\u0004\u0018\u00010+2\b\u0010\u001f\u001a\u0004\u0018\u00010+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/tip/AbstractTipDoubleImageView;", "Lru/yoomoney/sdk/gui/widget/BaseCardView;", "", "bg", "ripple", "", CampaignEx.JSON_KEY_AD_K, "(II)V", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setRightIconClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setLeftIconClickListener", "", "enabled", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", C13832nb.f102296q, "Lkotlin/Lazy;", "getMessageView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "messageView", "Landroid/widget/FrameLayout;", "o", "getLeftIconContainer", "()Landroid/widget/FrameLayout;", "leftIconContainer", TtmlNode.TAG_P, "getRightIconContainer", "rightIconContainer", "value", CampaignEx.JSON_KEY_AD_Q, "I", "getBackground", "()I", "setBackground", "(I)V", C23480G2.f163257g, "r", "getMessageAppearance", "setMessageAppearance", "messageAppearance", "", "getMessage", "()Ljava/lang/CharSequence;", "setMessage", "(Ljava/lang/CharSequence;)V", PglCryptUtils.KEY_MESSAGE, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class AbstractTipDoubleImageView extends BaseCardView {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy messageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy leftIconContainer;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy rightIconContainer;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int background;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int messageAppearance;

    private final TextBodyView getMessageView() {
        Object value = this.messageView.getValue();
        Intrinsics.m151743i(value, "<get-messageView>(...)");
        return (TextBodyView) value;
    }

    /* JADX INFO: renamed from: k */
    private final void m166898k(int bg, int ripple) {
        setCardBackgroundColor(bg);
        ViewExtensions.m166271a(this, Integer.valueOf(ripple));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m166899l(Function0 listener, View view) {
        Intrinsics.m151744j(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m166900m(Function0 listener, View view) {
        Intrinsics.m151744j(listener, "$listener");
        listener.invoke();
    }

    @Override // android.view.View
    public final int getBackground() {
        return this.background;
    }

    @NotNull
    protected final FrameLayout getLeftIconContainer() {
        Object value = this.leftIconContainer.getValue();
        Intrinsics.m151743i(value, "<get-leftIconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public final CharSequence getMessage() {
        return getMessageView().getText();
    }

    public final int getMessageAppearance() {
        return this.messageAppearance;
    }

    @NotNull
    protected final FrameLayout getRightIconContainer() {
        Object value = this.rightIconContainer.getValue();
        Intrinsics.m151743i(value, "<get-rightIconContainer>(...)");
        return (FrameLayout) value;
    }

    public final void setBackground(int i3) {
        this.background = i3;
        m166898k(i3, ContextCompat.getColor(getContext(), R.color.f189812d));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        getMessageView().setEnabled(enabled);
    }

    public final void setLeftIconClickListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.m151744j(listener, "listener");
        getLeftIconContainer().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.tip.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractTipDoubleImageView.m166899l(listener, view);
            }
        });
    }

    public final void setMessage(@Nullable CharSequence charSequence) {
        getMessageView().setText(charSequence);
    }

    public final void setMessageAppearance(int i3) {
        if (i3 != 0) {
            TextViewCompat.m28767o(getMessageView(), i3);
        }
    }

    public final void setRightIconClickListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.m151744j(listener, "listener");
        getRightIconContainer().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.tip.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractTipDoubleImageView.m166900m(listener, view);
            }
        });
    }
}
