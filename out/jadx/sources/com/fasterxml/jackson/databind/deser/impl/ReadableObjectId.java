package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public class ReadableObjectId {

    /* JADX INFO: renamed from: a */
    protected Object f70582a;

    /* JADX INFO: renamed from: b */
    protected final ObjectIdGenerator.IdKey f70583b;

    /* JADX INFO: renamed from: c */
    protected LinkedList f70584c;

    /* JADX INFO: renamed from: d */
    protected ObjectIdResolver f70585d;

    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class Referring {

        /* JADX INFO: renamed from: a */
        private final UnresolvedForwardReference f70586a;

        /* JADX INFO: renamed from: b */
        private final Class f70587b;

        public Referring(UnresolvedForwardReference unresolvedForwardReference, JavaType javaType) {
            this.f70586a = unresolvedForwardReference;
            this.f70587b = javaType.m63133s();
        }

        public Referring(UnresolvedForwardReference unresolvedForwardReference, Class cls) {
            this.f70586a = unresolvedForwardReference;
            this.f70587b = cls;
        }

        /* JADX INFO: renamed from: a */
        public Class m64028a() {
            return this.f70587b;
        }

        /* JADX INFO: renamed from: b */
        public JsonLocation m64029b() {
            return this.f70586a.mo61867a();
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo63655c(Object obj, Object obj2);

        /* JADX INFO: renamed from: d */
        public boolean m64030d(Object obj) {
            return obj.equals(this.f70586a.m63861y());
        }
    }

    public ReadableObjectId(ObjectIdGenerator.IdKey idKey) {
        this.f70583b = idKey;
    }

    /* JADX INFO: renamed from: a */
    public void m64020a(Referring referring) {
        if (this.f70584c == null) {
            this.f70584c = new LinkedList();
        }
        this.f70584c.add(referring);
    }

    /* JADX INFO: renamed from: b */
    public void m64021b(Object obj) {
        this.f70585d.mo61835a(this.f70583b, obj);
        this.f70582a = obj;
        Object obj2 = this.f70583b.f69339d;
        LinkedList linkedList = this.f70584c;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            this.f70584c = null;
            while (it.hasNext()) {
                ((Referring) it.next()).mo63655c(obj2, obj);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public ObjectIdGenerator.IdKey m64022c() {
        return this.f70583b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m64023d() {
        LinkedList linkedList = this.f70584c;
        return (linkedList == null || linkedList.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public Iterator m64024e() {
        LinkedList linkedList = this.f70584c;
        return linkedList == null ? Collections.emptyList().iterator() : linkedList.iterator();
    }

    /* JADX INFO: renamed from: f */
    public Object m64025f() {
        Object objMo61836b = this.f70585d.mo61836b(this.f70583b);
        this.f70582a = objMo61836b;
        return objMo61836b;
    }

    /* JADX INFO: renamed from: g */
    public void m64026g(ObjectIdResolver objectIdResolver) {
        this.f70585d = objectIdResolver;
    }

    /* JADX INFO: renamed from: h */
    public boolean m64027h(DeserializationContext deserializationContext) {
        return false;
    }

    public String toString() {
        return String.valueOf(this.f70583b);
    }
}
