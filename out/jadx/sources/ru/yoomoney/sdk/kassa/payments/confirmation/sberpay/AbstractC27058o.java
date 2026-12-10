package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC27058o {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.o$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a extends AbstractC27058o {

        /* JADX INFO: renamed from: a */
        public static final a f191865a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.o$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends AbstractC27058o {

        /* JADX INFO: renamed from: a */
        public static final b f191866a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.o$c */
    public static final class c extends AbstractC27058o {

        /* JADX INFO: renamed from: a */
        public final String f191867a;

        /* JADX INFO: renamed from: b */
        public final String f191868b;

        /* JADX INFO: renamed from: c */
        public final String f191869c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String sberPayApikey, String merchantLogin, String orderId) {
            super(0);
            Intrinsics.m151744j(sberPayApikey, "sberPayApikey");
            Intrinsics.m151744j(merchantLogin, "merchantLogin");
            Intrinsics.m151744j(orderId, "orderId");
            this.f191867a = sberPayApikey;
            this.f191868b = merchantLogin;
            this.f191869c = orderId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f191867a, cVar.f191867a) && Intrinsics.m151739e(this.f191868b, cVar.f191868b) && Intrinsics.m151739e(this.f191869c, cVar.f191869c);
        }

        public final int hashCode() {
            return this.f191869c.hashCode() + C0229w3.m149a(this.f191868b, this.f191867a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ShowSberPaySdk(sberPayApikey=");
            sb.append(this.f191867a);
            sb.append(", merchantLogin=");
            sb.append(this.f191868b);
            sb.append(", orderId=");
            return C0245y.m153a(sb, this.f191869c, ')');
        }
    }

    public AbstractC27058o() {
    }

    public /* synthetic */ AbstractC27058o(int i3) {
        this();
    }
}
