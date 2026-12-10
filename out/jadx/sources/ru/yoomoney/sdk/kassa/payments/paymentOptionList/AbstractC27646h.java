package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC27646h {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final a f193533a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public final int f193534a;

        /* JADX INFO: renamed from: b */
        public final String f193535b;

        public b(String str, int i3) {
            super(0);
            this.f193534a = i3;
            this.f193535b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f193534a == bVar.f193534a && Intrinsics.m151739e(this.f193535b, bVar.f193535b);
        }

        public final int hashCode() {
            int i3 = this.f193534a * 31;
            String str = this.f193535b;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ClickOnUnbind(optionId=");
            sb.append(this.f193534a);
            sb.append(", instrumentId=");
            return C0245y.m153a(sb, this.f193535b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class c extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final c f193536a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$d */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class d extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final d f193537a = new d();

        public d() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$e */
    public static final class e extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public final Throwable f193538a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f193538a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f193538a, ((e) obj).f193538a);
        }

        public final int hashCode() {
            return this.f193538a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("LoadPaymentOptionListFailed(error="), this.f193538a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$f */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class f extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public final AbstractC27686r f193539a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC27686r content) {
            super(0);
            Intrinsics.m151744j(content, "content");
            this.f193539a = content;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f193539a, ((f) obj).f193539a);
        }

        public final int hashCode() {
            return this.f193539a.hashCode();
        }

        public final String toString() {
            return "LoadPaymentOptionListSuccess(content=" + this.f193539a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$g */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class g extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final g f193540a = new g();

        public g() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$h */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class h extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final h f193541a = new h();

        public h() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$i */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class i extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public final int f193542a;

        /* JADX INFO: renamed from: b */
        public final String f193543b;

        public i(String str, int i3) {
            super(0);
            this.f193542a = i3;
            this.f193543b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return this.f193542a == iVar.f193542a && Intrinsics.m151739e(this.f193543b, iVar.f193543b);
        }

        public final int hashCode() {
            int i3 = this.f193542a * 31;
            String str = this.f193543b;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OpenUnbindScreen(optionId=");
            sb.append(this.f193542a);
            sb.append(", instrumentId=");
            return C0245y.m153a(sb, this.f193543b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$j */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class j extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public final int f193544a;

        /* JADX INFO: renamed from: b */
        public final String f193545b;

        public j(String str, int i3) {
            super(0);
            this.f193544a = i3;
            this.f193545b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return this.f193544a == jVar.f193544a && Intrinsics.m151739e(this.f193545b, jVar.f193545b);
        }

        public final int hashCode() {
            int i3 = this.f193544a * 31;
            String str = this.f193545b;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OpenUnbindingAlert(optionId=");
            sb.append(this.f193544a);
            sb.append(", instrumentId=");
            return C0245y.m153a(sb, this.f193545b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$k */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class k extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final k f193546a = new k();

        public k() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$l */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class l extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final l f193547a = new l();

        public l() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$m */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class m extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public final int f193548a;

        /* JADX INFO: renamed from: b */
        public final String f193549b;

        public m(String str, int i3) {
            super(0);
            this.f193548a = i3;
            this.f193549b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return this.f193548a == mVar.f193548a && Intrinsics.m151739e(this.f193549b, mVar.f193549b);
        }

        public final int hashCode() {
            int i3 = this.f193548a * 31;
            String str = this.f193549b;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ProceedWithPaymentMethod(optionId=");
            sb.append(this.f193548a);
            sb.append(", instrumentId=");
            return C0245y.m153a(sb, this.f193549b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$n */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class n extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final n f193550a = new n();

        public n() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h$o */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class o extends AbstractC27646h {

        /* JADX INFO: renamed from: a */
        public static final o f193551a = new o();

        public o() {
            super(0);
        }
    }

    public AbstractC27646h() {
    }

    public /* synthetic */ AbstractC27646h(int i3) {
        this();
    }
}
