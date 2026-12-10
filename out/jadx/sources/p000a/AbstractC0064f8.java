package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.f8 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0064f8 {

    /* JADX INFO: renamed from: a.f8$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends AbstractC0064f8 {

        /* JADX INFO: renamed from: a */
        public final SPayApiError f408a;

        public a(SPayApiError sPayApiError) {
            super(0);
            this.f408a = sPayApiError;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f408a, ((a) obj).f408a);
        }

        public final int hashCode() {
            SPayApiError sPayApiError = this.f408a;
            if (sPayApiError == null) {
                return 0;
            }
            return sPayApiError.hashCode();
        }

        public final String toString() {
            return "Error(SPayApiError=" + this.f408a + ')';
        }
    }

    /* JADX INFO: renamed from: a.f8$b */
    public static final class b extends AbstractC0064f8 {

        /* JADX INFO: renamed from: a */
        public static final b f409a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: a.f8$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class c extends AbstractC0064f8 {

        /* JADX INFO: renamed from: a */
        public static final c f410a = new c();

        public c() {
            super(0);
        }
    }

    public AbstractC0064f8() {
    }

    public /* synthetic */ AbstractC0064f8(int i3) {
        this();
    }
}
