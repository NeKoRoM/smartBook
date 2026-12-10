package p000a;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.o7 */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC0153o7 {

    /* JADX INFO: renamed from: a.o7$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a implements InterfaceC0153o7 {

        /* JADX INFO: renamed from: a */
        public final int f846a;

        /* JADX INFO: renamed from: b */
        public final List f847b;

        public a(int i3, List args) {
            Intrinsics.m151744j(args, "args");
            this.f846a = i3;
            this.f847b = args;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f846a == aVar.f846a && Intrinsics.m151739e(this.f847b, aVar.f847b);
        }

        public final int hashCode() {
            return this.f847b.hashCode() + (this.f846a * 31);
        }

        public final String toString() {
            return "Resource(resId=" + this.f846a + ", args=" + this.f847b + ')';
        }
    }

    /* JADX INFO: renamed from: a.o7$b */
    public static final class b implements InterfaceC0153o7 {

        /* JADX INFO: renamed from: a */
        public final CharSequence f848a;

        public b(String text) {
            Intrinsics.m151744j(text, "text");
            this.f848a = text;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f848a, ((b) obj).f848a);
        }

        public final int hashCode() {
            return this.f848a.hashCode();
        }

        public final String toString() {
            return "Text(text=" + ((Object) this.f848a) + ')';
        }
    }
}
