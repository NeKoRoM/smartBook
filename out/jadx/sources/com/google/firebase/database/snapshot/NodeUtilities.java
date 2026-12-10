package com.google.firebase.database.snapshot;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.collection.ImmutableSortedMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class NodeUtilities {
    /* JADX INFO: renamed from: a */
    public static Node m84869a(Object obj) {
        return m84870b(obj, PriorityUtilities.m84875a());
    }

    /* JADX INFO: renamed from: b */
    public static Node m84870b(Object obj, Node node) {
        HashMap map;
        try {
            if (obj instanceof Map) {
                Map map2 = (Map) obj;
                if (map2.containsKey(".priority")) {
                    node = PriorityUtilities.m84878d(map2.get(".priority"));
                }
                if (map2.containsKey(".value")) {
                    obj = map2.get(".value");
                }
            }
            if (obj == null) {
                return EmptyNode.m84834k();
            }
            if (obj instanceof String) {
                return new StringNode((String) obj, node);
            }
            if (obj instanceof Long) {
                return new LongNode((Long) obj, node);
            }
            if (obj instanceof Integer) {
                return new LongNode(Long.valueOf(((Integer) obj).intValue()), node);
            }
            if (obj instanceof Double) {
                return new DoubleNode((Double) obj, node);
            }
            if (obj instanceof Boolean) {
                return new BooleanNode((Boolean) obj, node);
            }
            if (!(obj instanceof Map) && !(obj instanceof List)) {
                throw new DatabaseException("Failed to parse node with class " + obj.getClass().toString());
            }
            if (obj instanceof Map) {
                Map map3 = (Map) obj;
                if (map3.containsKey(".sv")) {
                    return new DeferredValueNode(map3, node);
                }
                map = new HashMap(map3.size());
                for (String str : map3.keySet()) {
                    if (!str.startsWith(".")) {
                        Node nodeM84869a = m84869a(map3.get(str));
                        if (!nodeM84869a.isEmpty()) {
                            map.put(ChildKey.m84775d(str), nodeM84869a);
                        }
                    }
                }
            } else {
                List list = (List) obj;
                map = new HashMap(list.size());
                for (int i3 = 0; i3 < list.size(); i3++) {
                    String str2 = "" + i3;
                    Node nodeM84869a2 = m84869a(list.get(i3));
                    if (!nodeM84869a2.isEmpty()) {
                        map.put(ChildKey.m84775d(str2), nodeM84869a2);
                    }
                }
            }
            return map.isEmpty() ? EmptyNode.m84834k() : new ChildrenNode(ImmutableSortedMap.Builder.m83851d(map, ChildrenNode.f90811f), node);
        } catch (ClassCastException e3) {
            throw new DatabaseException("Failed to parse node", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m84871c(ChildKey childKey, Node node, ChildKey childKey2, Node node2) {
        int iCompareTo = node.compareTo(node2);
        return iCompareTo != 0 ? iCompareTo : childKey.compareTo(childKey2);
    }
}
