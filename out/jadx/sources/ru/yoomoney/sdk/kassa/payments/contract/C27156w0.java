package ru.yoomoney.sdk.kassa.payments.contract;

import ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavePaymentMethod;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.w0 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C27156w0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f192247a;

    static {
        int[] iArr = new int[SavePaymentMethod.values().length];
        try {
            iArr[SavePaymentMethod.ON.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SavePaymentMethod.OFF.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SavePaymentMethod.USER_SELECTS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f192247a = iArr;
    }
}
