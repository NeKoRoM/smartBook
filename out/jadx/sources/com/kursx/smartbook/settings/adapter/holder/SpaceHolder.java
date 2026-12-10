package com.kursx.smartbook.settings.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.shared.DisplayManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/SpaceHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$Space;", "item", "", "f", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$Space;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SpaceHolder extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpaceHolder(ViewGroup parent) {
        super(new View(parent.getContext()));
        Intrinsics.m151744j(parent, "parent");
        this.itemView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    /* JADX INFO: renamed from: f */
    public final void m106914f(SettingItem.Space item) {
        Intrinsics.m151744j(item, "item");
        this.itemView.getLayoutParams().height = DisplayManager.f117298a.m108240b(item.getHeight());
    }
}
