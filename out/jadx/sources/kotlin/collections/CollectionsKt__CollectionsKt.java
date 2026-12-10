package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\f\u0010\n\u001a7\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\u0004\b\u0000\u0010\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u00112\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\n\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aG\u0010\u001c\u001a\u00020\u0019\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010 \u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\u001e¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u000f\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020#H\u0001¢\u0006\u0004\b(\u0010'\"\u0019\u0010,\u001a\u00020)*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010+\"!\u0010/\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "i", "([Ljava/lang/Object;)Ljava/util/Collection;", "", C13832nb.f102296q, "()Ljava/util/List;", "elements", CampaignEx.JSON_KEY_AD_Q, "([Ljava/lang/Object;)Ljava/util/List;", "", "t", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "h", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "", "element", "r", "(Ljava/lang/Object;)Ljava/util/List;", "s", "u", "(Ljava/util/List;)Ljava/util/List;", "", "", "fromIndex", "toIndex", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;Ljava/lang/Comparable;II)I", "Lkotlin/Function1;", "comparison", "j", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)I", "size", "", "v", "(III)V", "x", "()V", "w", "Lkotlin/ranges/IntRange;", "o", "(Ljava/util/Collection;)Lkotlin/ranges/IntRange;", "indices", TtmlNode.TAG_P, "(Ljava/util/List;)I", "lastIndex", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
public class CollectionsKt__CollectionsKt extends CollectionsKt__CollectionsJVMKt {
    /* JADX INFO: renamed from: h */
    public static ArrayList m151036h(Object... elements) {
        Intrinsics.m151744j(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new ArrayAsCollection(elements, true));
    }

    /* JADX INFO: renamed from: i */
    public static final Collection m151037i(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        return new ArrayAsCollection(objArr, false);
    }

    /* JADX INFO: renamed from: j */
    public static int m151038j(List list, int i3, int i4, Function1 comparison) {
        Intrinsics.m151744j(list, "<this>");
        Intrinsics.m151744j(comparison, "comparison");
        m151050v(list.size(), i3, i4);
        int i5 = i4 - 1;
        while (i3 <= i5) {
            int i6 = (i3 + i5) >>> 1;
            int iIntValue = ((Number) comparison.invoke(list.get(i6))).intValue();
            if (iIntValue < 0) {
                i3 = i6 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i6;
                }
                i5 = i6 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: renamed from: k */
    public static final int m151039k(List list, Comparable comparable, int i3, int i4) {
        Intrinsics.m151744j(list, "<this>");
        m151050v(list.size(), i3, i4);
        int i5 = i4 - 1;
        while (i3 <= i5) {
            int i6 = (i3 + i5) >>> 1;
            int iD = ComparisonsKt.m151394d((Comparable) list.get(i6), comparable);
            if (iD < 0) {
                i3 = i6 + 1;
            } else {
                if (iD <= 0) {
                    return i6;
                }
                i5 = i6 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m151040l(List list, int i3, int i4, Function1 function1, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = list.size();
        }
        return CollectionsKt.m151038j(list, i3, i4, function1);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ int m151041m(List list, Comparable comparable, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = list.size();
        }
        return m151039k(list, comparable, i3, i4);
    }

    /* JADX INFO: renamed from: n */
    public static List m151042n() {
        return EmptyList.f175553b;
    }

    /* JADX INFO: renamed from: o */
    public static IntRange m151043o(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        return new IntRange(0, collection.size() - 1);
    }

    /* JADX INFO: renamed from: p */
    public static int m151044p(List list) {
        Intrinsics.m151744j(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: q */
    public static List m151045q(Object... elements) {
        Intrinsics.m151744j(elements, "elements");
        return elements.length > 0 ? ArraysKt.m150870g(elements) : CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: r */
    public static List m151046r(Object obj) {
        return obj != null ? CollectionsKt.m151033e(obj) : CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: s */
    public static List m151047s(Object... elements) {
        Intrinsics.m151744j(elements, "elements");
        return ArraysKt.m150986l0(elements);
    }

    /* JADX INFO: renamed from: t */
    public static List m151048t(Object... elements) {
        Intrinsics.m151744j(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new ArrayAsCollection(elements, true));
    }

    /* JADX INFO: renamed from: u */
    public static final List m151049u(List list) {
        Intrinsics.m151744j(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : CollectionsKt.m151033e(list.get(0));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: v */
    private static final void m151050v(int i3, int i4, int i5) {
        if (i4 > i5) {
            throw new IllegalArgumentException("fromIndex (" + i4 + ") is greater than toIndex (" + i5 + ").");
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i4 + ") is less than zero.");
        }
        if (i5 <= i3) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is greater than size (" + i3 + ").");
    }

    /* JADX INFO: renamed from: w */
    public static void m151051w() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: x */
    public static void m151052x() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
