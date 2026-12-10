package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\n\u001a-\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0010\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0010\u0010\u0006\u001a-\u0010\u0011\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0011\u0010\u0006\u001a1\u0010\u0015\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u0017\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b\u0017\u0010\u0016\u001a;\u0010\u0019\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u001f\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0007¢\u0006\u0004\b\u001f\u0010\u001d\u001a!\u0010 \u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0007¢\u0006\u0004\b \u0010\u001d\u001a1\u0010!\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b!\u0010\"\u001a;\u0010#\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "elements", "", "E", "(Ljava/util/Collection;Ljava/lang/Iterable;)Z", "Lkotlin/sequences/Sequence;", "F", "(Ljava/util/Collection;Lkotlin/sequences/Sequence;)Z", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "", "H", "(Ljava/lang/Iterable;)Ljava/util/Collection;", "L", "S", "", "Lkotlin/Function1;", "predicate", "K", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "R", "predicateResultToRemove", "I", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;Z)Z", "", "N", "(Ljava/util/List;)Ljava/lang/Object;", "O", "P", "Q", "M", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z", "J", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Z)Z", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/CollectionsKt")
public class CollectionsKt__MutableCollectionsKt extends CollectionsKt__MutableCollectionsJVMKt {
    /* JADX INFO: renamed from: E */
    public static boolean m151060E(Collection collection, Iterable elements) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator it = elements.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m151061F(Collection collection, Sequence elements) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(elements, "elements");
        Iterator it = elements.getF182958a();
        boolean z2 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m151062G(Collection collection, Object[] elements) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(elements, "elements");
        return collection.addAll(ArraysKt.m150870g(elements));
    }

    /* JADX INFO: renamed from: H */
    public static Collection m151063H(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            iterable = CollectionsKt.m151137o1(iterable);
        }
        return (Collection) iterable;
    }

    /* JADX INFO: renamed from: I */
    private static final boolean m151064I(Iterable iterable, Function1 function1, boolean z2) {
        Iterator it = iterable.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z2) {
                it.remove();
                z3 = true;
            }
        }
        return z3;
    }

    /* JADX INFO: renamed from: J */
    private static final boolean m151065J(List list, Function1 function1, boolean z2) {
        int i3;
        if (!(list instanceof RandomAccess)) {
            Intrinsics.m151742h(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return m151064I(TypeIntrinsics.m151798b(list), function1, z2);
        }
        int iP = CollectionsKt.m151044p(list);
        if (iP >= 0) {
            int i4 = 0;
            i3 = 0;
            while (true) {
                Object obj = list.get(i4);
                if (((Boolean) function1.invoke(obj)).booleanValue() != z2) {
                    if (i3 != i4) {
                        list.set(i3, obj);
                    }
                    i3++;
                }
                if (i4 == iP) {
                    break;
                }
                i4++;
            }
        } else {
            i3 = 0;
        }
        if (i3 >= list.size()) {
            return false;
        }
        int iP2 = CollectionsKt.m151044p(list);
        if (i3 > iP2) {
            return true;
        }
        while (true) {
            list.remove(iP2);
            if (iP2 == i3) {
                return true;
            }
            iP2--;
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m151066K(Iterable iterable, Function1 predicate) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        return m151064I(iterable, predicate, true);
    }

    /* JADX INFO: renamed from: L */
    public static final boolean m151067L(Collection collection, Iterable elements) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(elements, "elements");
        return collection.removeAll(CollectionsKt.m151063H(elements));
    }

    /* JADX INFO: renamed from: M */
    public static boolean m151068M(List list, Function1 predicate) {
        Intrinsics.m151744j(list, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        return m151065J(list, predicate, true);
    }

    /* JADX INFO: renamed from: N */
    public static Object m151069N(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    /* JADX INFO: renamed from: O */
    public static Object m151070O(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    /* JADX INFO: renamed from: P */
    public static Object m151071P(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(CollectionsKt.m151044p(list));
    }

    /* JADX INFO: renamed from: Q */
    public static Object m151072Q(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(CollectionsKt.m151044p(list));
    }

    /* JADX INFO: renamed from: R */
    public static boolean m151073R(Iterable iterable, Function1 predicate) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        return m151064I(iterable, predicate, false);
    }

    /* JADX INFO: renamed from: S */
    public static final boolean m151074S(Collection collection, Iterable elements) {
        Intrinsics.m151744j(collection, "<this>");
        Intrinsics.m151744j(elements, "elements");
        return collection.retainAll(CollectionsKt.m151063H(elements));
    }
}
