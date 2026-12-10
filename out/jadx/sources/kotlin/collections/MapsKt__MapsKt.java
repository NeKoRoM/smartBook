package kotlin.collections;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\u001a%\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001aQ\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001aQ\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u000b\u0010\t\u001aa\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001aa\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0011\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0014\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aI\u0010\u0018\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u001a\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\u0018\u0010\u0019\u001aG\u0010\u001b\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001aG\u0010\u001e\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a;\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001a¢\u0006\u0004\b \u0010!\u001aQ\u0010$\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\"*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001a2\u0006\u0010#\u001a\u00028\u0002¢\u0006\u0004\b$\u0010%\u001aS\u0010&\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\"*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u0006\u0010#\u001a\u00028\u0002¢\u0006\u0004\b&\u0010'\u001a;\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001d¢\u0006\u0004\b(\u0010)\u001aQ\u0010*\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\"*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001d2\u0006\u0010#\u001a\u00028\u0002¢\u0006\u0004\b*\u0010+\u001a9\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b,\u0010-\u001a9\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b.\u0010-\u001aN\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0002¢\u0006\u0004\b0\u00101\u001aT\u00102\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001aH\u0086\u0002¢\u0006\u0004\b2\u00103\u001aP\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0014\u00104\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0002¢\u0006\u0004\b5\u00106\u001aB\u00107\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0014\u001a\u00028\u0000H\u0087\u0002¢\u0006\u0004\b7\u00108\u001aH\u0010:\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0087\u0002¢\u0006\u0004\b:\u00103\u001a7\u0010;\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0000¢\u0006\u0004\b;\u0010-¨\u0006<"}, m150671d2 = {"K", "V", "", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/Map;", "", "Lkotlin/Pair;", "pairs", "o", "([Lkotlin/Pair;)Ljava/util/Map;", "", "r", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "m", "([Lkotlin/Pair;)Ljava/util/HashMap;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", C13832nb.f102296q, "([Lkotlin/Pair;)Ljava/util/LinkedHashMap;", C14170v8.h.f104159W, "l", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "", "y", "(Ljava/util/Map;[Lkotlin/Pair;)V", "", "w", "(Ljava/util/Map;Ljava/lang/Iterable;)V", "Lkotlin/sequences/Sequence;", "x", "(Ljava/util/Map;Lkotlin/sequences/Sequence;)V", "z", "(Ljava/lang/Iterable;)Ljava/util/Map;", "M", "destination", "A", "(Ljava/lang/Iterable;Ljava/util/Map;)Ljava/util/Map;", "E", "([Lkotlin/Pair;Ljava/util/Map;)Ljava/util/Map;", "C", "(Lkotlin/sequences/Sequence;)Ljava/util/Map;", "D", "(Lkotlin/sequences/Sequence;Ljava/util/Map;)Ljava/util/Map;", "B", "(Ljava/util/Map;)Ljava/util/Map;", "F", "pair", "v", "(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;", "t", "(Ljava/util/Map;Ljava/lang/Iterable;)Ljava/util/Map;", "map", "u", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;", "keys", TtmlNode.TAG_P, "s", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/MapsKt")
@SourceDebugExtension
public class MapsKt__MapsKt extends MapsKt__MapsJVMKt {
    /* JADX INFO: renamed from: A */
    public static final Map m151200A(Iterable iterable, Map destination) {
        Intrinsics.m151744j(iterable, "<this>");
        Intrinsics.m151744j(destination, "destination");
        m151218w(destination, iterable);
        return destination;
    }

    /* JADX INFO: renamed from: B */
    public static Map m151201B(Map map) {
        Intrinsics.m151744j(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? MapsKt.m151205F(map) : MapsKt__MapsJVMKt.m151198i(map);
        }
        return MapsKt.m151206k();
    }

    /* JADX INFO: renamed from: C */
    public static Map m151202C(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        return m151214s(m151203D(sequence, new LinkedHashMap()));
    }

    /* JADX INFO: renamed from: D */
    public static final Map m151203D(Sequence sequence, Map destination) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(destination, "destination");
        m151219x(destination, sequence);
        return destination;
    }

    /* JADX INFO: renamed from: E */
    public static final Map m151204E(Pair[] pairArr, Map destination) {
        Intrinsics.m151744j(pairArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        m151220y(destination, pairArr);
        return destination;
    }

    /* JADX INFO: renamed from: F */
    public static Map m151205F(Map map) {
        Intrinsics.m151744j(map, "<this>");
        return new LinkedHashMap(map);
    }

    /* JADX INFO: renamed from: k */
    public static Map m151206k() {
        EmptyMap emptyMap = EmptyMap.f175554b;
        Intrinsics.m151742h(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    /* JADX INFO: renamed from: l */
    public static Object m151207l(Map map, Object obj) {
        Intrinsics.m151744j(map, "<this>");
        return MapsKt__MapWithDefaultKt.m151190a(map, obj);
    }

    /* JADX INFO: renamed from: m */
    public static HashMap m151208m(Pair... pairs) {
        Intrinsics.m151744j(pairs, "pairs");
        HashMap map = new HashMap(MapsKt.m151195f(pairs.length));
        m151220y(map, pairs);
        return map;
    }

    /* JADX INFO: renamed from: n */
    public static LinkedHashMap m151209n(Pair... pairs) {
        Intrinsics.m151744j(pairs, "pairs");
        return (LinkedHashMap) m151204E(pairs, new LinkedHashMap(MapsKt.m151195f(pairs.length)));
    }

    /* JADX INFO: renamed from: o */
    public static Map m151210o(Pair... pairs) {
        Intrinsics.m151744j(pairs, "pairs");
        return pairs.length > 0 ? m151204E(pairs, new LinkedHashMap(MapsKt.m151195f(pairs.length))) : MapsKt.m151206k();
    }

    /* JADX INFO: renamed from: p */
    public static Map m151211p(Map map, Iterable keys) {
        Intrinsics.m151744j(map, "<this>");
        Intrinsics.m151744j(keys, "keys");
        Map mapF = MapsKt.m151205F(map);
        CollectionsKt__MutableCollectionsKt.m151067L(mapF.keySet(), keys);
        return m151214s(mapF);
    }

    /* JADX INFO: renamed from: q */
    public static Map m151212q(Map map, Object obj) {
        Intrinsics.m151744j(map, "<this>");
        Map mapF = MapsKt.m151205F(map);
        mapF.remove(obj);
        return m151214s(mapF);
    }

    /* JADX INFO: renamed from: r */
    public static Map m151213r(Pair... pairs) {
        Intrinsics.m151744j(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(pairs.length));
        m151220y(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: s */
    public static final Map m151214s(Map map) {
        Intrinsics.m151744j(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : MapsKt__MapsJVMKt.m151198i(map);
        }
        return MapsKt.m151206k();
    }

    /* JADX INFO: renamed from: t */
    public static Map m151215t(Map map, Iterable pairs) {
        Intrinsics.m151744j(map, "<this>");
        Intrinsics.m151744j(pairs, "pairs");
        if (map.isEmpty()) {
            return MapsKt.m151221z(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        m151218w(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: u */
    public static Map m151216u(Map map, Map map2) {
        Intrinsics.m151744j(map, "<this>");
        Intrinsics.m151744j(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: v */
    public static Map m151217v(Map map, Pair pair) {
        Intrinsics.m151744j(map, "<this>");
        Intrinsics.m151744j(pair, "pair");
        if (map.isEmpty()) {
            return MapsKt.m151196g(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.m150681e(), pair.m150682f());
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: w */
    public static final void m151218w(Map map, Iterable pairs) {
        Intrinsics.m151744j(map, "<this>");
        Intrinsics.m151744j(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.getFirst(), pair.getSecond());
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m151219x(Map map, Sequence pairs) {
        Intrinsics.m151744j(map, "<this>");
        Intrinsics.m151744j(pairs, "pairs");
        Iterator it = pairs.getF182958a();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.getFirst(), pair.getSecond());
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m151220y(Map map, Pair[] pairs) {
        Intrinsics.m151744j(map, "<this>");
        Intrinsics.m151744j(pairs, "pairs");
        for (Pair pair : pairs) {
            map.put(pair.getFirst(), pair.getSecond());
        }
    }

    /* JADX INFO: renamed from: z */
    public static Map m151221z(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m151214s(m151200A(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return MapsKt.m151206k();
        }
        if (size != 1) {
            return m151200A(iterable, new LinkedHashMap(MapsKt.m151195f(collection.size())));
        }
        return MapsKt.m151196g((Pair) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
    }
}
