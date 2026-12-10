package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.k0 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC27387k0<T> {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.k0$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends AbstractC27387k0 {

        /* JADX INFO: renamed from: a */
        public final Throwable f192763a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable value) {
            super(0);
            Intrinsics.m151744j(value, "value");
            this.f192763a = value;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f192763a, ((a) obj).f192763a);
        }

        public final int hashCode() {
            return this.f192763a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("Fail(value="), this.f192763a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.k0$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b<T> extends AbstractC27387k0<T> {

        /* JADX INFO: renamed from: a */
        public final Object f192764a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object value) {
            super(0);
            Intrinsics.m151744j(value, "value");
            this.f192764a = value;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f192764a, ((b) obj).f192764a);
        }

        public final int hashCode() {
            return this.f192764a.hashCode();
        }

        public final String toString() {
            return "Success(value=" + this.f192764a + ')';
        }
    }

    public AbstractC27387k0() {
    }

    public /* synthetic */ AbstractC27387k0(int i3) {
        this();
    }
}
