package ru.yoomoney.sdk.gui.widgetV2.list.item_action_large;

import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.IconValueView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftValue;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\nR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R(\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_action_large/ItemValueActionLargeView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_action_large/ItemActionLargeView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasLeftValue;", "", "enabled", "", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", CampaignEx.JSON_KEY_AD_K, "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "leftValueView", "Landroid/graphics/drawable/Drawable;", "value", "l", "Landroid/graphics/drawable/Drawable;", "getBadge", "()Landroid/graphics/drawable/Drawable;", "setBadge", "(Landroid/graphics/drawable/Drawable;)V", "badge", "m", "getNotifyBadge", "setNotifyBadge", "notifyBadge", "", "getLeftValue", "()Ljava/lang/CharSequence;", "setLeftValue", "(Ljava/lang/CharSequence;)V", "leftValue", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemValueActionLargeView extends ItemActionLargeView implements HasLeftValue {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private IconValueView leftValueView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Drawable badge;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Drawable notifyBadge;

    @Nullable
    public Drawable getBadge() {
        return this.badge;
    }

    @Nullable
    public CharSequence getLeftValue() {
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        return iconValueView.getValue();
    }

    @Nullable
    public final Drawable getNotifyBadge() {
        return this.notifyBadge;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftValue
    public void setBadge(@Nullable Drawable drawable) {
        this.badge = drawable;
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconValueView.setBadge(drawable);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_action_large.ItemActionLargeView, android.view.View
    public void setEnabled(boolean enabled) {
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconValueView.setEnabled(enabled);
        super.setEnabled(enabled);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftValue
    public void setLeftValue(@Nullable CharSequence charSequence) {
        ViewExtensions.m166278h(getIconContainer(), charSequence != null);
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconValueView.setValue(charSequence);
    }

    public final void setNotifyBadge(@Nullable Drawable drawable) {
        this.notifyBadge = drawable;
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconValueView.setNotifyBadge(drawable);
    }
}
