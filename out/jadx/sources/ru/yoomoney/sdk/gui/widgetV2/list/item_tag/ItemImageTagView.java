package ru.yoomoney.sdk.gui.widgetV2.list.item_tag;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.TypedArrayExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;
import ru.yoomoney.sdk.gui.widgetV2.image.IconImageView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImage;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR.\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R(\u0010+\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010!\"\u0004\b*\u0010#¨\u0006,"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemImageTagView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemTagView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasLeftImage;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onViewInflated", "()V", "Landroid/content/res/TypedArray;", "a", TtmlNode.TAG_P, "(Landroid/content/res/TypedArray;)V", "", "enabled", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", CampaignEx.JSON_KEY_AD_Q, "()Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "i", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "leftImageView", "Landroid/graphics/drawable/Drawable;", "value", "j", "Landroid/graphics/drawable/Drawable;", "getBadge", "()Landroid/graphics/drawable/Drawable;", "setBadge", "(Landroid/graphics/drawable/Drawable;)V", "badge", CampaignEx.JSON_KEY_AD_K, "getNotifyBadge", "setNotifyBadge", "notifyBadge", "getLeftImage", "setLeftImage", "leftImage", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemImageTagView extends ItemTagView implements HasLeftImage {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private AbstractIconImageView leftImageView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Drawable badge;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Drawable notifyBadge;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItemImageTagView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemImageTagView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
    }

    public /* synthetic */ ItemImageTagView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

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

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemTagView
    protected void onViewInflated() {
        super.onViewInflated();
        this.leftImageView = mo166849q();
        FrameLayout iconContainer = getIconContainer();
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        iconContainer.addView(abstractIconImageView);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemTagView
    /* JADX INFO: renamed from: p */
    protected void mo166851p(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        setLeftImage(TypedArrayExtensions.m166270a(a3, context, R.styleable.f190052R2));
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "context");
        setBadge(TypedArrayExtensions.m166270a(a3, context2, R.styleable.f190007I2));
        Context context3 = getContext();
        Intrinsics.m151743i(context3, "context");
        setNotifyBadge(TypedArrayExtensions.m166270a(a3, context3, R.styleable.f190073W2));
        super.mo166851p(a3);
    }

    /* JADX INFO: renamed from: q */
    public AbstractIconImageView mo166849q() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return new IconImageView(context, null, 0, 6, null);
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

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemTagView, android.view.View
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
