package p000a;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.bnpl.GraphBnpl;

/* JADX INFO: renamed from: a.o */
/* JADX INFO: loaded from: classes12.dex */
public final class C0145o implements InterfaceC0137n1<GraphBnpl> {

    /* JADX INFO: renamed from: a */
    @SerializedName("header")
    @Nullable
    private final String f825a;

    /* JADX INFO: renamed from: b */
    @SerializedName("content")
    @Nullable
    private final String f826b;

    /* JADX INFO: renamed from: c */
    @SerializedName("count")
    @Nullable
    private final String f827c;

    /* JADX INFO: renamed from: d */
    @SerializedName("text")
    @Nullable
    private final String f828d;

    /* JADX INFO: renamed from: e */
    @SerializedName("payments")
    @Nullable
    private final List<C0237x1> f829e;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final GraphBnpl mo18a() {
        ArrayList arrayList;
        String str = this.f825a;
        if (str == null) {
            throw new C0177r1("header");
        }
        String str2 = this.f826b;
        if (str2 == null) {
            throw new C0177r1("content");
        }
        String str3 = this.f827c;
        String str4 = this.f828d;
        List<C0237x1> list = this.f829e;
        if (list != null) {
            Intrinsics.m151744j(list, "<this>");
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0237x1) it.next()).mo18a());
            }
        } else {
            arrayList = null;
        }
        return new GraphBnpl(str, str2, str3, str4, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0145o)) {
            return false;
        }
        C0145o c0145o = (C0145o) obj;
        return Intrinsics.m151739e(this.f825a, c0145o.f825a) && Intrinsics.m151739e(this.f826b, c0145o.f826b) && Intrinsics.m151739e(this.f827c, c0145o.f827c) && Intrinsics.m151739e(this.f828d, c0145o.f828d) && Intrinsics.m151739e(this.f829e, c0145o.f829e);
    }

    public final int hashCode() {
        String str = this.f825a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f826b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f827c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f828d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C0237x1> list = this.f829e;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "GraphBnplDto(header=" + this.f825a + ", content=" + this.f826b + ", count=" + this.f827c + ", text=" + this.f828d + ", payments=" + this.f829e + ')';
    }
}
