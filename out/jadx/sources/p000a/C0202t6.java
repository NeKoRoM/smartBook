package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: a.t6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0202t6 {

    /* JADX INFO: renamed from: a */
    @SerializedName("Compromised")
    private final int f1062a;

    /* JADX INFO: renamed from: b */
    @SerializedName("Emulator")
    private final int f1063b;

    /* JADX INFO: renamed from: c */
    @SerializedName("RdpConnection")
    private final int f1064c;

    /* JADX INFO: renamed from: d */
    @SerializedName("AccessibilityServices")
    @NotNull
    private final a f1065d;

    /* JADX INFO: renamed from: e */
    @SerializedName("RdpConnectionDuration")
    private final int f1066e;

    /* JADX INFO: renamed from: f */
    @SerializedName("Debugger")
    private final int f1067f;

    /* JADX INFO: renamed from: a.t6$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @SerializedName("enabled")
        private final boolean f1068a;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f1068a == ((a) obj).f1068a;
        }

        public final int hashCode() {
            boolean z2 = this.f1068a;
            if (z2) {
                return 1;
            }
            return z2 ? 1 : 0;
        }

        public final String toString() {
            return C0225w.m145a(new StringBuilder("AccessibilityServices(enabled="), this.f1068a, ')');
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m134a() {
        return this.f1062a;
    }

    /* JADX INFO: renamed from: b */
    public final int m135b() {
        return this.f1067f;
    }

    /* JADX INFO: renamed from: c */
    public final int m136c() {
        return this.f1063b;
    }

    /* JADX INFO: renamed from: d */
    public final int m137d() {
        return this.f1064c;
    }

    /* JADX INFO: renamed from: e */
    public final int m138e() {
        return this.f1066e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0202t6)) {
            return false;
        }
        C0202t6 c0202t6 = (C0202t6) obj;
        return this.f1062a == c0202t6.f1062a && this.f1063b == c0202t6.f1063b && this.f1064c == c0202t6.f1064c && Intrinsics.m151739e(this.f1065d, c0202t6.f1065d) && this.f1066e == c0202t6.f1066e && this.f1067f == c0202t6.f1067f;
    }

    public final int hashCode() {
        return this.f1067f + ((this.f1066e + ((this.f1065d.hashCode() + ((this.f1064c + ((this.f1063b + (this.f1062a * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StartDeviceInfoModel(compromised=" + this.f1062a + ", emulator=" + this.f1063b + ", rdpConnection=" + this.f1064c + ", accessibilityServices=" + this.f1065d + ", rdpConnectionDuration=" + this.f1066e + ", debugger=" + this.f1067f + ')';
    }
}
