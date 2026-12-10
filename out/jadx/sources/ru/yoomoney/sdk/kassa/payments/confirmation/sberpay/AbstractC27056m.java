package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.m */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC27056m {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.m$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends AbstractC27056m {

        /* JADX INFO: renamed from: a */
        public static final a f191858a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.m$b */
    public static final class b extends AbstractC27056m {

        /* JADX INFO: renamed from: a */
        public static final b f191859a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.m$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class c extends AbstractC27056m {

        /* JADX INFO: renamed from: a */
        public final Throwable f191860a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f191860a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.m151739e(this.f191860a, ((c) obj).f191860a);
        }

        public final int hashCode() {
            return this.f191860a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("LoadSberPayInfoFailed(throwable="), this.f191860a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.m$d */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class d extends AbstractC27056m {

        /* JADX INFO: renamed from: a */
        public final String f191861a;

        /* JADX INFO: renamed from: b */
        public final String f191862b;

        /* JADX INFO: renamed from: c */
        public final String f191863c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String sberPayApikey, String merchantLogin, String orderId) {
            super(0);
            Intrinsics.m151744j(sberPayApikey, "sberPayApikey");
            Intrinsics.m151744j(merchantLogin, "merchantLogin");
            Intrinsics.m151744j(orderId, "orderId");
            this.f191861a = sberPayApikey;
            this.f191862b = merchantLogin;
            this.f191863c = orderId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m151739e(this.f191861a, dVar.f191861a) && Intrinsics.m151739e(this.f191862b, dVar.f191862b) && Intrinsics.m151739e(this.f191863c, dVar.f191863c);
        }

        public final int hashCode() {
            return this.f191863c.hashCode() + C0229w3.m149a(this.f191862b, this.f191861a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoadSberPayInfoSuccess(sberPayApikey=");
            sb.append(this.f191861a);
            sb.append(", merchantLogin=");
            sb.append(this.f191862b);
            sb.append(", orderId=");
            return C0245y.m153a(sb, this.f191863c, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.m$e */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class e extends AbstractC27056m {

        /* JADX INFO: renamed from: a */
        public static final e f191864a = new e();

        public e() {
            super(0);
        }
    }

    public AbstractC27056m() {
    }

    public /* synthetic */ AbstractC27056m(int i3) {
        this();
    }
}
