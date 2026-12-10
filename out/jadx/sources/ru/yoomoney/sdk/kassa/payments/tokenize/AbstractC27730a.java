package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27523e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC27730a {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends AbstractC27730a {

        /* JADX INFO: renamed from: a */
        public static final a f193784a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a$b */
    public static final class b extends AbstractC27730a {

        /* JADX INFO: renamed from: a */
        public final Amount f193785a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Amount charge) {
            super(0);
            Intrinsics.m151744j(charge, "charge");
            this.f193785a = charge;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f193785a, ((b) obj).f193785a);
        }

        public final int hashCode() {
            return this.f193785a.hashCode();
        }

        public final String toString() {
            return "PaymentAuthRequired(charge=" + this.f193785a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a$c */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class c extends AbstractC27730a {

        /* JADX INFO: renamed from: a */
        public static final c f193786a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class d extends AbstractC27730a {

        /* JADX INFO: renamed from: a */
        public final AbstractC27521c f193787a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC27521c tokenizeInputModel) {
            super(0);
            Intrinsics.m151744j(tokenizeInputModel, "tokenizeInputModel");
            this.f193787a = tokenizeInputModel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f193787a, ((d) obj).f193787a);
        }

        public final int hashCode() {
            return this.f193787a.hashCode();
        }

        public final String toString() {
            return "Tokenize(tokenizeInputModel=" + this.f193787a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a$e */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class e extends AbstractC27730a {

        /* JADX INFO: renamed from: a */
        public final Throwable f193788a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f193788a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f193788a, ((e) obj).f193788a);
        }

        public final int hashCode() {
            return this.f193788a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("TokenizeFailed(error="), this.f193788a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class f extends AbstractC27730a {

        /* JADX INFO: renamed from: a */
        public final C27523e f193789a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C27523e content) {
            super(0);
            Intrinsics.m151744j(content, "content");
            this.f193789a = content;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f193789a, ((f) obj).f193789a);
        }

        public final int hashCode() {
            return this.f193789a.hashCode();
        }

        public final String toString() {
            return "TokenizeSuccess(content=" + this.f193789a + ')';
        }
    }

    public AbstractC27730a() {
    }

    public /* synthetic */ AbstractC27730a(int i3) {
        this();
    }
}
