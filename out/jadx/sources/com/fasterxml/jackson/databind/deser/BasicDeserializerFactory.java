package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.AbstractTypeResolver;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.ConstructorDetector;
import com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig;
import com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import com.fasterxml.jackson.databind.deser.impl.CreatorCandidate;
import com.fasterxml.jackson.databind.deser.impl.CreatorCollector;
import com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators;
import com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers;
import com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer;
import com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer;
import com.fasterxml.jackson.databind.deser.std.CollectionDeserializer;
import com.fasterxml.jackson.databind.deser.std.DateDeserializers;
import com.fasterxml.jackson.databind.deser.std.EnumDeserializer;
import com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer;
import com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer;
import com.fasterxml.jackson.databind.deser.std.JdkDeserializers;
import com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer;
import com.fasterxml.jackson.databind.deser.std.MapDeserializer;
import com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers;
import com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer;
import com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers;
import com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers;
import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringDeserializer;
import com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer;
import com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.ext.OptionalHandlerFactory;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.introspect.BasicBeanDescription;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.jdk14.JDK14Util;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.EnumResolver;
import com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BasicDeserializerFactory extends DeserializerFactory implements Serializable {

    /* JADX INFO: renamed from: d */
    private static final Class f70369d = Object.class;

    /* JADX INFO: renamed from: f */
    private static final Class f70370f = String.class;

    /* JADX INFO: renamed from: g */
    private static final Class f70371g = CharSequence.class;

    /* JADX INFO: renamed from: h */
    private static final Class f70372h = Iterable.class;

    /* JADX INFO: renamed from: i */
    private static final Class f70373i = Map.Entry.class;

    /* JADX INFO: renamed from: j */
    private static final Class f70374j = Serializable.class;

    /* JADX INFO: renamed from: k */
    protected static final PropertyName f70375k = new PropertyName("@JsonUnwrapped");

    /* JADX INFO: renamed from: c */
    protected final DeserializerFactoryConfig f70376c;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C94871 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70377a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f70378b;

        static {
            int[] iArr = new int[ConstructorDetector.SingleArgConstructor.values().length];
            f70378b = iArr;
            try {
                iArr[ConstructorDetector.SingleArgConstructor.DELEGATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70378b[ConstructorDetector.SingleArgConstructor.PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70378b[ConstructorDetector.SingleArgConstructor.REQUIRE_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70378b[ConstructorDetector.SingleArgConstructor.HEURISTIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[JsonCreator.Mode.values().length];
            f70377a = iArr2;
            try {
                iArr2[JsonCreator.Mode.DELEGATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70377a[JsonCreator.Mode.PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70377a[JsonCreator.Mode.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    protected static class ContainerDefaultMappings {

        /* JADX INFO: renamed from: a */
        static final HashMap f70379a;

        /* JADX INFO: renamed from: b */
        static final HashMap f70380b;

        static {
            HashMap map = new HashMap();
            map.put(Collection.class.getName(), ArrayList.class);
            map.put(List.class.getName(), ArrayList.class);
            map.put(Set.class.getName(), HashSet.class);
            map.put(SortedSet.class.getName(), TreeSet.class);
            map.put(Queue.class.getName(), LinkedList.class);
            map.put(AbstractList.class.getName(), ArrayList.class);
            map.put(AbstractSet.class.getName(), HashSet.class);
            map.put(Deque.class.getName(), LinkedList.class);
            map.put(NavigableSet.class.getName(), TreeSet.class);
            f70379a = map;
            HashMap map2 = new HashMap();
            map2.put(Map.class.getName(), LinkedHashMap.class);
            map2.put(AbstractMap.class.getName(), LinkedHashMap.class);
            map2.put(ConcurrentMap.class.getName(), ConcurrentHashMap.class);
            map2.put(SortedMap.class.getName(), TreeMap.class);
            map2.put(NavigableMap.class.getName(), TreeMap.class);
            map2.put(ConcurrentNavigableMap.class.getName(), ConcurrentSkipListMap.class);
            f70380b = map2;
        }

        /* JADX INFO: renamed from: a */
        public static Class m63618a(JavaType javaType) {
            return (Class) f70379a.get(javaType.m63133s().getName());
        }

        /* JADX INFO: renamed from: b */
        public static Class m63619b(JavaType javaType) {
            return (Class) f70380b.get(javaType.m63133s().getName());
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    protected static class CreatorCollectionState {

        /* JADX INFO: renamed from: a */
        public final DeserializationContext f70381a;

        /* JADX INFO: renamed from: b */
        public final BeanDescription f70382b;

        /* JADX INFO: renamed from: c */
        public final VisibilityChecker f70383c;

        /* JADX INFO: renamed from: d */
        public final CreatorCollector f70384d;

        /* JADX INFO: renamed from: e */
        public final Map f70385e;

        /* JADX INFO: renamed from: f */
        private List f70386f;

        /* JADX INFO: renamed from: g */
        private int f70387g;

        /* JADX INFO: renamed from: h */
        private List f70388h;

        /* JADX INFO: renamed from: i */
        private int f70389i;

        public CreatorCollectionState(DeserializationContext deserializationContext, BeanDescription beanDescription, VisibilityChecker visibilityChecker, CreatorCollector creatorCollector, Map map) {
            this.f70381a = deserializationContext;
            this.f70382b = beanDescription;
            this.f70383c = visibilityChecker;
            this.f70384d = creatorCollector;
            this.f70385e = map;
        }

        /* JADX INFO: renamed from: a */
        public void m63620a(CreatorCandidate creatorCandidate) {
            if (this.f70388h == null) {
                this.f70388h = new LinkedList();
            }
            this.f70388h.add(creatorCandidate);
        }

        /* JADX INFO: renamed from: b */
        public void m63621b(CreatorCandidate creatorCandidate) {
            if (this.f70386f == null) {
                this.f70386f = new LinkedList();
            }
            this.f70386f.add(creatorCandidate);
        }

        /* JADX INFO: renamed from: c */
        public AnnotationIntrospector m63622c() {
            return this.f70381a.m63043Q();
        }

        /* JADX INFO: renamed from: d */
        public boolean m63623d() {
            return this.f70389i > 0;
        }

        /* JADX INFO: renamed from: e */
        public boolean m63624e() {
            return this.f70387g > 0;
        }

        /* JADX INFO: renamed from: f */
        public boolean m63625f() {
            return this.f70388h != null;
        }

        /* JADX INFO: renamed from: g */
        public boolean m63626g() {
            return this.f70386f != null;
        }

        /* JADX INFO: renamed from: h */
        public List m63627h() {
            return this.f70388h;
        }

        /* JADX INFO: renamed from: i */
        public List m63628i() {
            return this.f70386f;
        }

        /* JADX INFO: renamed from: j */
        public void m63629j() {
            this.f70389i++;
        }

        /* JADX INFO: renamed from: k */
        public void m63630k() {
            this.f70387g++;
        }
    }

    protected BasicDeserializerFactory(DeserializerFactoryConfig deserializerFactoryConfig) {
        this.f70376c = deserializerFactoryConfig;
    }

    /* JADX INFO: renamed from: C */
    private boolean m63557C(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, BeanPropertyDefinition beanPropertyDefinition) {
        String name;
        if ((beanPropertyDefinition == null || !beanPropertyDefinition.mo64554F()) && annotationIntrospector.mo62922u(annotatedWithParams.m64502u(0)) == null) {
            return (beanPropertyDefinition == null || (name = beanPropertyDefinition.getName()) == null || name.isEmpty() || !beanPropertyDefinition.mo64558g()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    private void m63558D(DeserializationContext deserializationContext, BeanDescription beanDescription, VisibilityChecker visibilityChecker, AnnotationIntrospector annotationIntrospector, CreatorCollector creatorCollector, List list) {
        int i3;
        Iterator it = list.iterator();
        AnnotatedWithParams annotatedWithParams = null;
        AnnotatedWithParams annotatedWithParams2 = null;
        SettableBeanProperty[] settableBeanPropertyArr = null;
        while (true) {
            if (!it.hasNext()) {
                annotatedWithParams = annotatedWithParams2;
                break;
            }
            AnnotatedWithParams annotatedWithParams3 = (AnnotatedWithParams) it.next();
            if (visibilityChecker.mo64724b(annotatedWithParams3)) {
                int iMo64458w = annotatedWithParams3.mo64458w();
                SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[iMo64458w];
                int i4 = 0;
                while (true) {
                    if (i4 >= iMo64458w) {
                        if (annotatedWithParams2 == null) {
                            annotatedWithParams2 = annotatedWithParams3;
                            settableBeanPropertyArr = settableBeanPropertyArr2;
                            break;
                        }
                        break;
                    }
                    AnnotatedParameter annotatedParameterM64502u = annotatedWithParams3.m64502u(i4);
                    PropertyName propertyNameM63560Q = m63560Q(annotatedParameterM64502u, annotationIntrospector);
                    if (propertyNameM63560Q == null || propertyNameM63560Q.m63336i()) {
                        break;
                    }
                    settableBeanPropertyArr2[i4] = m63585b0(deserializationContext, beanDescription, propertyNameM63560Q, annotatedParameterM64502u.m64499r(), annotatedParameterM64502u, null);
                    i4++;
                }
            }
        }
        if (annotatedWithParams != null) {
            creatorCollector.m63946l(annotatedWithParams, false, settableBeanPropertyArr);
            BasicBeanDescription basicBeanDescription = (BasicBeanDescription) beanDescription;
            for (SettableBeanProperty settableBeanProperty : settableBeanPropertyArr) {
                PropertyName propertyNameMo62968b = settableBeanProperty.mo62968b();
                if (!basicBeanDescription.m64529L(propertyNameMo62968b)) {
                    basicBeanDescription.m64526F(SimpleBeanPropertyDefinition.m65629H(deserializationContext.mo62982m(), settableBeanProperty.mo62967a(), propertyNameMo62968b));
                }
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private KeyDeserializer m63559F(DeserializationContext deserializationContext, JavaType javaType) {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        Class clsM63133s = javaType.m63133s();
        BeanDescription beanDescriptionM63004p0 = deserializationConfigMo62982m.m63004p0(javaType);
        KeyDeserializer keyDeserializerM63594g0 = m63594g0(deserializationContext, beanDescriptionM63004p0.mo62959s());
        if (keyDeserializerM63594g0 != null) {
            return keyDeserializerM63594g0;
        }
        JsonDeserializer jsonDeserializerM63570L = m63570L(clsM63133s, deserializationConfigMo62982m, beanDescriptionM63004p0);
        if (jsonDeserializerM63570L != null) {
            return StdKeyDeserializers.m64301f(deserializationConfigMo62982m, javaType, jsonDeserializerM63570L);
        }
        JsonDeserializer jsonDeserializerM63592f0 = m63592f0(deserializationContext, beanDescriptionM63004p0.mo62959s());
        if (jsonDeserializerM63592f0 != null) {
            return StdKeyDeserializers.m64301f(deserializationConfigMo62982m, javaType, jsonDeserializerM63592f0);
        }
        EnumResolver enumResolverM63586c0 = m63586c0(clsM63133s, deserializationConfigMo62982m, beanDescriptionM63004p0.mo62950j());
        for (AnnotatedMethod annotatedMethod : beanDescriptionM63004p0.mo62962v()) {
            if (m63578U(deserializationContext, annotatedMethod)) {
                if (annotatedMethod.mo64458w() != 1 || !annotatedMethod.m64490E().isAssignableFrom(clsM63133s)) {
                    throw new IllegalArgumentException("Unsuitable method (" + annotatedMethod + ") decorated with @JsonCreator (for Enum type " + clsM63133s.getName() + ")");
                }
                if (annotatedMethod.mo64460y(0) == String.class) {
                    if (deserializationConfigMo62982m.m63504b()) {
                        ClassUtil.m65520g(annotatedMethod.mo64451n(), deserializationContext.m63083v0(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return StdKeyDeserializers.m64303i(enumResolverM63586c0, annotatedMethod);
                }
            }
        }
        return StdKeyDeserializers.m64302g(enumResolverM63586c0);
    }

    /* JADX INFO: renamed from: Q */
    private PropertyName m63560Q(AnnotatedParameter annotatedParameter, AnnotationIntrospector annotationIntrospector) {
        if (annotationIntrospector == null) {
            return null;
        }
        PropertyName propertyNameMo62931z = annotationIntrospector.mo62931z(annotatedParameter);
        if (propertyNameMo62931z != null && !propertyNameMo62931z.m63336i()) {
            return propertyNameMo62931z;
        }
        String strMo62920t = annotationIntrospector.mo62920t(annotatedParameter);
        if (strMo62920t == null || strMo62920t.isEmpty()) {
            return null;
        }
        return PropertyName.m63329a(strMo62920t);
    }

    /* JADX INFO: renamed from: X */
    private JavaType m63561X(DeserializationConfig deserializationConfig, JavaType javaType) {
        Class clsM63133s = javaType.m63133s();
        if (!this.f70376c.m63468d()) {
            return null;
        }
        Iterator it = this.f70376c.m63465a().iterator();
        while (it.hasNext()) {
            JavaType javaTypeMo62856a = ((AbstractTypeResolver) it.next()).mo62856a(deserializationConfig, javaType);
            if (javaTypeMo62856a != null && !javaTypeMo62856a.m63096A(clsM63133s)) {
                return javaTypeMo62856a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    protected void m63562A(DeserializationContext deserializationContext, CreatorCollectionState creatorCollectionState, List list) throws InvalidDefinitionException {
        int i3;
        SettableBeanProperty[] settableBeanPropertyArr;
        AnnotatedWithParams annotatedWithParams;
        int i4;
        boolean z2 = false;
        BeanDescription beanDescription = creatorCollectionState.f70382b;
        CreatorCollector creatorCollector = creatorCollectionState.f70384d;
        AnnotationIntrospector annotationIntrospectorM63622c = creatorCollectionState.m63622c();
        VisibilityChecker visibilityChecker = creatorCollectionState.f70383c;
        Map map = creatorCollectionState.f70385e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CreatorCandidate creatorCandidate = (CreatorCandidate) it.next();
            int iM63931g = creatorCandidate.m63931g();
            AnnotatedWithParams annotatedWithParamsM63926b = creatorCandidate.m63926b();
            BeanPropertyDefinition[] beanPropertyDefinitionArr = (BeanPropertyDefinition[]) map.get(annotatedWithParamsM63926b);
            if (iM63931g == 1) {
                BeanPropertyDefinition beanPropertyDefinitionM63934j = creatorCandidate.m63934j(z2 ? 1 : 0);
                if (m63557C(annotationIntrospectorM63622c, annotatedWithParamsM63926b, beanPropertyDefinitionM63934j)) {
                    SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[iM63931g];
                    AnnotatedParameter annotatedParameter = null;
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    while (i5 < iM63931g) {
                        AnnotatedParameter annotatedParameterM64502u = annotatedWithParamsM63926b.m64502u(i5);
                        BeanPropertyDefinition beanPropertyDefinition = beanPropertyDefinitionArr == null ? null : beanPropertyDefinitionArr[i5];
                        JacksonInject.Value valueMo62922u = annotationIntrospectorM63622c.mo62922u(annotatedParameterM64502u);
                        PropertyName propertyNameMo64556b = beanPropertyDefinition == null ? null : beanPropertyDefinition.mo64556b();
                        if (beanPropertyDefinition == null || !beanPropertyDefinition.mo64554F()) {
                            i3 = i5;
                            settableBeanPropertyArr = settableBeanPropertyArr2;
                            annotatedWithParams = annotatedWithParamsM63926b;
                            i4 = iM63931g;
                            if (valueMo62922u != null) {
                                i7++;
                                settableBeanPropertyArr[i3] = m63585b0(deserializationContext, beanDescription, propertyNameMo64556b, i3, annotatedParameterM64502u, valueMo62922u);
                            } else if (annotationIntrospectorM63622c.mo62896f0(annotatedParameterM64502u) != null) {
                                m63581Y(deserializationContext, beanDescription, annotatedParameterM64502u);
                            } else if (annotatedParameter == null) {
                                annotatedParameter = annotatedParameterM64502u;
                            }
                        } else {
                            i6++;
                            i3 = i5;
                            settableBeanPropertyArr = settableBeanPropertyArr2;
                            annotatedWithParams = annotatedWithParamsM63926b;
                            i4 = iM63931g;
                            settableBeanPropertyArr[i3] = m63585b0(deserializationContext, beanDescription, propertyNameMo64556b, i3, annotatedParameterM64502u, valueMo62922u);
                        }
                        i5 = i3 + 1;
                        settableBeanPropertyArr2 = settableBeanPropertyArr;
                        annotatedWithParamsM63926b = annotatedWithParams;
                        iM63931g = i4;
                    }
                    SettableBeanProperty[] settableBeanPropertyArr3 = settableBeanPropertyArr2;
                    AnnotatedWithParams annotatedWithParams2 = annotatedWithParamsM63926b;
                    int i8 = iM63931g;
                    if (i6 > 0 || i7 > 0) {
                        if (i6 + i7 == i8) {
                            creatorCollector.m63946l(annotatedWithParams2, false, settableBeanPropertyArr3);
                        } else if (i6 == 0 && i7 + 1 == i8) {
                            creatorCollector.m63942h(annotatedWithParams2, false, settableBeanPropertyArr3, 0);
                        } else {
                            deserializationContext.m63022F0(beanDescription, "Argument #%d of factory method %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator", Integer.valueOf(annotatedParameter == null ? -1 : annotatedParameter.m64499r()), annotatedWithParams2);
                        }
                    }
                    z2 = false;
                } else {
                    m63577T(creatorCollector, annotatedWithParamsM63926b, z2, visibilityChecker.mo64724b(annotatedWithParamsM63926b));
                    if (beanPropertyDefinitionM63934j != null) {
                        ((POJOPropertyBuilder) beanPropertyDefinitionM63934j).m64676D0();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    protected void m63563B(DeserializationContext deserializationContext, CreatorCollectionState creatorCollectionState, AnnotatedConstructor annotatedConstructor, List list) {
        int iMo64458w = annotatedConstructor.mo64458w();
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        SettableBeanProperty[] settableBeanPropertyArr = new SettableBeanProperty[iMo64458w];
        for (int i3 = 0; i3 < iMo64458w; i3++) {
            AnnotatedParameter annotatedParameterM64502u = annotatedConstructor.m64502u(i3);
            JacksonInject.Value valueMo62922u = annotationIntrospectorM63043Q.mo62922u(annotatedParameterM64502u);
            PropertyName propertyNameMo62931z = annotationIntrospectorM63043Q.mo62931z(annotatedParameterM64502u);
            if (propertyNameMo62931z == null || propertyNameMo62931z.m63336i()) {
                propertyNameMo62931z = PropertyName.m63329a((String) list.get(i3));
            }
            settableBeanPropertyArr[i3] = m63585b0(deserializationContext, creatorCollectionState.f70382b, propertyNameMo62931z, i3, annotatedParameterM64502u, valueMo62922u);
        }
        creatorCollectionState.f70384d.m63946l(annotatedConstructor, false, settableBeanPropertyArr);
    }

    /* JADX INFO: renamed from: E */
    protected ValueInstantiator m63564E(DeserializationContext deserializationContext, BeanDescription beanDescription) throws InvalidDefinitionException {
        ArrayList arrayList;
        AnnotatedConstructor annotatedConstructorM64755a;
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        VisibilityChecker visibilityCheckerMo63521v = deserializationConfigMo62982m.mo63521v(beanDescription.m62957q(), beanDescription.mo62959s());
        ConstructorDetector constructorDetectorM62998j0 = deserializationConfigMo62982m.m62998j0();
        CreatorCollectionState creatorCollectionState = new CreatorCollectionState(deserializationContext, beanDescription, visibilityCheckerMo63521v, new CreatorCollector(beanDescription, deserializationConfigMo62982m), m63565G(deserializationContext, beanDescription));
        m63615x(deserializationContext, creatorCollectionState, !constructorDetectorM62998j0.m63455a());
        if (beanDescription.m62966z().mo63100E()) {
            if (beanDescription.m62966z().m63109N() && (annotatedConstructorM64755a = JDK14Util.m64755a(deserializationContext, beanDescription, (arrayList = new ArrayList()))) != null) {
                m63563B(deserializationContext, creatorCollectionState, annotatedConstructorM64755a, arrayList);
                return creatorCollectionState.f70384d.m63948n(deserializationContext);
            }
            if (!beanDescription.m62940C()) {
                m63613v(deserializationContext, creatorCollectionState, constructorDetectorM62998j0.m63456b(beanDescription.m62957q()));
                if (creatorCollectionState.m63625f() && !creatorCollectionState.m63623d()) {
                    m63617z(deserializationContext, creatorCollectionState, creatorCollectionState.m63627h());
                }
            }
        }
        if (creatorCollectionState.m63626g() && !creatorCollectionState.m63624e() && !creatorCollectionState.m63623d()) {
            m63562A(deserializationContext, creatorCollectionState, creatorCollectionState.m63628i());
        }
        return creatorCollectionState.f70384d.m63948n(deserializationContext);
    }

    /* JADX INFO: renamed from: G */
    protected Map m63565G(DeserializationContext deserializationContext, BeanDescription beanDescription) throws InvalidDefinitionException {
        Map mapEmptyMap = Collections.emptyMap();
        for (BeanPropertyDefinition beanPropertyDefinition : beanDescription.mo62954n()) {
            Iterator itMo64566p = beanPropertyDefinition.mo64566p();
            while (itMo64566p.hasNext()) {
                AnnotatedParameter annotatedParameter = (AnnotatedParameter) itMo64566p.next();
                AnnotatedWithParams annotatedWithParamsM64500s = annotatedParameter.m64500s();
                BeanPropertyDefinition[] beanPropertyDefinitionArr = (BeanPropertyDefinition[]) mapEmptyMap.get(annotatedWithParamsM64500s);
                int iM64499r = annotatedParameter.m64499r();
                if (beanPropertyDefinitionArr == null) {
                    if (mapEmptyMap.isEmpty()) {
                        mapEmptyMap = new LinkedHashMap();
                    }
                    beanPropertyDefinitionArr = new BeanPropertyDefinition[annotatedWithParamsM64500s.mo64458w()];
                    mapEmptyMap.put(annotatedWithParamsM64500s, beanPropertyDefinitionArr);
                } else if (beanPropertyDefinitionArr[iM64499r] != null) {
                    deserializationContext.m63022F0(beanDescription, "Conflict: parameter #%d of %s bound to more than one property; %s vs %s", Integer.valueOf(iM64499r), annotatedWithParamsM64500s, beanPropertyDefinitionArr[iM64499r], beanPropertyDefinition);
                }
                beanPropertyDefinitionArr[iM64499r] = beanPropertyDefinition;
            }
        }
        return mapEmptyMap;
    }

    /* JADX INFO: renamed from: H */
    protected JsonDeserializer m63566H(ArrayType arrayType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63818c = ((Deserializers) it.next()).mo63818c(arrayType, deserializationConfig, beanDescription, typeDeserializer, jsonDeserializer);
            if (jsonDeserializerMo63818c != null) {
                return jsonDeserializerMo63818c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    protected JsonDeserializer m63567I(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63816a = ((Deserializers) it.next()).mo63816a(javaType, deserializationConfig, beanDescription);
            if (jsonDeserializerMo63816a != null) {
                return jsonDeserializerMo63816a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    protected JsonDeserializer m63568J(CollectionType collectionType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63817b = ((Deserializers) it.next()).mo63817b(collectionType, deserializationConfig, beanDescription, typeDeserializer, jsonDeserializer);
            if (jsonDeserializerMo63817b != null) {
                return jsonDeserializerMo63817b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    protected JsonDeserializer m63569K(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63823i = ((Deserializers) it.next()).mo63823i(collectionLikeType, deserializationConfig, beanDescription, typeDeserializer, jsonDeserializer);
            if (jsonDeserializerMo63823i != null) {
                return jsonDeserializerMo63823i;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    protected JsonDeserializer m63570L(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63820e = ((Deserializers) it.next()).mo63820e(cls, deserializationConfig, beanDescription);
            if (jsonDeserializerMo63820e != null) {
                return jsonDeserializerMo63820e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    protected JsonDeserializer m63571M(MapType mapType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63824j = ((Deserializers) it.next()).mo63824j(mapType, deserializationConfig, beanDescription, keyDeserializer, typeDeserializer, jsonDeserializer);
            if (jsonDeserializerMo63824j != null) {
                return jsonDeserializerMo63824j;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    protected JsonDeserializer m63572N(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63821f = ((Deserializers) it.next()).mo63821f(mapLikeType, deserializationConfig, beanDescription, keyDeserializer, typeDeserializer, jsonDeserializer);
            if (jsonDeserializerMo63821f != null) {
                return jsonDeserializerMo63821f;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    protected JsonDeserializer m63573O(ReferenceType referenceType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63819d = ((Deserializers) it.next()).mo63819d(referenceType, deserializationConfig, beanDescription, typeDeserializer, jsonDeserializer);
            if (jsonDeserializerMo63819d != null) {
                return jsonDeserializerMo63819d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    protected JsonDeserializer m63574P(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        Iterator it = this.f70376c.m63467c().iterator();
        while (it.hasNext()) {
            JsonDeserializer jsonDeserializerMo63822g = ((Deserializers) it.next()).mo63822g(cls, deserializationConfig, beanDescription);
            if (jsonDeserializerMo63822g != null) {
                return jsonDeserializerMo63822g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    protected JavaType m63575R(DeserializationConfig deserializationConfig, Class cls) {
        JavaType javaTypeMo63606o = mo63606o(deserializationConfig, deserializationConfig.m63506e(cls));
        if (javaTypeMo63606o == null || javaTypeMo63606o.m63096A(cls)) {
            return null;
        }
        return javaTypeMo63606o;
    }

    /* JADX INFO: renamed from: S */
    protected PropertyMetadata m63576S(DeserializationContext deserializationContext, BeanProperty beanProperty, PropertyMetadata propertyMetadata) {
        Nulls nullsM61819f;
        JsonSetter.Value valueMo62888b0;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        AnnotatedMember annotatedMemberMo62967a = beanProperty.mo62967a();
        Nulls nullsM61820g = null;
        if (annotatedMemberMo62967a != null) {
            if (annotationIntrospectorM63043Q == null || (valueMo62888b0 = annotationIntrospectorM63043Q.mo62888b0(annotatedMemberMo62967a)) == null) {
                nullsM61819f = null;
            } else {
                nullsM61820g = valueMo62888b0.m61820g();
                nullsM61819f = valueMo62888b0.m61819f();
            }
            JsonSetter.Value valueM63445i = deserializationConfigMo62982m.mo63511k(beanProperty.getType().m63133s()).m63445i();
            if (valueM63445i != null) {
                if (nullsM61820g == null) {
                    nullsM61820g = valueM63445i.m61820g();
                }
                if (nullsM61819f == null) {
                    nullsM61819f = valueM63445i.m61819f();
                }
            }
        } else {
            nullsM61819f = null;
        }
        JsonSetter.Value valueMo63519t = deserializationConfigMo62982m.mo63519t();
        if (nullsM61820g == null) {
            nullsM61820g = valueMo63519t.m61820g();
        }
        if (nullsM61819f == null) {
            nullsM61819f = valueMo63519t.m61819f();
        }
        return (nullsM61820g == null && nullsM61819f == null) ? propertyMetadata : propertyMetadata.m63325k(nullsM61820g, nullsM61819f);
    }

    /* JADX INFO: renamed from: T */
    protected boolean m63577T(CreatorCollector creatorCollector, AnnotatedWithParams annotatedWithParams, boolean z2, boolean z3) {
        Class clsMo64460y = annotatedWithParams.mo64460y(0);
        if (clsMo64460y == String.class || clsMo64460y == f70371g) {
            if (z2 || z3) {
                creatorCollector.m63947m(annotatedWithParams, z2);
            }
            return true;
        }
        if (clsMo64460y == Integer.TYPE || clsMo64460y == Integer.class) {
            if (z2 || z3) {
                creatorCollector.m63944j(annotatedWithParams, z2);
            }
            return true;
        }
        if (clsMo64460y == Long.TYPE || clsMo64460y == Long.class) {
            if (z2 || z3) {
                creatorCollector.m63945k(annotatedWithParams, z2);
            }
            return true;
        }
        if (clsMo64460y == Double.TYPE || clsMo64460y == Double.class) {
            if (z2 || z3) {
                creatorCollector.m63943i(annotatedWithParams, z2);
            }
            return true;
        }
        if (clsMo64460y == Boolean.TYPE || clsMo64460y == Boolean.class) {
            if (z2 || z3) {
                creatorCollector.m63941g(annotatedWithParams, z2);
            }
            return true;
        }
        if (clsMo64460y == BigInteger.class && (z2 || z3)) {
            creatorCollector.m63940f(annotatedWithParams, z2);
        }
        if (clsMo64460y == BigDecimal.class && (z2 || z3)) {
            creatorCollector.m63939e(annotatedWithParams, z2);
        }
        if (!z2) {
            return false;
        }
        creatorCollector.m63942h(annotatedWithParams, z2, null, 0);
        return true;
    }

    /* JADX INFO: renamed from: U */
    protected boolean m63578U(DeserializationContext deserializationContext, Annotated annotated) {
        JsonCreator.Mode modeMo62899i;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        return (annotationIntrospectorM63043Q == null || (modeMo62899i = annotationIntrospectorM63043Q.mo62899i(deserializationContext.mo62982m(), annotated)) == null || modeMo62899i == JsonCreator.Mode.DISABLED) ? false : true;
    }

    /* JADX INFO: renamed from: V */
    protected CollectionType m63579V(JavaType javaType, DeserializationConfig deserializationConfig) {
        Class clsM63618a = ContainerDefaultMappings.m63618a(javaType);
        if (clsM63618a != null) {
            return (CollectionType) deserializationConfig.m63496B().m65425I(javaType, clsM63618a, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    protected MapType m63580W(JavaType javaType, DeserializationConfig deserializationConfig) {
        Class clsM63619b = ContainerDefaultMappings.m63619b(javaType);
        if (clsM63619b != null) {
            return (MapType) deserializationConfig.m63496B().m65425I(javaType, clsM63619b, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: Y */
    protected void m63581Y(DeserializationContext deserializationContext, BeanDescription beanDescription, AnnotatedParameter annotatedParameter) throws InvalidDefinitionException {
        deserializationContext.m63022F0(beanDescription, "Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported", Integer.valueOf(annotatedParameter.m64499r()));
    }

    /* JADX INFO: renamed from: Z */
    protected void m63582Z(DeserializationContext deserializationContext, BeanDescription beanDescription, CreatorCandidate creatorCandidate, int i3, PropertyName propertyName, JacksonInject.Value value) throws InvalidDefinitionException {
        if (propertyName == null && value == null) {
            deserializationContext.m63022F0(beanDescription, "Argument #%d of constructor %s has no property name (and is not Injectable): can not use as property-based Creator", Integer.valueOf(i3), creatorCandidate);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63583a(DeserializationContext deserializationContext, ArrayType arrayType, BeanDescription beanDescription) throws JsonMappingException {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        JavaType javaTypeMo63127m = arrayType.mo63127m();
        JsonDeserializer jsonDeserializer = (JsonDeserializer) javaTypeMo63127m.m63137w();
        TypeDeserializer typeDeserializerMo63604n = (TypeDeserializer) javaTypeMo63127m.m63136v();
        if (typeDeserializerMo63604n == null) {
            typeDeserializerMo63604n = mo63604n(deserializationConfigMo62982m, javaTypeMo63127m);
        }
        TypeDeserializer typeDeserializer = typeDeserializerMo63604n;
        JsonDeserializer jsonDeserializerM63566H = m63566H(arrayType, deserializationConfigMo62982m, beanDescription, typeDeserializer, jsonDeserializer);
        if (jsonDeserializerM63566H == null) {
            if (jsonDeserializer == null) {
                Class clsM63133s = javaTypeMo63127m.m63133s();
                if (javaTypeMo63127m.m63108M()) {
                    return PrimitiveArrayDeserializers.m64180A0(clsM63133s);
                }
                if (clsM63133s == String.class) {
                    return StringArrayDeserializer.f70752l;
                }
            }
            jsonDeserializerM63566H = new ObjectArrayDeserializer(arrayType, jsonDeserializer, typeDeserializer);
        }
        if (this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                jsonDeserializerM63566H = ((BeanDeserializerModifier) it.next()).m63741a(deserializationConfigMo62982m, arrayType, beanDescription, jsonDeserializerM63566H);
            }
        }
        return jsonDeserializerM63566H;
    }

    /* JADX INFO: renamed from: a0 */
    public ValueInstantiator m63584a0(DeserializationConfig deserializationConfig, Annotated annotated, Object obj) {
        ValueInstantiator valueInstantiatorM63489k;
        if (obj == null) {
            return null;
        }
        if (obj instanceof ValueInstantiator) {
            return (ValueInstantiator) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
        }
        Class cls = (Class) obj;
        if (ClassUtil.m65491J(cls)) {
            return null;
        }
        if (ValueInstantiator.class.isAssignableFrom(cls)) {
            HandlerInstantiator handlerInstantiatorM63522w = deserializationConfig.m63522w();
            return (handlerInstantiatorM63522w == null || (valueInstantiatorM63489k = handlerInstantiatorM63522w.m63489k(deserializationConfig, annotated, cls)) == null) ? (ValueInstantiator) ClassUtil.m65530l(cls, deserializationConfig.m63504b()) : valueInstantiatorM63489k;
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<ValueInstantiator>");
    }

    /* JADX INFO: renamed from: b0 */
    protected SettableBeanProperty m63585b0(DeserializationContext deserializationContext, BeanDescription beanDescription, PropertyName propertyName, int i3, AnnotatedParameter annotatedParameter, JacksonInject.Value value) throws JsonMappingException {
        PropertyName propertyNameMo62902j0;
        PropertyMetadata propertyMetadata;
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (annotationIntrospectorM63043Q == null) {
            propertyMetadata = PropertyMetadata.f70161l;
            propertyNameMo62902j0 = null;
        } else {
            PropertyMetadata propertyMetadataM63316a = PropertyMetadata.m63316a(annotationIntrospectorM63043Q.mo62919s0(annotatedParameter), annotationIntrospectorM63043Q.mo62870L(annotatedParameter), annotationIntrospectorM63043Q.mo62875Q(annotatedParameter), annotationIntrospectorM63043Q.mo62869K(annotatedParameter));
            propertyNameMo62902j0 = annotationIntrospectorM63043Q.mo62902j0(annotatedParameter);
            propertyMetadata = propertyMetadataM63316a;
        }
        JavaType javaTypeM63603m0 = m63603m0(deserializationContext, annotatedParameter, annotatedParameter.mo64415e());
        BeanProperty.Std std = new BeanProperty.Std(propertyName, javaTypeM63603m0, propertyNameMo62902j0, annotatedParameter, propertyMetadata);
        TypeDeserializer typeDeserializerMo63604n = (TypeDeserializer) javaTypeM63603m0.m63136v();
        if (typeDeserializerMo63604n == null) {
            typeDeserializerMo63604n = mo63604n(deserializationConfigMo62982m, javaTypeM63603m0);
        }
        CreatorProperty creatorPropertyM63765R = CreatorProperty.m63765R(propertyName, javaTypeM63603m0, std.m62971e(), typeDeserializerMo63604n, beanDescription.mo62958r(), annotatedParameter, i3, value, m63576S(deserializationContext, std, propertyMetadata));
        JsonDeserializer jsonDeserializerM63592f0 = m63592f0(deserializationContext, annotatedParameter);
        if (jsonDeserializerM63592f0 == null) {
            jsonDeserializerM63592f0 = (JsonDeserializer) javaTypeM63603m0.m63137w();
        }
        return jsonDeserializerM63592f0 != null ? creatorPropertyM63765R.mo63773O(deserializationContext.m63065e0(jsonDeserializerM63592f0, creatorPropertyM63765R, javaTypeM63603m0)) : creatorPropertyM63765R;
    }

    /* JADX INFO: renamed from: c0 */
    protected EnumResolver m63586c0(Class cls, DeserializationConfig deserializationConfig, AnnotatedMember annotatedMember) {
        if (annotatedMember == null) {
            return EnumResolver.m65571j(deserializationConfig, cls);
        }
        if (deserializationConfig.m63504b()) {
            ClassUtil.m65520g(annotatedMember.mo64451n(), deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return EnumResolver.m65572m(deserializationConfig, cls, annotatedMember);
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: d */
    public JsonDeserializer mo63587d(DeserializationContext deserializationContext, CollectionType collectionType, BeanDescription beanDescription) throws JsonMappingException {
        JavaType javaTypeMo63127m = collectionType.mo63127m();
        JsonDeserializer jsonDeserializer = (JsonDeserializer) javaTypeMo63127m.m63137w();
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        TypeDeserializer typeDeserializerMo63604n = (TypeDeserializer) javaTypeMo63127m.m63136v();
        if (typeDeserializerMo63604n == null) {
            typeDeserializerMo63604n = mo63604n(deserializationConfigMo62982m, javaTypeMo63127m);
        }
        TypeDeserializer typeDeserializer = typeDeserializerMo63604n;
        JsonDeserializer jsonDeserializerM63568J = m63568J(collectionType, deserializationConfigMo62982m, beanDescription, typeDeserializer, jsonDeserializer);
        if (jsonDeserializerM63568J == null) {
            Class clsM63133s = collectionType.m63133s();
            if (jsonDeserializer == null && EnumSet.class.isAssignableFrom(clsM63133s)) {
                jsonDeserializerM63568J = new EnumSetDeserializer(javaTypeMo63127m, null);
            }
        }
        if (jsonDeserializerM63568J == null) {
            if (collectionType.m63105J() || collectionType.mo63097B()) {
                CollectionType collectionTypeM63579V = m63579V(collectionType, deserializationConfigMo62982m);
                if (collectionTypeM63579V != null) {
                    beanDescription = deserializationConfigMo62982m.m63006r0(collectionTypeM63579V);
                    collectionType = collectionTypeM63579V;
                } else {
                    if (collectionType.m63136v() == null) {
                        throw new IllegalArgumentException("Cannot find a deserializer for non-concrete Collection type " + collectionType);
                    }
                    jsonDeserializerM63568J = AbstractDeserializer.m63553e(beanDescription);
                }
            }
            if (jsonDeserializerM63568J == null) {
                ValueInstantiator valueInstantiatorM63601l0 = m63601l0(deserializationContext, beanDescription);
                if (!valueInstantiatorM63601l0.mo63880k()) {
                    if (collectionType.m63096A(ArrayBlockingQueue.class)) {
                        return new ArrayBlockingQueueDeserializer(collectionType, jsonDeserializer, typeDeserializer, valueInstantiatorM63601l0);
                    }
                    JsonDeserializer jsonDeserializerM63981h = JavaUtilCollectionsDeserializers.m63981h(deserializationContext, collectionType);
                    if (jsonDeserializerM63981h != null) {
                        return jsonDeserializerM63981h;
                    }
                }
                jsonDeserializerM63568J = javaTypeMo63127m.m63096A(String.class) ? new StringCollectionDeserializer(collectionType, jsonDeserializer, valueInstantiatorM63601l0) : new CollectionDeserializer(collectionType, jsonDeserializer, typeDeserializer, valueInstantiatorM63601l0);
            }
        }
        if (this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                jsonDeserializerM63568J = ((BeanDeserializerModifier) it.next()).m63742b(deserializationConfigMo62982m, collectionType, beanDescription, jsonDeserializerM63568J);
            }
        }
        return jsonDeserializerM63568J;
    }

    /* JADX INFO: renamed from: d0 */
    protected JsonDeserializer m63588d0(DeserializationContext deserializationContext, Annotated annotated) {
        Object objMo62895f;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (annotationIntrospectorM63043Q == null || (objMo62895f = annotationIntrospectorM63043Q.mo62895f(annotated)) == null) {
            return null;
        }
        return deserializationContext.mo63019E(annotated, objMo62895f);
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: e */
    public JsonDeserializer mo63589e(DeserializationContext deserializationContext, CollectionLikeType collectionLikeType, BeanDescription beanDescription) {
        JavaType javaTypeMo63127m = collectionLikeType.mo63127m();
        JsonDeserializer jsonDeserializer = (JsonDeserializer) javaTypeMo63127m.m63137w();
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        TypeDeserializer typeDeserializer = (TypeDeserializer) javaTypeMo63127m.m63136v();
        JsonDeserializer jsonDeserializerM63569K = m63569K(collectionLikeType, deserializationConfigMo62982m, beanDescription, typeDeserializer == null ? mo63604n(deserializationConfigMo62982m, javaTypeMo63127m) : typeDeserializer, jsonDeserializer);
        if (jsonDeserializerM63569K != null && this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                jsonDeserializerM63569K = ((BeanDeserializerModifier) it.next()).m63743c(deserializationConfigMo62982m, collectionLikeType, beanDescription, jsonDeserializerM63569K);
            }
        }
        return jsonDeserializerM63569K;
    }

    /* JADX INFO: renamed from: e0 */
    public JsonDeserializer m63590e0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) {
        JavaType javaTypeM63575R;
        JavaType javaTypeM63575R2;
        Class clsM63133s = javaType.m63133s();
        if (clsM63133s == f70369d || clsM63133s == f70374j) {
            DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
            if (this.f70376c.m63468d()) {
                javaTypeM63575R = m63575R(deserializationConfigMo62982m, List.class);
                javaTypeM63575R2 = m63575R(deserializationConfigMo62982m, Map.class);
            } else {
                javaTypeM63575R = null;
                javaTypeM63575R2 = null;
            }
            return new UntypedObjectDeserializer(javaTypeM63575R, javaTypeM63575R2);
        }
        if (clsM63133s == f70370f || clsM63133s == f70371g) {
            return StringDeserializer.f70760g;
        }
        Class cls = f70372h;
        if (clsM63133s == cls) {
            TypeFactory typeFactoryMo62983n = deserializationContext.mo62983n();
            JavaType[] javaTypeArrM65429N = typeFactoryMo62983n.m65429N(javaType, cls);
            return mo63587d(deserializationContext, typeFactoryMo62983n.m65417A(Collection.class, (javaTypeArrM65429N == null || javaTypeArrM65429N.length != 1) ? TypeFactory.m65410R() : javaTypeArrM65429N[0]), beanDescription);
        }
        if (clsM63133s == f70373i) {
            JavaType javaTypeM63124i = javaType.m63124i(0);
            JavaType javaTypeM63124i2 = javaType.m63124i(1);
            TypeDeserializer typeDeserializerMo63604n = (TypeDeserializer) javaTypeM63124i2.m63136v();
            if (typeDeserializerMo63604n == null) {
                typeDeserializerMo63604n = mo63604n(deserializationContext.mo62982m(), javaTypeM63124i2);
            }
            return new MapEntryDeserializer(javaType, (KeyDeserializer) javaTypeM63124i.m63137w(), (JsonDeserializer) javaTypeM63124i2.m63137w(), typeDeserializerMo63604n);
        }
        String name = clsM63133s.getName();
        if (clsM63133s.isPrimitive() || name.startsWith("java.")) {
            JsonDeserializer jsonDeserializerM64156a = NumberDeserializers.m64156a(clsM63133s, name);
            if (jsonDeserializerM64156a == null) {
                jsonDeserializerM64156a = DateDeserializers.m64077a(clsM63133s, name);
            }
            if (jsonDeserializerM64156a != null) {
                return jsonDeserializerM64156a;
            }
        }
        if (clsM63133s == TokenBuffer.class) {
            return new TokenBufferDeserializer();
        }
        JsonDeserializer jsonDeserializerM63596i0 = m63596i0(deserializationContext, javaType, beanDescription);
        return jsonDeserializerM63596i0 != null ? jsonDeserializerM63596i0 : JdkDeserializers.m64124a(clsM63133s, name);
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: f */
    public JsonDeserializer mo63591f(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) throws InvalidDefinitionException {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        Class clsM63133s = javaType.m63133s();
        JsonDeserializer jsonDeserializerM63570L = m63570L(clsM63133s, deserializationConfigMo62982m, beanDescription);
        if (jsonDeserializerM63570L == null) {
            if (clsM63133s == Enum.class) {
                return AbstractDeserializer.m63553e(beanDescription);
            }
            ValueInstantiator valueInstantiatorM63564E = m63564E(deserializationContext, beanDescription);
            SettableBeanProperty[] settableBeanPropertyArrMo63869G = valueInstantiatorM63564E == null ? null : valueInstantiatorM63564E.mo63869G(deserializationContext.mo62982m());
            for (AnnotatedMethod annotatedMethod : beanDescription.mo62962v()) {
                if (m63578U(deserializationContext, annotatedMethod)) {
                    if (annotatedMethod.mo64458w() != 0) {
                        if (!annotatedMethod.m64490E().isAssignableFrom(clsM63133s)) {
                            deserializationContext.mo62987r(javaType, String.format("Invalid `@JsonCreator` annotated Enum factory method [%s]: needs to return compatible type", annotatedMethod.toString()));
                        }
                        jsonDeserializerM63570L = EnumDeserializer.m64089E0(deserializationConfigMo62982m, clsM63133s, annotatedMethod, valueInstantiatorM63564E, settableBeanPropertyArrMo63869G);
                        break;
                    }
                    jsonDeserializerM63570L = EnumDeserializer.m64090F0(deserializationConfigMo62982m, clsM63133s, annotatedMethod);
                    break;
                }
            }
            if (jsonDeserializerM63570L == null) {
                jsonDeserializerM63570L = new EnumDeserializer(m63586c0(clsM63133s, deserializationConfigMo62982m, beanDescription.mo62950j()), Boolean.valueOf(deserializationConfigMo62982m.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS)));
            }
        }
        if (this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                jsonDeserializerM63570L = ((BeanDeserializerModifier) it.next()).m63745e(deserializationConfigMo62982m, javaType, beanDescription, jsonDeserializerM63570L);
            }
        }
        return jsonDeserializerM63570L;
    }

    /* JADX INFO: renamed from: f0 */
    protected JsonDeserializer m63592f0(DeserializationContext deserializationContext, Annotated annotated) {
        Object objMo62910o;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (annotationIntrospectorM63043Q == null || (objMo62910o = annotationIntrospectorM63043Q.mo62910o(annotated)) == null) {
            return null;
        }
        return deserializationContext.mo63019E(annotated, objMo62910o);
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: g */
    public KeyDeserializer mo63593g(DeserializationContext deserializationContext, JavaType javaType) {
        BeanDescription beanDescriptionM63498D;
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        KeyDeserializer keyDeserializerM63746f = null;
        if (this.f70376c.m63470f()) {
            beanDescriptionM63498D = deserializationConfigMo62982m.m63497C(javaType);
            Iterator it = this.f70376c.m63472i().iterator();
            while (it.hasNext() && (keyDeserializerM63746f = ((KeyDeserializers) it.next()).mo63825a(javaType, deserializationConfigMo62982m, beanDescriptionM63498D)) == null) {
            }
        } else {
            beanDescriptionM63498D = null;
        }
        if (keyDeserializerM63746f == null) {
            if (beanDescriptionM63498D == null) {
                beanDescriptionM63498D = deserializationConfigMo62982m.m63498D(javaType.m63133s());
            }
            keyDeserializerM63746f = m63594g0(deserializationContext, beanDescriptionM63498D.mo62959s());
            if (keyDeserializerM63746f == null) {
                keyDeserializerM63746f = javaType.m63103H() ? m63559F(deserializationContext, javaType) : StdKeyDeserializers.m64304j(deserializationConfigMo62982m, javaType);
            }
        }
        if (keyDeserializerM63746f != null && this.f70376c.m63469e()) {
            Iterator it2 = this.f70376c.m63466b().iterator();
            while (it2.hasNext()) {
                keyDeserializerM63746f = ((BeanDeserializerModifier) it2.next()).m63746f(deserializationConfigMo62982m, javaType, keyDeserializerM63746f);
            }
        }
        return keyDeserializerM63746f;
    }

    /* JADX INFO: renamed from: g0 */
    protected KeyDeserializer m63594g0(DeserializationContext deserializationContext, Annotated annotated) {
        Object objMo62926w;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (annotationIntrospectorM63043Q == null || (objMo62926w = annotationIntrospectorM63043Q.mo62926w(annotated)) == null) {
            return null;
        }
        return deserializationContext.mo63085w0(annotated, objMo62926w);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124 A[LOOP:0: B:55:0x011e->B:57:0x0124, LOOP_END] */
    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: i */
    public JsonDeserializer mo63595i(DeserializationContext deserializationContext, MapType mapType, BeanDescription beanDescription) {
        BeanDescription beanDescriptionM63006r0;
        MapType mapTypeM63580W;
        JsonDeserializer jsonDeserializerM63747g;
        Iterator it;
        JsonDeserializer jsonDeserializerM63553e;
        JsonDeserializer jsonDeserializer;
        ValueInstantiator valueInstantiatorM63601l0;
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        JavaType javaTypeMo63132r = mapType.mo63132r();
        JavaType javaTypeMo63127m = mapType.mo63127m();
        JsonDeserializer jsonDeserializer2 = (JsonDeserializer) javaTypeMo63127m.m63137w();
        KeyDeserializer keyDeserializer = (KeyDeserializer) javaTypeMo63132r.m63137w();
        TypeDeserializer typeDeserializer = (TypeDeserializer) javaTypeMo63127m.m63136v();
        TypeDeserializer typeDeserializerMo63604n = typeDeserializer == null ? mo63604n(deserializationConfigMo62982m, javaTypeMo63127m) : typeDeserializer;
        JsonDeserializer jsonDeserializerM63571M = m63571M(mapType, deserializationConfigMo62982m, beanDescription, keyDeserializer, typeDeserializerMo63604n, jsonDeserializer2);
        if (jsonDeserializerM63571M == null) {
            Class clsM63133s = mapType.m63133s();
            if (EnumMap.class.isAssignableFrom(clsM63133s)) {
                if (clsM63133s == EnumMap.class) {
                    beanDescriptionM63006r0 = beanDescription;
                    valueInstantiatorM63601l0 = null;
                } else {
                    beanDescriptionM63006r0 = beanDescription;
                    valueInstantiatorM63601l0 = m63601l0(deserializationContext, beanDescriptionM63006r0);
                }
                if (!javaTypeMo63132r.m63102G()) {
                    throw new IllegalArgumentException("Cannot construct EnumMap; generic (key) type not available");
                }
                jsonDeserializerM63571M = new EnumMapDeserializer(mapType, valueInstantiatorM63601l0, null, jsonDeserializer2, typeDeserializerMo63604n, null);
            } else {
                beanDescriptionM63006r0 = beanDescription;
                jsonDeserializerM63571M = jsonDeserializerM63571M;
            }
            if (jsonDeserializerM63571M == null) {
                if (mapType.m63105J() || mapType.mo63097B()) {
                    mapTypeM63580W = m63580W(mapType, deserializationConfigMo62982m);
                    if (mapTypeM63580W != null) {
                        mapTypeM63580W.m63133s();
                        beanDescriptionM63006r0 = deserializationConfigMo62982m.m63006r0(mapTypeM63580W);
                        jsonDeserializerM63553e = jsonDeserializerM63571M;
                    } else {
                        if (mapType.m63136v() == null) {
                            throw new IllegalArgumentException("Cannot find a deserializer for non-concrete Map type " + mapType);
                        }
                        mapTypeM63580W = mapType;
                        jsonDeserializerM63553e = AbstractDeserializer.m63553e(beanDescription);
                    }
                    jsonDeserializer = jsonDeserializerM63553e;
                } else {
                    JsonDeserializer jsonDeserializerM63982i = JavaUtilCollectionsDeserializers.m63982i(deserializationContext, mapType);
                    if (jsonDeserializerM63982i != null) {
                        return jsonDeserializerM63982i;
                    }
                    jsonDeserializer = jsonDeserializerM63982i;
                    mapTypeM63580W = mapType;
                }
                BeanDescription beanDescription2 = beanDescriptionM63006r0;
                JsonDeserializer jsonDeserializer3 = jsonDeserializer;
                if (jsonDeserializer == null) {
                    MapDeserializer mapDeserializer = new MapDeserializer(mapTypeM63580W, m63601l0(deserializationContext, beanDescription2), keyDeserializer, jsonDeserializer2, typeDeserializerMo63604n);
                    JsonIgnoreProperties.Value valueM63532R = deserializationConfigMo62982m.m63532R(Map.class, beanDescription2.mo62959s());
                    mapDeserializer.m64147K0(valueM63532R == null ? null : valueM63532R.m61790g());
                    JsonIncludeProperties.Value valueM63534T = deserializationConfigMo62982m.m63534T(Map.class, beanDescription2.mo62959s());
                    mapDeserializer.m64148L0(valueM63534T != null ? valueM63534T.m61812e() : null);
                    jsonDeserializer3 = mapDeserializer;
                }
                beanDescriptionM63006r0 = beanDescription2;
                jsonDeserializerM63747g = jsonDeserializer3;
            }
            if (this.f70376c.m63469e()) {
                it = this.f70376c.m63466b().iterator();
                jsonDeserializerM63747g = jsonDeserializerM63747g;
                while (it.hasNext()) {
                    jsonDeserializerM63747g = ((BeanDeserializerModifier) it.next()).m63747g(deserializationConfigMo62982m, mapTypeM63580W, beanDescriptionM63006r0, jsonDeserializerM63747g);
                }
            }
            return jsonDeserializerM63747g;
        }
        beanDescriptionM63006r0 = beanDescription;
        mapTypeM63580W = mapType;
        jsonDeserializerM63747g = jsonDeserializerM63571M;
        if (this.f70376c.m63469e()) {
            it = this.f70376c.m63466b().iterator();
            jsonDeserializerM63747g = jsonDeserializerM63747g;
            while (it.hasNext()) {
                jsonDeserializerM63747g = ((BeanDeserializerModifier) it.next()).m63747g(deserializationConfigMo62982m, mapTypeM63580W, beanDescriptionM63006r0, jsonDeserializerM63747g);
            }
        }
        return jsonDeserializerM63747g;
    }

    /* JADX INFO: renamed from: i0 */
    protected JsonDeserializer m63596i0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) {
        return OptionalHandlerFactory.f70798h.m64399b(javaType, deserializationContext.mo62982m(), beanDescription);
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: j */
    public JsonDeserializer mo63597j(DeserializationContext deserializationContext, MapLikeType mapLikeType, BeanDescription beanDescription) throws JsonMappingException {
        JavaType javaTypeMo63132r = mapLikeType.mo63132r();
        JavaType javaTypeMo63127m = mapLikeType.mo63127m();
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        JsonDeserializer jsonDeserializer = (JsonDeserializer) javaTypeMo63127m.m63137w();
        KeyDeserializer keyDeserializer = (KeyDeserializer) javaTypeMo63132r.m63137w();
        TypeDeserializer typeDeserializerMo63604n = (TypeDeserializer) javaTypeMo63127m.m63136v();
        if (typeDeserializerMo63604n == null) {
            typeDeserializerMo63604n = mo63604n(deserializationConfigMo62982m, javaTypeMo63127m);
        }
        JsonDeserializer jsonDeserializerM63572N = m63572N(mapLikeType, deserializationConfigMo62982m, beanDescription, keyDeserializer, typeDeserializerMo63604n, jsonDeserializer);
        if (jsonDeserializerM63572N != null && this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                jsonDeserializerM63572N = ((BeanDeserializerModifier) it.next()).m63748h(deserializationConfigMo62982m, mapLikeType, beanDescription, jsonDeserializerM63572N);
            }
        }
        return jsonDeserializerM63572N;
    }

    /* JADX INFO: renamed from: j0 */
    public TypeDeserializer m63598j0(DeserializationConfig deserializationConfig, JavaType javaType, AnnotatedMember annotatedMember) {
        TypeResolverBuilder typeResolverBuilderMo62868J = deserializationConfig.m63508g().mo62868J(deserializationConfig, annotatedMember, javaType);
        JavaType javaTypeMo63127m = javaType.mo63127m();
        return typeResolverBuilderMo62868J == null ? mo63604n(deserializationConfig, javaTypeMo63127m) : typeResolverBuilderMo62868J.mo63267b(deserializationConfig, javaTypeMo63127m, deserializationConfig.m63537W().mo64778f(deserializationConfig, annotatedMember, javaTypeMo63127m));
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: k */
    public JsonDeserializer mo63599k(DeserializationContext deserializationContext, ReferenceType referenceType, BeanDescription beanDescription) throws JsonMappingException {
        JavaType javaTypeMo63127m = referenceType.mo63127m();
        JsonDeserializer jsonDeserializer = (JsonDeserializer) javaTypeMo63127m.m63137w();
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        TypeDeserializer typeDeserializerMo63604n = (TypeDeserializer) javaTypeMo63127m.m63136v();
        if (typeDeserializerMo63604n == null) {
            typeDeserializerMo63604n = mo63604n(deserializationConfigMo62982m, javaTypeMo63127m);
        }
        TypeDeserializer typeDeserializer = typeDeserializerMo63604n;
        JsonDeserializer jsonDeserializerM63573O = m63573O(referenceType, deserializationConfigMo62982m, beanDescription, typeDeserializer, jsonDeserializer);
        if (jsonDeserializerM63573O == null && referenceType.m63111P(AtomicReference.class)) {
            return new AtomicReferenceDeserializer(referenceType, referenceType.m63133s() == AtomicReference.class ? null : m63601l0(deserializationContext, beanDescription), typeDeserializer, jsonDeserializer);
        }
        if (jsonDeserializerM63573O != null && this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                jsonDeserializerM63573O = ((BeanDeserializerModifier) it.next()).m63749i(deserializationConfigMo62982m, referenceType, beanDescription, jsonDeserializerM63573O);
            }
        }
        return jsonDeserializerM63573O;
    }

    /* JADX INFO: renamed from: k0 */
    public TypeDeserializer m63600k0(DeserializationConfig deserializationConfig, JavaType javaType, AnnotatedMember annotatedMember) throws JsonMappingException {
        TypeResolverBuilder typeResolverBuilderMo62876R = deserializationConfig.m63508g().mo62876R(deserializationConfig, annotatedMember, javaType);
        if (typeResolverBuilderMo62876R == null) {
            return mo63604n(deserializationConfig, javaType);
        }
        try {
            return typeResolverBuilderMo62876R.mo63267b(deserializationConfig, javaType, deserializationConfig.m63537W().mo64778f(deserializationConfig, annotatedMember, javaType));
        } catch (IllegalArgumentException | IllegalStateException e3) {
            throw InvalidDefinitionException.m64364y(null, ClassUtil.m65536o(e3), javaType).m63154r(e3);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public ValueInstantiator m63601l0(DeserializationContext deserializationContext, BeanDescription beanDescription) {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        AnnotatedClass annotatedClassMo62959s = beanDescription.mo62959s();
        Object objMo62898g0 = deserializationContext.m63043Q().mo62898g0(annotatedClassMo62959s);
        ValueInstantiator valueInstantiatorM63584a0 = objMo62898g0 != null ? m63584a0(deserializationConfigMo62982m, annotatedClassMo62959s, objMo62898g0) : null;
        if (valueInstantiatorM63584a0 == null && (valueInstantiatorM63584a0 = JDKValueInstantiators.m63973a(deserializationConfigMo62982m, beanDescription.m62957q())) == null) {
            valueInstantiatorM63584a0 = m63564E(deserializationContext, beanDescription);
        }
        if (this.f70376c.m63471g()) {
            for (ValueInstantiators valueInstantiators : this.f70376c.m63473j()) {
                valueInstantiatorM63584a0 = valueInstantiators.mo63896a(deserializationConfigMo62982m, beanDescription, valueInstantiatorM63584a0);
                if (valueInstantiatorM63584a0 == null) {
                    deserializationContext.m63022F0(beanDescription, "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator", valueInstantiators.getClass().getName());
                }
            }
        }
        return valueInstantiatorM63584a0 != null ? valueInstantiatorM63584a0.mo63883o(deserializationContext, beanDescription) : valueInstantiatorM63584a0;
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: m */
    public JsonDeserializer mo63602m(DeserializationConfig deserializationConfig, JavaType javaType, BeanDescription beanDescription) {
        Class clsM63133s = javaType.m63133s();
        JsonDeserializer jsonDeserializerM63574P = m63574P(clsM63133s, deserializationConfig, beanDescription);
        return jsonDeserializerM63574P != null ? jsonDeserializerM63574P : JsonNodeDeserializer.m64128J0(clsM63133s);
    }

    /* JADX INFO: renamed from: m0 */
    protected JavaType m63603m0(DeserializationContext deserializationContext, AnnotatedMember annotatedMember, JavaType javaType) {
        KeyDeserializer keyDeserializerMo63085w0;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (annotationIntrospectorM63043Q == null) {
            return javaType;
        }
        if (javaType.mo63107L() && javaType.mo63132r() != null && (keyDeserializerMo63085w0 = deserializationContext.mo63085w0(annotatedMember, annotationIntrospectorM63043Q.mo62926w(annotatedMember))) != null) {
            javaType = ((MapLikeType) javaType).mo65360g0(keyDeserializerMo63085w0);
            javaType.mo63132r();
        }
        if (javaType.mo63138x()) {
            JsonDeserializer jsonDeserializerMo63019E = deserializationContext.mo63019E(annotatedMember, annotationIntrospectorM63043Q.mo62895f(annotatedMember));
            if (jsonDeserializerMo63019E != null) {
                javaType = javaType.mo63117V(jsonDeserializerMo63019E);
            }
            TypeDeserializer typeDeserializerM63598j0 = m63598j0(deserializationContext.mo62982m(), javaType, annotatedMember);
            if (typeDeserializerM63598j0 != null) {
                javaType = javaType.mo63116U(typeDeserializerM63598j0);
            }
        }
        TypeDeserializer typeDeserializerM63600k0 = m63600k0(deserializationContext.mo62982m(), javaType, annotatedMember);
        if (typeDeserializerM63600k0 != null) {
            javaType = javaType.mo63120Y(typeDeserializerM63600k0);
        }
        return annotationIntrospectorM63043Q.mo62928x0(deserializationContext.mo62982m(), annotatedMember, javaType);
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: n */
    public TypeDeserializer mo63604n(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException {
        Collection collectionMo64777e;
        JavaType javaTypeMo63606o;
        AnnotatedClass annotatedClassMo62959s = deserializationConfig.m63498D(javaType.m63133s()).mo62959s();
        TypeResolverBuilder typeResolverBuilderMo62894e0 = deserializationConfig.m63508g().mo62894e0(deserializationConfig, annotatedClassMo62959s, javaType);
        if (typeResolverBuilderMo62894e0 == null) {
            typeResolverBuilderMo62894e0 = deserializationConfig.m63520u(javaType);
            if (typeResolverBuilderMo62894e0 == null) {
                return null;
            }
            collectionMo64777e = null;
        } else {
            collectionMo64777e = deserializationConfig.m63537W().mo64777e(deserializationConfig, annotatedClassMo62959s);
        }
        if (typeResolverBuilderMo62894e0.mo64803j() == null && javaType.mo63097B() && (javaTypeMo63606o = mo63606o(deserializationConfig, javaType)) != null && !javaTypeMo63606o.m63096A(javaType.m63133s())) {
            typeResolverBuilderMo62894e0 = typeResolverBuilderMo62894e0.mo63271x(javaTypeMo63606o.m63133s());
        }
        try {
            return typeResolverBuilderMo62894e0.mo63267b(deserializationConfig, javaType, collectionMo64777e);
        } catch (IllegalArgumentException | IllegalStateException e3) {
            throw InvalidDefinitionException.m64364y(null, ClassUtil.m65536o(e3), javaType).m63154r(e3);
        }
    }

    /* JADX INFO: renamed from: n0 */
    protected abstract DeserializerFactory mo63605n0(DeserializerFactoryConfig deserializerFactoryConfig);

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: o */
    public JavaType mo63606o(DeserializationConfig deserializationConfig, JavaType javaType) {
        while (true) {
            JavaType javaTypeM63561X = m63561X(deserializationConfig, javaType);
            if (javaTypeM63561X == null) {
                return javaType;
            }
            Class clsM63133s = javaType.m63133s();
            Class<?> clsM63133s2 = javaTypeM63561X.m63133s();
            if (clsM63133s == clsM63133s2 || !clsM63133s.isAssignableFrom(clsM63133s2)) {
                throw new IllegalArgumentException("Invalid abstract type resolution from " + javaType + " to " + javaTypeM63561X + ": latter is not a subtype of former");
            }
            javaType = javaTypeM63561X;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: p */
    public final DeserializerFactory mo63607p(AbstractTypeResolver abstractTypeResolver) {
        return mo63605n0(this.f70376c.m63474k(abstractTypeResolver));
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: q */
    public final DeserializerFactory mo63608q(Deserializers deserializers) {
        return mo63605n0(this.f70376c.m63475m(deserializers));
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: r */
    public final DeserializerFactory mo63609r(KeyDeserializers keyDeserializers) {
        return mo63605n0(this.f70376c.m63476n(keyDeserializers));
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: s */
    public final DeserializerFactory mo63610s(BeanDeserializerModifier beanDeserializerModifier) {
        return mo63605n0(this.f70376c.m63477o(beanDeserializerModifier));
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: t */
    public final DeserializerFactory mo63611t(ValueInstantiators valueInstantiators) {
        return mo63605n0(this.f70376c.m63478p(valueInstantiators));
    }

    /* JADX INFO: renamed from: u */
    protected void m63612u(DeserializationContext deserializationContext, BeanDescription beanDescription, CreatorCollector creatorCollector, CreatorCandidate creatorCandidate, ConstructorDetector constructorDetector) throws InvalidDefinitionException {
        PropertyName propertyName;
        boolean z2;
        int iM63929e;
        if (1 != creatorCandidate.m63931g()) {
            if (constructorDetector.m63458d() || (iM63929e = creatorCandidate.m63929e()) < 0 || !(constructorDetector.m63457c() || creatorCandidate.m63932h(iM63929e) == null)) {
                m63616y(deserializationContext, beanDescription, creatorCollector, creatorCandidate);
                return;
            } else {
                m63614w(deserializationContext, beanDescription, creatorCollector, creatorCandidate);
                return;
            }
        }
        AnnotatedParameter annotatedParameterM63933i = creatorCandidate.m63933i(0);
        JacksonInject.Value valueM63930f = creatorCandidate.m63930f(0);
        int i3 = C94871.f70378b[constructorDetector.m63459e().ordinal()];
        if (i3 == 1) {
            propertyName = null;
            z2 = false;
        } else if (i3 == 2) {
            PropertyName propertyNameM63932h = creatorCandidate.m63932h(0);
            if (propertyNameM63932h == null) {
                m63582Z(deserializationContext, beanDescription, creatorCandidate, 0, propertyNameM63932h, valueM63930f);
            }
            propertyName = propertyNameM63932h;
            z2 = true;
        } else {
            if (i3 == 3) {
                deserializationContext.m63022F0(beanDescription, "Single-argument constructor (%s) is annotated but no 'mode' defined; `CreatorDetector`configured with `SingleArgConstructor.REQUIRE_MODE`", creatorCandidate.m63926b());
                return;
            }
            BeanPropertyDefinition beanPropertyDefinitionM63934j = creatorCandidate.m63934j(0);
            PropertyName propertyNameM63927c = creatorCandidate.m63927c(0);
            z2 = (propertyNameM63927c == null && valueM63930f == null) ? false : true;
            if (!z2 && beanPropertyDefinitionM63934j != null) {
                propertyNameM63927c = creatorCandidate.m63932h(0);
                z2 = propertyNameM63927c != null && beanPropertyDefinitionM63934j.mo64558g();
            }
            propertyName = propertyNameM63927c;
        }
        if (z2) {
            creatorCollector.m63946l(creatorCandidate.m63926b(), true, new SettableBeanProperty[]{m63585b0(deserializationContext, beanDescription, propertyName, 0, annotatedParameterM63933i, valueM63930f)});
            return;
        }
        m63577T(creatorCollector, creatorCandidate.m63926b(), true, true);
        BeanPropertyDefinition beanPropertyDefinitionM63934j2 = creatorCandidate.m63934j(0);
        if (beanPropertyDefinitionM63934j2 != null) {
            ((POJOPropertyBuilder) beanPropertyDefinitionM63934j2).m64676D0();
        }
    }

    /* JADX INFO: renamed from: v */
    protected void m63613v(DeserializationContext deserializationContext, CreatorCollectionState creatorCollectionState, boolean z2) throws InvalidDefinitionException {
        BeanDescription beanDescription = creatorCollectionState.f70382b;
        CreatorCollector creatorCollector = creatorCollectionState.f70384d;
        AnnotationIntrospector annotationIntrospectorM63622c = creatorCollectionState.m63622c();
        VisibilityChecker visibilityChecker = creatorCollectionState.f70383c;
        Map map = creatorCollectionState.f70385e;
        AnnotatedConstructor annotatedConstructorMo62944d = beanDescription.mo62944d();
        if (annotatedConstructorMo62944d != null && (!creatorCollector.m63949o() || m63578U(deserializationContext, annotatedConstructorMo62944d))) {
            creatorCollector.m63952r(annotatedConstructorMo62944d);
        }
        for (AnnotatedConstructor annotatedConstructor : beanDescription.mo62960t()) {
            JsonCreator.Mode modeMo62899i = annotationIntrospectorM63622c.mo62899i(deserializationContext.mo62982m(), annotatedConstructor);
            if (JsonCreator.Mode.DISABLED != modeMo62899i) {
                if (modeMo62899i != null) {
                    int i3 = C94871.f70377a[modeMo62899i.ordinal()];
                    if (i3 == 1) {
                        m63614w(deserializationContext, beanDescription, creatorCollector, CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedConstructor, null));
                    } else if (i3 != 2) {
                        m63612u(deserializationContext, beanDescription, creatorCollector, CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedConstructor, (BeanPropertyDefinition[]) map.get(annotatedConstructor)), deserializationContext.mo62982m().m62998j0());
                    } else {
                        m63616y(deserializationContext, beanDescription, creatorCollector, CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedConstructor, (BeanPropertyDefinition[]) map.get(annotatedConstructor)));
                    }
                    creatorCollectionState.m63629j();
                } else if (z2 && visibilityChecker.mo64724b(annotatedConstructor)) {
                    creatorCollectionState.m63620a(CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedConstructor, (BeanPropertyDefinition[]) map.get(annotatedConstructor)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m63614w(DeserializationContext deserializationContext, BeanDescription beanDescription, CreatorCollector creatorCollector, CreatorCandidate creatorCandidate) throws InvalidDefinitionException {
        int i3;
        int iM63931g = creatorCandidate.m63931g();
        SettableBeanProperty[] settableBeanPropertyArr = new SettableBeanProperty[iM63931g];
        int i4 = 0;
        int i5 = -1;
        while (i4 < iM63931g) {
            AnnotatedParameter annotatedParameterM63933i = creatorCandidate.m63933i(i4);
            JacksonInject.Value valueM63930f = creatorCandidate.m63930f(i4);
            if (valueM63930f != null) {
                i3 = i4;
                settableBeanPropertyArr[i3] = m63585b0(deserializationContext, beanDescription, null, i4, annotatedParameterM63933i, valueM63930f);
            } else {
                i3 = i4;
                if (i5 < 0) {
                    i5 = i3;
                } else {
                    deserializationContext.m63022F0(beanDescription, "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed", Integer.valueOf(i5), Integer.valueOf(i3), creatorCandidate);
                }
            }
            i4 = i3 + 1;
        }
        if (i5 < 0) {
            deserializationContext.m63022F0(beanDescription, "No argument left as delegating for Creator %s: exactly one required", creatorCandidate);
        }
        if (iM63931g != 1) {
            creatorCollector.m63942h(creatorCandidate.m63926b(), true, settableBeanPropertyArr, i5);
            return;
        }
        m63577T(creatorCollector, creatorCandidate.m63926b(), true, true);
        BeanPropertyDefinition beanPropertyDefinitionM63934j = creatorCandidate.m63934j(0);
        if (beanPropertyDefinitionM63934j != null) {
            ((POJOPropertyBuilder) beanPropertyDefinitionM63934j).m64676D0();
        }
    }

    /* JADX INFO: renamed from: x */
    protected void m63615x(DeserializationContext deserializationContext, CreatorCollectionState creatorCollectionState, boolean z2) throws InvalidDefinitionException {
        BeanDescription beanDescription = creatorCollectionState.f70382b;
        CreatorCollector creatorCollector = creatorCollectionState.f70384d;
        AnnotationIntrospector annotationIntrospectorM63622c = creatorCollectionState.m63622c();
        VisibilityChecker visibilityChecker = creatorCollectionState.f70383c;
        Map map = creatorCollectionState.f70385e;
        for (AnnotatedMethod annotatedMethod : beanDescription.mo62962v()) {
            JsonCreator.Mode modeMo62899i = annotationIntrospectorM63622c.mo62899i(deserializationContext.mo62982m(), annotatedMethod);
            int iMo64458w = annotatedMethod.mo64458w();
            if (modeMo62899i == null) {
                if (z2 && iMo64458w == 1 && visibilityChecker.mo64724b(annotatedMethod)) {
                    creatorCollectionState.m63621b(CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedMethod, null));
                }
            } else if (modeMo62899i != JsonCreator.Mode.DISABLED) {
                if (iMo64458w == 0) {
                    creatorCollector.m63952r(annotatedMethod);
                } else {
                    int i3 = C94871.f70377a[modeMo62899i.ordinal()];
                    if (i3 == 1) {
                        m63614w(deserializationContext, beanDescription, creatorCollector, CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedMethod, null));
                    } else if (i3 != 2) {
                        m63612u(deserializationContext, beanDescription, creatorCollector, CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedMethod, (BeanPropertyDefinition[]) map.get(annotatedMethod)), ConstructorDetector.f70312f);
                    } else {
                        m63616y(deserializationContext, beanDescription, creatorCollector, CreatorCandidate.m63925a(annotationIntrospectorM63622c, annotatedMethod, (BeanPropertyDefinition[]) map.get(annotatedMethod)));
                    }
                    creatorCollectionState.m63630k();
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    protected void m63616y(DeserializationContext deserializationContext, BeanDescription beanDescription, CreatorCollector creatorCollector, CreatorCandidate creatorCandidate) throws InvalidDefinitionException {
        int iM63931g = creatorCandidate.m63931g();
        SettableBeanProperty[] settableBeanPropertyArr = new SettableBeanProperty[iM63931g];
        int i3 = 0;
        while (i3 < iM63931g) {
            JacksonInject.Value valueM63930f = creatorCandidate.m63930f(i3);
            AnnotatedParameter annotatedParameterM63933i = creatorCandidate.m63933i(i3);
            PropertyName propertyNameM63932h = creatorCandidate.m63932h(i3);
            if (propertyNameM63932h == null) {
                if (deserializationContext.m63043Q().mo62896f0(annotatedParameterM63933i) != null) {
                    m63581Y(deserializationContext, beanDescription, annotatedParameterM63933i);
                }
                PropertyName propertyNameM63928d = creatorCandidate.m63928d(i3);
                m63582Z(deserializationContext, beanDescription, creatorCandidate, i3, propertyNameM63928d, valueM63930f);
                propertyNameM63932h = propertyNameM63928d;
            }
            int i4 = i3;
            settableBeanPropertyArr[i4] = m63585b0(deserializationContext, beanDescription, propertyNameM63932h, i3, annotatedParameterM63933i, valueM63930f);
            i3 = i4 + 1;
        }
        creatorCollector.m63946l(creatorCandidate.m63926b(), true, settableBeanPropertyArr);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    /* JADX WARN: Code duplicated, block: B:65:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.fasterxml.jackson.databind.deser.impl.CreatorCollector] */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.fasterxml.jackson.databind.deser.impl.CreatorCandidate] */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.fasterxml.jackson.databind.deser.BasicDeserializerFactory] */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.fasterxml.jackson.databind.DeserializationContext] */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.fasterxml.jackson.databind.deser.impl.CreatorCandidate] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.fasterxml.jackson.databind.deser.impl.CreatorCandidate] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: z */
    protected void m63617z(DeserializationContext deserializationContext, CreatorCollectionState creatorCollectionState, List list) throws InvalidDefinitionException {
        VisibilityChecker visibilityChecker;
        boolean z2;
        int i3;
        int i4;
        SettableBeanProperty[] settableBeanPropertyArr;
        VisibilityChecker visibilityChecker2;
        boolean z3;
        AnnotatedWithParams annotatedWithParams;
        int i5;
        ?? r26;
        ?? r27;
        ?? r9 = 0;
        int i6 = 1;
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        BeanDescription beanDescription = creatorCollectionState.f70382b;
        ?? r12 = creatorCollectionState.f70384d;
        AnnotationIntrospector annotationIntrospectorM63622c = creatorCollectionState.m63622c();
        VisibilityChecker visibilityChecker3 = creatorCollectionState.f70383c;
        boolean zM63458d = deserializationConfigMo62982m.m62998j0().m63458d();
        Iterator it = list.iterator();
        LinkedList linkedList = null;
        while (it.hasNext()) {
            ?? r6 = (CreatorCandidate) it.next();
            int iM63931g = r6.m63931g();
            AnnotatedWithParams annotatedWithParamsM63926b = r6.m63926b();
            if (iM63931g == i6) {
                BeanPropertyDefinition beanPropertyDefinitionM63934j = r6.m63934j(r9);
                if (zM63458d || m63557C(annotationIntrospectorM63622c, annotatedWithParamsM63926b, beanPropertyDefinitionM63934j)) {
                    JacksonInject.Value valueM63930f = r6.m63930f(r9);
                    PropertyName propertyNameM63932h = r6.m63932h(r9);
                    if (propertyNameM63932h != null || (propertyNameM63932h = r6.m63928d(r9)) != null || valueM63930f != null) {
                        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[i6];
                        settableBeanPropertyArr2[r9] = m63585b0(deserializationContext, beanDescription, propertyNameM63932h, 0, r6.m63933i(r9), valueM63930f);
                        r12.m63946l(annotatedWithParamsM63926b, r9, settableBeanPropertyArr2);
                    }
                } else {
                    m63577T(r12, annotatedWithParamsM63926b, r9, visibilityChecker3.mo64724b(annotatedWithParamsM63926b));
                    if (beanPropertyDefinitionM63934j != null) {
                        ((POJOPropertyBuilder) beanPropertyDefinitionM63934j).m64676D0();
                    }
                }
                visibilityChecker = visibilityChecker3;
                z2 = zM63458d;
            } else {
                SettableBeanProperty[] settableBeanPropertyArr3 = new SettableBeanProperty[iM63931g];
                int i7 = 0;
                int i8 = -1;
                int i9 = 0;
                int i10 = 0;
                ?? r7 = r6;
                while (i7 < iM63931g) {
                    AnnotatedParameter annotatedParameterM64502u = annotatedWithParamsM63926b.m64502u(i7);
                    BeanPropertyDefinition beanPropertyDefinitionM63934j2 = r7.m63934j(i7);
                    JacksonInject.Value valueMo62922u = annotationIntrospectorM63622c.mo62922u(annotatedParameterM64502u);
                    PropertyName propertyNameMo64556b = beanPropertyDefinitionM63934j2 == null ? null : beanPropertyDefinitionM63934j2.mo64556b();
                    if (beanPropertyDefinitionM63934j2 == null || !beanPropertyDefinitionM63934j2.mo64554F()) {
                        i3 = i7;
                        i4 = i8;
                        settableBeanPropertyArr = settableBeanPropertyArr3;
                        ?? r28 = r7;
                        visibilityChecker2 = visibilityChecker3;
                        z3 = zM63458d;
                        annotatedWithParams = annotatedWithParamsM63926b;
                        i5 = iM63931g;
                        if (valueMo62922u != null) {
                            i10++;
                            settableBeanPropertyArr[i3] = m63585b0(deserializationContext, beanDescription, propertyNameMo64556b, i3, annotatedParameterM64502u, valueMo62922u);
                            r27 = r28;
                        } else {
                            r27 = r28;
                            if (annotationIntrospectorM63622c.mo62896f0(annotatedParameterM64502u) != null) {
                                m63581Y(deserializationContext, beanDescription, annotatedParameterM64502u);
                                r27 = r28;
                            } else {
                                if (i4 < 0) {
                                    i8 = i3;
                                    r26 = r28;
                                }
                                i7 = i3 + 1;
                                settableBeanPropertyArr3 = settableBeanPropertyArr;
                                iM63931g = i5;
                                annotatedWithParamsM63926b = annotatedWithParams;
                                zM63458d = z3;
                                visibilityChecker3 = visibilityChecker2;
                                r7 = r26;
                            }
                        }
                    } else {
                        i9++;
                        i3 = i7;
                        i4 = i8;
                        settableBeanPropertyArr = settableBeanPropertyArr3;
                        z3 = zM63458d;
                        annotatedWithParams = annotatedWithParamsM63926b;
                        visibilityChecker2 = visibilityChecker3;
                        i5 = iM63931g;
                        r27 = r7;
                        settableBeanPropertyArr[i3] = m63585b0(deserializationContext, beanDescription, propertyNameMo64556b, i3, annotatedParameterM64502u, valueMo62922u);
                    }
                    i8 = i4;
                    r26 = r27;
                    i7 = i3 + 1;
                    settableBeanPropertyArr3 = settableBeanPropertyArr;
                    iM63931g = i5;
                    annotatedWithParamsM63926b = annotatedWithParams;
                    zM63458d = z3;
                    visibilityChecker3 = visibilityChecker2;
                    r7 = r26;
                }
                int i11 = i8;
                SettableBeanProperty[] settableBeanPropertyArr4 = settableBeanPropertyArr3;
                ?? r29 = r7;
                visibilityChecker = visibilityChecker3;
                z2 = zM63458d;
                AnnotatedWithParams annotatedWithParams2 = annotatedWithParamsM63926b;
                int i12 = iM63931g;
                if (i9 > 0 || i10 > 0) {
                    if (i9 + i10 == i12) {
                        r12.m63946l(annotatedWithParams2, false, settableBeanPropertyArr4);
                    } else if (i9 == 0 && i10 + 1 == i12) {
                        r12.m63942h(annotatedWithParams2, false, settableBeanPropertyArr4, 0);
                    } else {
                        PropertyName propertyNameM63928d = r29.m63928d(i11);
                        if (propertyNameM63928d == null || propertyNameM63928d.m63336i()) {
                            deserializationContext.m63022F0(beanDescription, "Argument #%d of constructor %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator", Integer.valueOf(i11), annotatedWithParams2);
                        }
                        if (r12.m63949o()) {
                            if (linkedList == null) {
                                linkedList = new LinkedList();
                            }
                            LinkedList linkedList2 = linkedList;
                            linkedList2.add(annotatedWithParams2);
                            linkedList = linkedList2;
                        }
                    }
                } else if (r12.m63949o()) {
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    LinkedList linkedList3 = linkedList;
                    linkedList3.add(annotatedWithParams2);
                    linkedList = linkedList3;
                }
            }
            zM63458d = z2;
            visibilityChecker3 = visibilityChecker;
            r9 = 0;
            i6 = 1;
        }
        VisibilityChecker visibilityChecker4 = visibilityChecker3;
        if (linkedList == null || r12.m63950p() || r12.m63951q()) {
            return;
        }
        m63558D(deserializationContext, beanDescription, visibilityChecker4, annotationIntrospectorM63622c, r12, linkedList);
    }
}
