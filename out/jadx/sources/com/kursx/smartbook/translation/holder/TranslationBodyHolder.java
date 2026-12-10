package com.kursx.smartbook.translation.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.adapter.TranslationBodyItem;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/translation/holder/TranslationBodyHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "translationTextPreferences", "savedWordsTextPreferences", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function2;", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;)V", "Lcom/kursx/smartbook/translation/adapter/TranslationBodyItem;", "item", "h", "(Lcom/kursx/smartbook/translation/adapter/TranslationBodyItem;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "subItemSyn", "m", "subItemWord", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslationBodyHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private TextView subItemSyn;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private TextView subItemWord;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslationBodyHolder(TextPreferences textPreferences, TextPreferences textPreferences2, ViewGroup parent, final Function2 listener) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119858o, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(listener, "listener");
        View viewFindViewById = this.itemView.findViewById(R.id.f119770O0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.subItemSyn = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f119772P0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.subItemWord = textView;
        TextPreferencesKt.m108915a(textView, textPreferences);
        TextPreferencesKt.m108915a(this.subItemSyn, textPreferences2);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TranslationBodyHolder.m110517g(this.f120576b, listener, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m110517g(TranslationBodyHolder translationBodyHolder, Function2 function2, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(translationBodyHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m110518h(TranslationBodyItem item) {
        Intrinsics.m151744j(item, "item");
        String synonyms = item.getSynonyms();
        if (synonyms == null) {
            synonyms = "";
        }
        String strM108767f = StringExtensionsKt.m108767f(item.getTranslation());
        if (synonyms.length() > 0) {
            strM108767f = strM108767f + " - " + synonyms;
        }
        this.subItemWord.setText(strM108767f);
        String means = item.getMeans();
        String str = means != null ? means : "";
        if (str.length() == 0) {
            ViewExtensionsKt.m108795p(this.subItemSyn);
        } else {
            this.subItemSyn.setText(str);
        }
    }
}
