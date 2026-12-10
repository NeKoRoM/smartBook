package p000a;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.r5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0181r5 {

    /* JADX INFO: renamed from: a */
    public final List f991a;

    public C0181r5(List links) {
        Intrinsics.m151744j(links, "links");
        this.f991a = links;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0181r5) && Intrinsics.m151739e(this.f991a, ((C0181r5) obj).f991a);
    }

    public final int hashCode() {
        return this.f991a.hashCode();
    }

    public final String toString() {
        return "GetAgreementLinksTitlesUseCaseRequestParams(links=" + this.f991a + ')';
    }
}
