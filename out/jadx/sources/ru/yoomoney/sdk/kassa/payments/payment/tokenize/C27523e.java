package ru.yoomoney.sdk.kassa.payments.payment.tokenize;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C27523e {

    /* JADX INFO: renamed from: a */
    public final String f193172a;

    /* JADX INFO: renamed from: b */
    public final AbstractC27367a0 f193173b;

    /* JADX INFO: renamed from: c */
    public final C27421y f193174c;

    public C27523e(String token, AbstractC27367a0 option, C27421y c27421y) {
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(option, "option");
        this.f193172a = token;
        this.f193173b = option;
        this.f193174c = c27421y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27523e)) {
            return false;
        }
        C27523e c27523e = (C27523e) obj;
        return Intrinsics.m151739e(this.f193172a, c27523e.f193172a) && Intrinsics.m151739e(this.f193173b, c27523e.f193173b) && Intrinsics.m151739e(this.f193174c, c27523e.f193174c);
    }

    public final int hashCode() {
        int iHashCode = (this.f193173b.hashCode() + (this.f193172a.hashCode() * 31)) * 31;
        C27421y c27421y = this.f193174c;
        return iHashCode + (c27421y == null ? 0 : c27421y.hashCode());
    }

    public final String toString() {
        return "TokenizeOutputModel(token=" + this.f193172a + ", option=" + this.f193173b + ", instrumentBankCard=" + this.f193174c + ')';
    }
}
