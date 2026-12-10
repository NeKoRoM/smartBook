package ru.yoomoney.sdk.kassa.payments.api.model.packageoptions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "", "(Ljava/lang/String;I)V", "isAllowed", "", "ALLOWED", "FORBIDDEN", "UNKNOWN", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public enum SavePaymentMethod {
    ALLOWED,
    FORBIDDEN,
    UNKNOWN;

    public final boolean isAllowed() {
        return this == ALLOWED;
    }
}
