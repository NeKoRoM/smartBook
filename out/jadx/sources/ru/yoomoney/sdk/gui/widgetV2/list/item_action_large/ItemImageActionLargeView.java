package ru.yoomoney.sdk.gui.widgetV2.list.item_action_large;

import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImage;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\nR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R(\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_action_large/ItemImageActionLargeView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_action_large/ItemActionLargeView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasLeftImage;", "", "enabled", "", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", CampaignEx.JSON_KEY_AD_K, "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "leftImageView", "Landroid/graphics/drawable/Drawable;", "value", "l", "Landroid/graphics/drawable/Drawable;", "getBadge", "()Landroid/graphics/drawable/Drawable;", "setBadge", "(Landroid/graphics/drawable/Drawable;)V", "badge", "m", "getNotifyBadge", "setNotifyBadge", "notifyBadge", "getLeftImage", "setLeftImage", "leftImage", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemImageActionLargeView extends ItemActionLargeView implements HasLeftImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private AbstractIconImageView leftImageView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Drawable badge;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Drawable notifyBadge;

    @Nullable
    public Drawable getBadge() {
        return this.badge;
    }

    @Nullable
    public Drawable getLeftImage() {
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        return abstractIconImageView.getImage();
    }

    @Nullable
    public final Drawable getNotifyBadge() {
        return this.notifyBadge;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImage
    public void setBadge(@Nullable Drawable drawable) {
        this.badge = drawable;
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setBadge(drawable);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_action_large.ItemActionLargeView, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setEnabled(enabled);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImage
    public void setLeftImage(@Nullable Drawable drawable) {
        ViewExtensions.m166278h(getIconContainer(), drawable != null);
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setImage(drawable);
    }

    public final void setNotifyBadge(@Nullable Drawable drawable) {
        this.notifyBadge = drawable;
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setNotifyBadge(drawable);
    }
}
