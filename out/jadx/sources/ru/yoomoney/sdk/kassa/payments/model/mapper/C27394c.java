package ru.yoomoney.sdk.kassa.payments.model.mapper;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.BankCardType;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27378g;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.c */
/* JADX INFO: loaded from: classes.dex */
public final class C27394c {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.c$a */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f192774a;

        static {
            int[] iArr = new int[BankCardType.values().length];
            try {
                iArr[BankCardType.MASTER_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BankCardType.VISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BankCardType.MIR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BankCardType.AMERICAN_EXPRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BankCardType.JCB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BankCardType.CUP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BankCardType.DINERS_CLUB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BankCardType.BANK_CARD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BankCardType.DISCOVER_CARD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BankCardType.INSTA_PAYMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BankCardType.INSTA_PAYMENT_TM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BankCardType.LASER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BankCardType.DANKORT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BankCardType.SOLO.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BankCardType.SWITCH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BankCardType.UNKNOWN.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            f192774a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC27378g m167035a(BankCardType bankCardType) {
        Intrinsics.m151744j(bankCardType, "<this>");
        switch (a.f192774a[bankCardType.ordinal()]) {
            case 1:
                return EnumC27378g.MASTER_CARD;
            case 2:
                return EnumC27378g.VISA;
            case 3:
                return EnumC27378g.MIR;
            case 4:
                return EnumC27378g.AMERICAN_EXPRESS;
            case 5:
                return EnumC27378g.JCB;
            case 6:
                return EnumC27378g.CUP;
            case 7:
                return EnumC27378g.DINERS_CLUB;
            case 8:
                return EnumC27378g.BANK_CARD;
            case 9:
                return EnumC27378g.DISCOVER_CARD;
            case 10:
                return EnumC27378g.INSTA_PAYMENT;
            case 11:
                return EnumC27378g.INSTA_PAYMENT_TM;
            case 12:
                return EnumC27378g.LASER;
            case 13:
                return EnumC27378g.DANKORT;
            case 14:
                return EnumC27378g.SOLO;
            case 15:
                return EnumC27378g.SWITCH;
            case 16:
                return EnumC27378g.UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
