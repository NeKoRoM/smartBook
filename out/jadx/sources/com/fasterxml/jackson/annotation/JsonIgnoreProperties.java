package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonIgnoreProperties {

    /* JADX INFO: loaded from: classes8.dex */
    public static class Value implements JacksonAnnotationValue<JsonIgnoreProperties>, Serializable {

        /* JADX INFO: renamed from: h */
        protected static final Value f69288h = new Value(Collections.emptySet(), false, false, false, true);

        /* JADX INFO: renamed from: b */
        protected final Set f69289b;

        /* JADX INFO: renamed from: c */
        protected final boolean f69290c;

        /* JADX INFO: renamed from: d */
        protected final boolean f69291d;

        /* JADX INFO: renamed from: f */
        protected final boolean f69292f;

        /* JADX INFO: renamed from: g */
        protected final boolean f69293g;

        protected Value(Set set, boolean z2, boolean z3, boolean z4, boolean z5) {
            if (set == null) {
                this.f69289b = Collections.emptySet();
            } else {
                this.f69289b = set;
            }
            this.f69290c = z2;
            this.f69291d = z3;
            this.f69292f = z4;
            this.f69293g = z5;
        }

        /* JADX INFO: renamed from: a */
        private static Set m61782a(String[] strArr) {
            if (strArr == null || strArr.length == 0) {
                return Collections.emptySet();
            }
            HashSet hashSet = new HashSet(strArr.length);
            for (String str : strArr) {
                hashSet.add(str);
            }
            return hashSet;
        }

        /* JADX INFO: renamed from: b */
        private static boolean m61783b(Set set, boolean z2, boolean z3, boolean z4, boolean z5) {
            Value value = f69288h;
            if (z2 == value.f69290c && z3 == value.f69291d && z4 == value.f69292f && z5 == value.f69293g) {
                return set == null || set.size() == 0;
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        private static boolean m61784c(Value value, Value value2) {
            return value.f69290c == value2.f69290c && value.f69293g == value2.f69293g && value.f69291d == value2.f69291d && value.f69292f == value2.f69292f && value.f69289b.equals(value2.f69289b);
        }

        /* JADX INFO: renamed from: d */
        private static Set m61785d(Set set, Set set2) {
            if (set.isEmpty()) {
                return set2;
            }
            if (set2.isEmpty()) {
                return set;
            }
            HashSet hashSet = new HashSet(set.size() + set2.size());
            hashSet.addAll(set);
            hashSet.addAll(set2);
            return hashSet;
        }

        /* JADX INFO: renamed from: e */
        public static Value m61786e(Set set, boolean z2, boolean z3, boolean z4, boolean z5) {
            return m61783b(set, z2, z3, z4, z5) ? f69288h : new Value(set, z2, z3, z4, z5);
        }

        /* JADX INFO: renamed from: f */
        public static Value m61787f() {
            return f69288h;
        }

        /* JADX INFO: renamed from: j */
        public static Value m61788j(JsonIgnoreProperties jsonIgnoreProperties) {
            return jsonIgnoreProperties == null ? f69288h : m61786e(m61782a(jsonIgnoreProperties.value()), jsonIgnoreProperties.ignoreUnknown(), jsonIgnoreProperties.allowGetters(), jsonIgnoreProperties.allowSetters(), false);
        }

        /* JADX INFO: renamed from: m */
        public static Value m61789m(Value value, Value value2) {
            return value == null ? value2 : value.m61793n(value2);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && m61784c(this, (Value) obj);
        }

        /* JADX INFO: renamed from: g */
        public Set m61790g() {
            return this.f69292f ? Collections.emptySet() : this.f69289b;
        }

        public int hashCode() {
            return this.f69289b.size() + (this.f69290c ? 1 : -3) + (this.f69291d ? 3 : -7) + (this.f69292f ? 7 : -11) + (this.f69293g ? 11 : -13);
        }

        /* JADX INFO: renamed from: i */
        public Set m61791i() {
            return this.f69291d ? Collections.emptySet() : this.f69289b;
        }

        /* JADX INFO: renamed from: k */
        public boolean m61792k() {
            return this.f69290c;
        }

        /* JADX INFO: renamed from: n */
        public Value m61793n(Value value) {
            if (value == null || value == f69288h) {
                return this;
            }
            if (!value.f69293g) {
                return value;
            }
            if (m61784c(this, value)) {
                return this;
            }
            return m61786e(m61785d(this.f69289b, value.f69289b), this.f69290c || value.f69290c, this.f69291d || value.f69291d, this.f69292f || value.f69292f, true);
        }

        public String toString() {
            return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", this.f69289b, Boolean.valueOf(this.f69290c), Boolean.valueOf(this.f69291d), Boolean.valueOf(this.f69292f), Boolean.valueOf(this.f69293g));
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    String[] value() default {};
}
