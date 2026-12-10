package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InjectableValues {

    public static class Std extends InjectableValues implements Serializable {

        /* JADX INFO: renamed from: b */
        protected final Map f70045b;

        @Override // com.fasterxml.jackson.databind.InjectableValues
        /* JADX INFO: renamed from: a */
        public Object mo63095a(Object obj, DeserializationContext deserializationContext, BeanProperty beanProperty, Object obj2) {
            if (!(obj instanceof String)) {
                deserializationContext.m62988s(ClassUtil.m65524i(obj), String.format("Unrecognized inject value id type (%s), expecting String", ClassUtil.m65522h(obj)));
            }
            String str = (String) obj;
            Object obj3 = this.f70045b.get(str);
            if (obj3 != null || this.f70045b.containsKey(str)) {
                return obj3;
            }
            throw new IllegalArgumentException("No injectable id with value '" + str + "' found (for property '" + beanProperty.getName() + "')");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo63095a(Object obj, DeserializationContext deserializationContext, BeanProperty beanProperty, Object obj2);
}
