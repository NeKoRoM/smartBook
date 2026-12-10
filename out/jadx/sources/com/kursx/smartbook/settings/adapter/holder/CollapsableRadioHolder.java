package com.kursx.smartbook.settings.adapter.holder;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.holder.CollapsableRadioHolder;
import com.kursx.smartbook.settings.databinding.ItemSettingRadioBinding;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001d²\u0006\u0018\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00198\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/CollapsableRadioHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lkotlin/Function1;", "", "", "onClickLink", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/EncrDataImpl;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$CollapsableRadio;", "item", "Lkotlin/Function0;", "onClickAutoTranslate", C13832nb.f102296q, "(Lcom/kursx/smartbook/settings/adapter/SettingItem$CollapsableRadio;Lkotlin/jvm/functions/Function0;)V", "l", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "m", "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/settings/databinding/ItemSettingRadioBinding;", "Lcom/kursx/smartbook/settings/databinding/ItemSettingRadioBinding;", "binding", "", "", "Landroid/widget/RadioButton;", "radioButtons", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CollapsableRadioHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 onClickLink;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ItemSettingRadioBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollapsableRadioHolder(ViewGroup parent, EncrDataImpl encrData, Function1 onClickLink) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f115404A));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(onClickLink, "onClickLink");
        this.encrData = encrData;
        this.onClickLink = onClickLink;
        ItemSettingRadioBinding itemSettingRadioBindingM107235a = ItemSettingRadioBinding.m107235a(this.itemView);
        Intrinsics.m151743i(itemSettingRadioBindingM107235a, "bind(...)");
        this.binding = itemSettingRadioBindingM107235a;
        itemSettingRadioBindingM107235a.f116116c.setOnClickListener(new View.OnClickListener() { // from class: v0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollapsableRadioHolder.m106902l(this.f195297b, view);
            }
        });
        itemSettingRadioBindingM107235a.f116115b.setOnClickListener(new View.OnClickListener() { // from class: v0.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollapsableRadioHolder.m106903m(this.f195298b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m106902l(CollapsableRadioHolder collapsableRadioHolder, View view) {
        SwitchCompat switchCompat = collapsableRadioHolder.binding.f116118e;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m106903m(CollapsableRadioHolder collapsableRadioHolder, View view) {
        SwitchCompat switchCompat = collapsableRadioHolder.binding.f116118e;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Map m106904o(final SettingItem.CollapsableRadio collapsableRadio, CollapsableRadioHolder collapsableRadioHolder) {
        List<Triple> radioButtons = collapsableRadio.getRadioButtons();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(radioButtons, 10));
        for (Triple triple : radioButtons) {
            final String str = (String) triple.getFirst();
            String str2 = (String) triple.getSecond();
            Integer num = (Integer) triple.getThird();
            RadioButton radioButton = new RadioButton(new ContextThemeWrapper(collapsableRadioHolder.itemView.getContext(), com.kursx.smartbook.res.R.style.f114272d));
            radioButton.setText(str2);
            radioButton.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            if (num != null) {
                radioButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(radioButton.getContext(), num.intValue()), (Drawable) null);
            }
            if (!Intrinsics.m151739e(collapsableRadio.getValue(), collapsableRadio.getDisabled()) && Intrinsics.m151739e(collapsableRadio.getValue(), str)) {
                radioButton.setChecked(true);
            }
            radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v0.m
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    CollapsableRadioHolder.m106905p(collapsableRadio, str, compoundButton, z2);
                }
            });
            arrayList.add(TuplesKt.m150704a(str, radioButton));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            linkedHashMap.put((String) ((Pair) obj).m150681e(), obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.m151195f(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), (RadioButton) ((Pair) entry.getValue()).m150682f());
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m106905p(SettingItem.CollapsableRadio collapsableRadio, String str, CompoundButton compoundButton, boolean z2) {
        if (z2) {
            collapsableRadio.getOnEvent().invoke(new SettingsUiEvent.StringPreferenceChanged(collapsableRadio.getSbKey(), str));
            collapsableRadio.getCallback().invoke(str);
        }
    }

    /* JADX INFO: renamed from: q */
    private static final Map m106906q(Lazy lazy) {
        return (Map) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m106907r(CollapsableRadioHolder collapsableRadioHolder, SettingItem.CollapsableRadio collapsableRadio, Lazy lazy, CompoundButton compoundButton, boolean z2) {
        RadioButton radioButton;
        Integer numM108801v = ViewExtensionsKt.m108801v(collapsableRadioHolder);
        if (numM108801v != null) {
            collapsableRadio.getOnEvent().invoke(new SettingsUiEvent.CollapsableRadioCheckedChanged(numM108801v.intValue(), z2));
            RadioGroup radioGroup = collapsableRadioHolder.binding.f116117d;
            Intrinsics.m151743i(radioGroup, "radioGroup");
            radioGroup.setVisibility(z2 ? 0 : 8);
            if (!z2 || (radioButton = (RadioButton) m106906q(lazy).get(collapsableRadio.getDefault())) == null) {
                return;
            }
            radioButton.setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m106908s(CollapsableRadioHolder collapsableRadioHolder) {
        Function1 function1 = collapsableRadioHolder.onClickLink;
        Integer numM108801v = ViewExtensionsKt.m108801v(collapsableRadioHolder);
        if (numM108801v == null) {
            return Unit.f175455a;
        }
        function1.invoke(numM108801v);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    public final void m106909n(final SettingItem.CollapsableRadio item, final Function0 onClickAutoTranslate) {
        Translator translatorM102627a;
        Intrinsics.m151744j(item, "item");
        if (onClickAutoTranslate != null) {
            String strM108249d = this.encrData.m108249d();
            if (strM108249d == null || (translatorM102627a = Translator.INSTANCE.m102627a(strM108249d)) == null) {
                translatorM102627a = TextTranslator.Text;
            }
            String string = ViewExtensionsKt.m108792m(this).getString(TranslatorExtensionsKt.m110173b(translatorM102627a));
            Intrinsics.m151743i(string, "let(...)");
            SpannableString spannableString = new SpannableString(item.getDescription() + ". " + string + " ");
            ImageSpan imageSpan = new ImageSpan(ViewExtensionsKt.m108792m(this), R.drawable.f115279a, 1);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.kursx.smartbook.settings.adapter.holder.CollapsableRadioHolder$bind$cs$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.m151744j(widget, "widget");
                    onClickAutoTranslate.invoke();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.m151744j(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setTextSize(ds.getTextSize() * 0.95f);
                    ds.setColor(ContextCompat.getColor(ViewExtensionsKt.m108792m(this.f115661b), com.kursx.smartbook.res.R.color.f114183H));
                }
            };
            spannableString.setSpan(imageSpan, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(clickableSpan, (spannableString.length() - string.length()) - 1, spannableString.length() - 1, 33);
            this.binding.f116115b.setText(spannableString);
            this.binding.f116115b.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            this.binding.f116115b.setText(item.getDescription());
        }
        if (item.getLink() != null) {
            TextView name = this.binding.f116116c;
            Intrinsics.m151743i(name, "name");
            ViewExtensionsKt.m108772E(name, item.getTitle(), new Function0() { // from class: v0.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollapsableRadioHolder.m106908s(this.f195299b);
                }
            });
        } else {
            this.binding.f116116c.setText(item.getTitle());
        }
        final Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: v0.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollapsableRadioHolder.m106904o(item, this);
            }
        });
        TextView description = this.binding.f116115b;
        Intrinsics.m151743i(description, "description");
        String description2 = item.getDescription();
        description.setVisibility(description2 == null || description2.length() == 0 ? 8 : 0);
        this.binding.f116117d.removeAllViews();
        if (!Intrinsics.m151739e(item.getValue(), item.getDisabled())) {
            Iterator it = m106906q(lazyB).values().iterator();
            while (it.hasNext()) {
                this.binding.f116117d.addView((RadioButton) it.next());
            }
            RadioGroup radioGroup = this.binding.f116117d;
            Intrinsics.m151743i(radioGroup, "radioGroup");
            ViewExtensionsKt.m108797r(radioGroup);
        }
        this.binding.f116118e.setOnCheckedChangeListener(null);
        this.binding.f116118e.setChecked(true ^ Intrinsics.m151739e(item.getValue(), item.getDisabled()));
        this.binding.f116118e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v0.l
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                CollapsableRadioHolder.m106907r(this.f195302a, item, lazyB, compoundButton, z2);
            }
        });
    }
}
