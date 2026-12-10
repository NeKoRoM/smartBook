package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u0006\u0012\u0002\b\u00030\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001aC\u0010\n\u001a\u00028\u0000\"\u0010\b\u0000\u0010\b*\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u0000*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\t\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u000e\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\u0011*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"R", "", "Ljava/lang/Class;", "klass", "", "b0", "(Ljava/lang/Iterable;Ljava/lang/Class;)Ljava/util/List;", "", "C", "destination", "c0", "(Ljava/lang/Iterable;Ljava/util/Collection;Ljava/lang/Class;)Ljava/util/Collection;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "d0", "(Ljava/util/List;)V", "", "Ljava/util/SortedSet;", "e0", "(Ljava/lang/Iterable;)Ljava/util/SortedSet;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
public class CollectionsKt___CollectionsJvmKt extends CollectionsKt__ReversedViewsKt {
    /* JADX INFO: renamed from: b0 */
    public static List m151083b0(Iterable iterable, Class klass) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(klass, "klass");
        return (List) m151084c0(iterable, new ArrayList(), klass);
    }

    /* JADX INFO: renamed from: c0 */
    public static final Collection m151084c0(Iterable iterable, Collection destination, Class klass) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(destination, "destination");
        Intrinsics.m151744j(klass, "klass");
        for (Object obj : iterable) {
            if (klass.isInstance(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* JADX INFO: renamed from: d0 */
    public static void m151085d0(List list) {
        Intrinsics.m151744j(list, "<this>");
        Collections.reverse(list);
    }

    /* JADX INFO: renamed from: e0 */
    public static SortedSet m151086e0(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return (SortedSet) CollectionsKt.m151129k1(iterable, new TreeSet());
    }
}
