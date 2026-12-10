package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class PropertyBasedCreator {

    /* JADX INFO: renamed from: a */
    protected final int f70562a;

    /* JADX INFO: renamed from: b */
    protected final ValueInstantiator f70563b;

    /* JADX INFO: renamed from: c */
    protected final HashMap f70564c;

    /* JADX INFO: renamed from: d */
    protected final SettableBeanProperty[] f70565d;

    /* JADX INFO: loaded from: classes.dex */
    static class CaseInsensitiveMap extends HashMap<String, SettableBeanProperty> {

        /* JADX INFO: renamed from: b */
        protected final Locale f70566b;

        public CaseInsensitiveMap(Locale locale) {
            this.f70566b = locale;
        }

        /* JADX INFO: renamed from: a */
        public static CaseInsensitiveMap m64005a(Locale locale) {
            return new CaseInsensitiveMap(locale);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SettableBeanProperty get(Object obj) {
            return (SettableBeanProperty) super.get(((String) obj).toLowerCase(this.f70566b));
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SettableBeanProperty put(String str, SettableBeanProperty settableBeanProperty) {
            return (SettableBeanProperty) super.put(str.toLowerCase(this.f70566b), settableBeanProperty);
        }
    }

    protected PropertyBasedCreator(DeserializationContext deserializationContext, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr, boolean z2, boolean z3) {
        this.f70563b = valueInstantiator;
        if (z2) {
            this.f70564c = CaseInsensitiveMap.m64005a(deserializationContext.mo62982m().m63523x());
        } else {
            this.f70564c = new HashMap();
        }
        int length = settableBeanPropertyArr.length;
        this.f70562a = length;
        this.f70565d = new SettableBeanProperty[length];
        if (z3) {
            DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
            for (SettableBeanProperty settableBeanProperty : settableBeanPropertyArr) {
                if (!settableBeanProperty.mo63766C()) {
                    List listM64584e = settableBeanProperty.m64584e(deserializationConfigMo62982m);
                    if (!listM64584e.isEmpty()) {
                        Iterator it = listM64584e.iterator();
                        while (it.hasNext()) {
                            this.f70564c.put(((PropertyName) it.next()).m63331c(), settableBeanProperty);
                        }
                    }
                }
            }
        }
        for (int i3 = 0; i3 < length; i3++) {
            SettableBeanProperty settableBeanProperty2 = settableBeanPropertyArr[i3];
            this.f70565d[i3] = settableBeanProperty2;
            if (!settableBeanProperty2.mo63766C()) {
                this.f70564c.put(settableBeanProperty2.getName(), settableBeanProperty2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static PropertyBasedCreator m64000b(DeserializationContext deserializationContext, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr, BeanPropertyMap beanPropertyMap) {
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[length];
        for (int i3 = 0; i3 < length; i3++) {
            SettableBeanProperty settableBeanPropertyMo63773O = settableBeanPropertyArr[i3];
            if (!settableBeanPropertyMo63773O.mo63855z() && !settableBeanPropertyMo63773O.mo63767D()) {
                settableBeanPropertyMo63773O = settableBeanPropertyMo63773O.mo63773O(deserializationContext.m63029J(settableBeanPropertyMo63773O.getType(), settableBeanPropertyMo63773O));
            }
            settableBeanPropertyArr2[i3] = settableBeanPropertyMo63773O;
        }
        return new PropertyBasedCreator(deserializationContext, valueInstantiator, settableBeanPropertyArr2, beanPropertyMap.m63921w(), true);
    }

    /* JADX INFO: renamed from: c */
    public static PropertyBasedCreator m64001c(DeserializationContext deserializationContext, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr, boolean z2) {
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[length];
        for (int i3 = 0; i3 < length; i3++) {
            SettableBeanProperty settableBeanPropertyMo63773O = settableBeanPropertyArr[i3];
            if (!settableBeanPropertyMo63773O.mo63855z()) {
                settableBeanPropertyMo63773O = settableBeanPropertyMo63773O.mo63773O(deserializationContext.m63029J(settableBeanPropertyMo63773O.getType(), settableBeanPropertyMo63773O));
            }
            settableBeanPropertyArr2[i3] = settableBeanPropertyMo63773O;
        }
        return new PropertyBasedCreator(deserializationContext, valueInstantiator, settableBeanPropertyArr2, z2, false);
    }

    /* JADX INFO: renamed from: a */
    public Object m64002a(DeserializationContext deserializationContext, PropertyValueBuffer propertyValueBuffer) {
        Object objMo63890v = this.f70563b.mo63890v(deserializationContext, this.f70565d, propertyValueBuffer);
        if (objMo63890v != null) {
            objMo63890v = propertyValueBuffer.m64017i(deserializationContext, objMo63890v);
            for (PropertyValue propertyValueM64014f = propertyValueBuffer.m64014f(); propertyValueM64014f != null; propertyValueM64014f = propertyValueM64014f.f70567a) {
                propertyValueM64014f.mo64008a(objMo63890v);
            }
        }
        return objMo63890v;
    }

    /* JADX INFO: renamed from: d */
    public SettableBeanProperty m64003d(String str) {
        return (SettableBeanProperty) this.f70564c.get(str);
    }

    /* JADX INFO: renamed from: e */
    public PropertyValueBuffer m64004e(JsonParser jsonParser, DeserializationContext deserializationContext, ObjectIdReader objectIdReader) {
        return new PropertyValueBuffer(jsonParser, deserializationContext, this.f70562a, objectIdReader);
    }
}
