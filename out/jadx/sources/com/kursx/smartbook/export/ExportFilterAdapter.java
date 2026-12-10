package com.kursx.smartbook.export;

import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.shared.CheckBoxHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR?\u0010\u0018\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u0010j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011`\u00148\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/export/ExportFilterAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/shared/CheckBoxHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/shared/CheckBoxHolder;", "holder", C14170v8.h.f104147L, "", "i", "(Lcom/kursx/smartbook/shared/CheckBoxHolder;I)V", "getItemCount", "()I", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "", "", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getWords", "()Ljava/util/ArrayList;", "words", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ExportFilterAdapter extends RecyclerView.Adapter<CheckBoxHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ArrayList words;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m102665k(CheckBoxHolder checkBoxHolder, ExportFilterAdapter exportFilterAdapter, CompoundButton compoundButton, boolean z2) {
        int adapterPosition = checkBoxHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return;
        }
        ArrayList arrayList = exportFilterAdapter.words;
        arrayList.set(adapterPosition, TuplesKt.m150704a(((Pair) arrayList.get(adapterPosition)).m150681e(), Boolean.valueOf(z2)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.words.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CheckBoxHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.getCheckBox().setText((CharSequence) ((Pair) this.words.get(position)).m150681e());
        holder.getCheckBox().setChecked(((Boolean) ((Pair) this.words.get(position)).m150682f()).booleanValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public CheckBoxHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final CheckBoxHolder checkBoxHolder = new CheckBoxHolder(parent);
        checkBoxHolder.getCheckBox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.export.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                ExportFilterAdapter.m102665k(checkBoxHolder, this, compoundButton, z2);
            }
        });
        return checkBoxHolder;
    }
}
