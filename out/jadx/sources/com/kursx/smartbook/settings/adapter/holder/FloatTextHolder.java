package com.kursx.smartbook.settings.adapter.holder;

import android.text.Editable;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/FloatTextHolder;", "Lcom/kursx/smartbook/settings/adapter/holder/TextHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function2;", "", "", "", "onTextChanged", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$Float;", "item", "g", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$Float;)V", "Landroid/text/Editable;", "e", "afterTextChanged", "(Landroid/text/Editable;)V", "m", "Lkotlin/jvm/functions/Function2;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FloatTextHolder extends TextHolder {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function2 onTextChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatTextHolder(ViewGroup parent, Function2 onTextChanged) {
        super(parent);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onTextChanged, "onTextChanged");
        this.onTextChanged = onTextChanged;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable e3) {
        Float fL;
        Integer numM108801v = ViewExtensionsKt.m108801v(this);
        if (numM108801v == null || (fL = StringsKt.m157948l(String.valueOf(e3))) == null) {
            return;
        }
        if (fL.floatValue() < 0.0f) {
            fL = null;
        }
        if (fL != null) {
            this.onTextChanged.invoke(numM108801v, Float.valueOf(fL.floatValue()));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m106911g(SettingItem.Float item) {
        Intrinsics.m151744j(item, "item");
        getBinding().f116128c.setText(item.getNameId());
        getBinding().f116127b.removeTextChangedListener(this);
        getBinding().f116127b.setText(item.getValue());
        getBinding().f116127b.addTextChangedListener(this);
    }
}
