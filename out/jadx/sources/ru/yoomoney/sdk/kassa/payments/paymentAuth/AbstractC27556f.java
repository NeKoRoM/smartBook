package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.f */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC27556f {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.f$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends AbstractC27556f {

        /* JADX INFO: renamed from: a */
        public final String f193282a;

        /* JADX INFO: renamed from: b */
        public final String f193283b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String processId) {
            super(0);
            Intrinsics.m151744j(processId, "processId");
            this.f193282a = str;
            this.f193283b = processId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f193282a, aVar.f193282a) && Intrinsics.m151739e(this.f193283b, aVar.f193283b);
        }

        public final int hashCode() {
            String str = this.f193282a;
            return this.f193283b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AuthRequired(authContextId=");
            sb.append(this.f193282a);
            sb.append(", processId=");
            return C0245y.m153a(sb, this.f193283b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.f$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b extends AbstractC27556f {

        /* JADX INFO: renamed from: a */
        public final String f193284a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String processId) {
            super(0);
            Intrinsics.m151744j(processId, "processId");
            this.f193284a = processId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f193284a, ((b) obj).f193284a);
        }

        public final int hashCode() {
            return this.f193284a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("Success(processId="), this.f193284a, ')');
        }
    }

    public AbstractC27556f() {
    }

    public /* synthetic */ AbstractC27556f(int i3) {
        this();
    }
}
