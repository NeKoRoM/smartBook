package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.h */
/* JADX INFO: loaded from: classes8.dex */
public final class C27380h {

    /* JADX INFO: renamed from: a */
    public final String f192755a;

    /* JADX INFO: renamed from: b */
    public final String f192756b;

    /* JADX INFO: renamed from: c */
    public final String f192757c;

    /* JADX INFO: renamed from: d */
    public final String f192758d;

    /* JADX INFO: renamed from: e */
    public final EnumC27378g f192759e;

    /* JADX INFO: renamed from: f */
    public final PaymentMethodType f192760f;

    public C27380h(String str, String last, String expiryYear, String expiryMonth, EnumC27378g cardType, PaymentMethodType source) {
        Intrinsics.m151744j(last, "last");
        Intrinsics.m151744j(expiryYear, "expiryYear");
        Intrinsics.m151744j(expiryMonth, "expiryMonth");
        Intrinsics.m151744j(cardType, "cardType");
        Intrinsics.m151744j(source, "source");
        this.f192755a = str;
        this.f192756b = last;
        this.f192757c = expiryYear;
        this.f192758d = expiryMonth;
        this.f192759e = cardType;
        this.f192760f = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27380h)) {
            return false;
        }
        C27380h c27380h = (C27380h) obj;
        return Intrinsics.m151739e(this.f192755a, c27380h.f192755a) && Intrinsics.m151739e(this.f192756b, c27380h.f192756b) && Intrinsics.m151739e(this.f192757c, c27380h.f192757c) && Intrinsics.m151739e(this.f192758d, c27380h.f192758d) && this.f192759e == c27380h.f192759e && this.f192760f == c27380h.f192760f;
    }

    public final int hashCode() {
        String str = this.f192755a;
        return this.f192760f.hashCode() + ((this.f192759e.hashCode() + C0229w3.m149a(this.f192758d, C0229w3.m149a(this.f192757c, C0229w3.m149a(this.f192756b, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "CardInfo(first=" + this.f192755a + ", last=" + this.f192756b + ", expiryYear=" + this.f192757c + ", expiryMonth=" + this.f192758d + ", cardType=" + this.f192759e + ", source=" + this.f192760f + ')';
    }
}
