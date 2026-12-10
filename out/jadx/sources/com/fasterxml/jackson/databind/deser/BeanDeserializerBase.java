package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler;
import com.fasterxml.jackson.databind.deser.impl.InnerClassProperty;
import com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty;
import com.fasterxml.jackson.databind.deser.impl.MergingSettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.deser.impl.SetterlessProperty;
import com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer;
import com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler;
import com.fasterxml.jackson.databind.deser.impl.ValueInjector;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.exc.IgnoredPropertyException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.ClassKey;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BeanDeserializerBase extends StdDeserializer<Object> implements ContextualDeserializer, ResolvableDeserializer, ValueInstantiator.Gettable, Serializable {

    /* JADX INFO: renamed from: A */
    protected static final PropertyName f70397A = new PropertyName("#temporary-name");

    /* JADX INFO: renamed from: g */
    protected final JavaType f70398g;

    /* JADX INFO: renamed from: h */
    protected final JsonFormat.Shape f70399h;

    /* JADX INFO: renamed from: i */
    protected final ValueInstantiator f70400i;

    /* JADX INFO: renamed from: j */
    protected JsonDeserializer f70401j;

    /* JADX INFO: renamed from: k */
    protected JsonDeserializer f70402k;

    /* JADX INFO: renamed from: l */
    protected PropertyBasedCreator f70403l;

    /* JADX INFO: renamed from: m */
    protected boolean f70404m;

    /* JADX INFO: renamed from: n */
    protected boolean f70405n;

    /* JADX INFO: renamed from: o */
    protected final BeanPropertyMap f70406o;

    /* JADX INFO: renamed from: p */
    protected final ValueInjector[] f70407p;

    /* JADX INFO: renamed from: q */
    protected SettableAnyProperty f70408q;

    /* JADX INFO: renamed from: r */
    protected final Set f70409r;

    /* JADX INFO: renamed from: s */
    protected final Set f70410s;

    /* JADX INFO: renamed from: t */
    protected final boolean f70411t;

    /* JADX INFO: renamed from: u */
    protected final boolean f70412u;

    /* JADX INFO: renamed from: v */
    protected final Map f70413v;

    /* JADX INFO: renamed from: w */
    protected transient HashMap f70414w;

    /* JADX INFO: renamed from: x */
    protected UnwrappedPropertyHandler f70415x;

    /* JADX INFO: renamed from: y */
    protected ExternalTypeHandler f70416y;

    /* JADX INFO: renamed from: z */
    protected final ObjectIdReader f70417z;

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase) {
        this(beanDeserializerBase, beanDeserializerBase.f70411t);
    }

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, BeanPropertyMap beanPropertyMap) {
        super(beanDeserializerBase.f70398g);
        this.f70398g = beanDeserializerBase.f70398g;
        this.f70400i = beanDeserializerBase.f70400i;
        this.f70401j = beanDeserializerBase.f70401j;
        this.f70402k = beanDeserializerBase.f70402k;
        this.f70403l = beanDeserializerBase.f70403l;
        this.f70406o = beanPropertyMap;
        this.f70413v = beanDeserializerBase.f70413v;
        this.f70409r = beanDeserializerBase.f70409r;
        this.f70411t = beanDeserializerBase.f70411t;
        this.f70410s = beanDeserializerBase.f70410s;
        this.f70408q = beanDeserializerBase.f70408q;
        this.f70407p = beanDeserializerBase.f70407p;
        this.f70417z = beanDeserializerBase.f70417z;
        this.f70404m = beanDeserializerBase.f70404m;
        this.f70415x = beanDeserializerBase.f70415x;
        this.f70412u = beanDeserializerBase.f70412u;
        this.f70399h = beanDeserializerBase.f70399h;
        this.f70405n = beanDeserializerBase.f70405n;
    }

    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, ObjectIdReader objectIdReader) {
        super(beanDeserializerBase.f70398g);
        this.f70398g = beanDeserializerBase.f70398g;
        this.f70400i = beanDeserializerBase.f70400i;
        this.f70401j = beanDeserializerBase.f70401j;
        this.f70402k = beanDeserializerBase.f70402k;
        this.f70403l = beanDeserializerBase.f70403l;
        this.f70413v = beanDeserializerBase.f70413v;
        this.f70409r = beanDeserializerBase.f70409r;
        this.f70411t = beanDeserializerBase.f70411t;
        this.f70410s = beanDeserializerBase.f70410s;
        this.f70408q = beanDeserializerBase.f70408q;
        this.f70407p = beanDeserializerBase.f70407p;
        this.f70404m = beanDeserializerBase.f70404m;
        this.f70415x = beanDeserializerBase.f70415x;
        this.f70412u = beanDeserializerBase.f70412u;
        this.f70399h = beanDeserializerBase.f70399h;
        this.f70417z = objectIdReader;
        if (objectIdReader == null) {
            this.f70406o = beanDeserializerBase.f70406o;
            this.f70405n = beanDeserializerBase.f70405n;
        } else {
            this.f70406o = beanDeserializerBase.f70406o.m63913B(new ObjectIdValueProperty(objectIdReader, PropertyMetadata.f70159j));
            this.f70405n = false;
        }
    }

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, NameTransformer nameTransformer) {
        super(beanDeserializerBase.f70398g);
        this.f70398g = beanDeserializerBase.f70398g;
        this.f70400i = beanDeserializerBase.f70400i;
        this.f70401j = beanDeserializerBase.f70401j;
        this.f70402k = beanDeserializerBase.f70402k;
        this.f70403l = beanDeserializerBase.f70403l;
        this.f70413v = beanDeserializerBase.f70413v;
        this.f70409r = beanDeserializerBase.f70409r;
        this.f70411t = nameTransformer != null || beanDeserializerBase.f70411t;
        this.f70410s = beanDeserializerBase.f70410s;
        this.f70408q = beanDeserializerBase.f70408q;
        this.f70407p = beanDeserializerBase.f70407p;
        this.f70417z = beanDeserializerBase.f70417z;
        this.f70404m = beanDeserializerBase.f70404m;
        UnwrappedPropertyHandler unwrappedPropertyHandlerM64033c = beanDeserializerBase.f70415x;
        if (nameTransformer != null) {
            unwrappedPropertyHandlerM64033c = unwrappedPropertyHandlerM64033c != null ? unwrappedPropertyHandlerM64033c.m64033c(nameTransformer) : unwrappedPropertyHandlerM64033c;
            this.f70406o = beanDeserializerBase.f70406o.m63923y(nameTransformer);
        } else {
            this.f70406o = beanDeserializerBase.f70406o;
        }
        this.f70415x = unwrappedPropertyHandlerM64033c;
        this.f70412u = beanDeserializerBase.f70412u;
        this.f70399h = beanDeserializerBase.f70399h;
        this.f70405n = false;
    }

    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, Set set, Set set2) {
        super(beanDeserializerBase.f70398g);
        this.f70398g = beanDeserializerBase.f70398g;
        this.f70400i = beanDeserializerBase.f70400i;
        this.f70401j = beanDeserializerBase.f70401j;
        this.f70402k = beanDeserializerBase.f70402k;
        this.f70403l = beanDeserializerBase.f70403l;
        this.f70413v = beanDeserializerBase.f70413v;
        this.f70409r = set;
        this.f70411t = beanDeserializerBase.f70411t;
        this.f70410s = set2;
        this.f70408q = beanDeserializerBase.f70408q;
        this.f70407p = beanDeserializerBase.f70407p;
        this.f70404m = beanDeserializerBase.f70404m;
        this.f70415x = beanDeserializerBase.f70415x;
        this.f70412u = beanDeserializerBase.f70412u;
        this.f70399h = beanDeserializerBase.f70399h;
        this.f70405n = beanDeserializerBase.f70405n;
        this.f70417z = beanDeserializerBase.f70417z;
        this.f70406o = beanDeserializerBase.f70406o.m63914C(set, set2);
    }

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, boolean z2) {
        super(beanDeserializerBase.f70398g);
        this.f70398g = beanDeserializerBase.f70398g;
        this.f70400i = beanDeserializerBase.f70400i;
        this.f70401j = beanDeserializerBase.f70401j;
        this.f70402k = beanDeserializerBase.f70402k;
        this.f70403l = beanDeserializerBase.f70403l;
        this.f70406o = beanDeserializerBase.f70406o;
        this.f70413v = beanDeserializerBase.f70413v;
        this.f70409r = beanDeserializerBase.f70409r;
        this.f70411t = z2;
        this.f70410s = beanDeserializerBase.f70410s;
        this.f70408q = beanDeserializerBase.f70408q;
        this.f70407p = beanDeserializerBase.f70407p;
        this.f70417z = beanDeserializerBase.f70417z;
        this.f70404m = beanDeserializerBase.f70404m;
        this.f70415x = beanDeserializerBase.f70415x;
        this.f70412u = beanDeserializerBase.f70412u;
        this.f70399h = beanDeserializerBase.f70399h;
        this.f70405n = beanDeserializerBase.f70405n;
    }

    protected BeanDeserializerBase(BeanDeserializerBuilder beanDeserializerBuilder, BeanDescription beanDescription, BeanPropertyMap beanPropertyMap, Map map, Set set, boolean z2, Set set2, boolean z3) {
        super(beanDescription.m62966z());
        this.f70398g = beanDescription.m62966z();
        ValueInstantiator valueInstantiatorM63715v = beanDeserializerBuilder.m63715v();
        this.f70400i = valueInstantiatorM63715v;
        this.f70401j = null;
        this.f70402k = null;
        this.f70403l = null;
        this.f70406o = beanPropertyMap;
        this.f70413v = map;
        this.f70409r = set;
        this.f70411t = z2;
        this.f70410s = set2;
        this.f70408q = beanDeserializerBuilder.m63710q();
        List listM63712s = beanDeserializerBuilder.m63712s();
        ValueInjector[] valueInjectorArr = (listM63712s == null || listM63712s.isEmpty()) ? null : (ValueInjector[]) listM63712s.toArray(new ValueInjector[listM63712s.size()]);
        this.f70407p = valueInjectorArr;
        ObjectIdReader objectIdReaderM63713t = beanDeserializerBuilder.m63713t();
        this.f70417z = objectIdReaderM63713t;
        this.f70404m = this.f70415x != null || valueInstantiatorM63715v.mo63881m() || valueInstantiatorM63715v.mo63877g() || !valueInstantiatorM63715v.mo63880k();
        this.f70399h = beanDescription.mo62947g(null).m61773j();
        this.f70412u = z3;
        this.f70405n = !this.f70404m && valueInjectorArr == null && !z3 && objectIdReaderM63713t == null;
    }

    /* JADX INFO: renamed from: B0 */
    private JsonDeserializer m63657B0(DeserializationContext deserializationContext, JavaType javaType, AnnotatedWithParams annotatedWithParams) {
        BeanProperty.Std std = new BeanProperty.Std(f70397A, javaType, null, annotatedWithParams, PropertyMetadata.f70160k);
        TypeDeserializer typeDeserializerM62997i0 = (TypeDeserializer) javaType.m63136v();
        if (typeDeserializerM62997i0 == null) {
            typeDeserializerM62997i0 = deserializationContext.mo62982m().m62997i0(javaType);
        }
        JsonDeserializer jsonDeserializer = (JsonDeserializer) javaType.m63137w();
        JsonDeserializer jsonDeserializerM64269m0 = jsonDeserializer == null ? m64269m0(deserializationContext, javaType, std) : deserializationContext.m63066f0(jsonDeserializer, std, javaType);
        return typeDeserializerM62997i0 != null ? new TypeWrappedDeserializer(typeDeserializerM62997i0.mo64786g(std), jsonDeserializerM64269m0) : jsonDeserializerM64269m0;
    }

    /* JADX INFO: renamed from: d1 */
    private Throwable m63658d1(Throwable th, DeserializationContext deserializationContext) throws IOException {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        ClassUtil.m65523h0(th);
        boolean z2 = deserializationContext == null || deserializationContext.m63081u0(DeserializationFeature.WRAP_EXCEPTIONS);
        if (th instanceof IOException) {
            if (!z2 || !(th instanceof JacksonException)) {
                throw ((IOException) th);
            }
        } else if (!z2) {
            ClassUtil.m65527j0(th);
        }
        return th;
    }

    /* JADX INFO: renamed from: A0 */
    protected abstract Object mo63633A0(JsonParser jsonParser, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: C0 */
    protected NameTransformer m63659C0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws InvalidDefinitionException {
        NameTransformer nameTransformerMo62896f0;
        AnnotatedMember annotatedMemberMo62967a = settableBeanProperty.mo62967a();
        if (annotatedMemberMo62967a == null || (nameTransformerMo62896f0 = deserializationContext.m63043Q().mo62896f0(annotatedMemberMo62967a)) == null) {
            return null;
        }
        if (settableBeanProperty instanceof CreatorProperty) {
            deserializationContext.mo62987r(mo63688r0(), String.format("Cannot define Creator property \"%s\" as `@JsonUnwrapped`: combination not yet supported", settableBeanProperty.getName()));
        }
        return nameTransformerMo62896f0;
    }

    /* JADX INFO: renamed from: D0 */
    protected JsonDeserializer m63660D0(DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) {
        JsonDeserializer jsonDeserializer;
        synchronized (this) {
            HashMap map = this.f70414w;
            jsonDeserializer = map == null ? null : (JsonDeserializer) map.get(new ClassKey(obj.getClass()));
        }
        if (jsonDeserializer != null) {
            return jsonDeserializer;
        }
        JsonDeserializer jsonDeserializerM63039O = deserializationContext.m63039O(deserializationContext.m63017D(obj.getClass()));
        if (jsonDeserializerM63039O != null) {
            synchronized (this) {
                try {
                    if (this.f70414w == null) {
                        this.f70414w = new HashMap();
                    }
                    this.f70414w.put(new ClassKey(obj.getClass()), jsonDeserializerM63039O);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return jsonDeserializerM63039O;
    }

    /* JADX INFO: renamed from: E0 */
    protected BeanDeserializerBase m63661E0(DeserializationContext deserializationContext, AnnotationIntrospector annotationIntrospector, BeanDeserializerBase beanDeserializerBase, AnnotatedMember annotatedMember) {
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        JsonIgnoreProperties.Value valueMo62871M = annotationIntrospector.mo62871M(deserializationConfigMo62982m, annotatedMember);
        if (valueMo62871M.m61792k() && !this.f70411t) {
            beanDeserializerBase = beanDeserializerBase.mo63638g1(true);
        }
        Set setM61790g = valueMo62871M.m61790g();
        Set set = beanDeserializerBase.f70409r;
        if (setM61790g.isEmpty()) {
            setM61790g = set;
        } else if (set != null && !set.isEmpty()) {
            HashSet hashSet = new HashSet(set);
            hashSet.addAll(setM61790g);
            setM61790g = hashSet;
        }
        Set set2 = beanDeserializerBase.f70410s;
        Set setM65594b = IgnorePropertiesUtil.m65594b(set2, annotationIntrospector.mo62874P(deserializationConfigMo62982m, annotatedMember).m61812e());
        return (setM61790g == set && setM65594b == set2) ? beanDeserializerBase : beanDeserializerBase.mo63637f1(setM61790g, setM65594b);
    }

    /* JADX INFO: renamed from: F0 */
    protected Object m63662F0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Object obj2) {
        JsonDeserializer jsonDeserializerM63995b = this.f70417z.m63995b();
        if (jsonDeserializerM63995b.handledType() != obj2.getClass()) {
            obj2 = m63690y0(jsonParser, deserializationContext, obj2, jsonDeserializerM63995b);
        }
        ObjectIdReader objectIdReader = this.f70417z;
        deserializationContext.mo63037N(obj2, objectIdReader.f70554d, objectIdReader.f70555f).m64021b(obj);
        SettableBeanProperty settableBeanProperty = this.f70417z.f70557h;
        return settableBeanProperty != null ? settableBeanProperty.mo63770G(obj, obj2) : obj;
    }

    /* JADX INFO: renamed from: G0 */
    protected void m63663G0(BeanPropertyMap beanPropertyMap, SettableBeanProperty[] settableBeanPropertyArr, SettableBeanProperty settableBeanProperty, SettableBeanProperty settableBeanProperty2) {
        beanPropertyMap.m63924z(settableBeanProperty, settableBeanProperty2);
        if (settableBeanPropertyArr != null) {
            int length = settableBeanPropertyArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (settableBeanPropertyArr[i3] == settableBeanProperty) {
                    settableBeanPropertyArr[i3] = settableBeanProperty2;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    protected SettableBeanProperty m63664H0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) {
        Class clsM63133s;
        Class clsM65486E;
        JsonDeserializer jsonDeserializerMo63853x = settableBeanProperty.mo63853x();
        if ((jsonDeserializerMo63853x instanceof BeanDeserializerBase) && !((BeanDeserializerBase) jsonDeserializerMo63853x).mo63687q0().mo63880k() && (clsM65486E = ClassUtil.m65486E((clsM63133s = settableBeanProperty.getType().m63133s()))) != null && clsM65486E == this.f70398g.m63133s()) {
            for (Constructor<?> constructor : clsM63133s.getConstructors()) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (parameterTypes.length == 1 && clsM65486E.equals(parameterTypes[0])) {
                    if (deserializationContext.m63011A()) {
                        ClassUtil.m65520g(constructor, deserializationContext.m63083v0(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return new InnerClassProperty(settableBeanProperty, constructor);
                }
            }
        }
        return settableBeanProperty;
    }

    /* JADX INFO: renamed from: I0 */
    protected SettableBeanProperty m63665I0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws InvalidDefinitionException {
        String strMo63850u = settableBeanProperty.mo63850u();
        if (strMo63850u == null) {
            return settableBeanProperty;
        }
        SettableBeanProperty settableBeanPropertyFindBackReference = settableBeanProperty.mo63853x().findBackReference(strMo63850u);
        if (settableBeanPropertyFindBackReference == null) {
            return (SettableBeanProperty) deserializationContext.mo62987r(this.f70398g, String.format("Cannot handle managed/back reference %s: no back reference property found from type %s", ClassUtil.m65503V(strMo63850u), ClassUtil.m65488G(settableBeanProperty.getType())));
        }
        JavaType javaType = this.f70398g;
        JavaType type = settableBeanPropertyFindBackReference.getType();
        boolean zMo63101F = settableBeanProperty.getType().mo63101F();
        if (!type.m63133s().isAssignableFrom(javaType.m63133s())) {
            deserializationContext.mo62987r(this.f70398g, String.format("Cannot handle managed/back reference %s: back reference type (%s) not compatible with managed type (%s)", ClassUtil.m65503V(strMo63850u), ClassUtil.m65488G(type), javaType.m63133s().getName()));
        }
        return new ManagedReferenceProperty(settableBeanProperty, strMo63850u, settableBeanPropertyFindBackReference, zMo63101F);
    }

    /* JADX INFO: renamed from: J0 */
    protected SettableBeanProperty m63666J0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty, PropertyMetadata propertyMetadata) throws InvalidDefinitionException {
        PropertyMetadata.MergeInfo mergeInfoM63319d = propertyMetadata.m63319d();
        if (mergeInfoM63319d != null) {
            JsonDeserializer jsonDeserializerMo63853x = settableBeanProperty.mo63853x();
            Boolean boolSupportsUpdate = jsonDeserializerMo63853x.supportsUpdate(deserializationContext.mo62982m());
            if (boolSupportsUpdate == null) {
                if (mergeInfoM63319d.f70170b) {
                    return settableBeanProperty;
                }
            } else if (!boolSupportsUpdate.booleanValue()) {
                if (!mergeInfoM63319d.f70170b) {
                    deserializationContext.m63061a0(jsonDeserializerMo63853x);
                }
                return settableBeanProperty;
            }
            AnnotatedMember annotatedMember = mergeInfoM63319d.f70169a;
            annotatedMember.m64483i(deserializationContext.m63083v0(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            if (!(settableBeanProperty instanceof SetterlessProperty)) {
                settableBeanProperty = MergingSettableBeanProperty.m63986R(settableBeanProperty, annotatedMember);
            }
        }
        NullValueProvider nullValueProviderM64274p0 = m64274p0(deserializationContext, settableBeanProperty, propertyMetadata);
        return nullValueProviderM64274p0 != null ? settableBeanProperty.mo63772M(nullValueProviderM64274p0) : settableBeanProperty;
    }

    /* JADX INFO: renamed from: K0 */
    protected SettableBeanProperty m63667K0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) {
        ObjectIdInfo objectIdInfoMo63852w = settableBeanProperty.mo63852w();
        JsonDeserializer jsonDeserializerMo63853x = settableBeanProperty.mo63853x();
        return (objectIdInfoMo63852w == null && (jsonDeserializerMo63853x == null ? null : jsonDeserializerMo63853x.getObjectIdReader()) == null) ? settableBeanProperty : new ObjectIdReferenceProperty(settableBeanProperty, objectIdInfoMo63852w);
    }

    /* JADX INFO: renamed from: L0 */
    protected abstract BeanDeserializerBase mo63634L0();

    /* JADX INFO: renamed from: M0 */
    public Object m63668M0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonDeserializer jsonDeserializerM63691z0 = m63691z0();
        if (jsonDeserializerM63691z0 == null || this.f70400i.mo63873c()) {
            return this.f70400i.mo63886r(deserializationContext, jsonParser.mo62014i() == JsonToken.VALUE_TRUE);
        }
        Object objMo63863A = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63863A);
        }
        return objMo63863A;
    }

    /* JADX INFO: renamed from: N0 */
    public Object m63669N0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonParser.NumberType numberTypeMo61995Q = jsonParser.mo61995Q();
        if (numberTypeMo61995Q == JsonParser.NumberType.DOUBLE || numberTypeMo61995Q == JsonParser.NumberType.FLOAT) {
            JsonDeserializer jsonDeserializerM63691z0 = m63691z0();
            if (jsonDeserializerM63691z0 == null || this.f70400i.mo63874d()) {
                return this.f70400i.mo63887s(deserializationContext, jsonParser.mo62039v());
            }
            Object objMo63863A = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
            if (this.f70407p != null) {
                m63684c1(deserializationContext, objMo63863A);
            }
            return objMo63863A;
        }
        if (numberTypeMo61995Q != JsonParser.NumberType.BIG_DECIMAL) {
            return deserializationContext.m63063c0(handledType(), mo63687q0(), jsonParser, "no suitable creator method found to deserialize from Number value (%s)", jsonParser.mo61998W());
        }
        JsonDeserializer jsonDeserializerM63691z1 = m63691z0();
        if (jsonDeserializerM63691z1 == null || this.f70400i.mo63871a()) {
            return this.f70400i.mo63884p(deserializationContext, jsonParser.mo62038u());
        }
        Object objMo63863A2 = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z1.deserialize(jsonParser, deserializationContext));
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63863A2);
        }
        return objMo63863A2;
    }

    /* JADX INFO: renamed from: O0 */
    public Object m63670O0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (this.f70417z != null) {
            return m63672R0(jsonParser, deserializationContext);
        }
        JsonDeserializer jsonDeserializerM63691z0 = m63691z0();
        if (jsonDeserializerM63691z0 == null || this.f70400i.mo63878i()) {
            Object objMo62040w = jsonParser.mo62040w();
            return (objMo62040w == null || this.f70398g.m63112Q(objMo62040w.getClass())) ? objMo62040w : deserializationContext.m63074o0(this.f70398g, objMo62040w, jsonParser);
        }
        Object objMo63863A = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63863A);
        }
        return objMo63863A;
    }

    /* JADX INFO: renamed from: P0 */
    public Object m63671P0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (this.f70417z != null) {
            return m63672R0(jsonParser, deserializationContext);
        }
        JsonDeserializer jsonDeserializerM63691z0 = m63691z0();
        JsonParser.NumberType numberTypeMo61995Q = jsonParser.mo61995Q();
        if (numberTypeMo61995Q == JsonParser.NumberType.INT) {
            if (jsonDeserializerM63691z0 == null || this.f70400i.mo63875e()) {
                return this.f70400i.mo63888t(deserializationContext, jsonParser.mo61990J());
            }
            Object objMo63863A = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
            if (this.f70407p != null) {
                m63684c1(deserializationContext, objMo63863A);
            }
            return objMo63863A;
        }
        if (numberTypeMo61995Q == JsonParser.NumberType.LONG) {
            if (jsonDeserializerM63691z0 == null || this.f70400i.mo63875e()) {
                return this.f70400i.mo63889u(deserializationContext, jsonParser.mo61991K());
            }
            Object objMo63863A2 = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
            if (this.f70407p != null) {
                m63684c1(deserializationContext, objMo63863A2);
            }
            return objMo63863A2;
        }
        if (numberTypeMo61995Q != JsonParser.NumberType.BIG_INTEGER) {
            return deserializationContext.m63063c0(handledType(), mo63687q0(), jsonParser, "no suitable creator method found to deserialize from Number value (%s)", jsonParser.mo61998W());
        }
        if (jsonDeserializerM63691z0 == null || this.f70400i.mo63872b()) {
            return this.f70400i.mo63885q(deserializationContext, jsonParser.mo62020k());
        }
        Object objMo63863A3 = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63863A3);
        }
        return objMo63863A3;
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract Object mo63635Q0(JsonParser jsonParser, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: R0 */
    protected Object m63672R0(JsonParser jsonParser, DeserializationContext deserializationContext) throws UnresolvedForwardReference {
        Object objM63999f = this.f70417z.m63999f(jsonParser, deserializationContext);
        ObjectIdReader objectIdReader = this.f70417z;
        ReadableObjectId readableObjectIdMo63037N = deserializationContext.mo63037N(objM63999f, objectIdReader.f70554d, objectIdReader.f70555f);
        Object objM64025f = readableObjectIdMo63037N.m64025f();
        if (objM64025f != null) {
            return objM64025f;
        }
        throw new UnresolvedForwardReference(jsonParser, "Could not resolve Object Id [" + objM63999f + "] (for " + this.f70398g + ").", jsonParser.mo62030q(), readableObjectIdMo63037N);
    }

    /* JADX INFO: renamed from: S0 */
    protected Object m63673S0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonDeserializer jsonDeserializerM63691z0 = m63691z0();
        if (jsonDeserializerM63691z0 != null) {
            Object objMo63863A = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
            if (this.f70407p != null) {
                m63684c1(deserializationContext, objMo63863A);
            }
            return objMo63863A;
        }
        if (this.f70403l != null) {
            return mo63633A0(jsonParser, deserializationContext);
        }
        Class clsM63133s = this.f70398g.m63133s();
        return ClassUtil.m65498Q(clsM63133s) ? deserializationContext.m63063c0(clsM63133s, null, jsonParser, "non-static inner classes like this can only by instantiated using default, no-argument constructor", new Object[0]) : deserializationContext.m63063c0(clsM63133s, mo63687q0(), jsonParser, "cannot deserialize from Object value (no delegate- or property-based Creator)", new Object[0]);
    }

    /* JADX INFO: renamed from: T0 */
    public Object m63674T0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (this.f70417z != null) {
            return m63672R0(jsonParser, deserializationContext);
        }
        JsonDeserializer jsonDeserializerM63691z0 = m63691z0();
        if (jsonDeserializerM63691z0 == null || this.f70400i.mo63878i()) {
            return m64276r(jsonParser, deserializationContext);
        }
        Object objMo63863A = this.f70400i.mo63863A(deserializationContext, jsonDeserializerM63691z0.deserialize(jsonParser, deserializationContext));
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63863A);
        }
        return objMo63863A;
    }

    /* JADX INFO: renamed from: U0 */
    protected Object m63675U0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return mo63635Q0(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: V0 */
    protected JsonDeserializer m63676V0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) {
        Object objMo62908n;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (annotationIntrospectorM63043Q == null || (objMo62908n = annotationIntrospectorM63043Q.mo62908n(settableBeanProperty.mo62967a())) == null) {
            return null;
        }
        Converter converterM62981k = deserializationContext.m62981k(settableBeanProperty.mo62967a(), objMo62908n);
        JavaType javaTypeMo63984a = converterM62981k.mo63984a(deserializationContext.mo62983n());
        return new StdDelegatingDeserializer(converterM62981k, javaTypeMo63984a, deserializationContext.m63035M(javaTypeMo63984a));
    }

    /* JADX INFO: renamed from: W0 */
    public SettableBeanProperty m63677W0(PropertyName propertyName) {
        return m63678X0(propertyName.m63331c());
    }

    /* JADX INFO: renamed from: X0 */
    public SettableBeanProperty m63678X0(String str) {
        PropertyBasedCreator propertyBasedCreator;
        BeanPropertyMap beanPropertyMap = this.f70406o;
        SettableBeanProperty settableBeanPropertyM63917o = beanPropertyMap == null ? null : beanPropertyMap.m63917o(str);
        return (settableBeanPropertyM63917o != null || (propertyBasedCreator = this.f70403l) == null) ? settableBeanPropertyM63917o : propertyBasedCreator.m64003d(str);
    }

    /* JADX INFO: renamed from: Y0 */
    protected void m63679Y0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IgnoredPropertyException {
        if (deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES)) {
            throw IgnoredPropertyException.m64360y(jsonParser, obj, str, getKnownPropertyNames());
        }
        jsonParser.mo61985B1();
    }

    /* JADX INFO: renamed from: Z0 */
    protected Object m63680Z0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IOException {
        JsonDeserializer jsonDeserializerM63660D0 = m63660D0(deserializationContext, obj, tokenBuffer);
        if (jsonDeserializerM63660D0 == null) {
            if (tokenBuffer != null) {
                obj = m63681a1(deserializationContext, obj, tokenBuffer);
            }
            return jsonParser != null ? deserialize(jsonParser, deserializationContext, obj) : obj;
        }
        if (tokenBuffer != null) {
            tokenBuffer.mo61968w0();
            JsonParser jsonParserM65665p2 = tokenBuffer.m65665p2();
            jsonParserM65665p2.mo62019j1();
            obj = jsonDeserializerM63660D0.deserialize(jsonParserM65665p2, deserializationContext, obj);
        }
        return jsonParser != null ? jsonDeserializerM63660D0.deserialize(jsonParser, deserializationContext, obj) : obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        BeanPropertyMap beanPropertyMap;
        BeanPropertyMap beanPropertyMapM63912A;
        ObjectIdInfo objectIdInfoMo62862D;
        JavaType javaType;
        SettableBeanProperty settableBeanProperty;
        ObjectIdGenerator objectIdGeneratorM62985p;
        ObjectIdReader objectIdReaderM63994a = this.f70417z;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        JsonFormat.Shape shapeM61773j = null;
        AnnotatedMember annotatedMemberMo62967a = StdDeserializer.m64223G(beanProperty, annotationIntrospectorM63043Q) ? beanProperty.mo62967a() : null;
        if (annotatedMemberMo62967a != null && (objectIdInfoMo62862D = annotationIntrospectorM63043Q.mo62862D(annotatedMemberMo62967a)) != null) {
            ObjectIdInfo objectIdInfoMo62863E = annotationIntrospectorM63043Q.mo62863E(annotatedMemberMo62967a, objectIdInfoMo62862D);
            Class clsM64618c = objectIdInfoMo62863E.m64618c();
            ObjectIdResolver objectIdResolverM62986q = deserializationContext.m62986q(annotatedMemberMo62967a, objectIdInfoMo62863E);
            if (clsM64618c == ObjectIdGenerators.PropertyGenerator.class) {
                PropertyName propertyNameM64619d = objectIdInfoMo62863E.m64619d();
                SettableBeanProperty settableBeanPropertyM63677W0 = m63677W0(propertyNameM64619d);
                if (settableBeanPropertyM63677W0 == null) {
                    return (JsonDeserializer) deserializationContext.mo62987r(this.f70398g, String.format("Invalid Object Id definition for %s: cannot find property with name %s", ClassUtil.m65505X(handledType()), ClassUtil.m65502U(propertyNameM64619d)));
                }
                JavaType type = settableBeanPropertyM63677W0.getType();
                objectIdGeneratorM62985p = new PropertyBasedObjectIdGenerator(objectIdInfoMo62863E.m64621f());
                settableBeanProperty = settableBeanPropertyM63677W0;
                javaType = type;
            } else {
                javaType = deserializationContext.mo62983n().m65429N(deserializationContext.m63017D(clsM64618c), ObjectIdGenerator.class)[0];
                settableBeanProperty = null;
                objectIdGeneratorM62985p = deserializationContext.m62985p(annotatedMemberMo62967a, objectIdInfoMo62863E);
            }
            objectIdReaderM63994a = ObjectIdReader.m63994a(javaType, objectIdInfoMo62863E.m64619d(), objectIdGeneratorM62985p, deserializationContext.m63039O(javaType), settableBeanProperty, objectIdResolverM62986q);
        }
        BeanDeserializerBase beanDeserializerBaseMo63639h1 = (objectIdReaderM63994a == null || objectIdReaderM63994a == this.f70417z) ? this : mo63639h1(objectIdReaderM63994a);
        if (annotatedMemberMo62967a != null) {
            beanDeserializerBaseMo63639h1 = m63661E0(deserializationContext, annotationIntrospectorM63043Q, beanDeserializerBaseMo63639h1, annotatedMemberMo62967a);
        }
        JsonFormat.Value valueM64273o0 = m64273o0(deserializationContext, beanProperty, handledType());
        if (valueM64273o0 != null) {
            shapeM61773j = valueM64273o0.m61778p() ? valueM64273o0.m61773j() : null;
            Boolean boolM61769e = valueM64273o0.m61769e(JsonFormat.Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
            if (boolM61769e != null && (beanPropertyMapM63912A = (beanPropertyMap = this.f70406o).m63912A(boolM61769e.booleanValue())) != beanPropertyMap) {
                beanDeserializerBaseMo63639h1 = beanDeserializerBaseMo63639h1.mo63636e1(beanPropertyMapM63912A);
            }
        }
        if (shapeM61773j == null) {
            shapeM61773j = this.f70399h;
        }
        return shapeM61773j == JsonFormat.Shape.ARRAY ? beanDeserializerBaseMo63639h1.mo63634L0() : beanDeserializerBaseMo63639h1;
    }

    /* JADX INFO: renamed from: a1 */
    protected Object m63681a1(DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IgnoredPropertyException {
        tokenBuffer.mo61968w0();
        JsonParser jsonParserM65665p2 = tokenBuffer.m65665p2();
        while (jsonParserM65665p2.mo62019j1() != JsonToken.END_OBJECT) {
            String strMo62011h = jsonParserM65665p2.mo62011h();
            jsonParserM65665p2.mo62019j1();
            mo63689v0(jsonParserM65665p2, deserializationContext, obj, strMo62011h);
        }
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.ResolvableDeserializer
    /* JADX INFO: renamed from: b */
    public void mo63682b(DeserializationContext deserializationContext) throws InvalidDefinitionException {
        SettableBeanProperty[] settableBeanPropertyArrMo63869G;
        JsonDeserializer jsonDeserializerMo63853x;
        JsonDeserializer jsonDeserializerUnwrappingDeserializer;
        ExternalTypeHandler.Builder builderM63955d = null;
        if (this.f70400i.mo63877g()) {
            settableBeanPropertyArrMo63869G = this.f70400i.mo63869G(deserializationContext.mo62982m());
            if (this.f70409r != null || this.f70410s != null) {
                int length = settableBeanPropertyArrMo63869G.length;
                for (int i3 = 0; i3 < length; i3++) {
                    if (IgnorePropertiesUtil.m65595c(settableBeanPropertyArrMo63869G[i3].getName(), this.f70409r, this.f70410s)) {
                        settableBeanPropertyArrMo63869G[i3].mo63768E();
                    }
                }
            }
        } else {
            settableBeanPropertyArrMo63869G = null;
        }
        for (SettableBeanProperty settableBeanProperty : this.f70406o) {
            if (!settableBeanProperty.mo63855z()) {
                JsonDeserializer jsonDeserializerM63676V0 = m63676V0(deserializationContext, settableBeanProperty);
                if (jsonDeserializerM63676V0 == null) {
                    jsonDeserializerM63676V0 = deserializationContext.m63035M(settableBeanProperty.getType());
                }
                m63663G0(this.f70406o, settableBeanPropertyArrMo63869G, settableBeanProperty, settableBeanProperty.mo63773O(jsonDeserializerM63676V0));
            }
        }
        UnwrappedPropertyHandler unwrappedPropertyHandler = null;
        for (SettableBeanProperty settableBeanProperty2 : this.f70406o) {
            SettableBeanProperty settableBeanPropertyM63665I0 = m63665I0(deserializationContext, settableBeanProperty2.mo63773O(deserializationContext.m63065e0(settableBeanProperty2.mo63853x(), settableBeanProperty2, settableBeanProperty2.getType())));
            if (!(settableBeanPropertyM63665I0 instanceof ManagedReferenceProperty)) {
                settableBeanPropertyM63665I0 = m63667K0(deserializationContext, settableBeanPropertyM63665I0);
            }
            NameTransformer nameTransformerM63659C0 = m63659C0(deserializationContext, settableBeanPropertyM63665I0);
            if (nameTransformerM63659C0 == null || (jsonDeserializerUnwrappingDeserializer = (jsonDeserializerMo63853x = settableBeanPropertyM63665I0.mo63853x()).unwrappingDeserializer(nameTransformerM63659C0)) == jsonDeserializerMo63853x || jsonDeserializerUnwrappingDeserializer == null) {
                SettableBeanProperty settableBeanPropertyM63664H0 = m63664H0(deserializationContext, m63666J0(deserializationContext, settableBeanPropertyM63665I0, settableBeanPropertyM63665I0.getMetadata()));
                if (settableBeanPropertyM63664H0 != settableBeanProperty2) {
                    m63663G0(this.f70406o, settableBeanPropertyArrMo63869G, settableBeanProperty2, settableBeanPropertyM63664H0);
                }
                if (settableBeanPropertyM63664H0.mo63836A()) {
                    TypeDeserializer typeDeserializerMo63854y = settableBeanPropertyM63664H0.mo63854y();
                    if (typeDeserializerMo63854y.mo64790m() == JsonTypeInfo.EnumC9477As.EXTERNAL_PROPERTY) {
                        if (builderM63955d == null) {
                            builderM63955d = ExternalTypeHandler.m63955d(this.f70398g);
                        }
                        builderM63955d.m63964b(settableBeanPropertyM63664H0, typeDeserializerMo63854y);
                        this.f70406o.m63922x(settableBeanPropertyM63664H0);
                    }
                }
            } else {
                SettableBeanProperty settableBeanPropertyMo63773O = settableBeanPropertyM63665I0.mo63773O(jsonDeserializerUnwrappingDeserializer);
                if (unwrappedPropertyHandler == null) {
                    unwrappedPropertyHandler = new UnwrappedPropertyHandler();
                }
                unwrappedPropertyHandler.m64031a(settableBeanPropertyMo63773O);
                this.f70406o.m63922x(settableBeanPropertyMo63773O);
            }
        }
        SettableAnyProperty settableAnyProperty = this.f70408q;
        if (settableAnyProperty != null && !settableAnyProperty.m63833i()) {
            SettableAnyProperty settableAnyProperty2 = this.f70408q;
            this.f70408q = settableAnyProperty2.m63835k(m64269m0(deserializationContext, settableAnyProperty2.m63832g(), this.f70408q.m63831f()));
        }
        if (this.f70400i.mo63881m()) {
            JavaType javaTypeMo63868F = this.f70400i.mo63868F(deserializationContext.mo62982m());
            if (javaTypeMo63868F == null) {
                JavaType javaType = this.f70398g;
                deserializationContext.mo62987r(javaType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", ClassUtil.m65488G(javaType), ClassUtil.m65522h(this.f70400i)));
            }
            this.f70401j = m63657B0(deserializationContext, javaTypeMo63868F, this.f70400i.mo63867E());
        }
        if (this.f70400i.mo63879j()) {
            JavaType javaTypeMo63865C = this.f70400i.mo63865C(deserializationContext.mo62982m());
            if (javaTypeMo63865C == null) {
                JavaType javaType2 = this.f70398g;
                deserializationContext.mo62987r(javaType2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", ClassUtil.m65488G(javaType2), ClassUtil.m65522h(this.f70400i)));
            }
            this.f70402k = m63657B0(deserializationContext, javaTypeMo63865C, this.f70400i.mo63864B());
        }
        if (settableBeanPropertyArrMo63869G != null) {
            this.f70403l = PropertyBasedCreator.m64000b(deserializationContext, this.f70400i, settableBeanPropertyArrMo63869G, this.f70406o);
        }
        if (builderM63955d != null) {
            this.f70416y = builderM63955d.m63965c(this.f70406o);
            this.f70404m = true;
        }
        this.f70415x = unwrappedPropertyHandler;
        if (unwrappedPropertyHandler != null) {
            this.f70404m = true;
        }
        this.f70405n = this.f70405n && !this.f70404m;
    }

    /* JADX INFO: renamed from: b1 */
    protected void m63683b1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws JsonMappingException {
        if (IgnorePropertiesUtil.m65595c(str, this.f70409r, this.f70410s)) {
            m63679Y0(jsonParser, deserializationContext, obj, str);
            return;
        }
        SettableAnyProperty settableAnyProperty = this.f70408q;
        if (settableAnyProperty == null) {
            mo63689v0(jsonParser, deserializationContext, obj, str);
            return;
        }
        try {
            settableAnyProperty.m63829c(jsonParser, deserializationContext, obj, str);
        } catch (Exception e3) {
            m63685i1(e3, obj, str, deserializationContext);
        }
    }

    /* JADX INFO: renamed from: c1 */
    protected void m63684c1(DeserializationContext deserializationContext, Object obj) {
        for (ValueInjector valueInjector : this.f70407p) {
            valueInjector.m64035g(deserializationContext, obj);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        Object objMo62002Z;
        if (this.f70417z != null) {
            if (jsonParser.mo62008d() && (objMo62002Z = jsonParser.mo62002Z()) != null) {
                return m63662F0(jsonParser, deserializationContext, typeDeserializer.mo64784e(jsonParser, deserializationContext), objMo62002Z);
            }
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i != null) {
                if (jsonTokenMo62014i.m62070e()) {
                    return m63672R0(jsonParser, deserializationContext);
                }
                if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
                    jsonTokenMo62014i = jsonParser.mo62019j1();
                }
                if (jsonTokenMo62014i == JsonToken.FIELD_NAME && this.f70417z.m63998e() && this.f70417z.m63997d(jsonParser.mo62011h(), jsonParser)) {
                    return m63672R0(jsonParser, deserializationContext);
                }
            }
        }
        return typeDeserializer.mo64784e(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: e1 */
    public BeanDeserializerBase mo63636e1(BeanPropertyMap beanPropertyMap) {
        throw new UnsupportedOperationException("Class " + getClass().getName() + " does not override `withBeanProperties()`, needs to");
    }

    /* JADX INFO: renamed from: f1 */
    public abstract BeanDeserializerBase mo63637f1(Set set, Set set2);

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public SettableBeanProperty findBackReference(String str) {
        Map map = this.f70413v;
        if (map == null) {
            return null;
        }
        return (SettableBeanProperty) map.get(str);
    }

    /* JADX INFO: renamed from: g1 */
    public abstract BeanDeserializerBase mo63638g1(boolean z2);

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.DYNAMIC;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        try {
            return this.f70400i.mo63894z(deserializationContext);
        } catch (IOException e3) {
            return ClassUtil.m65521g0(deserializationContext, e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Collection getKnownPropertyNames() {
        ArrayList arrayList = new ArrayList();
        Iterator<SettableBeanProperty> it = this.f70406o.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getNullAccessPattern() {
        return AccessPattern.ALWAYS_NULL;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public ObjectIdReader getObjectIdReader() {
        return this.f70417z;
    }

    /* JADX INFO: renamed from: h1 */
    public abstract BeanDeserializerBase mo63639h1(ObjectIdReader objectIdReader);

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Class handledType() {
        return this.f70398g.m63133s();
    }

    /* JADX INFO: renamed from: i1 */
    public void m63685i1(Throwable th, Object obj, String str, DeserializationContext deserializationContext) throws JsonMappingException {
        throw JsonMappingException.m63149u(m63658d1(th, deserializationContext), obj, str);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    /* JADX INFO: renamed from: j1 */
    protected Object m63686j1(Throwable th, DeserializationContext deserializationContext) throws IOException {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        ClassUtil.m65523h0(th);
        if (th instanceof IOException) {
            throw ((IOException) th);
        }
        if (deserializationContext == null) {
            throw new IllegalArgumentException(th.getMessage(), th);
        }
        if (!deserializationContext.m63081u0(DeserializationFeature.WRAP_EXCEPTIONS)) {
            ClassUtil.m65527j0(th);
        }
        return deserializationContext.m63062b0(this.f70398g.m63133s(), null, th);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.POJO;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return this.f70400i;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: r0 */
    public JavaType mo63688r0() {
        return this.f70398g;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public abstract JsonDeserializer unwrappingDeserializer(NameTransformer nameTransformer);

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: v0 */
    protected void mo63689v0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IgnoredPropertyException {
        if (this.f70411t) {
            jsonParser.mo61985B1();
            return;
        }
        if (IgnorePropertiesUtil.m65595c(str, this.f70409r, this.f70410s)) {
            m63679Y0(jsonParser, deserializationContext, obj, str);
        }
        super.mo63689v0(jsonParser, deserializationContext, obj, str);
    }

    /* JADX INFO: renamed from: y0 */
    protected Object m63690y0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, JsonDeserializer jsonDeserializer) {
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        if (obj instanceof String) {
            tokenBufferM63090z.mo61914K1((String) obj);
        } else if (obj instanceof Long) {
            tokenBufferM63090z.mo61913K0(((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            tokenBufferM63090z.mo61909H0(((Integer) obj).intValue());
        } else {
            tokenBufferM63090z.mo61924W0(obj);
        }
        JsonParser jsonParserM65665p2 = tokenBufferM63090z.m65665p2();
        jsonParserM65665p2.mo62019j1();
        return jsonDeserializer.deserialize(jsonParserM65665p2, deserializationContext);
    }

    /* JADX INFO: renamed from: z0 */
    protected final JsonDeserializer m63691z0() {
        JsonDeserializer jsonDeserializer = this.f70401j;
        return jsonDeserializer == null ? this.f70402k : jsonDeserializer;
    }
}
