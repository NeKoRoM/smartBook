package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.b */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC27094b {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.b$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends AbstractC27094b {

        /* JADX INFO: renamed from: a */
        public static final a f192010a = new a();

        public a() {
            super(0);
        }

        public final String toString() {
            return "Effect.CancelProcess";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.b$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b extends AbstractC27094b {

        /* JADX INFO: renamed from: a */
        public static final b f192011a = new b();

        public b() {
            super(0);
        }

        public final String toString() {
            return "Effect.RestartProcess";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.b$c */
    public static final class c extends AbstractC27094b {

        /* JADX INFO: renamed from: a */
        public final AbstractC27521c f192012a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC27521c tokenizeInputModel) {
            super(0);
            Intrinsics.m151744j(tokenizeInputModel, "tokenizeInputModel");
            this.f192012a = tokenizeInputModel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.m151739e(this.f192012a, ((c) obj).f192012a);
        }

        public final int hashCode() {
            return this.f192012a.hashCode();
        }

        public final String toString() {
            return "Effect.ShowTokenize";
        }
    }

    public AbstractC27094b() {
    }

    public /* synthetic */ AbstractC27094b(int i3) {
        this();
    }
}
