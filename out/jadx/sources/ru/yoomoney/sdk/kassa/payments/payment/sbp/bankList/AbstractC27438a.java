package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList;

import android.content.ActivityNotFoundException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC27438a {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public final Throwable f192862a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActivityNotFoundException throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f192862a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f192862a, ((a) obj).f192862a);
        }

        public final int hashCode() {
            return this.f192862a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("ActivityNotFound(throwable="), this.f192862a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class b extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public static final b f192863a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class c extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public static final c f192864a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$d */
    public static final class d extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public static final d f192865a = new d();

        public d() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$e */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class e extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public final Throwable f192866a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f192866a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f192866a, ((e) obj).f192866a);
        }

        public final int hashCode() {
            return this.f192866a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("LoadBankListFailed(throwable="), this.f192866a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class f extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public final List f192867a;

        /* JADX INFO: renamed from: b */
        public final List f192868b;

        /* JADX INFO: renamed from: c */
        public final boolean f192869c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List fullBankList, List shortBankList) {
            super(0);
            Intrinsics.m151744j(fullBankList, "fullBankList");
            Intrinsics.m151744j(shortBankList, "shortBankList");
            this.f192867a = fullBankList;
            this.f192868b = shortBankList;
            this.f192869c = false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.m151739e(this.f192867a, fVar.f192867a) && Intrinsics.m151739e(this.f192868b, fVar.f192868b) && this.f192869c == fVar.f192869c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public final int hashCode() {
            int iHashCode = (this.f192868b.hashCode() + (this.f192867a.hashCode() * 31)) * 31;
            boolean z2 = this.f192869c;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoadFullBankListSuccess(fullBankList=");
            sb.append(this.f192867a);
            sb.append(", shortBankList=");
            sb.append(this.f192868b);
            sb.append(", showBackNavigation=");
            return C0225w.m145a(sb, this.f192869c, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$g */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class g extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public static final g f192870a = new g();

        public g() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$h */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class h extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public static final h f192871a = new h();

        public h() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$i */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class i extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public final List f192872a;

        /* JADX INFO: renamed from: b */
        public final List f192873b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List shortBankList, List fullBankList) {
            super(0);
            Intrinsics.m151744j(shortBankList, "shortBankList");
            Intrinsics.m151744j(fullBankList, "fullBankList");
            this.f192872a = shortBankList;
            this.f192873b = fullBankList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Intrinsics.m151739e(this.f192872a, iVar.f192872a) && Intrinsics.m151739e(this.f192873b, iVar.f192873b);
        }

        public final int hashCode() {
            return this.f192873b.hashCode() + (this.f192872a.hashCode() * 31);
        }

        public final String toString() {
            return "LoadShortBankListSuccess(shortBankList=" + this.f192872a + ", fullBankList=" + this.f192873b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$j */
    public static final class j extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public static final j f192874a = new j();

        public j() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$k */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class k extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public static final k f192875a = new k();

        public k() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$l */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class l extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public final Throwable f192876a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f192876a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Intrinsics.m151739e(this.f192876a, ((l) obj).f192876a);
        }

        public final int hashCode() {
            return this.f192876a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("PaymentStatusError(throwable="), this.f192876a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$m */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class m extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public final String f192877a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String searchText) {
            super(0);
            Intrinsics.m151744j(searchText, "searchText");
            this.f192877a = searchText;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && Intrinsics.m151739e(this.f192877a, ((m) obj).f192877a);
        }

        public final int hashCode() {
            return this.f192877a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("Search(searchText="), this.f192877a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.a$n */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class n extends AbstractC27438a {

        /* JADX INFO: renamed from: a */
        public final String f192878a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String deeplink) {
            super(0);
            Intrinsics.m151744j(deeplink, "deeplink");
            this.f192878a = deeplink;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && Intrinsics.m151739e(this.f192878a, ((n) obj).f192878a);
        }

        public final int hashCode() {
            return this.f192878a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("SelectBank(deeplink="), this.f192878a, ')');
        }
    }

    public AbstractC27438a() {
    }

    public /* synthetic */ AbstractC27438a(int i3) {
        this();
    }
}
