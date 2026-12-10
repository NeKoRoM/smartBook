package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class PriorityMapping {

    /* JADX INFO: renamed from: a */
    private static SparseArray f73304a = new SparseArray();

    /* JADX INFO: renamed from: b */
    private static HashMap f73305b;

    static {
        HashMap map = new HashMap();
        f73305b = map;
        map.put(Priority.DEFAULT, 0);
        f73305b.put(Priority.VERY_LOW, 1);
        f73305b.put(Priority.HIGHEST, 2);
        for (Priority priority : f73305b.keySet()) {
            f73304a.append(((Integer) f73305b.get(priority)).intValue(), priority);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m67144a(Priority priority) {
        Integer num = (Integer) f73305b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    /* JADX INFO: renamed from: b */
    public static Priority m67145b(int i3) {
        Priority priority = (Priority) f73304a.get(i3);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i3);
    }
}
