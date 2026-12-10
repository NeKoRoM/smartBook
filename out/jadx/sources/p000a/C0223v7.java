package p000a;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.v7 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0223v7 {

    /* JADX INFO: renamed from: a */
    public final String f1211a;

    /* JADX INFO: renamed from: b */
    public final List f1212b;

    /* JADX INFO: renamed from: c */
    public final List f1213c;

    /* JADX INFO: renamed from: a.v7$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f1214a;

        /* JADX INFO: renamed from: b */
        public final int f1215b;

        public a(int i3, int i4) {
            this.f1214a = i3;
            this.f1215b = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f1214a == aVar.f1214a && this.f1215b == aVar.f1215b;
        }

        public final int hashCode() {
            return this.f1215b + (this.f1214a * 31);
        }

        public final String toString() {
            return "SubstringIndexes(firstIndex=" + this.f1214a + ", lastIndex=" + this.f1215b + ')';
        }
    }

    public /* synthetic */ C0223v7(int i3) {
        this("", CollectionsKt.m151042n(), CollectionsKt.m151042n());
    }

    public C0223v7(String resultString, List links, List substringIndexes) {
        Intrinsics.m151744j(resultString, "resultString");
        Intrinsics.m151744j(links, "links");
        Intrinsics.m151744j(substringIndexes, "substringIndexes");
        this.f1211a = resultString;
        this.f1212b = links;
        this.f1213c = substringIndexes;
    }

    /* JADX INFO: renamed from: a */
    public static C0223v7 m144a(C0223v7 c0223v7, String resultString, List links, List substringIndexes, int i3) {
        if ((i3 & 1) != 0) {
            resultString = c0223v7.f1211a;
        }
        if ((i3 & 2) != 0) {
            links = c0223v7.f1212b;
        }
        if ((i3 & 4) != 0) {
            substringIndexes = c0223v7.f1213c;
        }
        c0223v7.getClass();
        Intrinsics.m151744j(resultString, "resultString");
        Intrinsics.m151744j(links, "links");
        Intrinsics.m151744j(substringIndexes, "substringIndexes");
        return new C0223v7(resultString, links, substringIndexes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0223v7)) {
            return false;
        }
        C0223v7 c0223v7 = (C0223v7) obj;
        return Intrinsics.m151739e(this.f1211a, c0223v7.f1211a) && Intrinsics.m151739e(this.f1212b, c0223v7.f1212b) && Intrinsics.m151739e(this.f1213c, c0223v7.f1213c);
    }

    public final int hashCode() {
        return this.f1213c.hashCode() + ((this.f1212b.hashCode() + (this.f1211a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ParsedStringData(resultString=" + this.f1211a + ", links=" + this.f1212b + ", substringIndexes=" + this.f1213c + ')';
    }
}
