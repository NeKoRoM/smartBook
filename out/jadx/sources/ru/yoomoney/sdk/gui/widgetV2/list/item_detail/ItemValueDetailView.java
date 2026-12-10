package ru.yoomoney.sdk.gui.widgetV2.list.item_detail;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.TypedArrayExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.IconValueView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftValue;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR.\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R(\u0010.\u001a\u0004\u0018\u00010)2\b\u0010\u001d\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_detail/ItemValueDetailView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_detail/ItemDetailView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasLeftValue;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onViewInflated", "()V", "Landroid/content/res/TypedArray;", "a", CampaignEx.JSON_KEY_AD_Q, "(Landroid/content/res/TypedArray;)V", "", "enabled", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "r", "()Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "j", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "leftValueView", "Landroid/graphics/drawable/Drawable;", "value", CampaignEx.JSON_KEY_AD_K, "Landroid/graphics/drawable/Drawable;", "getBadge", "()Landroid/graphics/drawable/Drawable;", "setBadge", "(Landroid/graphics/drawable/Drawable;)V", "badge", "l", "getNotifyBadge", "setNotifyBadge", "notifyBadge", "", "getLeftValue", "()Ljava/lang/CharSequence;", "setLeftValue", "(Ljava/lang/CharSequence;)V", "leftValue", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemValueDetailView extends ItemDetailView implements HasLeftValue {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private IconValueView leftValueView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Drawable badge;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Drawable notifyBadge;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemValueDetailView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
    }

    public /* synthetic */ ItemValueDetailView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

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

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView
    protected void onViewInflated() {
        super.onViewInflated();
        this.leftValueView = mo166747r();
        FrameLayout iconContainer = getIconContainer();
        IconValueView iconValueView = this.leftValueView;
        if (iconValueView == null) {
            Intrinsics.m151734B("leftValueView");
            iconValueView = null;
        }
        iconContainer.addView(iconValueView);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView
    /* JADX INFO: renamed from: q */
    protected void mo166739q(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
        super.mo166739q(a3);
        setLeftValue(a3.getText(R.styleable.f190069V2));
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        setBadge(TypedArrayExtensions.m166270a(a3, context, R.styleable.f190007I2));
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "context");
        setNotifyBadge(TypedArrayExtensions.m166270a(a3, context2, R.styleable.f190073W2));
    }

    /* JADX INFO: renamed from: r */
    public IconValueView mo166747r() {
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

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView, android.view.View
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
