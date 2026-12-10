package nl.siegmann.epublib.util;

import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class CollectionUtil {

    /* JADX INFO: loaded from: classes4.dex */
    private static class IteratorEnumerationAdapter<T> implements Enumeration<T> {

        /* JADX INFO: renamed from: a */
        private Iterator f184296a;

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f184296a.hasNext();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return this.f184296a.next();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m161887a(Collection collection) {
        return collection == null || collection.isEmpty();
    }
}
