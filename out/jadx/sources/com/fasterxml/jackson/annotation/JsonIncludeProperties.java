package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonIncludeProperties {

    /* JADX INFO: loaded from: classes5.dex */
    public static class Value implements JacksonAnnotationValue<JsonIncludeProperties>, Serializable {

        /* JADX INFO: renamed from: c */
        protected static final Value f69307c = new Value(null);

        /* JADX INFO: renamed from: b */
        protected final Set f69308b;

        protected Value(Set set) {
            this.f69308b = set;
        }

        /* JADX INFO: renamed from: a */
        private static Set m61808a(String[] strArr) {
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
        private static boolean m61809b(Set set, Set set2) {
            if (set == null) {
                return set2 == null;
            }
            return set.equals(set2);
        }

        /* JADX INFO: renamed from: c */
        public static Value m61810c() {
            return f69307c;
        }

        /* JADX INFO: renamed from: d */
        public static Value m61811d(JsonIncludeProperties jsonIncludeProperties) {
            return jsonIncludeProperties == null ? f69307c : new Value(m61808a(jsonIncludeProperties.value()));
        }

        /* JADX INFO: renamed from: e */
        public Set m61812e() {
            return this.f69308b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && m61809b(this.f69308b, ((Value) obj).f69308b);
        }

        /* JADX INFO: renamed from: f */
        public Value m61813f(Value value) {
            Set<String> setM61812e;
            if (value == null || (setM61812e = value.m61812e()) == null) {
                return this;
            }
            if (this.f69308b == null) {
                return value;
            }
            HashSet hashSet = new HashSet();
            for (String str : setM61812e) {
                if (this.f69308b.contains(str)) {
                    hashSet.add(str);
                }
            }
            return new Value(hashSet);
        }

        public int hashCode() {
            Set set = this.f69308b;
            if (set == null) {
                return 0;
            }
            return set.size();
        }

        public String toString() {
            return String.format("JsonIncludeProperties.Value(included=%s)", this.f69308b);
        }
    }

    String[] value() default {};
}
