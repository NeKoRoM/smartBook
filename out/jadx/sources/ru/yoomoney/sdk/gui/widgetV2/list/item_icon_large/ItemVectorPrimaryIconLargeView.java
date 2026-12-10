package ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.widgetV2.image.IconVectorPrimaryView;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_icon_large/ItemVectorPrimaryIconLargeView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_icon_large/ItemImageIconLargeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorPrimaryView;", "u", "()Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorPrimaryView;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ItemVectorPrimaryIconLargeView extends ItemImageIconLargeView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemVectorPrimaryIconLargeView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
    }

    public /* synthetic */ ItemVectorPrimaryIconLargeView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189800r : i3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemImageIconLargeView
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public IconVectorPrimaryView mo166828t() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return new IconVectorPrimaryView(context, null, 0, 6, null);
    }
}
