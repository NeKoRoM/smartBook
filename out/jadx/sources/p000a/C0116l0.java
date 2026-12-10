package p000a;

import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.Document;

/* JADX INFO: renamed from: a.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0116l0 {

    /* JADX INFO: renamed from: a */
    public final Document f647a;

    public C0116l0(Document content) {
        Intrinsics.m151744j(content, "content");
        this.f647a = content;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0116l0) && Intrinsics.m151739e(this.f647a, ((C0116l0) obj).f647a);
    }

    public final int hashCode() {
        return this.f647a.hashCode();
    }

    public final String toString() {
        return "HtmlPage(content=" + this.f647a + ')';
    }
}
