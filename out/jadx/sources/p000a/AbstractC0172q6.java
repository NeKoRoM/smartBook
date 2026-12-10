package p000a;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.domain.model.response.OrderScreenDataResponse;
import spay.sdk.domain.model.response.PaymentPlanBnplResponseBody;
import spay.sdk.domain.model.response.SPayApiError;
import spay.sdk.domain.model.response.SessionIdResponseBody;

/* JADX INFO: renamed from: a.q6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0172q6 {

    /* JADX INFO: renamed from: a.q6$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final PaymentPlanBnplResponseBody f944a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PaymentPlanBnplResponseBody bnplResponseBody) {
            super(0);
            Intrinsics.m151744j(bnplResponseBody, "bnplResponseBody");
            this.f944a = bnplResponseBody;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f944a, ((a) obj).f944a);
        }

        public final int hashCode() {
            return this.f944a.hashCode();
        }

        public final String toString() {
            return "BnplResult(bnplResponseBody=" + this.f944a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public static final b f945a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: a.q6$c */
    public static final class c extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final Map f946a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LinkedHashMap notPassedDeviceParams) {
            super(0);
            Intrinsics.m151744j(notPassedDeviceParams, "notPassedDeviceParams");
            this.f946a = notPassedDeviceParams;
        }
    }

    /* JADX INFO: renamed from: a.q6$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class d extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final String f947a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String description) {
            super(0);
            Intrinsics.m151744j(description, "description");
            this.f947a = description;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f947a, ((d) obj).f947a);
        }

        public final int hashCode() {
            return this.f947a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("Exception(description="), this.f947a, ')');
        }
    }

    /* JADX INFO: renamed from: a.q6$e */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class e extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public static final e f948a = new e();

        public e() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: a.q6$f */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class f extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final ListOfCardsResponseBody f949a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ListOfCardsResponseBody listOfCardsResponseBody) {
            super(0);
            Intrinsics.m151744j(listOfCardsResponseBody, "listOfCardsResponseBody");
            this.f949a = listOfCardsResponseBody;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f949a, ((f) obj).f949a);
        }

        public final int hashCode() {
            return this.f949a.hashCode();
        }

        public final String toString() {
            return "ListOfCardsResult(listOfCardsResponseBody=" + this.f949a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$g */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class g extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final C0129m3 f950a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C0129m3 loadingStatus) {
            super(0);
            Intrinsics.m151744j(loadingStatus, "loadingStatus");
            this.f950a = loadingStatus;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Intrinsics.m151739e(this.f950a, ((g) obj).f950a);
        }

        public final int hashCode() {
            return this.f950a.hashCode();
        }

        public final String toString() {
            return "Loading(loadingStatus=" + this.f950a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$h */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class h extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final Function1 f951a;

        public h(Function1 function1) {
            super(0);
            this.f951a = function1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.m151739e(this.f951a, ((h) obj).f951a);
        }

        public final int hashCode() {
            Function1 function1 = this.f951a;
            if (function1 == null) {
                return 0;
            }
            return function1.hashCode();
        }

        public final String toString() {
            return "NoInternetConnectionError(caller=" + this.f951a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$i */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class i extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final OrderScreenDataResponse f952a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(OrderScreenDataResponse orderScreenData) {
            super(0);
            Intrinsics.m151744j(orderScreenData, "orderScreenData");
            this.f952a = orderScreenData;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Intrinsics.m151739e(this.f952a, ((i) obj).f952a);
        }

        public final int hashCode() {
            return this.f952a.hashCode();
        }

        public final String toString() {
            return "OrderScreenData(orderScreenData=" + this.f952a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$j */
    public static final class j extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final AbstractC0064f8 f953a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AbstractC0064f8 payStatus) {
            super(0);
            Intrinsics.m151744j(payStatus, "payStatus");
            this.f953a = payStatus;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && Intrinsics.m151739e(this.f953a, ((j) obj).f953a);
        }

        public final int hashCode() {
            return this.f953a.hashCode();
        }

        public final String toString() {
            return "PayResult(payStatus=" + this.f953a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$k */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class k extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final AbstractC0164p8 f954a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(AbstractC0164p8 payTokenStatus) {
            super(0);
            Intrinsics.m151744j(payTokenStatus, "payTokenStatus");
            this.f954a = payTokenStatus;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && Intrinsics.m151739e(this.f954a, ((k) obj).f954a);
        }

        public final int hashCode() {
            return this.f954a.hashCode();
        }

        public final String toString() {
            return "PayTokenResult(payTokenStatus=" + this.f954a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$l */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class l extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final SPayApiError f955a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(SPayApiError sPayApiError) {
            super(0);
            Intrinsics.m151744j(sPayApiError, "sPayApiError");
            this.f955a = sPayApiError;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Intrinsics.m151739e(this.f955a, ((l) obj).f955a);
        }

        public final int hashCode() {
            return this.f955a.hashCode();
        }

        public final String toString() {
            return "SPayApiError(sPayApiError=" + this.f955a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$m */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class m extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final SessionIdResponseBody f956a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(SessionIdResponseBody sessionIdResponseBody) {
            super(0);
            Intrinsics.m151744j(sessionIdResponseBody, "sessionIdResponseBody");
            this.f956a = sessionIdResponseBody;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && Intrinsics.m151739e(this.f956a, ((m) obj).f956a);
        }

        public final int hashCode() {
            return this.f956a.hashCode();
        }

        public final String toString() {
            return "SessionIdResult(sessionIdResponseBody=" + this.f956a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$n */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class n extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final AbstractC0185s f957a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(AbstractC0185s sessionStatus) {
            super(0);
            Intrinsics.m151744j(sessionStatus, "sessionStatus");
            this.f957a = sessionStatus;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && Intrinsics.m151739e(this.f957a, ((n) obj).f957a);
        }

        public final int hashCode() {
            return this.f957a.hashCode();
        }

        public final String toString() {
            return "SessionStatusResult(sessionStatus=" + this.f957a + ')';
        }
    }

    /* JADX INFO: renamed from: a.q6$o */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class o extends AbstractC0172q6 {

        /* JADX INFO: renamed from: a */
        public final String f958a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o() {
            super(0);
            Intrinsics.m151744j("Время ожидания ответа от сервера истекло", "description");
            this.f958a = "Время ожидания ответа от сервера истекло";
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o) && Intrinsics.m151739e(this.f958a, ((o) obj).f958a);
        }

        public final int hashCode() {
            return this.f958a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("TimeoutException(description="), this.f958a, ')');
        }
    }

    public AbstractC0172q6() {
    }

    public /* synthetic */ AbstractC0172q6(int i3) {
        this();
    }
}
