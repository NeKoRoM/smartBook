package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonInclude {

    /* JADX INFO: loaded from: classes12.dex */
    public enum Include {
        ALWAYS,
        NON_NULL,
        NON_ABSENT,
        NON_EMPTY,
        NON_DEFAULT,
        CUSTOM,
        USE_DEFAULTS
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class Value implements JacksonAnnotationValue<JsonInclude>, Serializable {

        /* JADX INFO: renamed from: g */
        protected static final Value f69302g;

        /* JADX INFO: renamed from: b */
        protected final Include f69303b;

        /* JADX INFO: renamed from: c */
        protected final Include f69304c;

        /* JADX INFO: renamed from: d */
        protected final Class f69305d;

        /* JADX INFO: renamed from: f */
        protected final Class f69306f;

        static {
            Include include = Include.USE_DEFAULTS;
            f69302g = new Value(include, include, null, null);
        }

        protected Value(Include include, Include include2, Class cls, Class cls2) {
            this.f69303b = include == null ? Include.USE_DEFAULTS : include;
            this.f69304c = include2 == null ? Include.USE_DEFAULTS : include2;
            this.f69305d = cls == Void.class ? null : cls;
            this.f69306f = cls2 == Void.class ? null : cls2;
        }

        /* JADX INFO: renamed from: a */
        public static Value m61794a(Include include, Include include2) {
            Include include3 = Include.USE_DEFAULTS;
            return ((include == include3 || include == null) && (include2 == include3 || include2 == null)) ? f69302g : new Value(include, include2, null, null);
        }

        /* JADX INFO: renamed from: b */
        public static Value m61795b(Include include, Include include2, Class cls, Class cls2) {
            if (cls == Void.class) {
                cls = null;
            }
            if (cls2 == Void.class) {
                cls2 = null;
            }
            Include include3 = Include.USE_DEFAULTS;
            return ((include == include3 || include == null) && (include2 == include3 || include2 == null) && cls == null && cls2 == null) ? f69302g : new Value(include, include2, cls, cls2);
        }

        /* JADX INFO: renamed from: c */
        public static Value m61796c() {
            return f69302g;
        }

        /* JADX INFO: renamed from: d */
        public static Value m61797d(JsonInclude jsonInclude) {
            if (jsonInclude == null) {
                return f69302g;
            }
            Include includeValue = jsonInclude.value();
            Include includeContent = jsonInclude.content();
            Include include = Include.USE_DEFAULTS;
            if (includeValue == include && includeContent == include) {
                return f69302g;
            }
            Class clsValueFilter = jsonInclude.valueFilter();
            if (clsValueFilter == Void.class) {
                clsValueFilter = null;
            }
            Class clsContentFilter = jsonInclude.contentFilter();
            return new Value(includeValue, includeContent, clsValueFilter, clsContentFilter != Void.class ? clsContentFilter : null);
        }

        /* JADX INFO: renamed from: j */
        public static Value m61798j(Value value, Value value2) {
            return value == null ? value2 : value.m61806o(value2);
        }

        /* JADX INFO: renamed from: k */
        public static Value m61799k(Value... valueArr) {
            Value value = null;
            for (Value valueM61806o : valueArr) {
                if (valueM61806o != null) {
                    if (value != null) {
                        valueM61806o = value.m61806o(valueM61806o);
                    }
                    value = valueM61806o;
                }
            }
            return value;
        }

        /* JADX INFO: renamed from: e */
        public Class m61800e() {
            return this.f69306f;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            Value value = (Value) obj;
            return value.f69303b == this.f69303b && value.f69304c == this.f69304c && value.f69305d == this.f69305d && value.f69306f == this.f69306f;
        }

        /* JADX INFO: renamed from: f */
        public Include m61801f() {
            return this.f69304c;
        }

        /* JADX INFO: renamed from: g */
        public Class m61802g() {
            return this.f69305d;
        }

        public int hashCode() {
            return (this.f69303b.hashCode() << 2) + this.f69304c.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public Include m61803i() {
            return this.f69303b;
        }

        /* JADX INFO: renamed from: m */
        public Value m61804m(Class cls) {
            Include include;
            if (cls == null || cls == Void.class) {
                include = Include.USE_DEFAULTS;
                cls = null;
            } else {
                include = Include.CUSTOM;
            }
            return m61795b(this.f69303b, include, this.f69305d, cls);
        }

        /* JADX INFO: renamed from: n */
        public Value m61805n(Include include) {
            return include == this.f69304c ? this : new Value(this.f69303b, include, this.f69305d, this.f69306f);
        }

        /* JADX INFO: renamed from: o */
        public Value m61806o(Value value) {
            if (value != null && value != f69302g) {
                Include include = value.f69303b;
                Include include2 = value.f69304c;
                Class cls = value.f69305d;
                Class cls2 = value.f69306f;
                Include include3 = this.f69303b;
                boolean z2 = (include == include3 || include == Include.USE_DEFAULTS) ? false : true;
                Include include4 = this.f69304c;
                boolean z3 = (include2 == include4 || include2 == Include.USE_DEFAULTS) ? false : true;
                Class cls3 = this.f69305d;
                boolean z4 = (cls == cls3 && cls2 == cls3) ? false : true;
                if (z2) {
                    return z3 ? new Value(include, include2, cls, cls2) : new Value(include, include4, cls, cls2);
                }
                if (z3) {
                    return new Value(include3, include2, cls, cls2);
                }
                if (z4) {
                    return new Value(include3, include4, cls, cls2);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Value m61807p(Include include) {
            return include == this.f69303b ? this : new Value(include, this.f69304c, this.f69305d, this.f69306f);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(80);
            sb.append("JsonInclude.Value(value=");
            sb.append(this.f69303b);
            sb.append(",content=");
            sb.append(this.f69304c);
            if (this.f69305d != null) {
                sb.append(",valueFilter=");
                sb.append(this.f69305d.getName());
                sb.append(".class");
            }
            if (this.f69306f != null) {
                sb.append(",contentFilter=");
                sb.append(this.f69306f.getName());
                sb.append(".class");
            }
            sb.append(')');
            return sb.toString();
        }
    }

    Include content() default Include.ALWAYS;

    Class contentFilter() default Void.class;

    Include value() default Include.ALWAYS;

    Class valueFilter() default Void.class;
}
