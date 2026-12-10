package com.kursx.smartbook.translation.google;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.json.C13832nb;
import com.kursx.smartbook.shared.extensions.ColorInt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.databinding.ItemDefinitionGoogleBinding;
import com.kursx.smartbook.translation.google.GoogleDefinitionHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/GoogleDefinitionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "translationTextPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "translateWord", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/Colors;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/translation/google/GoogleDefinitionItem;", "googleDefinitionItem", "i", "(Lcom/kursx/smartbook/translation/google/GoogleDefinitionItem;)V", "g", "l", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "m", "Lcom/kursx/smartbook/shared/preferences/Colors;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/translation/databinding/ItemDefinitionGoogleBinding;", "o", "Lcom/kursx/smartbook/translation/databinding/ItemDefinitionGoogleBinding;", "getBinding", "()Lcom/kursx/smartbook/translation/databinding/ItemDefinitionGoogleBinding;", "binding", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleDefinitionHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextPreferences sourceTextPreferences;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function1 translateWord;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ItemDefinitionGoogleBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDefinitionHolder(TextPreferences textPreferences, TextPreferences textPreferences2, Colors colors, ViewGroup parent, Function1 translateWord) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119853j, parent, false));
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(translateWord, "translateWord");
        this.sourceTextPreferences = textPreferences;
        this.colors = colors;
        this.translateWord = translateWord;
        ItemDefinitionGoogleBinding itemDefinitionGoogleBindingM110241a = ItemDefinitionGoogleBinding.m110241a(this.itemView);
        Intrinsics.m151743i(itemDefinitionGoogleBindingM110241a, "bind(...)");
        this.binding = itemDefinitionGoogleBindingM110241a;
        if (textPreferences != null) {
            TextView mainDefinition = itemDefinitionGoogleBindingM110241a.f120250c;
            Intrinsics.m151743i(mainDefinition, "mainDefinition");
            TextPreferencesKt.m108915a(mainDefinition, textPreferences);
            TextView secondaryDefinition = itemDefinitionGoogleBindingM110241a.f120251d;
            Intrinsics.m151743i(secondaryDefinition, "secondaryDefinition");
            TextPreferencesKt.m108915a(secondaryDefinition, textPreferences2);
            TextView synonymsText = itemDefinitionGoogleBindingM110241a.f120256i;
            Intrinsics.m151743i(synonymsText, "synonymsText");
            TextPreferencesKt.m108915a(synonymsText, textPreferences);
            TextView synonymsCount = itemDefinitionGoogleBindingM110241a.f120253f;
            Intrinsics.m151743i(synonymsCount, "synonymsCount");
            TextPreferencesKt.m108915a(synonymsCount, textPreferences);
            ImageView synonymsImage = itemDefinitionGoogleBindingM110241a.f120254g;
            Intrinsics.m151743i(synonymsImage, "synonymsImage");
            ViewExtensionsKt.m108804y(synonymsImage, ColorInt.m108714a(colors.m108899c(ViewExtensionsKt.m108792m(this))));
        }
        itemDefinitionGoogleBindingM110241a.f120255h.setLayoutManager(new FlexboxLayoutManager(ViewExtensionsKt.m108792m(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m110437h(GoogleDefinitionHolder googleDefinitionHolder, GoogleDefinitionItem googleDefinitionItem, View view) {
        googleDefinitionHolder.m110438i(googleDefinitionItem);
    }

    /* JADX INFO: renamed from: i */
    private final void m110438i(GoogleDefinitionItem googleDefinitionItem) {
        TextPreferences textPreferencesM108910b;
        LinearLayout synonymsButton = this.binding.f120252e;
        Intrinsics.m151743i(synonymsButton, "synonymsButton");
        ViewExtensionsKt.m108795p(synonymsButton);
        RecyclerView synonymsList = this.binding.f120255h;
        Intrinsics.m151743i(synonymsList, "synonymsList");
        ViewExtensionsKt.m108797r(synonymsList);
        RecyclerView recyclerView = this.binding.f120255h;
        TextPreferences textPreferences = this.sourceTextPreferences;
        if (textPreferences != null) {
            Colors colors = this.colors;
            Context context = this.itemView.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            textPreferencesM108910b = TextPreferences.m108910b(textPreferences, null, Integer.valueOf(colors.m108899c(context)), null, 5, null);
        } else {
            textPreferencesM108910b = null;
        }
        Colors colors2 = this.colors;
        List synonyms = googleDefinitionItem.getDefinition().getSynonyms();
        if (synonyms == null) {
            synonyms = CollectionsKt.m151042n();
        }
        List list = synonyms;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new SynonymItem((String) it.next()));
        }
        recyclerView.setAdapter(new GoogleSynonymsAdapter(textPreferencesM108910b, colors2, arrayList, this.translateWord));
    }

    /* JADX INFO: renamed from: g */
    public final void m110439g(final GoogleDefinitionItem googleDefinitionItem) {
        Intrinsics.m151744j(googleDefinitionItem, "googleDefinitionItem");
        List categories = googleDefinitionItem.getDefinition().getCategories();
        List list = categories;
        if (list == null || list.isEmpty()) {
            RecyclerView categoryList = this.binding.f120249b;
            Intrinsics.m151743i(categoryList, "categoryList");
            ViewExtensionsKt.m108795p(categoryList);
        } else {
            RecyclerView categoryList2 = this.binding.f120249b;
            Intrinsics.m151743i(categoryList2, "categoryList");
            ViewExtensionsKt.m108797r(categoryList2);
            this.binding.f120249b.setLayoutManager(new FlexboxLayoutManager(this.binding.f120249b.getContext()));
            this.binding.f120249b.setAdapter(new CategoriesAdapter(this.sourceTextPreferences, categories));
        }
        String str = (String) CollectionsKt.m151154x0(googleDefinitionItem.getDefinition().getDefinition(), 0);
        if (str != null) {
            TextView mainDefinition = this.binding.f120250c;
            Intrinsics.m151743i(mainDefinition, "mainDefinition");
            ViewExtensionsKt.m108797r(mainDefinition);
            this.binding.f120250c.setText(str);
        } else {
            TextView mainDefinition2 = this.binding.f120250c;
            Intrinsics.m151743i(mainDefinition2, "mainDefinition");
            ViewExtensionsKt.m108795p(mainDefinition2);
        }
        String str2 = (String) CollectionsKt.m151154x0(googleDefinitionItem.getDefinition().getDefinition(), 1);
        if (str2 != null) {
            TextView secondaryDefinition = this.binding.f120251d;
            Intrinsics.m151743i(secondaryDefinition, "secondaryDefinition");
            ViewExtensionsKt.m108797r(secondaryDefinition);
            this.binding.f120251d.setText(str2);
        } else {
            TextView secondaryDefinition2 = this.binding.f120251d;
            Intrinsics.m151743i(secondaryDefinition2, "secondaryDefinition");
            ViewExtensionsKt.m108795p(secondaryDefinition2);
        }
        List synonyms = googleDefinitionItem.getDefinition().getSynonyms();
        int size = synonyms != null ? synonyms.size() : 0;
        if (size <= 2) {
            m110438i(googleDefinitionItem);
            return;
        }
        this.binding.f120253f.setText(String.valueOf(size));
        LinearLayout synonymsButton = this.binding.f120252e;
        Intrinsics.m151743i(synonymsButton, "synonymsButton");
        ViewExtensionsKt.m108797r(synonymsButton);
        RecyclerView synonymsList = this.binding.f120255h;
        Intrinsics.m151743i(synonymsList, "synonymsList");
        ViewExtensionsKt.m108795p(synonymsList);
        this.binding.f120252e.setOnClickListener(new View.OnClickListener() { // from class: e1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoogleDefinitionHolder.m110437h(this.f162416b, googleDefinitionItem, view);
            }
        });
    }
}
