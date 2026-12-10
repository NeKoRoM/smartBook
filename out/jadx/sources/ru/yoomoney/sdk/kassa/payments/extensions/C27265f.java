package ru.yoomoney.sdk.kassa.payments.extensions;

import java.util.Currency;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.f */
/* JADX INFO: loaded from: classes9.dex */
@JvmName
@SourceDebugExtension
public final class C27265f {

    /* JADX INFO: renamed from: a */
    public static final Currency f192603a;

    static {
        Currency currency = Currency.getInstance("RUB");
        Intrinsics.m151743i(currency, "getInstance(\"RUB\")");
        f192603a = currency;
    }
}
