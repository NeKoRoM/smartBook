package ru.yoomoney.sdk.kassa.payments.model.mapper;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.ConfirmationType;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.d */
/* JADX INFO: loaded from: classes14.dex */
public final class C27395d {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.d$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f192775a;

        static {
            int[] iArr = new int[ConfirmationType.values().length];
            try {
                iArr[ConfirmationType.EXTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConfirmationType.REDIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConfirmationType.MOBILE_APPLICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f192775a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ru.yoomoney.sdk.kassa.payments.model.ConfirmationType m167036a(ConfirmationType confirmationType) {
        Intrinsics.m151744j(confirmationType, "<this>");
        int i3 = a.f192775a[confirmationType.ordinal()];
        if (i3 == 1) {
            return ru.yoomoney.sdk.kassa.payments.model.ConfirmationType.EXTERNAL;
        }
        if (i3 != 2) {
            return i3 != 3 ? ru.yoomoney.sdk.kassa.payments.model.ConfirmationType.UNKNOWN : ru.yoomoney.sdk.kassa.payments.model.ConfirmationType.MOBILE_APPLICATION;
        }
        return ru.yoomoney.sdk.kassa.payments.model.ConfirmationType.REDIRECT;
    }
}
