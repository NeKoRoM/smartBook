package com.kursx.smartbook.settings.adapter.holder;

import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.databinding.ItemSettingsTitleBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/TitleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$Title;", "item", "", "f", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$Title;)V", "Lcom/kursx/smartbook/settings/databinding/ItemSettingsTitleBinding;", "l", "Lcom/kursx/smartbook/settings/databinding/ItemSettingsTitleBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TitleHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemSettingsTitleBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleHolder(ViewGroup parent) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f115405B));
        Intrinsics.m151744j(parent, "parent");
        ItemSettingsTitleBinding itemSettingsTitleBindingM107237a = ItemSettingsTitleBinding.m107237a(this.itemView);
        Intrinsics.m151743i(itemSettingsTitleBindingM107237a, "bind(...)");
        this.binding = itemSettingsTitleBindingM107237a;
    }

    /* JADX INFO: renamed from: f */
    public final void m106923f(SettingItem.Title item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f116120b.setText(ViewExtensionsKt.m108792m(this).getString(item.getNameId()));
    }
}
