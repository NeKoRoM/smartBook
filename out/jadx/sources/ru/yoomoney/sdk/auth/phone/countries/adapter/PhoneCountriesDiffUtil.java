package ru.yoomoney.sdk.auth.phone.countries.adapter;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/countries/adapter/PhoneCountriesDiffUtil;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneCountriesDiffUtil extends DiffUtil.ItemCallback<CountryCallingCode> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areContentsTheSame(@NotNull CountryCallingCode oldItem, @NotNull CountryCallingCode newItem) {
        Intrinsics.m151744j(oldItem, "oldItem");
        Intrinsics.m151744j(newItem, "newItem");
        return Intrinsics.m151739e(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areItemsTheSame(@NotNull CountryCallingCode oldItem, @NotNull CountryCallingCode newItem) {
        Intrinsics.m151744j(oldItem, "oldItem");
        Intrinsics.m151744j(newItem, "newItem");
        return oldItem == newItem;
    }
}
