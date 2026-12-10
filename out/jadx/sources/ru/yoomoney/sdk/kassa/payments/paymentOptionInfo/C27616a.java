package ru.yoomoney.sdk.kassa.payments.paymentOptionInfo;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionInfo.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C27616a extends Lambda implements Function2<Integer, Integer, Integer> {

    /* JADX INFO: renamed from: g */
    public static final C27616a f193449g = new C27616a();

    public C27616a() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue % 2 != 0) {
            iIntValue2 = iIntValue2 < 5 ? iIntValue2 * 2 : (iIntValue2 * 2) - 9;
        }
        return Integer.valueOf(iIntValue2);
    }
}
