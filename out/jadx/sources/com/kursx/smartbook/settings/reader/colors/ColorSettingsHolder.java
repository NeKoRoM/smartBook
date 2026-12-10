package com.kursx.smartbook.settings.reader.colors;

import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.subsettings.SubSettingHolder;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorSettingsHolder;", "Lcom/kursx/smartbook/settings/subsettings/SubSettingHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/settings/reader/colors/ColorSettingsItem;", "item", "", "i", "(Lcom/kursx/smartbook/settings/reader/colors/ColorSettingsItem;)V", "Landroidx/cardview/widget/CardView;", C13832nb.f102296q, "Landroidx/cardview/widget/CardView;", "colorView", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ColorSettingsHolder extends SubSettingHolder {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final CardView colorView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorSettingsHolder(ViewGroup parent) {
        super(parent);
        Intrinsics.m151744j(parent, "parent");
        View viewFindViewById = this.itemView.findViewById(R.id.f115315N0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        CardView cardView = (CardView) viewFindViewById;
        this.colorView = cardView;
        ViewExtensionsKt.m108797r(cardView);
    }

    /* JADX INFO: renamed from: i */
    public final void m107606i(ColorSettingsItem item) {
        Intrinsics.m151744j(item, "item");
        super.m107731g(item);
        this.colorView.setCardBackgroundColor(item.getColor());
    }
}
