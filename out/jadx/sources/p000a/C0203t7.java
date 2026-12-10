package p000a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.t7 */
/* JADX INFO: loaded from: classes6.dex */
public final class C0203t7 {

    /* JADX INFO: renamed from: a */
    public final String f1069a;

    public C0203t7(String str) {
        this.f1069a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0203t7) && Intrinsics.m151739e(this.f1069a, ((C0203t7) obj).f1069a) && Intrinsics.m151739e(null, null);
    }

    public final int hashCode() {
        String str = this.f1069a;
        return (str == null ? 0 : str.hashCode()) * 31;
    }

    public final String toString() {
        return "GetSessionStatusRequest(authorization=" + this.f1069a + ", sessionId=null)";
    }
}
