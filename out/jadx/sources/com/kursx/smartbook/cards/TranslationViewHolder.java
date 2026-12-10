package com.kursx.smartbook.cards;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.cards.databinding.ItemWordsTranslationBinding;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/cards/TranslationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "editable", "Lcom/kursx/smartbook/cards/WordCreatingMvpView;", "wordCreatingMvpView", "Landroid/view/ViewGroup;", "parent", "<init>", "(ZLcom/kursx/smartbook/cards/WordCreatingMvpView;Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/cards/WordEditingAdapter$TranslationItem;", "item", "", "l", "(Lcom/kursx/smartbook/cards/WordEditingAdapter$TranslationItem;)V", "Z", "Lcom/kursx/smartbook/cards/databinding/ItemWordsTranslationBinding;", "m", "Lcom/kursx/smartbook/cards/databinding/ItemWordsTranslationBinding;", "()Lcom/kursx/smartbook/cards/databinding/ItemWordsTranslationBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslationViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean editable;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemWordsTranslationBinding view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslationViewHolder(boolean z2, final WordCreatingMvpView wordCreatingMvpView, ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f106414c, parent, false));
        Intrinsics.m151744j(wordCreatingMvpView, "wordCreatingMvpView");
        Intrinsics.m151744j(parent, "parent");
        this.editable = z2;
        ItemWordsTranslationBinding itemWordsTranslationBindingM100746a = ItemWordsTranslationBinding.m100746a(this.itemView);
        Intrinsics.m151743i(itemWordsTranslationBindingM100746a, "bind(...)");
        this.view = itemWordsTranslationBindingM100746a;
        itemWordsTranslationBindingM100746a.f106598c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.cards.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                TranslationViewHolder.m100599i(this.f106587a, wordCreatingMvpView, compoundButton, z3);
            }
        });
        itemWordsTranslationBindingM100746a.f106598c.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.cards.e
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return TranslationViewHolder.m100600j(this.f106600b, wordCreatingMvpView, view);
            }
        });
        itemWordsTranslationBindingM100746a.f106599d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.cards.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TranslationViewHolder.m100601k(this.f106602b, wordCreatingMvpView, view);
            }
        });
        TextView textView = itemWordsTranslationBindingM100746a.f106597b;
        String string = this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117779j0);
        Intrinsics.m151743i(string, "getString(...)");
        String strSubstring = string.substring(0, 1);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        textView.setText(StringExtensionsKt.m108765d(strSubstring));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m100599i(TranslationViewHolder translationViewHolder, WordCreatingMvpView wordCreatingMvpView, CompoundButton compoundButton, boolean z2) {
        Integer numM108801v = ViewExtensionsKt.m108801v(translationViewHolder);
        if (numM108801v != null) {
            wordCreatingMvpView.mo100677h(numM108801v.intValue(), z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m100600j(TranslationViewHolder translationViewHolder, WordCreatingMvpView wordCreatingMvpView, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(translationViewHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            wordCreatingMvpView.mo100658F();
            wordCreatingMvpView.mo100677h(iIntValue, true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m100601k(TranslationViewHolder translationViewHolder, WordCreatingMvpView wordCreatingMvpView, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(translationViewHolder);
        if (numM108801v != null) {
            wordCreatingMvpView.mo100682t(numM108801v.intValue());
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m100602l(WordEditingAdapter.TranslationItem item) {
        Intrinsics.m151744j(item, "item");
        this.view.f106599d.setText(item.getText());
        this.view.f106598c.setChecked(item.getChecked());
        TextView context = this.view.f106597b;
        Intrinsics.m151743i(context, "context");
        context.setVisibility(!Intrinsics.m151739e(item.getContext(), "") ? 0 : 8);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ItemWordsTranslationBinding getView() {
        return this.view;
    }
}
