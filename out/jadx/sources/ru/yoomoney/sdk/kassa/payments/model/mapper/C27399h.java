package ru.yoomoney.sdk.kassa.payments.model.mapper;

import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentMethodTypeNetwork;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.h */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class C27399h {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f192778a;

    static {
        int[] iArr = new int[PaymentMethodTypeNetwork.values().length];
        try {
            iArr[PaymentMethodTypeNetwork.BANK_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PaymentMethodTypeNetwork.GOOGLE_PAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PaymentMethodTypeNetwork.SBERBANK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PaymentMethodTypeNetwork.YOO_MONEY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PaymentMethodTypeNetwork.SBP.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f192778a = iArr;
    }
}
