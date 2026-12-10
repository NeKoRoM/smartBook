package com.kursx.smartbook.translation.holder;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.databinding.ItemTranslationGoogleBinding;
import com.kursx.smartbook.translation.google.GoogleTranslationItem;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/translation/holder/GoogleTranslationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "translationTextPreferences", "synonimsTextPreferences", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lkotlin/Function2;", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "", "onClick", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/preferences/Colors;Lkotlin/jvm/functions/Function2;)V", "Lcom/kursx/smartbook/translation/google/GoogleTranslationItem;", "item", "j", "(Lcom/kursx/smartbook/translation/google/GoogleTranslationItem;)V", "l", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "m", "Lcom/kursx/smartbook/shared/preferences/Colors;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function2;", "Lcom/kursx/smartbook/translation/databinding/ItemTranslationGoogleBinding;", "o", "Lcom/kursx/smartbook/translation/databinding/ItemTranslationGoogleBinding;", "getBinding", "()Lcom/kursx/smartbook/translation/databinding/ItemTranslationGoogleBinding;", "binding", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleTranslationHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextPreferences synonimsTextPreferences;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function2 onClick;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ItemTranslationGoogleBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleTranslationHolder(TextPreferences textPreferences, TextPreferences textPreferences2, ViewGroup parent, Colors colors, Function2 onClick) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119859p, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(onClick, "onClick");
        this.synonimsTextPreferences = textPreferences2;
        this.colors = colors;
        this.onClick = onClick;
        ItemTranslationGoogleBinding itemTranslationGoogleBindingM110249a = ItemTranslationGoogleBinding.m110249a(this.itemView);
        Intrinsics.m151743i(itemTranslationGoogleBindingM110249a, "bind(...)");
        this.binding = itemTranslationGoogleBindingM110249a;
        TextView word = itemTranslationGoogleBindingM110249a.f120269e;
        Intrinsics.m151743i(word, "word");
        TextPreferencesKt.m108915a(word, textPreferences);
        if (textPreferences != null) {
            View[] viewArr = {itemTranslationGoogleBindingM110249a.f120266b, itemTranslationGoogleBindingM110249a.f120267c, itemTranslationGoogleBindingM110249a.f120268d};
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                Intrinsics.m151741g(view);
                Colors colors2 = this.colors;
                Context context = parent.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                view.setBackgroundColor(colors2.m108899c(context));
            }
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GoogleTranslationHolder.m110502g(this.f120568b, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m110502g(GoogleTranslationHolder googleTranslationHolder, View view) {
        Function2 function2 = googleTranslationHolder.onClick;
        Integer numM108801v = ViewExtensionsKt.m108801v(googleTranslationHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, null);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m110505j(GoogleTranslationItem item) {
        Intrinsics.m151744j(item, "item");
        TextView textView = this.binding.f120269e;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) item.getTranslation());
        spannableStringBuilder.setSpan(new CharacterStyle() { // from class: com.kursx.smartbook.translation.holder.GoogleTranslationHolder$bind$1$1
            @Override // android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                int iM108905j;
                Intrinsics.m151744j(textPaint, "textPaint");
                if (this.f120522a.synonimsTextPreferences != null) {
                    textPaint.setTextSize(ViewExtensionsKt.m108792m(this.f120522a).getResources().getDimension(com.kursx.smartbook.res.R.dimen.f114217c));
                    Integer color = this.f120522a.synonimsTextPreferences.getColor();
                    if (color != null) {
                        iM108905j = color.intValue();
                    } else {
                        Colors colors = this.f120522a.colors;
                        Context context = this.f120522a.itemView.getContext();
                        Intrinsics.m151743i(context, "getContext(...)");
                        iM108905j = colors.m108905j(context);
                    }
                    textPaint.setColor(iM108905j);
                }
            }
        }, 0, item.getTranslation().length(), 0);
        if (item.getSynonyms().length() > 0) {
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) item.getSynonyms());
            spannableStringBuilder.setSpan(new CharacterStyle() { // from class: com.kursx.smartbook.translation.holder.GoogleTranslationHolder$bind$1$2
                @Override // android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    int iM108905j;
                    Intrinsics.m151744j(textPaint, "textPaint");
                    if (this.f120523a.synonimsTextPreferences != null) {
                        textPaint.setTextSize(ViewExtensionsKt.m108792m(this.f120523a).getResources().getDimension(com.kursx.smartbook.res.R.dimen.f114218d));
                        Integer color = this.f120523a.synonimsTextPreferences.getColor();
                        if (color != null) {
                            iM108905j = color.intValue();
                        } else {
                            Colors colors = this.f120523a.colors;
                            Context context = this.f120523a.itemView.getContext();
                            Intrinsics.m151743i(context, "getContext(...)");
                            iM108905j = colors.m108905j(context);
                        }
                        textPaint.setColor(iM108905j);
                    }
                }
            }, item.getTranslation().length() + 2, item.getTranslation().length() + 2 + item.getSynonyms().length(), 0);
        }
        textView.setText(spannableStringBuilder);
        View frequency1 = this.binding.f120266b;
        Intrinsics.m151743i(frequency1, "frequency1");
        ViewExtensionsKt.m108795p(frequency1);
        View frequency2 = this.binding.f120267c;
        Intrinsics.m151743i(frequency2, "frequency2");
        ViewExtensionsKt.m108795p(frequency2);
        View frequency3 = this.binding.f120268d;
        Intrinsics.m151743i(frequency3, "frequency3");
        ViewExtensionsKt.m108795p(frequency3);
        int frequency = item.getFrequency();
        if (frequency == 1) {
            View frequency4 = this.binding.f120266b;
            Intrinsics.m151743i(frequency4, "frequency1");
            ViewExtensionsKt.m108797r(frequency4);
            return;
        }
        if (frequency == 2) {
            View frequency5 = this.binding.f120266b;
            Intrinsics.m151743i(frequency5, "frequency1");
            ViewExtensionsKt.m108797r(frequency5);
            View frequency6 = this.binding.f120267c;
            Intrinsics.m151743i(frequency6, "frequency2");
            ViewExtensionsKt.m108797r(frequency6);
            return;
        }
        if (frequency != 3) {
            return;
        }
        View frequency7 = this.binding.f120266b;
        Intrinsics.m151743i(frequency7, "frequency1");
        ViewExtensionsKt.m108797r(frequency7);
        View frequency8 = this.binding.f120267c;
        Intrinsics.m151743i(frequency8, "frequency2");
        ViewExtensionsKt.m108797r(frequency8);
        View frequency9 = this.binding.f120268d;
        Intrinsics.m151743i(frequency9, "frequency3");
        ViewExtensionsKt.m108797r(frequency9);
    }
}
