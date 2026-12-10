package com.kursx.smartbook.settings.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.holder.CollapsableCheckBoxesHolder;
import com.kursx.smartbook.settings.databinding.ItemSettingCheckBoxesBinding;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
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

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0013²\u0006\u0018\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/CollapsableCheckBoxesHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$CollapsableCheckBoxes;", "item", "", "m", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$CollapsableCheckBoxes;)V", "Lcom/kursx/smartbook/settings/databinding/ItemSettingCheckBoxesBinding;", "l", "Lcom/kursx/smartbook/settings/databinding/ItemSettingCheckBoxesBinding;", "binding", "", "Lcom/kursx/smartbook/prefs/SBKey;", "Landroid/widget/CheckBox;", "checkBoxes", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CollapsableCheckBoxesHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemSettingCheckBoxesBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollapsableCheckBoxesHolder(ViewGroup parent) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f115439z));
        Intrinsics.m151744j(parent, "parent");
        ItemSettingCheckBoxesBinding itemSettingCheckBoxesBindingM107233a = ItemSettingCheckBoxesBinding.m107233a(this.itemView);
        Intrinsics.m151743i(itemSettingCheckBoxesBindingM107233a, "bind(...)");
        this.binding = itemSettingCheckBoxesBindingM107233a;
        itemSettingCheckBoxesBindingM107233a.f116109c.setOnClickListener(new View.OnClickListener() { // from class: v0.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollapsableCheckBoxesHolder.m106889k(this.f195292b, view);
            }
        });
        itemSettingCheckBoxesBindingM107233a.f116108b.setOnClickListener(new View.OnClickListener() { // from class: v0.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollapsableCheckBoxesHolder.m106890l(this.f195293b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m106889k(CollapsableCheckBoxesHolder collapsableCheckBoxesHolder, View view) {
        SwitchCompat switchCompat = collapsableCheckBoxesHolder.binding.f116113g;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m106890l(CollapsableCheckBoxesHolder collapsableCheckBoxesHolder, View view) {
        SwitchCompat switchCompat = collapsableCheckBoxesHolder.binding.f116113g;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Map m106891n(final SettingItem.CollapsableCheckBoxes collapsableCheckBoxes, CollapsableCheckBoxesHolder collapsableCheckBoxesHolder) {
        int size = collapsableCheckBoxes.getCheckBoxes().size();
        final CheckBox[] checkBoxArr = new CheckBox[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            checkBoxArr[i4] = new CheckBox(collapsableCheckBoxesHolder.itemView.getContext());
        }
        List checkBoxes = collapsableCheckBoxes.getCheckBoxes();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(checkBoxes, 10));
        for (Object obj : checkBoxes) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            Triple triple = (Triple) obj;
            final SBKey sBKey = (SBKey) triple.getFirst();
            boolean zBooleanValue = ((Boolean) triple.getSecond()).booleanValue();
            String str = (String) triple.getThird();
            CheckBox checkBox = checkBoxArr[i3];
            checkBox.setText(str);
            checkBox.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            checkBox.setChecked(zBooleanValue);
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v0.g
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    CollapsableCheckBoxesHolder.m106892o(collapsableCheckBoxes, sBKey, checkBoxArr, compoundButton, z2);
                }
            });
            arrayList.add(TuplesKt.m150704a(sBKey, checkBox));
            i3 = i5;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put((SBKey) ((Pair) obj2).m150681e(), obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.m151195f(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), (CheckBox) ((Pair) entry.getValue()).m150682f());
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m106892o(SettingItem.CollapsableCheckBoxes collapsableCheckBoxes, SBKey sBKey, CheckBox[] checkBoxArr, CompoundButton compoundButton, boolean z2) {
        collapsableCheckBoxes.getOnEvent().invoke(new SettingsUiEvent.BooleanPreferenceChanged(sBKey, z2));
        if (z2) {
            for (CheckBox checkBox : checkBoxArr) {
                checkBox.setEnabled(true);
            }
            return;
        }
        int i3 = 0;
        for (CheckBox checkBox2 : checkBoxArr) {
            if (checkBox2.isChecked()) {
                i3++;
            }
        }
        if (i3 == 1) {
            for (CheckBox checkBox3 : checkBoxArr) {
                if (checkBox3.isChecked()) {
                    checkBox3.setEnabled(false);
                    return;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }

    /* JADX INFO: renamed from: p */
    private static final Map m106893p(Lazy lazy) {
        return (Map) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m106894q(CollapsableCheckBoxesHolder collapsableCheckBoxesHolder, SettingItem.CollapsableCheckBoxes collapsableCheckBoxes, Lazy lazy, CompoundButton compoundButton, boolean z2) {
        Integer numM108801v = ViewExtensionsKt.m108801v(collapsableCheckBoxesHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            LinearLayout radioGroup = collapsableCheckBoxesHolder.binding.f116112f;
            Intrinsics.m151743i(radioGroup, "radioGroup");
            radioGroup.setVisibility(z2 ? 0 : 8);
            if (!z2) {
                Iterator it = m106893p(lazy).values().iterator();
                while (it.hasNext()) {
                    ((CheckBox) it.next()).setChecked(false);
                }
                return;
            }
            CheckBox checkBox = (CheckBox) m106893p(lazy).get(((Triple) CollectionsKt.m151148u0(collapsableCheckBoxes.getCheckBoxes())).m150701f());
            if (checkBox != null) {
                checkBox.setChecked(true);
                checkBox.setEnabled(false);
            }
            Function1 onEvent = collapsableCheckBoxes.getOnEvent();
            List listR1 = CollectionsKt.m151143r1(collapsableCheckBoxes.getCheckBoxes());
            listR1.set(0, Triple.m150696e((Triple) CollectionsKt.m151148u0(listR1), null, Boolean.TRUE, null, 5, null));
            Unit unit = Unit.f175455a;
            onEvent.invoke(new SettingsUiEvent.ItemChanged(iIntValue, listR1));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m106895m(final SettingItem.CollapsableCheckBoxes item) {
        int i3;
        Intrinsics.m151744j(item, "item");
        this.binding.f116109c.setText(item.getNameId());
        ImageView question = this.binding.f116111e;
        Intrinsics.m151743i(question, "question");
        question.setVisibility(item.getLink() != null ? 0 : 8);
        final Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: v0.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollapsableCheckBoxesHolder.m106891n(item, this);
            }
        });
        if (item.getDescriptionId() == null) {
            TextView description = this.binding.f116108b;
            Intrinsics.m151743i(description, "description");
            ViewExtensionsKt.m108795p(description);
        } else {
            this.binding.f116108b.setText(item.getDescriptionId().intValue());
        }
        this.binding.f116112f.removeAllViews();
        List checkBoxes = item.getCheckBoxes();
        if ((checkBoxes instanceof Collection) && checkBoxes.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it = checkBoxes.iterator();
            i3 = 0;
            while (it.hasNext()) {
                if (((Boolean) ((Triple) it.next()).getSecond()).booleanValue() && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
        }
        if (i3 > 0) {
            for (CheckBox checkBox : m106893p(lazyB).values()) {
                this.binding.f116112f.addView(checkBox);
                if (i3 == 1 && checkBox.isChecked()) {
                    checkBox.setEnabled(false);
                }
            }
            LinearLayout radioGroup = this.binding.f116112f;
            Intrinsics.m151743i(radioGroup, "radioGroup");
            ViewExtensionsKt.m108797r(radioGroup);
        }
        this.binding.f116113g.setOnCheckedChangeListener(null);
        this.binding.f116113g.setChecked(i3 > 0);
        this.binding.f116113g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v0.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                CollapsableCheckBoxesHolder.m106894q(this.f195289a, item, lazyB, compoundButton, z2);
            }
        });
    }
}
