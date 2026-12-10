package ru.yoomoney.sdk.kassa.payments.model.mapper;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.ConfirmationType;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.ConfirmationAttrsExternalRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.ConfirmationAttrsMobileApplicationRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.ConfirmationAttrsRedirectRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.ConfirmationRequest;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.C27379g0;
import ru.yoomoney.sdk.kassa.payments.model.C27403o;
import ru.yoomoney.sdk.kassa.payments.model.C27413t;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.i */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C27400i {
    /* JADX INFO: renamed from: a */
    public static final ConfirmationRequest m167040a(AbstractC27384j abstractC27384j) {
        ConfirmationRequest confirmationAttrsMobileApplicationRequest;
        Intrinsics.m151744j(abstractC27384j, "<this>");
        if (abstractC27384j instanceof C27403o) {
            return new ConfirmationAttrsExternalRequest(ConfirmationType.EXTERNAL);
        }
        if (abstractC27384j instanceof C27379g0) {
            confirmationAttrsMobileApplicationRequest = new ConfirmationAttrsRedirectRequest(ConfirmationType.REDIRECT, ((C27379g0) abstractC27384j).f192754b);
        } else {
            if (!(abstractC27384j instanceof C27413t)) {
                throw new NoWhenBranchMatchedException();
            }
            confirmationAttrsMobileApplicationRequest = new ConfirmationAttrsMobileApplicationRequest(ConfirmationType.MOBILE_APPLICATION, ((C27413t) abstractC27384j).f192802b);
        }
        return confirmationAttrsMobileApplicationRequest;
    }
}
