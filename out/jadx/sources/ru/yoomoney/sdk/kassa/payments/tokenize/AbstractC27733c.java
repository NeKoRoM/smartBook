package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.c */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC27733c {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.c$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a extends AbstractC27733c {

        /* JADX INFO: renamed from: a */
        public static final a f193805a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.c$b */
    public static final class b extends AbstractC27733c {

        /* JADX INFO: renamed from: a */
        public final AbstractC27521c f193806a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC27521c tokenizeInputModel) {
            super(0);
            Intrinsics.m151744j(tokenizeInputModel, "tokenizeInputModel");
            this.f193806a = tokenizeInputModel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f193806a, ((b) obj).f193806a);
        }

        public final int hashCode() {
            return this.f193806a.hashCode();
        }

        public final String toString() {
            return "Tokenize(tokenizeInputModel=" + this.f193806a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.c$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class c extends AbstractC27733c {

        /* JADX INFO: renamed from: a */
        public final AbstractC27521c f193807a;

        /* JADX INFO: renamed from: b */
        public final Throwable f193808b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC27521c tokenizeInputModel, Throwable error) {
            super(0);
            Intrinsics.m151744j(tokenizeInputModel, "tokenizeInputModel");
            Intrinsics.m151744j(error, "error");
            this.f193807a = tokenizeInputModel;
            this.f193808b = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f193807a, cVar.f193807a) && Intrinsics.m151739e(this.f193808b, cVar.f193808b);
        }

        public final int hashCode() {
            return this.f193808b.hashCode() + (this.f193807a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TokenizeError(tokenizeInputModel=");
            sb.append(this.f193807a);
            sb.append(", error=");
            return C27057n.m166929a(sb, this.f193808b, ')');
        }
    }

    public AbstractC27733c() {
    }

    public /* synthetic */ AbstractC27733c(int i3) {
        this();
    }
}
