package com.applovin.impl;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.applovin.impl.vb */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC5200vb {
    /* JADX INFO: renamed from: a */
    public static Object m53143a(Iterable iterable, Object obj) {
        return AbstractC5237wb.m53438a(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: a */
    private static Object m53144a(List list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: a */
    private static Collection m53145a(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : AbstractC4432hc.m48477a(iterable.iterator());
    }

    /* JADX INFO: renamed from: b */
    public static Object m53146b(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return AbstractC5237wb.m53444b(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m53144a(list);
    }

    /* JADX INFO: renamed from: c */
    static Object[] m53147c(Iterable iterable) {
        return m53145a(iterable).toArray();
    }

    /* JADX INFO: renamed from: d */
    public static String m53148d(Iterable iterable) {
        return AbstractC5237wb.m53447d(iterable.iterator());
    }
}
