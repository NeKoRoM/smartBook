package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27523e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.b */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC27732b {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.b$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends AbstractC27732b {

        /* JADX INFO: renamed from: a */
        public static final a f193800a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.b$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b extends AbstractC27732b {

        /* JADX INFO: renamed from: a */
        public final Amount f193801a;

        /* JADX INFO: renamed from: b */
        public final boolean f193802b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Amount charge, boolean z2) {
            super(0);
            Intrinsics.m151744j(charge, "charge");
            this.f193801a = charge;
            this.f193802b = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f193801a, bVar.f193801a) && this.f193802b == bVar.f193802b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f193801a.hashCode() * 31;
            boolean z2 = this.f193802b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PaymentAuthRequired(charge=");
            sb.append(this.f193801a);
            sb.append(", allowWalletLinking=");
            return C0225w.m145a(sb, this.f193802b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.b$c */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class c extends AbstractC27732b {

        /* JADX INFO: renamed from: a */
        public final C27523e f193803a;

        /* JADX INFO: renamed from: b */
        public final boolean f193804b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C27523e tokenizeOutputModel, boolean z2) {
            super(0);
            Intrinsics.m151744j(tokenizeOutputModel, "tokenizeOutputModel");
            this.f193803a = tokenizeOutputModel;
            this.f193804b = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f193803a, cVar.f193803a) && this.f193804b == cVar.f193804b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f193803a.hashCode() * 31;
            boolean z2 = this.f193804b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TokenizeComplete(tokenizeOutputModel=");
            sb.append(this.f193803a);
            sb.append(", allowWalletLinking=");
            return C0225w.m145a(sb, this.f193804b, ')');
        }
    }

    public AbstractC27732b() {
    }

    public /* synthetic */ AbstractC27732b(int i3) {
        this();
    }
}
