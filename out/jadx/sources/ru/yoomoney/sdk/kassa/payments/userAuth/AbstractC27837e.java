package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.e */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC27837e {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.e$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends AbstractC27837e {

        /* JADX INFO: renamed from: a */
        public final AbstractC27825d f194076a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC27825d authorizeStrategy) {
            super(0);
            Intrinsics.m151744j(authorizeStrategy, "authorizeStrategy");
            this.f194076a = authorizeStrategy;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f194076a, ((a) obj).f194076a);
        }

        public final int hashCode() {
            return this.f194076a.hashCode();
        }

        public final String toString() {
            return "Authorize(authorizeStrategy=" + this.f194076a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.e$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC27837e {

        /* JADX INFO: renamed from: a */
        public static final b f194077a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.e$c */
    public static final class c extends AbstractC27837e {

        /* JADX INFO: renamed from: a */
        public static final c f194078a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.e$d */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class d extends AbstractC27837e {

        /* JADX INFO: renamed from: a */
        public static final d f194079a = new d();

        public d() {
            super(0);
        }
    }

    public AbstractC27837e() {
    }

    public /* synthetic */ AbstractC27837e(int i3) {
        this();
    }
}
