package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.b */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC27439b {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.b$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends AbstractC27439b {

        /* JADX INFO: renamed from: a */
        public static final a f192879a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.b$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class b extends AbstractC27439b {

        /* JADX INFO: renamed from: a */
        public static final b f192880a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.b$c */
    public static final class c extends AbstractC27439b {

        /* JADX INFO: renamed from: a */
        public final String f192881a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String deeplink) {
            super(0);
            Intrinsics.m151744j(deeplink, "deeplink");
            this.f192881a = deeplink;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.m151739e(this.f192881a, ((c) obj).f192881a);
        }

        public final int hashCode() {
            return this.f192881a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("OpenBank(deeplink="), this.f192881a, ')');
        }
    }

    public AbstractC27439b() {
    }

    public /* synthetic */ AbstractC27439b(int i3) {
        this();
    }
}
