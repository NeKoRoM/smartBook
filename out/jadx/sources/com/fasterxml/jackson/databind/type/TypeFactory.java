package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.LRUMap;
import com.fasterxml.jackson.databind.util.LookupCache;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class TypeFactory implements Serializable {

    /* JADX INFO: renamed from: A */
    protected static final SimpleType f71463A;

    /* JADX INFO: renamed from: g */
    private static final JavaType[] f71464g = new JavaType[0];

    /* JADX INFO: renamed from: h */
    protected static final TypeFactory f71465h = new TypeFactory();

    /* JADX INFO: renamed from: i */
    protected static final TypeBindings f71466i = TypeBindings.m65397j();

    /* JADX INFO: renamed from: j */
    private static final Class f71467j = String.class;

    /* JADX INFO: renamed from: k */
    private static final Class f71468k = Object.class;

    /* JADX INFO: renamed from: l */
    private static final Class f71469l = Comparable.class;

    /* JADX INFO: renamed from: m */
    private static final Class f71470m = Class.class;

    /* JADX INFO: renamed from: n */
    private static final Class f71471n = Enum.class;

    /* JADX INFO: renamed from: o */
    private static final Class f71472o = JsonNode.class;

    /* JADX INFO: renamed from: p */
    private static final Class f71473p;

    /* JADX INFO: renamed from: q */
    private static final Class f71474q;

    /* JADX INFO: renamed from: r */
    private static final Class f71475r;

    /* JADX INFO: renamed from: s */
    protected static final SimpleType f71476s;

    /* JADX INFO: renamed from: t */
    protected static final SimpleType f71477t;

    /* JADX INFO: renamed from: u */
    protected static final SimpleType f71478u;

    /* JADX INFO: renamed from: v */
    protected static final SimpleType f71479v;

    /* JADX INFO: renamed from: w */
    protected static final SimpleType f71480w;

    /* JADX INFO: renamed from: x */
    protected static final SimpleType f71481x;

    /* JADX INFO: renamed from: y */
    protected static final SimpleType f71482y;

    /* JADX INFO: renamed from: z */
    protected static final SimpleType f71483z;

    /* JADX INFO: renamed from: b */
    protected final LookupCache f71484b;

    /* JADX INFO: renamed from: c */
    protected final TypeModifier[] f71485c;

    /* JADX INFO: renamed from: d */
    protected final TypeParser f71486d;

    /* JADX INFO: renamed from: f */
    protected final ClassLoader f71487f;

    static {
        Class cls = Boolean.TYPE;
        f71473p = cls;
        Class cls2 = Integer.TYPE;
        f71474q = cls2;
        Class cls3 = Long.TYPE;
        f71475r = cls3;
        f71476s = new SimpleType(cls);
        f71477t = new SimpleType(cls2);
        f71478u = new SimpleType(cls3);
        f71479v = new SimpleType(String.class);
        f71480w = new SimpleType(Object.class);
        f71481x = new SimpleType(Comparable.class);
        f71482y = new SimpleType(Enum.class);
        f71483z = new SimpleType(Class.class);
        f71463A = new SimpleType(JsonNode.class);
    }

    private TypeFactory() {
        this(null);
    }

    protected TypeFactory(LookupCache lookupCache) {
        this.f71484b = lookupCache == null ? new LRUMap(16, 200) : lookupCache;
        this.f71486d = new TypeParser(this);
        this.f71485c = null;
        this.f71487f = null;
    }

    /* JADX INFO: renamed from: L */
    public static TypeFactory m65409L() {
        return f71465h;
    }

    /* JADX INFO: renamed from: R */
    public static JavaType m65410R() {
        return m65409L().m65448w();
    }

    /* JADX INFO: renamed from: b */
    private TypeBindings m65411b(JavaType javaType, int i3, Class cls, boolean z2) {
        PlaceholderForType[] placeholderForTypeArr = new PlaceholderForType[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            placeholderForTypeArr[i4] = new PlaceholderForType(i4);
        }
        JavaType javaTypeMo63125j = m65439j(null, cls, TypeBindings.m65393e(cls, placeholderForTypeArr)).mo63125j(javaType.m63133s());
        if (javaTypeMo63125j == null) {
            throw new IllegalArgumentException(String.format("Internal error: unable to locate supertype (%s) from resolved subtype %s", javaType.m63133s().getName(), cls.getName()));
        }
        String strM65415v = m65415v(javaType, javaTypeMo63125j);
        if (strM65415v == null || z2) {
            JavaType[] javaTypeArr = new JavaType[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                JavaType javaTypeM65373e0 = placeholderForTypeArr[i5].m65373e0();
                if (javaTypeM65373e0 == null) {
                    javaTypeM65373e0 = m65410R();
                }
                javaTypeArr[i5] = javaTypeM65373e0;
            }
            return TypeBindings.m65393e(cls, javaTypeArr);
        }
        throw new IllegalArgumentException("Failed to specialize base type " + javaType.mo62773d() + " as " + cls.getName() + ", problem: " + strM65415v);
    }

    /* JADX INFO: renamed from: c */
    private JavaType m65412c(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType javaTypeM65448w;
        List listM65401n = typeBindings.m65401n();
        if (listM65401n.isEmpty()) {
            javaTypeM65448w = m65448w();
        } else {
            if (listM65401n.size() != 1) {
                throw new IllegalArgumentException("Strange Collection type " + cls.getName() + ": cannot determine type parameters");
            }
            javaTypeM65448w = (JavaType) listM65401n.get(0);
        }
        return CollectionType.m65351j0(cls, typeBindings, javaType, javaTypeArr, javaTypeM65448w);
    }

    /* JADX INFO: renamed from: q */
    private JavaType m65413q(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType javaTypeM65448w;
        JavaType javaType2;
        JavaType javaType3;
        if (cls != Properties.class) {
            List listM65401n = typeBindings.m65401n();
            int size = listM65401n.size();
            if (size == 0) {
                javaTypeM65448w = m65448w();
            } else {
                if (size != 2) {
                    throw new IllegalArgumentException(String.format("Strange Map type %s with %d type parameter%s (%s), can not resolve", ClassUtil.m65505X(cls), Integer.valueOf(size), size == 1 ? "" : "s", typeBindings));
                }
                javaType2 = (JavaType) listM65401n.get(0);
                javaType3 = (JavaType) listM65401n.get(1);
            }
            return MapType.m65364l0(cls, typeBindings, javaType, javaTypeArr, javaType2, javaType3);
        }
        javaTypeM65448w = f71479v;
        javaType2 = javaTypeM65448w;
        javaType3 = javaType2;
        return MapType.m65364l0(cls, typeBindings, javaType, javaTypeArr, javaType2, javaType3);
    }

    /* JADX INFO: renamed from: s */
    private JavaType m65414s(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType javaTypeM65448w;
        List listM65401n = typeBindings.m65401n();
        if (listM65401n.isEmpty()) {
            javaTypeM65448w = m65448w();
        } else {
            if (listM65401n.size() != 1) {
                throw new IllegalArgumentException("Strange Reference type " + cls.getName() + ": cannot determine type parameters");
            }
            javaTypeM65448w = (JavaType) listM65401n.get(0);
        }
        return ReferenceType.m65375j0(cls, typeBindings, javaType, javaTypeArr, javaTypeM65448w);
    }

    /* JADX INFO: renamed from: v */
    private String m65415v(JavaType javaType, JavaType javaType2) {
        List listM65401n = javaType.mo63126k().m65401n();
        List listM65401n2 = javaType2.mo63126k().m65401n();
        int size = listM65401n2.size();
        int size2 = listM65401n.size();
        int i3 = 0;
        while (i3 < size2) {
            JavaType javaType3 = (JavaType) listM65401n.get(i3);
            JavaType javaTypeM65410R = i3 < size ? (JavaType) listM65401n2.get(i3) : m65410R();
            if (!m65416x(javaType3, javaTypeM65410R) && !javaType3.m63096A(Object.class) && ((i3 != 0 || !javaType.mo63107L() || !javaTypeM65410R.m63096A(Object.class)) && (!javaType3.m63105J() || !javaType3.m63112Q(javaTypeM65410R.m63133s())))) {
                return String.format("Type parameter #%d/%d differs; can not specialize %s with %s", Integer.valueOf(i3 + 1), Integer.valueOf(size2), javaType3.mo62773d(), javaTypeM65410R.mo62773d());
            }
            i3++;
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    private boolean m65416x(JavaType javaType, JavaType javaType2) {
        if (javaType2 instanceof PlaceholderForType) {
            ((PlaceholderForType) javaType2).m65374f0(javaType);
            return true;
        }
        if (javaType.m63133s() != javaType2.m63133s()) {
            return false;
        }
        List listM65401n = javaType.mo63126k().m65401n();
        List listM65401n2 = javaType2.mo63126k().m65401n();
        int size = listM65401n.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!m65416x((JavaType) listM65401n.get(i3), (JavaType) listM65401n2.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: A */
    public CollectionType m65417A(Class cls, JavaType javaType) {
        TypeBindings typeBindingsM65395g = TypeBindings.m65395g(cls, javaType);
        CollectionType collectionType = (CollectionType) m65439j(null, cls, typeBindingsM65395g);
        if (typeBindingsM65395g.m65403p() && javaType != null) {
            JavaType javaTypeMo63127m = collectionType.mo63125j(Collection.class).mo63127m();
            if (!javaTypeMo63127m.equals(javaType)) {
                throw new IllegalArgumentException(String.format("Non-generic Collection class %s did not resolve to something with element type %s but %s ", ClassUtil.m65505X(cls), javaType, javaTypeMo63127m));
            }
        }
        return collectionType;
    }

    /* JADX INFO: renamed from: B */
    public CollectionType m65418B(Class cls, Class cls2) {
        return m65417A(cls, m65439j(null, cls2, f71466i));
    }

    /* JADX INFO: renamed from: C */
    public JavaType m65419C(String str) {
        return this.f71486d.m65454c(str);
    }

    /* JADX INFO: renamed from: D */
    public JavaType m65420D(JavaType javaType, Class cls) {
        Class clsM63133s = javaType.m63133s();
        if (clsM63133s == cls) {
            return javaType;
        }
        JavaType javaTypeMo63125j = javaType.mo63125j(cls);
        if (javaTypeMo63125j != null) {
            return javaTypeMo63125j;
        }
        if (cls.isAssignableFrom(clsM63133s)) {
            throw new IllegalArgumentException(String.format("Internal error: class %s not included as super-type for %s", cls.getName(), javaType));
        }
        throw new IllegalArgumentException(String.format("Class %s not a super-type of %s", cls.getName(), javaType));
    }

    /* JADX INFO: renamed from: E */
    public MapType m65421E(Class cls, JavaType javaType, JavaType javaType2) {
        TypeBindings typeBindingsM65396i = TypeBindings.m65396i(cls, new JavaType[]{javaType, javaType2});
        MapType mapType = (MapType) m65439j(null, cls, typeBindingsM65396i);
        if (typeBindingsM65396i.m65403p()) {
            JavaType javaTypeMo63125j = mapType.mo63125j(Map.class);
            JavaType javaTypeMo63132r = javaTypeMo63125j.mo63132r();
            if (!javaTypeMo63132r.equals(javaType)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with key type %s but %s ", ClassUtil.m65505X(cls), javaType, javaTypeMo63132r));
            }
            JavaType javaTypeMo63127m = javaTypeMo63125j.mo63127m();
            if (!javaTypeMo63127m.equals(javaType2)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with value type %s but %s ", ClassUtil.m65505X(cls), javaType2, javaTypeMo63127m));
            }
        }
        return mapType;
    }

    /* JADX INFO: renamed from: F */
    public MapType m65422F(Class cls, Class cls2, Class cls3) {
        JavaType javaTypeM65439j;
        JavaType javaTypeM65439j2;
        if (cls == Properties.class) {
            javaTypeM65439j = f71479v;
            javaTypeM65439j2 = javaTypeM65439j;
        } else {
            TypeBindings typeBindings = f71466i;
            javaTypeM65439j = m65439j(null, cls2, typeBindings);
            javaTypeM65439j2 = m65439j(null, cls3, typeBindings);
        }
        return m65421E(cls, javaTypeM65439j, javaTypeM65439j2);
    }

    /* JADX INFO: renamed from: G */
    public JavaType m65423G(Class cls, TypeBindings typeBindings) {
        return m65433a(cls, m65439j(null, cls, typeBindings));
    }

    /* JADX INFO: renamed from: H */
    public JavaType m65424H(JavaType javaType, Class cls) {
        return m65425I(javaType, cls, false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX INFO: renamed from: I */
    public JavaType m65425I(JavaType javaType, Class cls, boolean z2) {
        int length;
        JavaType javaTypeM65439j;
        Class clsM63133s = javaType.m63133s();
        if (clsM63133s == cls) {
            return javaType;
        }
        if (clsM63133s == Object.class) {
            javaTypeM65439j = m65439j(null, cls, f71466i);
        } else {
            if (!clsM63133s.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(String.format("Class %s not subtype of %s", ClassUtil.m65505X(cls), ClassUtil.m65488G(javaType)));
            }
            if (!javaType.mo63101F()) {
                javaTypeM65439j = (javaType.mo63126k().m65403p() && (length = cls.getTypeParameters().length) != 0) ? m65439j(null, cls, m65411b(javaType, length, cls, z2)) : m65439j(null, cls, f71466i);
            } else if (javaType.mo63107L()) {
                if (cls == HashMap.class || cls == LinkedHashMap.class || cls == EnumMap.class || cls == TreeMap.class) {
                    javaTypeM65439j = m65439j(null, cls, TypeBindings.m65391c(cls, javaType.mo63132r(), javaType.mo63127m()));
                } else if (javaType.mo63126k().m65403p()) {
                    javaTypeM65439j = m65439j(null, cls, f71466i);
                }
            } else if (javaType.mo63099D()) {
                if (cls == ArrayList.class || cls == LinkedList.class || cls == HashSet.class || cls == TreeSet.class) {
                    javaTypeM65439j = m65439j(null, cls, TypeBindings.m65390b(cls, javaType.mo63127m()));
                } else {
                    if (clsM63133s == EnumSet.class) {
                        return javaType;
                    }
                    if (javaType.mo63126k().m65403p()) {
                        javaTypeM65439j = m65439j(null, cls, f71466i);
                    }
                }
            } else if (javaType.mo63126k().m65403p()) {
                javaTypeM65439j = m65439j(null, cls, f71466i);
            }
        }
        return javaTypeM65439j.mo63118W(javaType);
    }

    /* JADX INFO: renamed from: J */
    public JavaType m65426J(TypeReference typeReference) {
        return m65437g(null, typeReference.m62775b(), f71466i);
    }

    /* JADX INFO: renamed from: K */
    public JavaType m65427K(Type type) {
        return m65437g(null, type, f71466i);
    }

    /* JADX INFO: renamed from: M */
    public Class m65428M(String str) throws ClassNotFoundException {
        Throwable thM65487F;
        Class clsM65435e;
        if (str.indexOf(46) < 0 && (clsM65435e = m65435e(str)) != null) {
            return clsM65435e;
        }
        ClassLoader classLoaderM65430O = m65430O();
        if (classLoaderM65430O == null) {
            classLoaderM65430O = Thread.currentThread().getContextClassLoader();
        }
        if (classLoaderM65430O != null) {
            try {
                return m65450z(str, true, classLoaderM65430O);
            } catch (Exception e3) {
                thM65487F = ClassUtil.m65487F(e3);
            }
        } else {
            thM65487F = null;
        }
        try {
            return m65449y(str);
        } catch (Exception e4) {
            if (thM65487F == null) {
                thM65487F = ClassUtil.m65487F(e4);
            }
            ClassUtil.m65527j0(thM65487F);
            throw new ClassNotFoundException(thM65487F.getMessage(), thM65487F);
        }
    }

    /* JADX INFO: renamed from: N */
    public JavaType[] m65429N(JavaType javaType, Class cls) {
        JavaType javaTypeMo63125j = javaType.mo63125j(cls);
        return javaTypeMo63125j == null ? f71464g : javaTypeMo63125j.mo63126k().m65405r();
    }

    /* JADX INFO: renamed from: O */
    public ClassLoader m65430O() {
        return this.f71487f;
    }

    /* JADX INFO: renamed from: P */
    public JavaType m65431P(Type type, TypeBindings typeBindings) {
        return m65437g(null, type, typeBindings);
    }

    /* JADX INFO: renamed from: Q */
    public JavaType m65432Q(Class cls) {
        return m65434d(cls, f71466i, null, null);
    }

    /* JADX INFO: renamed from: a */
    protected JavaType m65433a(Type type, JavaType javaType) {
        if (this.f71485c == null) {
            return javaType;
        }
        TypeBindings typeBindingsMo63126k = javaType.mo63126k();
        if (typeBindingsMo63126k == null) {
            typeBindingsMo63126k = f71466i;
        }
        TypeModifier[] typeModifierArr = this.f71485c;
        int length = typeModifierArr.length;
        int i3 = 0;
        while (i3 < length) {
            TypeModifier typeModifier = typeModifierArr[i3];
            JavaType javaTypeM65451a = typeModifier.m65451a(javaType, type, typeBindingsMo63126k, this);
            if (javaTypeM65451a == null) {
                throw new IllegalStateException(String.format("TypeModifier %s (of type %s) return null for type %s", typeModifier, typeModifier.getClass().getName(), javaType));
            }
            i3++;
            javaType = javaTypeM65451a;
        }
        return javaType;
    }

    /* JADX INFO: renamed from: d */
    protected JavaType m65434d(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType javaTypeM65436f;
        return (!typeBindings.m65403p() || (javaTypeM65436f = m65436f(cls)) == null) ? m65445r(cls, typeBindings, javaType, javaTypeArr) : javaTypeM65436f;
    }

    /* JADX INFO: renamed from: e */
    protected Class m65435e(String str) {
        if ("int".equals(str)) {
            return Integer.TYPE;
        }
        if ("long".equals(str)) {
            return Long.TYPE;
        }
        if ("float".equals(str)) {
            return Float.TYPE;
        }
        if ("double".equals(str)) {
            return Double.TYPE;
        }
        if ("boolean".equals(str)) {
            return Boolean.TYPE;
        }
        if ("byte".equals(str)) {
            return Byte.TYPE;
        }
        if ("char".equals(str)) {
            return Character.TYPE;
        }
        if ("short".equals(str)) {
            return Short.TYPE;
        }
        if ("void".equals(str)) {
            return Void.TYPE;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    protected JavaType m65436f(Class cls) {
        if (cls.isPrimitive()) {
            if (cls == f71473p) {
                return f71476s;
            }
            if (cls == f71474q) {
                return f71477t;
            }
            if (cls == f71475r) {
                return f71478u;
            }
            return null;
        }
        if (cls == f71467j) {
            return f71479v;
        }
        if (cls == f71468k) {
            return f71480w;
        }
        if (cls == f71472o) {
            return f71463A;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected JavaType m65437g(ClassStack classStack, Type type, TypeBindings typeBindings) {
        JavaType javaTypeM65444p;
        if (type instanceof Class) {
            javaTypeM65444p = m65439j(classStack, (Class) type, f71466i);
        } else if (type instanceof ParameterizedType) {
            javaTypeM65444p = m65440k(classStack, (ParameterizedType) type, typeBindings);
        } else {
            if (type instanceof JavaType) {
                return (JavaType) type;
            }
            if (type instanceof GenericArrayType) {
                javaTypeM65444p = m65438i(classStack, (GenericArrayType) type, typeBindings);
            } else if (type instanceof TypeVariable) {
                javaTypeM65444p = m65441m(classStack, (TypeVariable) type, typeBindings);
            } else {
                if (!(type instanceof WildcardType)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unrecognized Type: ");
                    sb.append(type == null ? "[null]" : type.toString());
                    throw new IllegalArgumentException(sb.toString());
                }
                javaTypeM65444p = m65444p(classStack, (WildcardType) type, typeBindings);
            }
        }
        return m65433a(type, javaTypeM65444p);
    }

    /* JADX INFO: renamed from: i */
    protected JavaType m65438i(ClassStack classStack, GenericArrayType genericArrayType, TypeBindings typeBindings) {
        return ArrayType.m65331d0(m65437g(classStack, genericArrayType.getGenericComponentType(), typeBindings), typeBindings);
    }

    /* JADX INFO: renamed from: j */
    protected JavaType m65439j(ClassStack classStack, Class cls, TypeBindings typeBindings) {
        ClassStack classStackM65342b;
        JavaType javaTypeM65446t;
        JavaType[] javaTypeArrM65447u;
        JavaType javaTypeM65445r;
        JavaType javaTypeM65436f = m65436f(cls);
        if (javaTypeM65436f != null) {
            return javaTypeM65436f;
        }
        Object objM65398a = (typeBindings == null || typeBindings.m65403p()) ? cls : typeBindings.m65398a(cls);
        JavaType javaTypeMo63113R = (JavaType) this.f71484b.get(objM65398a);
        if (javaTypeMo63113R != null) {
            return javaTypeMo63113R;
        }
        if (classStack == null) {
            classStackM65342b = new ClassStack(cls);
        } else {
            ClassStack classStackM65343c = classStack.m65343c(cls);
            if (classStackM65343c != null) {
                ResolvedRecursiveType resolvedRecursiveType = new ResolvedRecursiveType(cls, f71466i);
                classStackM65343c.m65341a(resolvedRecursiveType);
                return resolvedRecursiveType;
            }
            classStackM65342b = classStack.m65342b(cls);
        }
        if (cls.isArray()) {
            javaTypeM65445r = ArrayType.m65331d0(m65437g(classStackM65342b, cls.getComponentType(), typeBindings), typeBindings);
        } else {
            if (cls.isInterface()) {
                javaTypeArrM65447u = m65447u(classStackM65342b, cls, typeBindings);
                javaTypeM65446t = null;
            } else {
                javaTypeM65446t = m65446t(classStackM65342b, cls, typeBindings);
                javaTypeArrM65447u = m65447u(classStackM65342b, cls, typeBindings);
            }
            JavaType[] javaTypeArr = javaTypeArrM65447u;
            JavaType javaType = javaTypeM65446t;
            if (cls == Properties.class) {
                SimpleType simpleType = f71479v;
                javaTypeMo63113R = MapType.m65364l0(cls, typeBindings, javaType, javaTypeArr, simpleType, simpleType);
            } else if (javaType != null) {
                javaTypeMo63113R = javaType.mo63113R(cls, typeBindings, javaType, javaTypeArr);
            }
            javaTypeM65445r = (javaTypeMo63113R == null && (javaTypeMo63113R = m65442n(classStackM65342b, cls, typeBindings, javaType, javaTypeArr)) == null && (javaTypeMo63113R = m65443o(classStackM65342b, cls, typeBindings, javaType, javaTypeArr)) == null) ? m65445r(cls, typeBindings, javaType, javaTypeArr) : javaTypeMo63113R;
        }
        classStackM65342b.m65344d(javaTypeM65445r);
        if (!javaTypeM65445r.mo63140z()) {
            this.f71484b.putIfAbsent(objM65398a, javaTypeM65445r);
        }
        return javaTypeM65445r;
    }

    /* JADX INFO: renamed from: k */
    protected JavaType m65440k(ClassStack classStack, ParameterizedType parameterizedType, TypeBindings typeBindings) {
        TypeBindings typeBindingsM65393e;
        Class cls = (Class) parameterizedType.getRawType();
        if (cls == f71471n) {
            return f71482y;
        }
        if (cls == f71469l) {
            return f71481x;
        }
        if (cls == f71470m) {
            return f71483z;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int length = actualTypeArguments == null ? 0 : actualTypeArguments.length;
        if (length == 0) {
            typeBindingsM65393e = f71466i;
        } else {
            JavaType[] javaTypeArr = new JavaType[length];
            for (int i3 = 0; i3 < length; i3++) {
                javaTypeArr[i3] = m65437g(classStack, actualTypeArguments[i3], typeBindings);
            }
            typeBindingsM65393e = TypeBindings.m65393e(cls, javaTypeArr);
        }
        return m65439j(classStack, cls, typeBindingsM65393e);
    }

    /* JADX INFO: renamed from: m */
    protected JavaType m65441m(ClassStack classStack, TypeVariable typeVariable, TypeBindings typeBindings) {
        Type[] bounds;
        String name = typeVariable.getName();
        if (typeBindings == null) {
            throw new IllegalArgumentException("Null `bindings` passed (type variable \"" + name + "\")");
        }
        JavaType javaTypeM65399k = typeBindings.m65399k(name);
        if (javaTypeM65399k != null) {
            return javaTypeM65399k;
        }
        if (typeBindings.m65402o(name)) {
            return f71480w;
        }
        TypeBindings typeBindingsM65406s = typeBindings.m65406s(name);
        synchronized (typeVariable) {
            bounds = typeVariable.getBounds();
        }
        return m65437g(classStack, bounds[0], typeBindingsM65406s);
    }

    /* JADX INFO: renamed from: n */
    protected JavaType m65442n(ClassStack classStack, Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        if (typeBindings == null) {
            typeBindings = f71466i;
        }
        if (cls == Map.class) {
            return m65413q(cls, typeBindings, javaType, javaTypeArr);
        }
        if (cls == Collection.class) {
            return m65412c(cls, typeBindings, javaType, javaTypeArr);
        }
        if (cls == AtomicReference.class) {
            return m65414s(cls, typeBindings, javaType, javaTypeArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    protected JavaType m65443o(ClassStack classStack, Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        for (JavaType javaType2 : javaTypeArr) {
            JavaType javaTypeMo63113R = javaType2.mo63113R(cls, typeBindings, javaType, javaTypeArr);
            if (javaTypeMo63113R != null) {
                return javaTypeMo63113R;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    protected JavaType m65444p(ClassStack classStack, WildcardType wildcardType, TypeBindings typeBindings) {
        return m65437g(classStack, wildcardType.getUpperBounds()[0], typeBindings);
    }

    /* JADX INFO: renamed from: r */
    protected JavaType m65445r(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return new SimpleType(cls, typeBindings, javaType, javaTypeArr);
    }

    /* JADX INFO: renamed from: t */
    protected JavaType m65446t(ClassStack classStack, Class cls, TypeBindings typeBindings) {
        Type typeM65485D = ClassUtil.m65485D(cls);
        if (typeM65485D == null) {
            return null;
        }
        return m65437g(classStack, typeM65485D, typeBindings);
    }

    /* JADX INFO: renamed from: u */
    protected JavaType[] m65447u(ClassStack classStack, Class cls, TypeBindings typeBindings) {
        Type[] typeArrM65484C = ClassUtil.m65484C(cls);
        if (typeArrM65484C == null || typeArrM65484C.length == 0) {
            return f71464g;
        }
        int length = typeArrM65484C.length;
        JavaType[] javaTypeArr = new JavaType[length];
        for (int i3 = 0; i3 < length; i3++) {
            javaTypeArr[i3] = m65437g(classStack, typeArrM65484C[i3], typeBindings);
        }
        return javaTypeArr;
    }

    /* JADX INFO: renamed from: w */
    protected JavaType m65448w() {
        return f71480w;
    }

    /* JADX INFO: renamed from: y */
    protected Class m65449y(String str) {
        return Class.forName(str);
    }

    /* JADX INFO: renamed from: z */
    protected Class m65450z(String str, boolean z2, ClassLoader classLoader) {
        return Class.forName(str, true, classLoader);
    }
}
