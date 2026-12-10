package com.kursx.smartbook.translation.google;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.databinding.ItemClickableWordBinding;
import com.kursx.smartbook.translation.google.SynonymHolder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/SynonymHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "textPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "translate", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/Colors;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/translation/google/SynonymItem;", "item", "h", "(Lcom/kursx/smartbook/translation/google/SynonymItem;)V", "l", "Lkotlin/jvm/functions/Function1;", "getTranslate", "()Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/translation/databinding/ItemClickableWordBinding;", "m", "Lcom/kursx/smartbook/translation/databinding/ItemClickableWordBinding;", "getBinding", "()Lcom/kursx/smartbook/translation/databinding/ItemClickableWordBinding;", "binding", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SynonymHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 translate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemClickableWordBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SynonymHolder(TextPreferences textPreferences, Colors colors, ViewGroup parent, Function1 translate) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119850g, parent, false));
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(translate, "translate");
        this.translate = translate;
        ItemClickableWordBinding itemClickableWordBindingM110236a = ItemClickableWordBinding.m110236a(this.itemView);
        Intrinsics.m151743i(itemClickableWordBindingM110236a, "bind(...)");
        this.binding = itemClickableWordBindingM110236a;
        TextView text = itemClickableWordBindingM110236a.f120231c;
        Intrinsics.m151743i(text, "text");
        TextPreferencesKt.m108915a(text, textPreferences);
        if (textPreferences != null) {
            itemClickableWordBindingM110236a.f120230b.getIndeterminateDrawable().setColorFilter(new PorterDuffColorFilter(colors.m108899c(ViewExtensionsKt.m108792m(this)), PorterDuff.Mode.SRC_IN));
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: e1.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SynonymHolder.m110453g(this.f162422b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m110453g(SynonymHolder synonymHolder, View view) {
        ProgressBar progress = synonymHolder.binding.f120230b;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108797r(progress);
        Function1 function1 = synonymHolder.translate;
        Integer numM108801v = ViewExtensionsKt.m108801v(synonymHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m110454h(SynonymItem item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f120231c.setText(item.getSynonym());
    }
}
