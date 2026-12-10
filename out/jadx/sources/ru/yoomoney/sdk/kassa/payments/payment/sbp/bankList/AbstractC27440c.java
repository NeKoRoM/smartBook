package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC27440c {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final Throwable f192882a;

        /* JADX INFO: renamed from: b */
        public final AbstractC27440c f192883b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable throwable, AbstractC27440c previosListState) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            Intrinsics.m151744j(previosListState, "previosListState");
            this.f192882a = throwable;
            this.f192883b = previosListState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f192882a, aVar.f192882a) && Intrinsics.m151739e(this.f192883b, aVar.f192883b);
        }

        public final int hashCode() {
            return this.f192883b.hashCode() + (this.f192882a.hashCode() * 31);
        }

        public final String toString() {
            return "ActivityNotFoundError(throwable=" + this.f192882a + ", previosListState=" + this.f192883b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final Throwable f192884a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f192884a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f192884a, ((b) obj).f192884a);
        }

        public final int hashCode() {
            return this.f192884a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("Error(throwable="), this.f192884a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$c */
    public static final class c extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final List f192885a;

        /* JADX INFO: renamed from: b */
        public final boolean f192886b;

        /* JADX INFO: renamed from: c */
        public final String f192887c;

        /* JADX INFO: renamed from: d */
        public final List f192888d;

        public /* synthetic */ c(List list, boolean z2) {
            this(list, z2, "", CollectionsKt.m151042n());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List bankList, boolean z2, String searchText, List searchedBanks) {
            super(0);
            Intrinsics.m151744j(bankList, "bankList");
            Intrinsics.m151744j(searchText, "searchText");
            Intrinsics.m151744j(searchedBanks, "searchedBanks");
            this.f192885a = bankList;
            this.f192886b = z2;
            this.f192887c = searchText;
            this.f192888d = searchedBanks;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f192885a, cVar.f192885a) && this.f192886b == cVar.f192886b && Intrinsics.m151739e(this.f192887c, cVar.f192887c) && Intrinsics.m151739e(this.f192888d, cVar.f192888d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public final int hashCode() {
            int iHashCode = this.f192885a.hashCode() * 31;
            boolean z2 = this.f192886b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return this.f192888d.hashCode() + C0229w3.m149a(this.f192887c, (iHashCode + r2) * 31, 31);
        }

        public final String toString() {
            return "FullBankListContent(bankList=" + this.f192885a + ", showBackNavigation=" + this.f192886b + ", searchText=" + this.f192887c + ", searchedBanks=" + this.f192888d + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final List f192889a;

        /* JADX INFO: renamed from: b */
        public final boolean f192890b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z2, List fullBankList) {
            super(0);
            Intrinsics.m151744j(fullBankList, "fullBankList");
            this.f192889a = fullBankList;
            this.f192890b = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m151739e(this.f192889a, dVar.f192889a) && this.f192890b == dVar.f192890b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f192889a.hashCode() * 31;
            boolean z2 = this.f192890b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FullBankListStatusProgress(fullBankList=");
            sb.append(this.f192889a);
            sb.append(", showBackNavigation=");
            return C0225w.m145a(sb, this.f192890b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$e */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class e extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final Throwable f192891a;

        /* JADX INFO: renamed from: b */
        public final List f192892b;

        /* JADX INFO: renamed from: c */
        public final boolean f192893c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable throwable, List bankList, boolean z2) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            Intrinsics.m151744j(bankList, "bankList");
            this.f192891a = throwable;
            this.f192892b = bankList;
            this.f192893c = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.m151739e(this.f192891a, eVar.f192891a) && Intrinsics.m151739e(this.f192892b, eVar.f192892b) && this.f192893c == eVar.f192893c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public final int hashCode() {
            int iHashCode = (this.f192892b.hashCode() + (this.f192891a.hashCode() * 31)) * 31;
            boolean z2 = this.f192893c;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PaymentFullBankListStatusError(throwable=");
            sb.append(this.f192891a);
            sb.append(", bankList=");
            sb.append(this.f192892b);
            sb.append(", showBackNavigation=");
            return C0225w.m145a(sb, this.f192893c, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$f */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class f extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final Throwable f192894a;

        /* JADX INFO: renamed from: b */
        public final List f192895b;

        /* JADX INFO: renamed from: c */
        public final List f192896c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Throwable throwable, List shortBankList, List fullBankList) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            Intrinsics.m151744j(shortBankList, "shortBankList");
            Intrinsics.m151744j(fullBankList, "fullBankList");
            this.f192894a = throwable;
            this.f192895b = shortBankList;
            this.f192896c = fullBankList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.m151739e(this.f192894a, fVar.f192894a) && Intrinsics.m151739e(this.f192895b, fVar.f192895b) && Intrinsics.m151739e(this.f192896c, fVar.f192896c);
        }

        public final int hashCode() {
            return this.f192896c.hashCode() + ((this.f192895b.hashCode() + (this.f192894a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "PaymentShortBankListStatusError(throwable=" + this.f192894a + ", shortBankList=" + this.f192895b + ", fullBankList=" + this.f192896c + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$g */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class g extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public static final g f192897a = new g();

        public g() {
            super(0);
        }

        public final String toString() {
            String simpleName = g.class.getSimpleName();
            Intrinsics.m151743i(simpleName, "javaClass.simpleName");
            return simpleName;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$h */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class h extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final List f192898a;

        /* JADX INFO: renamed from: b */
        public final List f192899b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List shortBankList, List fullBankList) {
            super(0);
            Intrinsics.m151744j(shortBankList, "shortBankList");
            Intrinsics.m151744j(fullBankList, "fullBankList");
            this.f192898a = shortBankList;
            this.f192899b = fullBankList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.m151739e(this.f192898a, hVar.f192898a) && Intrinsics.m151739e(this.f192899b, hVar.f192899b);
        }

        public final int hashCode() {
            return this.f192899b.hashCode() + (this.f192898a.hashCode() * 31);
        }

        public final String toString() {
            return "ShortBankListContent(shortBankList=" + this.f192898a + ", fullBankList=" + this.f192899b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.c$i */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class i extends AbstractC27440c {

        /* JADX INFO: renamed from: a */
        public final List f192900a;

        /* JADX INFO: renamed from: b */
        public final List f192901b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List shortBankList, List fullBankList) {
            super(0);
            Intrinsics.m151744j(shortBankList, "shortBankList");
            Intrinsics.m151744j(fullBankList, "fullBankList");
            this.f192900a = shortBankList;
            this.f192901b = fullBankList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Intrinsics.m151739e(this.f192900a, iVar.f192900a) && Intrinsics.m151739e(this.f192901b, iVar.f192901b);
        }

        public final int hashCode() {
            return this.f192901b.hashCode() + (this.f192900a.hashCode() * 31);
        }

        public final String toString() {
            return "ShortBankListStatusProgress(shortBankList=" + this.f192900a + ", fullBankList=" + this.f192901b + ')';
        }
    }

    public AbstractC27440c() {
    }

    public /* synthetic */ AbstractC27440c(int i3) {
        this();
    }
}
