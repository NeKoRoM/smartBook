package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0006\u001a.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a.\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0004\u001a4\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "element", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "", "elements", "j", "(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;", "m", "l", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/SetsKt")
@SourceDebugExtension
public class SetsKt___SetsKt extends SetsKt__SetsKt {
    /* JADX INFO: renamed from: j */
    public static Set m151247j(Set set, Iterable elements) {
        Intrinsics.m151744j(set, "<this>");
        Intrinsics.m151744j(elements, "elements");
        Collection<?> collectionH = CollectionsKt.m151063H(elements);
        if (collectionH.isEmpty()) {
            return CollectionsKt.m151147t1(set);
        }
        if (!(collectionH instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionH);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!collectionH.contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: k */
    public static Set m151248k(Set set, Object obj) {
        Intrinsics.m151744j(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt.m151195f(set.size()));
        boolean z2 = false;
        for (Object obj2 : set) {
            boolean z3 = true;
            if (!z2 && Intrinsics.m151739e(obj2, obj)) {
                z2 = true;
                z3 = false;
            }
            if (z3) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: l */
    public static Set m151249l(Set set, Iterable elements) {
        int size;
        Intrinsics.m151744j(set, "<this>");
        Intrinsics.m151744j(elements, "elements");
        Integer numM151056z = CollectionsKt__IterablesKt.m151056z(elements);
        if (numM151056z != null) {
            size = set.size() + numM151056z.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt.m151195f(size));
        linkedHashSet.addAll(set);
        CollectionsKt.m151060E(linkedHashSet, elements);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: m */
    public static Set m151250m(Set set, Object obj) {
        Intrinsics.m151744j(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt.m151195f(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
