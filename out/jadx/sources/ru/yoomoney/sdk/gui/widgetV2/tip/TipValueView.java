package ru.yoomoney.sdk.gui.widgetV2.tip;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.IconValueView;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\tR(\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/tip/TipValueView;", "Lru/yoomoney/sdk/gui/widgetV2/tip/AbstractTipView;", "", "enabled", "", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "r", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "leftValueView", "", "value", "getLeftValue", "()Ljava/lang/CharSequence;", "setLeftValue", "(Ljava/lang/CharSequence;)V", "leftValue", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class TipValueView extends AbstractTipView {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private IconValueView leftValueView;

    @Nullable
    public final CharSequence getLeftValue() {
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        return iconValueView.getValue();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.tip.AbstractTipView, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconValueView.setEnabled(enabled);
    }

    public final void setLeftValue(@Nullable CharSequence charSequence) {
        ViewExtensions.m166278h(getIconContainer(), charSequence != null);
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconValueView.setValue(charSequence);
    }
}
