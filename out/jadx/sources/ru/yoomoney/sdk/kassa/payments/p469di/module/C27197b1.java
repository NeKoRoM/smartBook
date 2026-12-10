package ru.yoomoney.sdk.kassa.payments.p469di.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.secure.C27727h;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.b1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C27197b1 extends Lambda implements Function0<byte[]> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27727h f192465g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27197b1(C27727h c27727h) {
        super(0);
        this.f192465g = c27727h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte[] bArrM167144a = this.f192465g.m167144a();
        if (bArrM167144a != null) {
            return bArrM167144a;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
