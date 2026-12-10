package p000a;

import android.net.Uri;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.x2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0238x2 {

    /* JADX INFO: renamed from: a.x2$a */
    public static final class a extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public static final a f1267a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: a.x2$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public static final b f1268a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: a.x2$c */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class c extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public final Function1 f1269a;

        public c(Function1 function1) {
            super(0);
            this.f1269a = function1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.m151739e(this.f1269a, ((c) obj).f1269a);
        }

        public final int hashCode() {
            Function1 function1 = this.f1269a;
            if (function1 == null) {
                return 0;
            }
            return function1.hashCode();
        }

        public final String toString() {
            return "NoInternetConnectionError(caller=" + this.f1269a + ')';
        }
    }

    /* JADX INFO: renamed from: a.x2$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class d extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public final boolean f1270a;

        public d(boolean z2) {
            super(0);
            this.f1270a = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f1270a == ((d) obj).f1270a;
        }

        public final int hashCode() {
            boolean z2 = this.f1270a;
            if (z2) {
                return 1;
            }
            return z2 ? 1 : 0;
        }

        public final String toString() {
            return C0225w.m145a(new StringBuilder("OrderScreenData(noCardsAvailable="), this.f1270a, ')');
        }
    }

    /* JADX INFO: renamed from: a.x2$e */
    /* JADX INFO: loaded from: classes.dex */
    public static final class e extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public final AbstractC0064f8 f1271a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC0064f8 payStatus) {
            super(0);
            Intrinsics.m151744j(payStatus, "payStatus");
            this.f1271a = payStatus;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f1271a, ((e) obj).f1271a);
        }

        public final int hashCode() {
            return this.f1271a.hashCode();
        }

        public final String toString() {
            return "Pay(payStatus=" + this.f1271a + ')';
        }
    }

    /* JADX INFO: renamed from: a.x2$f */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class f extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public final Uri f1272a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Uri uri) {
            super(0);
            Intrinsics.m151744j(uri, "uri");
            this.f1272a = uri;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f1272a, ((f) obj).f1272a);
        }

        public final int hashCode() {
            return this.f1272a.hashCode();
        }

        public final String toString() {
            return "SessionId(uri=" + this.f1272a + ')';
        }
    }

    /* JADX INFO: renamed from: a.x2$g */
    public static final class g extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public final C0129m3 f1273a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C0129m3 loadingStatus) {
            super(0);
            Intrinsics.m151744j(loadingStatus, "loadingStatus");
            this.f1273a = loadingStatus;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Intrinsics.m151739e(this.f1273a, ((g) obj).f1273a);
        }

        public final int hashCode() {
            return this.f1273a.hashCode();
        }

        public final String toString() {
            return "ShowLoading(loadingStatus=" + this.f1273a + ')';
        }
    }

    /* JADX INFO: renamed from: a.x2$h */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class h extends AbstractC0238x2 {

        /* JADX INFO: renamed from: a */
        public static final h f1274a = new h();

        public h() {
            super(0);
        }
    }

    public AbstractC0238x2() {
    }

    public /* synthetic */ AbstractC0238x2(int i3) {
        this();
    }
}
