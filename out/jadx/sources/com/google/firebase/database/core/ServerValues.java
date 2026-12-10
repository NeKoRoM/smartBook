package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ServerValues {
    /* JADX INFO: renamed from: b */
    private static boolean m84301b(Number number) {
        return ((number instanceof Double) || (number instanceof Float)) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static Map m84302c(Clock clock) {
        HashMap map = new HashMap();
        map.put("timestamp", Long.valueOf(clock.mo84536a()));
        return map;
    }

    /* JADX INFO: renamed from: d */
    static Object m84303d(Map map, ValueProvider valueProvider, Map map2) {
        if (!map.containsKey("increment")) {
            return null;
        }
        Object obj = map.get("increment");
        if (!(obj instanceof Number)) {
            return null;
        }
        Number number = (Number) obj;
        Node nodeMo84423b = valueProvider.mo84423b();
        if (!nodeMo84423b.mo84786F0() || !(nodeMo84423b.getValue() instanceof Number)) {
            return number;
        }
        Number number2 = (Number) nodeMo84423b.getValue();
        if (m84301b(number) && m84301b(number2)) {
            long jLongValue = number.longValue();
            long jLongValue2 = number2.longValue();
            long j3 = jLongValue + jLongValue2;
            if (((jLongValue ^ j3) & (jLongValue2 ^ j3)) >= 0) {
                return Long.valueOf(j3);
            }
        }
        return Double.valueOf(number.doubleValue() + number2.doubleValue());
    }

    /* JADX INFO: renamed from: e */
    public static Object m84304e(Object obj, ValueProvider valueProvider, Map map) {
        Object objM84303d;
        if (!(obj instanceof Map)) {
            return obj;
        }
        Map map2 = (Map) obj;
        if (!map2.containsKey(".sv")) {
            return obj;
        }
        Object obj2 = map2.get(".sv");
        if (obj2 instanceof String) {
            objM84303d = m84309j((String) obj2, map);
        } else {
            objM84303d = obj2 instanceof Map ? m84303d((Map) obj2, valueProvider, map) : null;
        }
        return objM84303d == null ? obj : objM84303d;
    }

    /* JADX INFO: renamed from: f */
    public static CompoundWrite m84305f(CompoundWrite compoundWrite, SyncTree syncTree, Path path, Map map) {
        CompoundWrite compoundWriteM84115j = CompoundWrite.m84115j();
        for (Map.Entry<Path, Node> entry : compoundWrite) {
            compoundWriteM84115j = compoundWriteM84115j.m84118a(entry.getKey(), m84307h(entry.getValue(), new ValueProvider.DeferredValueProvider(syncTree, path.m84187g(entry.getKey())), map));
        }
        return compoundWriteM84115j;
    }

    /* JADX INFO: renamed from: g */
    public static Node m84306g(Node node, SyncTree syncTree, Path path, Map map) {
        return m84307h(node, new ValueProvider.DeferredValueProvider(syncTree, path), map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static Node m84307h(Node node, final ValueProvider valueProvider, final Map map) {
        Object value = node.mo84788K().getValue();
        Object objM84304e = m84304e(value, valueProvider.mo84422a(ChildKey.m84775d(".priority")), map);
        if (node.mo84786F0()) {
            Object objM84304e2 = m84304e(node.getValue(), valueProvider, map);
            return (objM84304e2.equals(node.getValue()) && Utilities.m84585d(objM84304e, value)) ? node : NodeUtilities.m84870b(objM84304e2, PriorityUtilities.m84878d(objM84304e));
        }
        if (node.isEmpty()) {
            return node;
        }
        ChildrenNode childrenNode = (ChildrenNode) node;
        final SnapshotHolder snapshotHolder = new SnapshotHolder(childrenNode);
        childrenNode.m84794d(new ChildrenNode.ChildVisitor() { // from class: com.google.firebase.database.core.ServerValues.1
            @Override // com.google.firebase.database.snapshot.ChildrenNode.ChildVisitor
            /* JADX INFO: renamed from: b */
            public void mo84310b(ChildKey childKey, Node node2) {
                Node nodeM84307h = ServerValues.m84307h(node2, valueProvider.mo84422a(childKey), map);
                if (nodeM84307h != node2) {
                    snapshotHolder.m84313c(new Path(childKey.m84779b()), nodeM84307h);
                }
            }
        });
        return !snapshotHolder.m84312b().mo84788K().equals(objM84304e) ? snapshotHolder.m84312b().mo84768V0(PriorityUtilities.m84878d(objM84304e)) : snapshotHolder.m84312b();
    }

    /* JADX INFO: renamed from: i */
    public static Node m84308i(Node node, Node node2, Map map) {
        return m84307h(node, new ValueProvider.ExistingValueProvider(node2), map);
    }

    /* JADX INFO: renamed from: j */
    static Object m84309j(String str, Map map) {
        if ("timestamp".equals(str) && map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }
}
