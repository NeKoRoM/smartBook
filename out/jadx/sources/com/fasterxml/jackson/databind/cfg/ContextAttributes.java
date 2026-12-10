package com.fasterxml.jackson.databind.cfg;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ContextAttributes {

    /* JADX INFO: loaded from: classes13.dex */
    public static class Impl extends ContextAttributes implements Serializable {

        /* JADX INFO: renamed from: d */
        protected static final Impl f70324d = new Impl(Collections.emptyMap());

        /* JADX INFO: renamed from: f */
        protected static final Object f70325f = new Object();

        /* JADX INFO: renamed from: b */
        protected final Map f70326b;

        /* JADX INFO: renamed from: c */
        protected transient Map f70327c;

        protected Impl(Map map) {
            this.f70326b = map;
            this.f70327c = null;
        }

        protected Impl(Map map, Map map2) {
            this.f70326b = map;
            this.f70327c = map2;
        }

        /* JADX INFO: renamed from: b */
        public static ContextAttributes m63463b() {
            return f70324d;
        }

        @Override // com.fasterxml.jackson.databind.cfg.ContextAttributes
        /* JADX INFO: renamed from: a */
        public Object mo63461a(Object obj) {
            Object obj2;
            Map map = this.f70327c;
            if (map == null || (obj2 = map.get(obj)) == null) {
                return this.f70326b.get(obj);
            }
            if (obj2 == f70325f) {
                return null;
            }
            return obj2;
        }

        @Override // com.fasterxml.jackson.databind.cfg.ContextAttributes
        /* JADX INFO: renamed from: c */
        public ContextAttributes mo63462c(Object obj, Object obj2) {
            if (obj2 == null) {
                if (!this.f70326b.containsKey(obj)) {
                    Map map = this.f70327c;
                    if (map != null && map.containsKey(obj)) {
                        this.f70327c.remove(obj);
                    }
                    return this;
                }
                obj2 = f70325f;
            }
            Map map2 = this.f70327c;
            if (map2 == null) {
                return m63464d(obj, obj2);
            }
            map2.put(obj, obj2);
            return this;
        }

        /* JADX INFO: renamed from: d */
        protected ContextAttributes m63464d(Object obj, Object obj2) {
            HashMap map = new HashMap();
            if (obj2 == null) {
                obj2 = f70325f;
            }
            map.put(obj, obj2);
            return new Impl(this.f70326b, map);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ContextAttributes m63460b() {
        return Impl.m63463b();
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo63461a(Object obj);

    /* JADX INFO: renamed from: c */
    public abstract ContextAttributes mo63462c(Object obj, Object obj2);
}
