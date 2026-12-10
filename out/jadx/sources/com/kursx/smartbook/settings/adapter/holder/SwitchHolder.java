package com.kursx.smartbook.settings.adapter.holder;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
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
import com.kursx.smartbook.settings.adapter.holder.SwitchHolder;
import com.kursx.smartbook.settings.databinding.ItemSwitchBinding;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/SwitchHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lkotlin/Function1;", "", "", "onClickLink", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/EncrDataImpl;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$Switch;", "item", "Lkotlin/Function0;", "onClickAutoTranslate", "j", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$Switch;Lkotlin/jvm/functions/Function0;)V", "l", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "m", "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/settings/databinding/ItemSwitchBinding;", C13832nb.f102296q, "Lcom/kursx/smartbook/settings/databinding/ItemSwitchBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SwitchHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 onClickLink;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ItemSwitchBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchHolder(ViewGroup parent, Colors colors, EncrDataImpl encrData, Function1 onClickLink) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f115407D));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(onClickLink, "onClickLink");
        this.encrData = encrData;
        this.onClickLink = onClickLink;
        ItemSwitchBinding itemSwitchBindingM107240a = ItemSwitchBinding.m107240a(this.itemView);
        Intrinsics.m151743i(itemSwitchBindingM107240a, "bind(...)");
        this.binding = itemSwitchBindingM107240a;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: v0.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchHolder.m106918i(this.f195307b, view);
            }
        };
        this.itemView.setOnClickListener(onClickListener);
        itemSwitchBindingM107240a.f116123b.setOnClickListener(onClickListener);
        itemSwitchBindingM107240a.f116124c.setOnClickListener(onClickListener);
        if (colors != null) {
            itemSwitchBindingM107240a.f116124c.setTextColor(colors.m108900d(ViewExtensionsKt.m108792m(this)));
            itemSwitchBindingM107240a.f116123b.setTextColor(colors.m108905j(ViewExtensionsKt.m108792m(this)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m106918i(SwitchHolder switchHolder, View view) {
        SwitchCompat switchCompat = switchHolder.binding.f116125d;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m106919k(SwitchHolder switchHolder) {
        Function1 function1 = switchHolder.onClickLink;
        Integer numM108801v = ViewExtensionsKt.m108801v(switchHolder);
        if (numM108801v == null) {
            return Unit.f175455a;
        }
        function1.invoke(numM108801v);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m106920l(SwitchHolder switchHolder, SettingItem.Switch r2, CompoundButton compoundButton, boolean z2) {
        Integer numM108801v = ViewExtensionsKt.m108801v(switchHolder);
        if (numM108801v != null) {
            r2.getOnEvent().invoke(new SettingsUiEvent.SwitchItemChanged(numM108801v.intValue(), z2));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m106921j(final SettingItem.Switch item, final Function0 onClickAutoTranslate) {
        Translator translatorM102627a;
        Intrinsics.m151744j(item, "item");
        boolean z2 = true;
        if (onClickAutoTranslate != null) {
            String strM108249d = this.encrData.m108249d();
            if (strM108249d == null || (translatorM102627a = Translator.INSTANCE.m102627a(strM108249d)) == null) {
                translatorM102627a = TextTranslator.Text;
            }
            String string = ViewExtensionsKt.m108792m(this).getString(TranslatorExtensionsKt.m110173b(translatorM102627a));
            Intrinsics.m151743i(string, "let(...)");
            SpannableString spannableString = new SpannableString(item.m106839c(ViewExtensionsKt.m108792m(this)) + ". " + string + " ");
            ImageSpan imageSpan = new ImageSpan(ViewExtensionsKt.m108792m(this), R.drawable.f115279a, 1);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.kursx.smartbook.settings.adapter.holder.SwitchHolder$bind$cs$1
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
                    ds.setColor(ContextCompat.getColor(ViewExtensionsKt.m108792m(this.f115672b), com.kursx.smartbook.res.R.color.f114183H));
                }
            };
            spannableString.setSpan(imageSpan, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(clickableSpan, (spannableString.length() - string.length()) - 1, spannableString.length() - 1, 33);
            this.binding.f116123b.setText(spannableString);
            this.binding.f116123b.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            this.binding.f116123b.setText(item.m106839c(ViewExtensionsKt.m108792m(this)));
        }
        TextView description = this.binding.f116123b;
        Intrinsics.m151743i(description, "description");
        if (item.getAnnotation() == null && item.getAnnotationId() == 0) {
            z2 = false;
        }
        description.setVisibility(z2 ? 0 : 8);
        if (item.getQuestionLink() != null) {
            TextView name = this.binding.f116124c;
            Intrinsics.m151743i(name, "name");
            String name2 = item.getName();
            if (name2 == null) {
                name2 = ViewExtensionsKt.m108792m(this).getString(item.getNameId());
                Intrinsics.m151743i(name2, "getString(...)");
            }
            ViewExtensionsKt.m108772E(name, name2, new Function0() { // from class: v0.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SwitchHolder.m106919k(this.f195308b);
                }
            });
        } else {
            TextView textView = this.binding.f116124c;
            String name3 = item.getName();
            if (name3 == null) {
                name3 = ViewExtensionsKt.m108792m(this).getString(item.getNameId());
                Intrinsics.m151743i(name3, "getString(...)");
            }
            textView.setText(name3);
        }
        this.binding.f116125d.setOnCheckedChangeListener(null);
        this.binding.f116125d.setChecked(item.getChecked());
        this.binding.f116125d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v0.q
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                SwitchHolder.m106920l(this.f195309a, item, compoundButton, z3);
            }
        });
    }
}
