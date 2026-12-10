package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC27138n0 {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final AbstractWallet f192169a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractWallet paymentOption) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192169a = paymentOption;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192169a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f192169a, ((a) obj).f192169a);
        }

        public final int hashCode() {
            return this.f192169a.hashCode();
        }

        public final String toString() {
            return "AbstractWalletContractInfo(paymentOption=" + this.f192169a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final BankCardPaymentOption f192170a;

        /* JADX INFO: renamed from: b */
        public final C27421y f192171b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BankCardPaymentOption paymentOption, C27421y instrument) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            Intrinsics.m151744j(instrument, "instrument");
            this.f192170a = paymentOption;
            this.f192171b = instrument;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192170a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f192170a, bVar.f192170a) && Intrinsics.m151739e(this.f192171b, bVar.f192171b);
        }

        public final int hashCode() {
            return this.f192171b.hashCode() + (this.f192170a.hashCode() * 31);
        }

        public final String toString() {
            return "LinkedBankCardContractInfo(paymentOption=" + this.f192170a + ", instrument=" + this.f192171b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$c */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class c extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final BankCardPaymentOption f192172a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BankCardPaymentOption paymentOption) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192172a = paymentOption;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192172a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.m151739e(this.f192172a, ((c) obj).f192172a);
        }

        public final int hashCode() {
            return this.f192172a.hashCode();
        }

        public final String toString() {
            return "NewBankCardContractInfo(paymentOption=" + this.f192172a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class d extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final PaymentIdCscConfirmation f192173a;

        /* JADX INFO: renamed from: b */
        public final boolean f192174b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PaymentIdCscConfirmation paymentOption) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192173a = paymentOption;
            this.f192174b = true;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192173a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m151739e(this.f192173a, dVar.f192173a) && this.f192174b == dVar.f192174b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f192173a.hashCode() * 31;
            boolean z2 = this.f192174b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PaymentIdCscConfirmationContractInfo(paymentOption=");
            sb.append(this.f192173a);
            sb.append(", allowWalletLinking=");
            return C0225w.m145a(sb, this.f192174b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$e */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class e extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final SBP f192175a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SBP paymentOption) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192175a = paymentOption;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192175a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f192175a, ((e) obj).f192175a);
        }

        public final int hashCode() {
            return this.f192175a.hashCode();
        }

        public final String toString() {
            return "SBPContractInfo(paymentOption=" + this.f192175a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$f */
    public static final class f extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final SberBank f192176a;

        /* JADX INFO: renamed from: b */
        public final String f192177b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(SberBank paymentOption, String str) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192176a = paymentOption;
            this.f192177b = str;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192176a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.m151739e(this.f192176a, fVar.f192176a) && Intrinsics.m151739e(this.f192177b, fVar.f192177b);
        }

        public final int hashCode() {
            int iHashCode = this.f192176a.hashCode() * 31;
            String str = this.f192177b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SberBankContractInfo(paymentOption=");
            sb.append(this.f192176a);
            sb.append(", userPhoneNumber=");
            return C0245y.m153a(sb, this.f192177b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$g */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class g extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final Wallet f192178a;

        /* JADX INFO: renamed from: b */
        public final String f192179b;

        /* JADX INFO: renamed from: c */
        public final String f192180c;

        /* JADX INFO: renamed from: d */
        public final boolean f192181d;

        /* JADX INFO: renamed from: e */
        public final boolean f192182e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Wallet paymentOption, String str, String str2, boolean z2, boolean z3) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192178a = paymentOption;
            this.f192179b = str;
            this.f192180c = str2;
            this.f192181d = z2;
            this.f192182e = z3;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192178a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.m151739e(this.f192178a, gVar.f192178a) && Intrinsics.m151739e(this.f192179b, gVar.f192179b) && Intrinsics.m151739e(this.f192180c, gVar.f192180c) && this.f192181d == gVar.f192181d && this.f192182e == gVar.f192182e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v4 */
        public final int hashCode() {
            int iHashCode = this.f192178a.hashCode() * 31;
            String str = this.f192179b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f192180c;
            int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z2 = this.f192181d;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i3 = (iHashCode3 + r2) * 31;
            boolean z3 = this.f192182e;
            return i3 + (z3 ? 1 : z3);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WalletContractInfo(paymentOption=");
            sb.append(this.f192178a);
            sb.append(", walletUserAuthName=");
            sb.append(this.f192179b);
            sb.append(", walletUserAvatarUrl=");
            sb.append(this.f192180c);
            sb.append(", showAllowWalletLinking=");
            sb.append(this.f192181d);
            sb.append(", allowWalletLinking=");
            return C0225w.m145a(sb, this.f192182e, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.n0$h */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class h extends AbstractC27138n0 {

        /* JADX INFO: renamed from: a */
        public final LinkedCard f192183a;

        /* JADX INFO: renamed from: b */
        public final boolean f192184b;

        /* JADX INFO: renamed from: c */
        public final boolean f192185c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LinkedCard paymentOption, boolean z2) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f192183a = paymentOption;
            this.f192184b = z2;
            this.f192185c = true;
        }

        @Override // ru.yoomoney.sdk.kassa.payments.contract.AbstractC27138n0
        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 mo166975a() {
            return this.f192183a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.m151739e(this.f192183a, hVar.f192183a) && this.f192184b == hVar.f192184b && this.f192185c == hVar.f192185c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public final int hashCode() {
            int iHashCode = this.f192183a.hashCode() * 31;
            boolean z2 = this.f192184b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i3 = (iHashCode + r2) * 31;
            boolean z3 = this.f192185c;
            return i3 + (z3 ? 1 : z3);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WalletLinkedCardContractInfo(paymentOption=");
            sb.append(this.f192183a);
            sb.append(", showAllowWalletLinking=");
            sb.append(this.f192184b);
            sb.append(", allowWalletLinking=");
            return C0225w.m145a(sb, this.f192185c, ')');
        }
    }

    public AbstractC27138n0() {
    }

    public /* synthetic */ AbstractC27138n0(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC27367a0 mo166975a();
}
