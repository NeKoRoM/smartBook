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

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/IntTextHolder;", "Lcom/kursx/smartbook/settings/adapter/holder/TextHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function2;", "", "", "onTextChanged", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$Integer;", "item", "g", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$Integer;)V", "Landroid/text/Editable;", "e", "afterTextChanged", "(Landroid/text/Editable;)V", "m", "Lkotlin/jvm/functions/Function2;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntTextHolder extends TextHolder {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function2 onTextChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntTextHolder(ViewGroup parent, Function2 onTextChanged) {
        super(parent);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onTextChanged, "onTextChanged");
        this.onTextChanged = onTextChanged;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable e3) {
        Integer numN;
        Integer numM108801v = ViewExtensionsKt.m108801v(this);
        if (numM108801v == null || (numN = StringsKt.m157950n(String.valueOf(e3))) == null) {
            return;
        }
        if (numN.intValue() < 0) {
            numN = null;
        }
        if (numN != null) {
            this.onTextChanged.invoke(numM108801v, Integer.valueOf(numN.intValue()));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m106912g(SettingItem.Integer item) {
        Intrinsics.m151744j(item, "item");
        getBinding().f116128c.setText(item.getNameId());
        getBinding().f116127b.removeTextChangedListener(this);
        getBinding().f116127b.setText(String.valueOf(item.getValue()));
        getBinding().f116127b.addTextChangedListener(this);
    }
}
