package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.b */
/* JADX INFO: loaded from: classes14.dex */
public class C27368b extends C27404o0 {

    /* JADX INFO: renamed from: b */
    public final C27390m f192703b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C27368b() {
        EnumC27401n errorCode = EnumC27401n.TECHNICAL_ERROR;
        Intrinsics.m151744j(errorCode, "errorCode");
        this(new C27390m(errorCode, null, 30));
    }

    public C27368b(C27390m error) {
        Intrinsics.m151744j(error, "error");
        this.f192703b = error;
    }

    /* JADX INFO: renamed from: a */
    public C27390m mo167029a() {
        return this.f192703b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m151739e(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.model.ApiMethodException");
        return Intrinsics.m151739e(mo167029a(), ((C27368b) obj).mo167029a());
    }

    public int hashCode() {
        return mo167029a().hashCode();
    }
}
