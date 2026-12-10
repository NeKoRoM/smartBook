package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;

/* JADX INFO: loaded from: classes5.dex */
public class PropertyBuilder {

    /* JADX INFO: renamed from: g */
    private static final Object f71217g = Boolean.FALSE;

    /* JADX INFO: renamed from: a */
    protected final SerializationConfig f71218a;

    /* JADX INFO: renamed from: b */
    protected final BeanDescription f71219b;

    /* JADX INFO: renamed from: c */
    protected final AnnotationIntrospector f71220c;

    /* JADX INFO: renamed from: d */
    protected Object f71221d;

    /* JADX INFO: renamed from: e */
    protected final JsonInclude.Value f71222e;

    /* JADX INFO: renamed from: f */
    protected final boolean f71223f;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.PropertyBuilder$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C95211 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71224a;

        static {
            int[] iArr = new int[JsonInclude.Include.values().length];
            f71224a = iArr;
            try {
                iArr[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71224a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71224a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71224a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71224a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71224a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public PropertyBuilder(SerializationConfig serializationConfig, BeanDescription beanDescription) {
        this.f71218a = serializationConfig;
        this.f71219b = beanDescription;
        JsonInclude.Value valueM61798j = JsonInclude.Value.m61798j(beanDescription.mo62955o(JsonInclude.Value.m61796c()), serializationConfig.m63518s(beanDescription.m62957q(), JsonInclude.Value.m61796c()));
        this.f71222e = JsonInclude.Value.m61798j(serializationConfig.m63533S(), valueM61798j);
        this.f71223f = valueM61798j.m61803i() == JsonInclude.Include.NON_DEFAULT;
        this.f71220c = serializationConfig.m63508g();
    }

    /* JADX INFO: renamed from: a */
    protected BeanPropertyWriter m65054a(BeanPropertyDefinition beanPropertyDefinition, AnnotatedMember annotatedMember, Annotations annotations, JavaType javaType, JsonSerializer jsonSerializer, TypeSerializer typeSerializer, JavaType javaType2, boolean z2, Object obj, Class[] clsArr) {
        return new BeanPropertyWriter(beanPropertyDefinition, annotatedMember, annotations, javaType, jsonSerializer, typeSerializer, javaType2, z2, obj, clsArr);
    }

    /* JADX INFO: renamed from: b */
    protected Object m65055b(Exception exc, String str, Object obj) {
        Throwable cause = exc;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        ClassUtil.m65523h0(cause);
        ClassUtil.m65527j0(cause);
        throw new IllegalArgumentException("Failed to get property '" + str + "' of default " + obj.getClass().getName() + " instance");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[PHI: r1 r7
      0x00ae: PHI (r1v4 boolean) = (r1v3 boolean), (r1v13 boolean), (r1v13 boolean) binds: [B:66:0x010e, B:35:0x009e, B:37:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x00ae: PHI (r7v7 java.lang.Object) = (r7v3 java.lang.Object), (r7v1 java.lang.Object), (r7v1 java.lang.Object) binds: [B:66:0x010e, B:35:0x009e, B:37:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    protected BeanPropertyWriter m65056c(SerializerProvider serializerProvider, BeanPropertyDefinition beanPropertyDefinition, JavaType javaType, JsonSerializer jsonSerializer, TypeSerializer typeSerializer, TypeSerializer typeSerializer2, AnnotatedMember annotatedMember, boolean z2) throws InvalidDefinitionException {
        JavaType javaType2;
        Object objM65460a;
        Object objM65058e;
        Object obj;
        boolean z3;
        boolean zMo63397o0 = false;
        try {
            JavaType javaTypeM65057d = m65057d(annotatedMember, z2, javaType);
            if (typeSerializer2 != null) {
                if (javaTypeM65057d == null) {
                    javaTypeM65057d = javaType;
                }
                if (javaTypeM65057d.mo63127m() == null) {
                    serializerProvider.m63402t0(this.f71219b, beanPropertyDefinition, "serialization type " + javaTypeM65057d + " has no content", new Object[0]);
                }
                JavaType javaTypeMo63116U = javaTypeM65057d.mo63116U(typeSerializer2);
                javaTypeMo63116U.mo63127m();
                javaType2 = javaTypeMo63116U;
            } else {
                javaType2 = javaTypeM65057d;
            }
            JavaType javaType3 = javaType2 == null ? javaType : javaType2;
            AnnotatedMember annotatedMemberM64564m = beanPropertyDefinition.m64564m();
            if (annotatedMemberM64564m == null) {
                return (BeanPropertyWriter) serializerProvider.m63402t0(this.f71219b, beanPropertyDefinition, "could not determine property type", new Object[0]);
            }
            JsonInclude.Value valueM61806o = this.f71218a.m63514o(javaType3.m63133s(), annotatedMemberM64564m.mo64414d(), this.f71222e).m61806o(beanPropertyDefinition.mo64559h());
            JsonInclude.Include includeM61803i = valueM61806o.m61803i();
            if (includeM61803i == JsonInclude.Include.USE_DEFAULTS) {
                includeM61803i = JsonInclude.Include.ALWAYS;
            }
            int i3 = C95211.f71224a[includeM61803i.ordinal()];
            Object objM65478b = null;
            if (i3 != 1) {
                if (i3 == 2) {
                    if (javaType3.mo62772c()) {
                        objM65460a = BeanPropertyWriter.f71186v;
                    } else {
                        obj = objM65478b;
                    }
                    z3 = true;
                } else if (i3 != 3) {
                    if (i3 != 4) {
                        zMo63397o0 = i3 == 5;
                        SerializationFeature serializationFeature = SerializationFeature.WRITE_EMPTY_JSON_ARRAYS;
                        if (!javaType3.mo63101F() || this.f71218a.m63354l0(serializationFeature)) {
                            z3 = zMo63397o0;
                            obj = objM65478b;
                        } else {
                            objM65460a = BeanPropertyWriter.f71186v;
                        }
                    } else {
                        objM65460a = serializerProvider.mo63396n0(beanPropertyDefinition, valueM61806o.m61802g());
                        if (objM65460a != null) {
                            zMo63397o0 = serializerProvider.mo63397o0(objM65460a);
                        }
                    }
                    obj = objM65460a;
                    z3 = zMo63397o0;
                } else {
                    objM65460a = BeanPropertyWriter.f71186v;
                }
                obj = objM65460a;
                z3 = true;
            } else {
                if (!this.f71223f || (objM65058e = m65058e()) == null) {
                    objM65478b = BeanUtil.m65478b(javaType3);
                    zMo63397o0 = true;
                } else {
                    if (serializerProvider.m63398p0(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                        annotatedMember.m64483i(this.f71218a.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    try {
                        objM65478b = annotatedMember.mo64452o(objM65058e);
                    } catch (Exception e3) {
                        m65055b(e3, beanPropertyDefinition.getName(), objM65058e);
                    }
                }
                if (objM65478b != null) {
                    if (objM65478b.getClass().isArray()) {
                        objM65460a = ArrayBuilders.m65460a(objM65478b);
                        obj = objM65460a;
                        z3 = zMo63397o0;
                    } else {
                        z3 = zMo63397o0;
                        obj = objM65478b;
                    }
                }
                obj = objM65478b;
                z3 = true;
            }
            Class[] clsArrMo64563l = beanPropertyDefinition.mo64563l();
            if (clsArrMo64563l == null) {
                clsArrMo64563l = this.f71219b.mo62945e();
            }
            BeanPropertyWriter beanPropertyWriterM65054a = m65054a(beanPropertyDefinition, annotatedMember, this.f71219b.mo62958r(), javaType, jsonSerializer, typeSerializer, javaType2, z3, obj, clsArrMo64563l);
            Object objMo62861C = this.f71220c.mo62861C(annotatedMember);
            if (objMo62861C != null) {
                beanPropertyWriterM65054a.mo64972n(serializerProvider.mo63410x0(annotatedMember, objMo62861C));
            }
            NameTransformer nameTransformerMo62896f0 = this.f71220c.mo62896f0(annotatedMember);
            return nameTransformerMo62896f0 != null ? beanPropertyWriterM65054a.m64964B(nameTransformerMo62896f0) : beanPropertyWriterM65054a;
        } catch (JsonMappingException e4) {
            return beanPropertyDefinition == null ? (BeanPropertyWriter) serializerProvider.mo62987r(javaType, ClassUtil.m65536o(e4)) : (BeanPropertyWriter) serializerProvider.m63402t0(this.f71219b, beanPropertyDefinition, ClassUtil.m65536o(e4), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    protected JavaType m65057d(Annotated annotated, boolean z2, JavaType javaType) {
        JavaType javaTypeMo62930y0 = this.f71220c.mo62930y0(this.f71218a, annotated, javaType);
        if (javaTypeMo62930y0 != javaType) {
            Class<?> clsM63133s = javaTypeMo62930y0.m63133s();
            Class<?> clsM63133s2 = javaType.m63133s();
            if (!clsM63133s.isAssignableFrom(clsM63133s2) && !clsM63133s2.isAssignableFrom(clsM63133s)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + annotated.getName() + "': class " + clsM63133s.getName() + " not a super-type of (declared) class " + clsM63133s2.getName());
            }
            javaType = javaTypeMo62930y0;
            z2 = true;
        }
        JsonSerialize.Typing typingMo62884Z = this.f71220c.mo62884Z(annotated);
        if (typingMo62884Z != null && typingMo62884Z != JsonSerialize.Typing.DEFAULT_TYPING) {
            z2 = typingMo62884Z == JsonSerialize.Typing.STATIC;
        }
        if (z2) {
            return javaType.mo63119X();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    protected Object m65058e() {
        Object objMo62939B = this.f71221d;
        if (objMo62939B == null) {
            objMo62939B = this.f71219b.mo62939B(this.f71218a.m63504b());
            if (objMo62939B == null) {
                objMo62939B = f71217g;
            }
            this.f71221d = objMo62939B;
        }
        if (objMo62939B == f71217g) {
            return null;
        }
        return this.f71221d;
    }
}
