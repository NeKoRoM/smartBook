package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;

/* JADX INFO: loaded from: classes11.dex */
public abstract class FilterProvider {
    /* JADX INFO: renamed from: a */
    public abstract BeanPropertyFilter mo65052a(Object obj);

    /* JADX INFO: renamed from: b */
    public PropertyFilter mo65053b(Object obj, Object obj2) {
        BeanPropertyFilter beanPropertyFilterMo65052a = mo65052a(obj);
        if (beanPropertyFilterMo65052a == null) {
            return null;
        }
        return SimpleBeanPropertyFilter.m65136c(beanPropertyFilterMo65052a);
    }
}
