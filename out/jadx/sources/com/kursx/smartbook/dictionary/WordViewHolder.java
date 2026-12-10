package com.kursx.smartbook.dictionary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.dictionary.databinding.ItemWordBinding;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.view.SwipeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/WordViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "dictionaryView", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "<init>", "(Lcom/kursx/smartbook/dictionary/DictionaryMvpView;Landroid/view/ViewGroup;I)V", "Lcom/kursx/smartbook/dictionary/databinding/ItemWordBinding;", "l", "Lcom/kursx/smartbook/dictionary/databinding/ItemWordBinding;", "()Lcom/kursx/smartbook/dictionary/databinding/ItemWordBinding;", "binding", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WordViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemWordBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordViewHolder(final DictionaryMvpView dictionaryView, ViewGroup parent, int i3) {
        super(LayoutInflater.from(parent.getContext()).inflate(i3, parent, false));
        Intrinsics.m151744j(dictionaryView, "dictionaryView");
        Intrinsics.m151744j(parent, "parent");
        ItemWordBinding itemWordBindingM102320a = ItemWordBinding.m102320a(this.itemView);
        Intrinsics.m151743i(itemWordBindingM102320a, "bind(...)");
        this.binding = itemWordBindingM102320a;
        itemWordBindingM102320a.f108847c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordViewHolder.m102274i(this.f108956b, dictionaryView, view);
            }
        });
        itemWordBindingM102320a.f108847c.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.dictionary.j0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return WordViewHolder.m102275j(this.f108959b, dictionaryView, view);
            }
        });
        itemWordBindingM102320a.f108849e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordViewHolder.m102276k(this.f108962b, dictionaryView, view);
            }
        });
        itemWordBindingM102320a.f108850f.m109018k(SwipeLayout.DragEdge.Right, itemWordBindingM102320a.f108849e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m102274i(WordViewHolder wordViewHolder, DictionaryMvpView dictionaryMvpView, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(wordViewHolder);
        if (numM108801v != null) {
            dictionaryMvpView.mo102104v(numM108801v.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m102275j(WordViewHolder wordViewHolder, DictionaryMvpView dictionaryMvpView, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(wordViewHolder);
        if (numM108801v == null) {
            return false;
        }
        dictionaryMvpView.mo102077A(numM108801v.intValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m102276k(WordViewHolder wordViewHolder, DictionaryMvpView dictionaryMvpView, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(wordViewHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            if (dictionaryMvpView.mo102096k().getRemove()) {
                dictionaryMvpView.mo102098o(iIntValue);
                return;
            }
            DialogBuilder dialogBuilder = DialogBuilder.f117290a;
            Context contextM108792m = ViewExtensionsKt.m108792m(wordViewHolder);
            String string = ViewExtensionsKt.m108792m(wordViewHolder).getString(com.kursx.smartbook.shared.R.string.f117914y0, dictionaryMvpView.mo102096k().mo102726e(ViewExtensionsKt.m108792m(wordViewHolder)));
            Intrinsics.m151743i(string, "getString(...)");
            dialogBuilder.m108238l(contextM108792m, string);
        }
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final ItemWordBinding getBinding() {
        return this.binding;
    }
}
