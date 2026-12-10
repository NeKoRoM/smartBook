package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableIterable;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes12.dex */
public class TypeIntrinsics {
    /* JADX INFO: renamed from: a */
    public static Collection m151797a(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableCollection)) {
            m151816t(obj, "kotlin.collections.MutableCollection");
        }
        return m151803g(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Iterable m151798b(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableIterable)) {
            m151816t(obj, "kotlin.collections.MutableIterable");
        }
        return m151804h(obj);
    }

    /* JADX INFO: renamed from: c */
    public static List m151799c(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableList)) {
            m151816t(obj, "kotlin.collections.MutableList");
        }
        return m151805i(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Map m151800d(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableMap)) {
            m151816t(obj, "kotlin.collections.MutableMap");
        }
        return m151806j(obj);
    }

    /* JADX INFO: renamed from: e */
    public static Set m151801e(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableSet)) {
            m151816t(obj, "kotlin.collections.MutableSet");
        }
        return m151807k(obj);
    }

    /* JADX INFO: renamed from: f */
    public static Object m151802f(Object obj, int i3) {
        if (obj != null && !m151809m(obj, i3)) {
            m151816t(obj, "kotlin.jvm.functions.Function" + i3);
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static Collection m151803g(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e3) {
            throw m151815s(e3);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Iterable m151804h(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e3) {
            throw m151815s(e3);
        }
    }

    /* JADX INFO: renamed from: i */
    public static List m151805i(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e3) {
            throw m151815s(e3);
        }
    }

    /* JADX INFO: renamed from: j */
    public static Map m151806j(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e3) {
            throw m151815s(e3);
        }
    }

    /* JADX INFO: renamed from: k */
    public static Set m151807k(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e3) {
            throw m151815s(e3);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m151808l(Object obj) {
        if (obj instanceof FunctionBase) {
            return ((FunctionBase) obj).getArity();
        }
        if (obj instanceof Function0) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof Function3) {
            return 3;
        }
        if (obj instanceof Function4) {
            return 4;
        }
        if (obj instanceof Function5) {
            return 5;
        }
        if (obj instanceof Function6) {
            return 6;
        }
        if (obj instanceof Function7) {
            return 7;
        }
        if (obj instanceof Function8) {
            return 8;
        }
        if (obj instanceof Function9) {
            return 9;
        }
        if (obj instanceof Function10) {
            return 10;
        }
        if (obj instanceof Function11) {
            return 11;
        }
        if (obj instanceof Function12) {
            return 12;
        }
        if (obj instanceof Function13) {
            return 13;
        }
        if (obj instanceof Function14) {
            return 14;
        }
        if (obj instanceof Function15) {
            return 15;
        }
        if (obj instanceof Function16) {
            return 16;
        }
        if (obj instanceof Function17) {
            return 17;
        }
        if (obj instanceof Function18) {
            return 18;
        }
        if (obj instanceof Function19) {
            return 19;
        }
        if (obj instanceof Function20) {
            return 20;
        }
        if (obj instanceof Function21) {
            return 21;
        }
        return obj instanceof Function22 ? 22 : -1;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m151809m(Object obj, int i3) {
        return (obj instanceof Function) && m151808l(obj) == i3;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m151810n(Object obj) {
        return (obj instanceof List) && (!(obj instanceof KMappedMarker) || (obj instanceof KMutableList));
    }

    /* JADX INFO: renamed from: o */
    public static boolean m151811o(Object obj) {
        return (obj instanceof Map) && (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap));
    }

    /* JADX INFO: renamed from: p */
    public static boolean m151812p(Object obj) {
        return (obj instanceof Map.Entry) && (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap.Entry));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m151813q(Object obj) {
        return (obj instanceof Set) && (!(obj instanceof KMappedMarker) || (obj instanceof KMutableSet));
    }

    /* JADX INFO: renamed from: r */
    private static Throwable m151814r(Throwable th) {
        return Intrinsics.m151752r(th, TypeIntrinsics.class.getName());
    }

    /* JADX INFO: renamed from: s */
    public static ClassCastException m151815s(ClassCastException classCastException) {
        throw ((ClassCastException) m151814r(classCastException));
    }

    /* JADX INFO: renamed from: t */
    public static void m151816t(Object obj, String str) {
        m151817u((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* JADX INFO: renamed from: u */
    public static void m151817u(String str) {
        throw m151815s(new ClassCastException(str));
    }
}
