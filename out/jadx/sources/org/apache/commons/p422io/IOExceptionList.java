package org.apache.commons.p422io;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public class IOExceptionList extends IOException implements Iterable<Throwable> {

    /* JADX INFO: renamed from: b */
    private final List f184631b;

    public IOExceptionList(String str, List list) {
        super(str == null ? m162243f(list) : str, m162241d(list) ? null : (Throwable) list.get(0));
        this.f184631b = list == null ? Collections.emptyList() : list;
    }

    /* JADX INFO: renamed from: a */
    public static void m162240a(List list, Object obj) throws IOExceptionList {
        if (!m162241d(list)) {
            throw new IOExceptionList(Objects.toString(obj, null), list);
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m162241d(List list) {
        return m162242e(list) == 0;
    }

    /* JADX INFO: renamed from: e */
    private static int m162242e(List list) {
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private static String m162243f(List list) {
        return String.format("%,d exception(s): %s", Integer.valueOf(m162242e(list)), list);
    }

    /* JADX INFO: renamed from: b */
    public List m162244b() {
        return new ArrayList(this.f184631b);
    }

    @Override // java.lang.Iterable
    public Iterator<Throwable> iterator() {
        return m162244b().iterator();
    }
}
