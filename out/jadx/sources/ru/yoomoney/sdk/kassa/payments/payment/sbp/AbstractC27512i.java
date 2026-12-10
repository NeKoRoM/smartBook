package ru.yoomoney.sdk.kassa.payments.payment.sbp;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.i */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC27512i {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.i$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a extends AbstractC27512i {

        /* JADX INFO: renamed from: a */
        public final String f193103a;

        /* JADX INFO: renamed from: b */
        public final String f193104b;

        /* JADX INFO: renamed from: c */
        public final String f193105c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String memberId, String title, String deeplink) {
            super(0);
            Intrinsics.m151744j(memberId, "memberId");
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(deeplink, "deeplink");
            this.f193103a = memberId;
            this.f193104b = title;
            this.f193105c = deeplink;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f193103a, aVar.f193103a) && Intrinsics.m151739e(this.f193104b, aVar.f193104b) && Intrinsics.m151739e(this.f193105c, aVar.f193105c);
        }

        public final int hashCode() {
            return this.f193105c.hashCode() + C0229w3.m149a(this.f193104b, this.f193103a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BankViewEntity(memberId=");
            sb.append(this.f193103a);
            sb.append(", title=");
            sb.append(this.f193104b);
            sb.append(", deeplink=");
            return C0245y.m153a(sb, this.f193105c, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.i$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends AbstractC27512i {

        /* JADX INFO: renamed from: a */
        public static final b f193106a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.i$c */
    public static final class c extends AbstractC27512i {

        /* JADX INFO: renamed from: a */
        public static final c f193107a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.i$d */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class d extends AbstractC27512i {

        /* JADX INFO: renamed from: a */
        public final String f193108a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String title) {
            super(0);
            Intrinsics.m151744j(title, "title");
            this.f193108a = title;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f193108a, ((d) obj).f193108a);
        }

        public final int hashCode() {
            return this.f193108a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("SelectAnotherBankViewEntity(title="), this.f193108a, ')');
        }
    }

    public AbstractC27512i() {
    }

    public /* synthetic */ AbstractC27512i(int i3) {
        this();
    }
}
