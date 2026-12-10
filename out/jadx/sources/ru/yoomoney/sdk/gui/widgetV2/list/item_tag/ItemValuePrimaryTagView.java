package ru.yoomoney.sdk.gui.widgetV2.list.item_tag;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.widgetV2.image.IconValuePrimaryView;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemValuePrimaryTagView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemValueTagView;", "Lru/yoomoney/sdk/gui/widgetV2/image/IconValuePrimaryView;", "r", "()Lru/yoomoney/sdk/gui/widgetV2/image/IconValuePrimaryView;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ItemValuePrimaryTagView extends ItemValueTagView {
    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemValueTagView
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public IconValuePrimaryView mo166858q() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return new IconValuePrimaryView(context, null, 0, 6, null);
    }
}
