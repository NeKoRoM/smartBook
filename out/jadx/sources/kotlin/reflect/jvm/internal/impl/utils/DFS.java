package kotlin.reflect.jvm.internal.impl.utils;

import com.json.C12918ad;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public class DFS {

    /* JADX INFO: loaded from: classes14.dex */
    public static abstract class AbstractNodeHandler<N, R> implements NodeHandler<N, R> {
        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        /* JADX INFO: renamed from: b */
        public boolean mo151979b(Object obj) {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        /* JADX INFO: renamed from: c */
        public void mo156635c(Object obj) {
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class CollectingNodeHandler<N, R, C extends Iterable<R>> extends AbstractNodeHandler<N, C> {

        /* JADX INFO: renamed from: a */
        protected final Iterable f180214a;

        /* JADX INFO: renamed from: d */
        private static /* synthetic */ void m157708d(int i3) {
            String str = i3 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i3 != 1 ? 3 : 2];
            if (i3 != 1) {
                objArr[0] = "result";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            }
            if (i3 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            } else {
                objArr[1] = "result";
            }
            if (i3 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Iterable mo152646a() {
            Iterable iterable = this.f180214a;
            if (iterable == null) {
                m157708d(1);
            }
            return iterable;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface Neighbors<N> {
        /* JADX INFO: renamed from: a */
        Iterable mo151978a(Object obj);
    }

    public interface NodeHandler<N, R> {
        /* JADX INFO: renamed from: a */
        Object mo152646a();

        /* JADX INFO: renamed from: b */
        boolean mo151979b(Object obj);

        /* JADX INFO: renamed from: c */
        void mo156635c(Object obj);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class NodeHandlerWithListResult<N, R> extends CollectingNodeHandler<N, R, LinkedList<R>> {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface Visited<N> {
        /* JADX INFO: renamed from: a */
        boolean mo157710a(Object obj);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class VisitedWithSet<N> implements Visited<N> {

        /* JADX INFO: renamed from: a */
        private final Set f180215a;

        public VisitedWithSet() {
            this(new HashSet());
        }

        public VisitedWithSet(Set set) {
            if (set == null) {
                m157711b(0);
            }
            this.f180215a = set;
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m157711b(int i3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Visited
        /* JADX INFO: renamed from: a */
        public boolean mo157710a(Object obj) {
            return this.f180215a.add(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m157702a(int i3) {
        Object[] objArr = new Object[3];
        switch (i3) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i3) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = C12918ad.f95471m;
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static Object m157703b(Collection collection, Neighbors neighbors, NodeHandler nodeHandler) {
        if (collection == null) {
            m157702a(4);
        }
        if (neighbors == null) {
            m157702a(5);
        }
        if (nodeHandler == null) {
            m157702a(6);
        }
        return m157704c(collection, neighbors, new VisitedWithSet(), nodeHandler);
    }

    /* JADX INFO: renamed from: c */
    public static Object m157704c(Collection collection, Neighbors neighbors, Visited visited, NodeHandler nodeHandler) {
        if (collection == null) {
            m157702a(0);
        }
        if (neighbors == null) {
            m157702a(1);
        }
        if (visited == null) {
            m157702a(2);
        }
        if (nodeHandler == null) {
            m157702a(3);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m157705d(it.next(), neighbors, visited, nodeHandler);
        }
        return nodeHandler.mo152646a();
    }

    /* JADX INFO: renamed from: d */
    public static void m157705d(Object obj, Neighbors neighbors, Visited visited, NodeHandler nodeHandler) {
        if (obj == null) {
            m157702a(22);
        }
        if (neighbors == null) {
            m157702a(23);
        }
        if (visited == null) {
            m157702a(24);
        }
        if (nodeHandler == null) {
            m157702a(25);
        }
        if (visited.mo157710a(obj) && nodeHandler.mo151979b(obj)) {
            Iterator it = neighbors.mo151978a(obj).iterator();
            while (it.hasNext()) {
                m157705d(it.next(), neighbors, visited, nodeHandler);
            }
            nodeHandler.mo156635c(obj);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Boolean m157706e(Collection collection, Neighbors neighbors, final Function1 function1) {
        if (collection == null) {
            m157702a(7);
        }
        if (neighbors == null) {
            m157702a(8);
        }
        if (function1 == null) {
            m157702a(9);
        }
        final boolean[] zArr = new boolean[1];
        return (Boolean) m157703b(collection, neighbors, new AbstractNodeHandler<Object, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.utils.DFS.1
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: b */
            public boolean mo151979b(Object obj) {
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                return !zArr[0];
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Boolean mo152646a() {
                return Boolean.valueOf(zArr[0]);
            }
        });
    }
}
