package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model.a */
/* JADX INFO: loaded from: classes11.dex */
public final class C27505a {

    /* JADX INFO: renamed from: a */
    public final String f193065a;

    /* JADX INFO: renamed from: b */
    public final String f193066b;

    /* JADX INFO: renamed from: c */
    public final String f193067c;

    /* JADX INFO: renamed from: d */
    public final String f193068d;

    public C27505a(String memberId, String nameRus, String nameEng, String deeplink) {
        Intrinsics.m151744j(memberId, "memberId");
        Intrinsics.m151744j(nameRus, "nameRus");
        Intrinsics.m151744j(nameEng, "nameEng");
        Intrinsics.m151744j(deeplink, "deeplink");
        this.f193065a = memberId;
        this.f193066b = nameRus;
        this.f193067c = nameEng;
        this.f193068d = deeplink;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27505a)) {
            return false;
        }
        C27505a c27505a = (C27505a) obj;
        return Intrinsics.m151739e(this.f193065a, c27505a.f193065a) && Intrinsics.m151739e(this.f193066b, c27505a.f193066b) && Intrinsics.m151739e(this.f193067c, c27505a.f193067c) && Intrinsics.m151739e(this.f193068d, c27505a.f193068d);
    }

    public final int hashCode() {
        return this.f193068d.hashCode() + C0229w3.m149a(this.f193067c, C0229w3.m149a(this.f193066b, this.f193065a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SbpBankInfoDomain(memberId=");
        sb.append(this.f193065a);
        sb.append(", nameRus=");
        sb.append(this.f193066b);
        sb.append(", nameEng=");
        sb.append(this.f193067c);
        sb.append(", deeplink=");
        return C0245y.m153a(sb, this.f193068d, ')');
    }
}
