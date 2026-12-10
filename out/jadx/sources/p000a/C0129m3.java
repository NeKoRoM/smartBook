package p000a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.m3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0129m3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0153o7 f678a;

    /* JADX INFO: renamed from: b */
    public final String f679b;

    public C0129m3(InterfaceC0153o7 text, String tag) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(tag, "tag");
        this.f678a = text;
        this.f679b = tag;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0129m3)) {
            return false;
        }
        C0129m3 c0129m3 = (C0129m3) obj;
        return Intrinsics.m151739e(this.f678a, c0129m3.f678a) && Intrinsics.m151739e(this.f679b, c0129m3.f679b);
    }

    public final int hashCode() {
        return this.f679b.hashCode() + (this.f678a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadingStatus(text=");
        sb.append(this.f678a);
        sb.append(", tag=");
        return C0245y.m153a(sb, this.f679b, ')');
    }
}
