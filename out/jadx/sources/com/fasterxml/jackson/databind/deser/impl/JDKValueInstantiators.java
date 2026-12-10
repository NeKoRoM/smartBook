package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public abstract class JDKValueInstantiators {

    /* JADX INFO: loaded from: classes5.dex */
    private static class ArrayListInstantiator extends ValueInstantiator.Base implements Serializable {

        /* JADX INFO: renamed from: c */
        public static final ArrayListInstantiator f70532c = new ArrayListInstantiator();

        public ArrayListInstantiator() {
            super(ArrayList.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: k */
        public boolean mo63880k() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: n */
        public boolean mo63882n() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: z */
        public Object mo63894z(DeserializationContext deserializationContext) {
            return new ArrayList();
        }
    }

    private static class ConstantValueInstantiator extends ValueInstantiator.Base implements Serializable {

        /* JADX INFO: renamed from: c */
        protected final Object f70533c;

        public ConstantValueInstantiator(Object obj) {
            super(obj.getClass());
            this.f70533c = obj;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: k */
        public boolean mo63880k() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: n */
        public boolean mo63882n() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: z */
        public Object mo63894z(DeserializationContext deserializationContext) {
            return this.f70533c;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class HashMapInstantiator extends ValueInstantiator.Base implements Serializable {

        /* JADX INFO: renamed from: c */
        public static final HashMapInstantiator f70534c = new HashMapInstantiator();

        public HashMapInstantiator() {
            super(HashMap.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: k */
        public boolean mo63880k() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: n */
        public boolean mo63882n() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: z */
        public Object mo63894z(DeserializationContext deserializationContext) {
            return new HashMap();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class LinkedHashMapInstantiator extends ValueInstantiator.Base implements Serializable {

        /* JADX INFO: renamed from: c */
        public static final LinkedHashMapInstantiator f70535c = new LinkedHashMapInstantiator();

        public LinkedHashMapInstantiator() {
            super(LinkedHashMap.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: k */
        public boolean mo63880k() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: n */
        public boolean mo63882n() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
        /* JADX INFO: renamed from: z */
        public Object mo63894z(DeserializationContext deserializationContext) {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: renamed from: a */
    public static ValueInstantiator m63973a(DeserializationConfig deserializationConfig, Class cls) {
        if (cls == JsonLocation.class) {
            return new JsonLocationInstantiator();
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (cls == ArrayList.class) {
                return ArrayListInstantiator.f70532c;
            }
            Set set = Collections.EMPTY_SET;
            if (set.getClass() == cls) {
                return new ConstantValueInstantiator(set);
            }
            List list = Collections.EMPTY_LIST;
            if (list.getClass() == cls) {
                return new ConstantValueInstantiator(list);
            }
            return null;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (cls == LinkedHashMap.class) {
            return LinkedHashMapInstantiator.f70535c;
        }
        if (cls == HashMap.class) {
            return HashMapInstantiator.f70534c;
        }
        Map map = Collections.EMPTY_MAP;
        if (map.getClass() == cls) {
            return new ConstantValueInstantiator(map);
        }
        return null;
    }
}
