package com.kursx.smartbook.dictionary.settings;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.shared.CheckBoxHolder;
import com.kursx.smartbook.shared.holder.SubTitleHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsItem;", "data", "<init>", "(Ljava/util/List;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "j", "Ljava/util/List;", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DictionarySettingsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List data;

    public DictionarySettingsAdapter(List data) {
        Intrinsics.m151744j(data, "data");
        this.data = data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        DictionarySettingsItem dictionarySettingsItem = (DictionarySettingsItem) this.data.get(position);
        if (dictionarySettingsItem instanceof DictionarySettingsItem.Title) {
            return 1;
        }
        if (dictionarySettingsItem instanceof DictionarySettingsItem.CheckBox) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof SubTitleHolder) {
            Object obj = this.data.get(position);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.dictionary.settings.DictionarySettingsItem.Title");
            ((SubTitleHolder) holder).m108819g(((DictionarySettingsItem.Title) obj).getText());
        } else if (holder instanceof CheckBoxHolder) {
            Object obj2 = this.data.get(position);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.dictionary.settings.DictionarySettingsItem.CheckBox");
            DictionarySettingsItem.CheckBox checkBox = (DictionarySettingsItem.CheckBox) obj2;
            CheckBoxHolder checkBoxHolder = (CheckBoxHolder) holder;
            checkBoxHolder.m108194g(checkBox.getText(), checkBox.getChecked(), checkBox.getCallback());
            checkBoxHolder.getCheckBox().setEnabled(checkBox.getEnabled());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == 0) {
            return new CheckBoxHolder(parent);
        }
        if (viewType == 1) {
            return new SubTitleHolder(parent, 0, 2, null);
        }
        throw new IllegalArgumentException("Unknown viewType " + viewType);
    }
}
