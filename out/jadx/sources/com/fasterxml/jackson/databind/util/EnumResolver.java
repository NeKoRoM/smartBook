package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class EnumResolver implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final Class f71527b;

    /* JADX INFO: renamed from: c */
    protected final Enum[] f71528c;

    /* JADX INFO: renamed from: d */
    protected final HashMap f71529d;

    /* JADX INFO: renamed from: f */
    protected final Enum f71530f;

    /* JADX INFO: renamed from: g */
    protected final boolean f71531g;

    /* JADX INFO: renamed from: h */
    protected final boolean f71532h;

    protected EnumResolver(Class cls, Enum[] enumArr, HashMap map, Enum r4, boolean z2, boolean z3) {
        this.f71527b = cls;
        this.f71528c = enumArr;
        this.f71529d = map;
        this.f71530f = r4;
        this.f71531g = z2;
        this.f71532h = z3;
    }

    /* JADX INFO: renamed from: a */
    protected static EnumResolver m65564a(Class cls, AnnotationIntrospector annotationIntrospector, boolean z2) {
        Class clsM65567d = m65567d(cls);
        Enum[] enumArrM65568e = m65568e(cls);
        String[] strArrMo62914q = annotationIntrospector.mo62914q(clsM65567d, enumArrM65568e, new String[enumArrM65568e.length]);
        String[][] strArr = new String[strArrMo62914q.length][];
        annotationIntrospector.mo62912p(clsM65567d, enumArrM65568e, strArr);
        HashMap map = new HashMap();
        int length = enumArrM65568e.length;
        for (int i3 = 0; i3 < length; i3++) {
            Enum r7 = enumArrM65568e[i3];
            String strName = strArrMo62914q[i3];
            if (strName == null) {
                strName = r7.name();
            }
            map.put(strName, r7);
            String[] strArr2 = strArr[i3];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    if (!map.containsKey(str)) {
                        map.put(str, r7);
                    }
                }
            }
        }
        return new EnumResolver(clsM65567d, enumArrM65568e, map, m65569f(annotationIntrospector, clsM65567d), z2, false);
    }

    /* JADX INFO: renamed from: b */
    protected static EnumResolver m65565b(Class cls, AnnotatedMember annotatedMember, AnnotationIntrospector annotationIntrospector, boolean z2) {
        Class clsM65567d = m65567d(cls);
        Enum[] enumArrM65568e = m65568e(cls);
        HashMap map = new HashMap();
        int length = enumArrM65568e.length;
        while (true) {
            length--;
            if (length < 0) {
                return new EnumResolver(clsM65567d, enumArrM65568e, map, m65569f(annotationIntrospector, clsM65567d), z2, m65570i(annotatedMember.mo64414d()));
            }
            Enum r2 = enumArrM65568e[length];
            try {
                Object objMo64452o = annotatedMember.mo64452o(r2);
                if (objMo64452o != null) {
                    map.put(objMo64452o.toString(), r2);
                }
            } catch (Exception e3) {
                throw new IllegalArgumentException("Failed to access @JsonValue of Enum value " + r2 + ": " + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected static EnumResolver m65566c(Class cls, AnnotationIntrospector annotationIntrospector, boolean z2) {
        Class clsM65567d = m65567d(cls);
        Enum[] enumArrM65568e = m65568e(cls);
        HashMap map = new HashMap();
        String[][] strArr = new String[enumArrM65568e.length][];
        if (annotationIntrospector != null) {
            annotationIntrospector.mo62912p(clsM65567d, enumArrM65568e, strArr);
        }
        int length = enumArrM65568e.length;
        while (true) {
            length--;
            if (length < 0) {
                return new EnumResolver(clsM65567d, enumArrM65568e, map, m65569f(annotationIntrospector, clsM65567d), z2, false);
            }
            Enum r4 = enumArrM65568e[length];
            map.put(r4.toString(), r4);
            String[] strArr2 = strArr[length];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    if (!map.containsKey(str)) {
                        map.put(str, r4);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected static Class m65567d(Class cls) {
        return cls;
    }

    /* JADX INFO: renamed from: e */
    protected static Enum[] m65568e(Class cls) {
        Enum[] enumArr = (Enum[]) m65567d(cls).getEnumConstants();
        if (enumArr != null) {
            return enumArr;
        }
        throw new IllegalArgumentException("No enum constants for class " + cls.getName());
    }

    /* JADX INFO: renamed from: f */
    protected static Enum m65569f(AnnotationIntrospector annotationIntrospector, Class cls) {
        if (annotationIntrospector != null) {
            return annotationIntrospector.mo62903k(m65567d(cls));
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    protected static boolean m65570i(Class cls) {
        if (cls.isPrimitive()) {
            cls = ClassUtil.m65537o0(cls);
        }
        return cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class;
    }

    /* JADX INFO: renamed from: j */
    public static EnumResolver m65571j(DeserializationConfig deserializationConfig, Class cls) {
        return m65564a(cls, deserializationConfig.m63508g(), deserializationConfig.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS));
    }

    /* JADX INFO: renamed from: m */
    public static EnumResolver m65572m(DeserializationConfig deserializationConfig, Class cls, AnnotatedMember annotatedMember) {
        return m65565b(cls, annotatedMember, deserializationConfig.m63508g(), deserializationConfig.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS));
    }

    /* JADX INFO: renamed from: n */
    public static EnumResolver m65573n(DeserializationConfig deserializationConfig, Class cls) {
        return m65566c(cls, deserializationConfig.m63508g(), deserializationConfig.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS));
    }

    /* JADX INFO: renamed from: g */
    protected Enum m65574g(String str) {
        for (Map.Entry entry : this.f71529d.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                return (Enum) entry.getValue();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public CompactStringObjectMap m65575k() {
        return CompactStringObjectMap.m65559b(this.f71529d);
    }

    /* JADX INFO: renamed from: o */
    public Enum m65576o(String str) {
        Enum r2 = (Enum) this.f71529d.get(str);
        return (r2 == null && this.f71531g) ? m65574g(str) : r2;
    }

    /* JADX INFO: renamed from: p */
    public Enum m65577p() {
        return this.f71530f;
    }

    /* JADX INFO: renamed from: q */
    public Class m65578q() {
        return this.f71527b;
    }

    /* JADX INFO: renamed from: r */
    public Collection m65579r() {
        return this.f71529d.keySet();
    }

    /* JADX INFO: renamed from: s */
    public Enum[] m65580s() {
        return this.f71528c;
    }

    /* JADX INFO: renamed from: t */
    public boolean m65581t() {
        return this.f71532h;
    }
}
