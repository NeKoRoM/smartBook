package com.kursx.smartbook.dictionary.exportchoice.adapters;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.dictionary.R;
import com.kursx.smartbook.dictionary.databinding.ItemExportChoiceWordBinding;
import com.kursx.smartbook.dictionary.exportchoice.adapters.ExportChoiceWordAdapter;
import com.kursx.smartbook.p211db.model.RuWord;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B*\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R/\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordAdapter$ViewHolder;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "", "clickAction", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordAdapter$ViewHolder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "i", "(Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordAdapter$ViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", "", "Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordItem;", "value", CampaignEx.JSON_KEY_AD_K, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "items", "ViewHolder", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ExportChoiceWordAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Function1 clickAction;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private List items;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordItem;", "item", "", "isDark", "", "f", "(Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordItem;Z)V", "Lcom/kursx/smartbook/dictionary/databinding/ItemExportChoiceWordBinding;", "l", "Lcom/kursx/smartbook/dictionary/databinding/ItemExportChoiceWordBinding;", "binding", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final ItemExportChoiceWordBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewGroup parent) {
            super(ViewExtensionsKt.m108794o(parent, R.layout.f108683f));
            Intrinsics.m151744j(parent, "parent");
            ItemExportChoiceWordBinding itemExportChoiceWordBindingM102317a = ItemExportChoiceWordBinding.m102317a(this.itemView);
            Intrinsics.m151743i(itemExportChoiceWordBindingM102317a, "bind(...)");
            this.binding = itemExportChoiceWordBindingM102317a;
        }

        /* JADX INFO: renamed from: f */
        public final void m102398f(ExportChoiceWordItem item, boolean isDark) {
            Intrinsics.m151744j(item, "item");
            this.binding.f108843e.setText(item.getWord().getWord());
            this.binding.f108842d.setText(item.getWord().getPartOfSpeech());
            int i3 = isDark ? com.kursx.smartbook.res.R.color.f114204p : com.kursx.smartbook.res.R.color.f114190b;
            View view = this.itemView;
            view.setBackgroundColor(ResourcesCompat.m27011d(view.getResources(), i3, this.itemView.getContext().getTheme()));
            this.binding.f108841c.setText(((RuWord) CollectionsKt.m151148u0(item.getWord().getTranslations())).getWord());
            this.binding.f108840b.setEnabled(false);
            this.binding.f108840b.setImageResource(item.getIsSelected() ? R.drawable.f108625b : R.drawable.f108624a);
        }
    }

    public ExportChoiceWordAdapter(Function1 clickAction) {
        Intrinsics.m151744j(clickAction, "clickAction");
        this.clickAction = clickAction;
        this.items = CollectionsKt.m151042n();
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m102394k(ExportChoiceWordAdapter exportChoiceWordAdapter, ViewHolder viewHolder, View view) {
        Function1 function1 = exportChoiceWordAdapter.clickAction;
        List list = exportChoiceWordAdapter.items;
        Integer numM108801v = ViewExtensionsKt.m108801v(viewHolder);
        if (numM108801v != null) {
            function1.invoke(Integer.valueOf(((ExportChoiceWordItem) list.get(numM108801v.intValue())).getWord().getId()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.m102398f((ExportChoiceWordItem) this.items.get(position), position % 2 == 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final ViewHolder viewHolder = new ViewHolder(parent);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: l0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportChoiceWordAdapter.m102394k(this.f183064b, viewHolder, view);
            }
        });
        return viewHolder;
    }

    /* JADX INFO: renamed from: l */
    public final void m102397l(List value) {
        Intrinsics.m151744j(value, "value");
        this.items = value;
        notifyDataSetChanged();
    }
}
