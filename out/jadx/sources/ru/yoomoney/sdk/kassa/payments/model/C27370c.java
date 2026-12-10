package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.c */
/* JADX INFO: loaded from: classes13.dex */
public final class C27370c extends C27368b {

    /* JADX INFO: renamed from: c */
    public final C27390m f192704c;

    /* JADX INFO: renamed from: d */
    public final AbstractC27374e f192705d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27370c(C27390m error, AbstractC27374e abstractC27374e) {
        super(error);
        Intrinsics.m151744j(error, "error");
        this.f192704c = error;
        this.f192705d = abstractC27374e;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.C27368b
    /* JADX INFO: renamed from: a */
    public final C27390m mo167029a() {
        return this.f192704c;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.C27368b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27370c)) {
            return false;
        }
        C27370c c27370c = (C27370c) obj;
        return Intrinsics.m151739e(this.f192704c, c27370c.f192704c) && Intrinsics.m151739e(this.f192705d, c27370c.f192705d);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.C27368b
    public final int hashCode() {
        int iHashCode = this.f192704c.hashCode() * 31;
        AbstractC27374e abstractC27374e = this.f192705d;
        return iHashCode + (abstractC27374e == null ? 0 : abstractC27374e.hashCode());
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "AuthCheckApiMethodException(error=" + this.f192704c + ", authState=" + this.f192705d + ')';
    }
}
