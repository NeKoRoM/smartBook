package com.kursx.smartbook.shared;

import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.entities.CheckableItem;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/CheckableLanguagesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/shared/CheckBoxHolder;", "", "Lcom/kursx/smartbook/entities/CheckableItem;", "data", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lkotlin/Function1;", "", "callback", "<init>", "(Ljava/util/List;Lcom/kursx/smartbook/shared/LanguageStorage;Lkotlin/jvm/functions/Function1;)V", "holder", "", C14170v8.h.f104147L, "i", "(Lcom/kursx/smartbook/shared/CheckBoxHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/shared/CheckBoxHolder;", "getItemCount", "()I", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/LanguageStorage;", "l", "Lkotlin/jvm/functions/Function1;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class CheckableLanguagesAdapter extends RecyclerView.Adapter<CheckBoxHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List data;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 callback;

    public CheckableLanguagesAdapter(List data, LanguageStorage languageStorage, Function1 function1) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        this.data = data;
        this.languageStorage = languageStorage;
        this.callback = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m108197k(CheckBoxHolder checkBoxHolder, CheckableLanguagesAdapter checkableLanguagesAdapter, CompoundButton compoundButton, boolean z2) {
        Integer numM108801v = ViewExtensionsKt.m108801v(checkBoxHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            ((CheckableItem) checkableLanguagesAdapter.data.get(iIntValue)).m102601e(z2);
            Function1 function1 = checkableLanguagesAdapter.callback;
            if (function1 != null) {
                function1.invoke(checkableLanguagesAdapter.data.get(iIntValue));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CheckBoxHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        CheckableItem checkableItem = (CheckableItem) this.data.get(position);
        holder.getCheckBox().setText(this.languageStorage.mo104507a(checkableItem.getValue()));
        holder.getCheckBox().setChecked(checkableItem.getChecked());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public CheckBoxHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final CheckBoxHolder checkBoxHolder = new CheckBoxHolder(parent);
        checkBoxHolder.getCheckBox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.shared.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                CheckableLanguagesAdapter.m108197k(checkBoxHolder, this, compoundButton, z2);
            }
        });
        return checkBoxHolder;
    }
}
