package com.google.i18n.phonenumbers.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public class RegexCache {

    /* JADX INFO: renamed from: a */
    private LRUCache f93229a;

    /* JADX INFO: loaded from: classes8.dex */
    private static class LRUCache<K, V> {

        /* JADX INFO: renamed from: a */
        private LinkedHashMap f93230a;

        /* JADX INFO: renamed from: b */
        private int f93231b;

        public LRUCache(int i3) {
            this.f93231b = i3;
            this.f93230a = new LinkedHashMap<K, V>(((i3 * 4) / 3) + 1, 0.75f, true) { // from class: com.google.i18n.phonenumbers.internal.RegexCache.LRUCache.1
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry entry) {
                    return size() > LRUCache.this.f93231b;
                }
            };
        }

        /* JADX INFO: renamed from: b */
        public synchronized Object m87690b(Object obj) {
            return this.f93230a.get(obj);
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m87691c(Object obj, Object obj2) {
            this.f93230a.put(obj, obj2);
        }
    }

    public RegexCache(int i3) {
        this.f93229a = new LRUCache(i3);
    }

    /* JADX INFO: renamed from: a */
    public Pattern m87688a(String str) {
        Pattern pattern = (Pattern) this.f93229a.m87690b(str);
        if (pattern != null) {
            return pattern;
        }
        Pattern patternCompile = Pattern.compile(str);
        this.f93229a.m87691c(str, patternCompile);
        return patternCompile;
    }
}
