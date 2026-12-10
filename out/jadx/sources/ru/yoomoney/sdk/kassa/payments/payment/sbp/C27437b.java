package ru.yoomoney.sdk.kassa.payments.payment.sbp;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C27437b extends DiffUtil.ItemCallback<AbstractC27512i> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        AbstractC27512i oldItem = (AbstractC27512i) obj;
        AbstractC27512i newItem = (AbstractC27512i) obj2;
        Intrinsics.m151744j(oldItem, "oldItem");
        Intrinsics.m151744j(newItem, "newItem");
        return Intrinsics.m151739e(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        AbstractC27512i oldItem = (AbstractC27512i) obj;
        AbstractC27512i newItem = (AbstractC27512i) obj2;
        Intrinsics.m151744j(oldItem, "oldItem");
        Intrinsics.m151744j(newItem, "newItem");
        if (oldItem.getClass() == newItem.getClass()) {
            if (oldItem instanceof AbstractC27512i.a) {
                AbstractC27512i.a aVar = (AbstractC27512i.a) newItem;
                AbstractC27512i.a aVar2 = (AbstractC27512i.a) oldItem;
                if (!Intrinsics.m151739e(aVar2.f193104b, aVar.f193104b) || !Intrinsics.m151739e(aVar2.f193105c, aVar.f193105c) || !Intrinsics.m151739e(aVar2.f193103a, aVar.f193103a)) {
                }
            } else if (oldItem instanceof AbstractC27512i.d) {
                return Intrinsics.m151739e(((AbstractC27512i.d) oldItem).f193108a, ((AbstractC27512i.d) newItem).f193108a);
            }
            return true;
        }
        return false;
    }
}
