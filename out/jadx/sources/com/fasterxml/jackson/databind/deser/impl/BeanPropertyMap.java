package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class BeanPropertyMap implements Iterable<SettableBeanProperty>, Serializable {

    /* JADX INFO: renamed from: b */
    protected final boolean f70488b;

    /* JADX INFO: renamed from: c */
    private int f70489c;

    /* JADX INFO: renamed from: d */
    private int f70490d;

    /* JADX INFO: renamed from: f */
    private int f70491f;

    /* JADX INFO: renamed from: g */
    private Object[] f70492g;

    /* JADX INFO: renamed from: h */
    private final SettableBeanProperty[] f70493h;

    /* JADX INFO: renamed from: i */
    private final Map f70494i;

    /* JADX INFO: renamed from: j */
    private final Map f70495j;

    /* JADX INFO: renamed from: k */
    private final Locale f70496k;

    private BeanPropertyMap(BeanPropertyMap beanPropertyMap, SettableBeanProperty settableBeanProperty, int i3, int i4) {
        this.f70488b = beanPropertyMap.f70488b;
        this.f70496k = beanPropertyMap.f70496k;
        this.f70489c = beanPropertyMap.f70489c;
        this.f70490d = beanPropertyMap.f70490d;
        this.f70491f = beanPropertyMap.f70491f;
        this.f70494i = beanPropertyMap.f70494i;
        this.f70495j = beanPropertyMap.f70495j;
        Object[] objArr = beanPropertyMap.f70492g;
        this.f70492g = Arrays.copyOf(objArr, objArr.length);
        SettableBeanProperty[] settableBeanPropertyArr = beanPropertyMap.f70493h;
        SettableBeanProperty[] settableBeanPropertyArr2 = (SettableBeanProperty[]) Arrays.copyOf(settableBeanPropertyArr, settableBeanPropertyArr.length);
        this.f70493h = settableBeanPropertyArr2;
        this.f70492g[i3] = settableBeanProperty;
        settableBeanPropertyArr2[i4] = settableBeanProperty;
    }

    private BeanPropertyMap(BeanPropertyMap beanPropertyMap, SettableBeanProperty settableBeanProperty, String str, int i3) {
        this.f70488b = beanPropertyMap.f70488b;
        this.f70496k = beanPropertyMap.f70496k;
        this.f70489c = beanPropertyMap.f70489c;
        this.f70490d = beanPropertyMap.f70490d;
        this.f70491f = beanPropertyMap.f70491f;
        this.f70494i = beanPropertyMap.f70494i;
        this.f70495j = beanPropertyMap.f70495j;
        Object[] objArr = beanPropertyMap.f70492g;
        this.f70492g = Arrays.copyOf(objArr, objArr.length);
        SettableBeanProperty[] settableBeanPropertyArr = beanPropertyMap.f70493h;
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = (SettableBeanProperty[]) Arrays.copyOf(settableBeanPropertyArr, length + 1);
        this.f70493h = settableBeanPropertyArr2;
        settableBeanPropertyArr2[length] = settableBeanProperty;
        int i4 = this.f70489c + 1;
        int i5 = i3 << 1;
        Object[] objArr2 = this.f70492g;
        if (objArr2[i5] != null) {
            i5 = ((i3 >> 1) + i4) << 1;
            if (objArr2[i5] != null) {
                int i6 = this.f70491f;
                i5 = ((i4 + (i4 >> 1)) << 1) + i6;
                this.f70491f = i6 + 2;
                if (i5 >= objArr2.length) {
                    this.f70492g = Arrays.copyOf(objArr2, objArr2.length + 4);
                }
            }
        }
        Object[] objArr3 = this.f70492g;
        objArr3[i5] = str;
        objArr3[i5 + 1] = settableBeanProperty;
    }

    protected BeanPropertyMap(BeanPropertyMap beanPropertyMap, boolean z2) {
        this.f70488b = z2;
        this.f70496k = beanPropertyMap.f70496k;
        this.f70494i = beanPropertyMap.f70494i;
        this.f70495j = beanPropertyMap.f70495j;
        SettableBeanProperty[] settableBeanPropertyArr = beanPropertyMap.f70493h;
        SettableBeanProperty[] settableBeanPropertyArr2 = (SettableBeanProperty[]) Arrays.copyOf(settableBeanPropertyArr, settableBeanPropertyArr.length);
        this.f70493h = settableBeanPropertyArr2;
        m63920v(Arrays.asList(settableBeanPropertyArr2));
    }

    public BeanPropertyMap(boolean z2, Collection collection, Map map, Locale locale) {
        this.f70488b = z2;
        this.f70493h = (SettableBeanProperty[]) collection.toArray(new SettableBeanProperty[collection.size()]);
        this.f70494i = map;
        this.f70496k = locale;
        this.f70495j = m63903a(map, z2, locale);
        m63920v(collection);
    }

    /* JADX INFO: renamed from: a */
    private Map m63903a(Map map, boolean z2, Locale locale) {
        if (map == null || map.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String lowerCase = (String) entry.getKey();
            if (z2) {
                lowerCase = lowerCase.toLowerCase(locale);
            }
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                String strM63331c = ((PropertyName) it.next()).m63331c();
                if (z2) {
                    strM63331c = strM63331c.toLowerCase(locale);
                }
                map2.put(strM63331c, lowerCase);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: b */
    private final SettableBeanProperty m63904b(String str, int i3, Object obj) {
        if (obj == null) {
            return m63907f((String) this.f70495j.get(str));
        }
        int i4 = this.f70489c + 1;
        int i5 = ((i3 >> 1) + i4) << 1;
        Object obj2 = this.f70492g[i5];
        if (str.equals(obj2)) {
            return (SettableBeanProperty) this.f70492g[i5 + 1];
        }
        if (obj2 != null) {
            int i6 = (i4 + (i4 >> 1)) << 1;
            int i7 = this.f70491f + i6;
            while (i6 < i7) {
                Object obj3 = this.f70492g[i6];
                if (obj3 == str || str.equals(obj3)) {
                    return (SettableBeanProperty) this.f70492g[i6 + 1];
                }
                i6 += 2;
            }
        }
        return m63907f((String) this.f70495j.get(str));
    }

    /* JADX INFO: renamed from: d */
    private SettableBeanProperty m63905d(String str, int i3, Object obj) {
        int i4 = this.f70489c + 1;
        int i5 = ((i3 >> 1) + i4) << 1;
        Object obj2 = this.f70492g[i5];
        if (str.equals(obj2)) {
            return (SettableBeanProperty) this.f70492g[i5 + 1];
        }
        if (obj2 == null) {
            return null;
        }
        int i6 = (i4 + (i4 >> 1)) << 1;
        int i7 = this.f70491f + i6;
        while (i6 < i7) {
            Object obj3 = this.f70492g[i6];
            if (obj3 == str || str.equals(obj3)) {
                return (SettableBeanProperty) this.f70492g[i6 + 1];
            }
            i6 += 2;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private final int m63906e(SettableBeanProperty settableBeanProperty) {
        int length = this.f70493h.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.f70493h[i3] == settableBeanProperty) {
                return i3;
            }
        }
        throw new IllegalStateException("Illegal state: property '" + settableBeanProperty.getName() + "' missing from _propsInOrder");
    }

    /* JADX INFO: renamed from: f */
    private SettableBeanProperty m63907f(String str) {
        if (str == null) {
            return null;
        }
        int iM63908g = m63908g(str);
        int i3 = iM63908g << 1;
        Object obj = this.f70492g[i3];
        if (str.equals(obj)) {
            return (SettableBeanProperty) this.f70492g[i3 + 1];
        }
        if (obj == null) {
            return null;
        }
        return m63905d(str, iM63908g, obj);
    }

    /* JADX INFO: renamed from: g */
    private final int m63908g(String str) {
        return str.hashCode() & this.f70489c;
    }

    /* JADX INFO: renamed from: j */
    private List m63909j() {
        ArrayList arrayList = new ArrayList(this.f70490d);
        int length = this.f70492g.length;
        for (int i3 = 1; i3 < length; i3 += 2) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty) this.f70492g[i3];
            if (settableBeanProperty != null) {
                arrayList.add(settableBeanProperty);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static BeanPropertyMap m63910n(MapperConfig mapperConfig, Collection collection, Map map, boolean z2) {
        return new BeanPropertyMap(z2, collection, map, mapperConfig.m63523x());
    }

    /* JADX INFO: renamed from: p */
    private static final int m63911p(int i3) {
        if (i3 <= 5) {
            return 8;
        }
        if (i3 <= 12) {
            return 16;
        }
        int i4 = 32;
        while (i4 < i3 + (i3 >> 2)) {
            i4 += i4;
        }
        return i4;
    }

    /* JADX INFO: renamed from: A */
    public BeanPropertyMap m63912A(boolean z2) {
        return this.f70488b == z2 ? this : new BeanPropertyMap(this, z2);
    }

    /* JADX INFO: renamed from: B */
    public BeanPropertyMap m63913B(SettableBeanProperty settableBeanProperty) {
        String strM63919u = m63919u(settableBeanProperty);
        int length = this.f70492g.length;
        for (int i3 = 1; i3 < length; i3 += 2) {
            SettableBeanProperty settableBeanProperty2 = (SettableBeanProperty) this.f70492g[i3];
            if (settableBeanProperty2 != null && settableBeanProperty2.getName().equals(strM63919u)) {
                return new BeanPropertyMap(this, settableBeanProperty, i3, m63906e(settableBeanProperty2));
            }
        }
        return new BeanPropertyMap(this, settableBeanProperty, strM63919u, m63908g(strM63919u));
    }

    /* JADX INFO: renamed from: C */
    public BeanPropertyMap m63914C(Collection collection, Collection collection2) {
        if ((collection == null || collection.isEmpty()) && collection2 == null) {
            return this;
        }
        int length = this.f70493h.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            SettableBeanProperty settableBeanProperty = this.f70493h[i3];
            if (settableBeanProperty != null && !IgnorePropertiesUtil.m65595c(settableBeanProperty.getName(), collection, collection2)) {
                arrayList.add(settableBeanProperty);
            }
        }
        return new BeanPropertyMap(this.f70488b, arrayList, this.f70494i, this.f70496k);
    }

    @Override // java.lang.Iterable
    public Iterator<SettableBeanProperty> iterator() {
        return m63909j().iterator();
    }

    /* JADX INFO: renamed from: k */
    protected SettableBeanProperty m63915k(SettableBeanProperty settableBeanProperty, NameTransformer nameTransformer) {
        JsonDeserializer jsonDeserializerUnwrappingDeserializer;
        if (settableBeanProperty == null) {
            return settableBeanProperty;
        }
        SettableBeanProperty settableBeanPropertyM63842N = settableBeanProperty.m63842N(nameTransformer.mo65605c(settableBeanProperty.getName()));
        JsonDeserializer jsonDeserializerMo63853x = settableBeanPropertyM63842N.mo63853x();
        return (jsonDeserializerMo63853x == null || (jsonDeserializerUnwrappingDeserializer = jsonDeserializerMo63853x.unwrappingDeserializer(nameTransformer)) == jsonDeserializerMo63853x) ? settableBeanPropertyM63842N : settableBeanPropertyM63842N.mo63773O(jsonDeserializerUnwrappingDeserializer);
    }

    /* JADX INFO: renamed from: m */
    public BeanPropertyMap m63916m() {
        int length = this.f70492g.length;
        int i3 = 0;
        for (int i4 = 1; i4 < length; i4 += 2) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty) this.f70492g[i4];
            if (settableBeanProperty != null) {
                settableBeanProperty.mo63846k(i3);
                i3++;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public SettableBeanProperty m63917o(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot pass null property name");
        }
        if (this.f70488b) {
            str = str.toLowerCase(this.f70496k);
        }
        int iHashCode = str.hashCode() & this.f70489c;
        int i3 = iHashCode << 1;
        Object obj = this.f70492g[i3];
        return (obj == str || str.equals(obj)) ? (SettableBeanProperty) this.f70492g[i3 + 1] : m63904b(str, iHashCode, obj);
    }

    /* JADX INFO: renamed from: s */
    public SettableBeanProperty[] m63918s() {
        return this.f70493h;
    }

    public int size() {
        return this.f70490d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Properties=[");
        int i3 = 0;
        for (SettableBeanProperty settableBeanProperty : this) {
            int i4 = i3 + 1;
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(settableBeanProperty.getName());
            sb.append('(');
            sb.append(settableBeanProperty.getType());
            sb.append(')');
            i3 = i4;
        }
        sb.append(']');
        if (!this.f70494i.isEmpty()) {
            sb.append("(aliases: ");
            sb.append(this.f70494i);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    protected final String m63919u(SettableBeanProperty settableBeanProperty) {
        boolean z2 = this.f70488b;
        String name = settableBeanProperty.getName();
        return z2 ? name.toLowerCase(this.f70496k) : name;
    }

    /* JADX INFO: renamed from: v */
    protected void m63920v(Collection collection) {
        int size = collection.size();
        this.f70490d = size;
        int iM63911p = m63911p(size);
        this.f70489c = iM63911p - 1;
        int i3 = (iM63911p >> 1) + iM63911p;
        Object[] objArrCopyOf = new Object[i3 * 2];
        Iterator it = collection.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty) it.next();
            if (settableBeanProperty != null) {
                String strM63919u = m63919u(settableBeanProperty);
                int iM63908g = m63908g(strM63919u);
                int i5 = iM63908g << 1;
                if (objArrCopyOf[i5] != null) {
                    i5 = ((iM63908g >> 1) + iM63911p) << 1;
                    if (objArrCopyOf[i5] != null) {
                        i5 = (i3 << 1) + i4;
                        i4 += 2;
                        if (i5 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i5] = strM63919u;
                objArrCopyOf[i5 + 1] = settableBeanProperty;
            }
        }
        this.f70492g = objArrCopyOf;
        this.f70491f = i4;
    }

    /* JADX INFO: renamed from: w */
    public boolean m63921w() {
        return this.f70488b;
    }

    /* JADX INFO: renamed from: x */
    public void m63922x(SettableBeanProperty settableBeanProperty) {
        ArrayList arrayList = new ArrayList(this.f70490d);
        String strM63919u = m63919u(settableBeanProperty);
        int length = this.f70492g.length;
        boolean zEquals = false;
        for (int i3 = 1; i3 < length; i3 += 2) {
            Object[] objArr = this.f70492g;
            SettableBeanProperty settableBeanProperty2 = (SettableBeanProperty) objArr[i3];
            if (settableBeanProperty2 != null) {
                if (zEquals || !(zEquals = strM63919u.equals(objArr[i3 - 1]))) {
                    arrayList.add(settableBeanProperty2);
                } else {
                    this.f70493h[m63906e(settableBeanProperty2)] = null;
                }
            }
        }
        if (zEquals) {
            m63920v(arrayList);
            return;
        }
        throw new NoSuchElementException("No entry '" + settableBeanProperty.getName() + "' found, can't remove");
    }

    /* JADX INFO: renamed from: y */
    public BeanPropertyMap m63923y(NameTransformer nameTransformer) {
        if (nameTransformer == null || nameTransformer == NameTransformer.f71550b) {
            return this;
        }
        int length = this.f70493h.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            SettableBeanProperty settableBeanProperty = this.f70493h[i3];
            if (settableBeanProperty == null) {
                arrayList.add(settableBeanProperty);
            } else {
                arrayList.add(m63915k(settableBeanProperty, nameTransformer));
            }
        }
        return new BeanPropertyMap(this.f70488b, arrayList, this.f70494i, this.f70496k);
    }

    /* JADX INFO: renamed from: z */
    public void m63924z(SettableBeanProperty settableBeanProperty, SettableBeanProperty settableBeanProperty2) {
        int length = this.f70492g.length;
        for (int i3 = 1; i3 < length; i3 += 2) {
            Object[] objArr = this.f70492g;
            if (objArr[i3] == settableBeanProperty) {
                objArr[i3] = settableBeanProperty2;
                this.f70493h[m63906e(settableBeanProperty)] = settableBeanProperty2;
                return;
            }
        }
        throw new NoSuchElementException("No entry '" + settableBeanProperty.getName() + "' found, can't replace");
    }
}
