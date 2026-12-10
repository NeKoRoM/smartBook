package ru.yoomoney.sdk.gui.widgetV2.list.item_action;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.TypedArrayExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.IconValueView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftValue;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R.\u0010\u001c\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010 \u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR(\u0010&\u001a\u0004\u0018\u00010!2\b\u0010\u0015\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_action/ItemValueActionView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_action/ItemActionView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasLeftValue;", "", "onViewInflated", "()V", "Landroid/content/res/TypedArray;", "a", TtmlNode.TAG_P, "(Landroid/content/res/TypedArray;)V", "", "enabled", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", CampaignEx.JSON_KEY_AD_Q, "()Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "i", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "leftValueView", "Landroid/graphics/drawable/Drawable;", "value", "j", "Landroid/graphics/drawable/Drawable;", "getBadge", "()Landroid/graphics/drawable/Drawable;", "setBadge", "(Landroid/graphics/drawable/Drawable;)V", "badge", CampaignEx.JSON_KEY_AD_K, "getNotifyBadge", "setNotifyBadge", "notifyBadge", "", "getLeftValue", "()Ljava/lang/CharSequence;", "setLeftValue", "(Ljava/lang/CharSequence;)V", "leftValue", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemValueActionView extends ItemActionView implements HasLeftValue {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private IconValueView leftValueView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Drawable badge;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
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

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_action.ItemActionView
    protected void onViewInflated() {
        super.onViewInflated();
        this.leftValueView = mo166699q();
        FrameLayout iconContainer = getIconContainer();
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconContainer.addView(iconValueView);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_action.ItemActionView
    /* JADX INFO: renamed from: p */
    protected void mo166692p(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
        super.mo166692p(a3);
        setLeftValue(a3.getText(R.styleable.f190069V2));
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        setBadge(TypedArrayExtensions.m166270a(a3, context, R.styleable.f190007I2));
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "context");
        setNotifyBadge(TypedArrayExtensions.m166270a(a3, context2, R.styleable.f190073W2));
    }

    /* JADX INFO: renamed from: q */
    public IconValueView mo166699q() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return new IconValueView(context, null, 0, 6, null);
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

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_action.ItemActionView, android.view.View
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
