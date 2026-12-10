package com.fasterxml.jackson.databind.util;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class IgnorePropertiesUtil {

    public static final class Checker implements Serializable {

        /* JADX INFO: renamed from: b */
        private final Set f71537b;

        /* JADX INFO: renamed from: c */
        private final Set f71538c;

        private Checker(Set set, Set set2) {
            this.f71537b = set == null ? Collections.emptySet() : set;
            this.f71538c = set2;
        }

        /* JADX INFO: renamed from: a */
        public static Checker m65596a(Set set, Set set2) {
            return new Checker(set, set2);
        }

        /* JADX INFO: renamed from: b */
        public boolean m65597b(Object obj) {
            Set set = this.f71538c;
            return !(set == null || set.contains(obj)) || this.f71537b.contains(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Checker m65593a(Set set, Set set2) {
        if (set2 == null && (set == null || set.isEmpty())) {
            return null;
        }
        return Checker.m65596a(set, set2);
    }

    /* JADX INFO: renamed from: b */
    public static Set m65594b(Set set, Set set2) {
        if (set == null) {
            return set2;
        }
        if (set2 == null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (set.contains(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m65595c(Object obj, Collection collection, Collection collection2) {
        if (collection == null && collection2 == null) {
            return false;
        }
        if (collection2 == null) {
            return collection.contains(obj);
        }
        if (collection == null) {
            return !collection2.contains(obj);
        }
        return !collection2.contains(obj) || collection.contains(obj);
    }
}
