package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface JacksonInject {

    /* JADX INFO: loaded from: classes.dex */
    public static class Value implements JacksonAnnotationValue<JacksonInject>, Serializable {

        /* JADX INFO: renamed from: d */
        protected static final Value f69231d = new Value(null, null);

        /* JADX INFO: renamed from: b */
        protected final Object f69232b;

        /* JADX INFO: renamed from: c */
        protected final Boolean f69233c;

        protected Value(Object obj, Boolean bool) {
            this.f69232b = obj;
            this.f69233c = bool;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m61741a(Object obj, Boolean bool) {
            return obj == null && bool == null;
        }

        /* JADX INFO: renamed from: b */
        public static Value m61742b(Object obj, Boolean bool) {
            if ("".equals(obj)) {
                obj = null;
            }
            return m61741a(obj, bool) ? f69231d : new Value(obj, bool);
        }

        /* JADX INFO: renamed from: c */
        public static Value m61743c(Object obj) {
            return m61742b(obj, null);
        }

        /* JADX INFO: renamed from: d */
        public static Value m61744d(JacksonInject jacksonInject) {
            return jacksonInject == null ? f69231d : m61742b(jacksonInject.value(), jacksonInject.useInput().m61840a());
        }

        /* JADX INFO: renamed from: e */
        public Object m61745e() {
            return this.f69232b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == getClass()) {
                Value value = (Value) obj;
                if (OptBoolean.m61839b(this.f69233c, value.f69233c)) {
                    Object obj2 = this.f69232b;
                    if (obj2 == null) {
                        return value.f69232b == null;
                    }
                    return obj2.equals(value.f69232b);
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public Boolean m61746f() {
            return this.f69233c;
        }

        /* JADX INFO: renamed from: g */
        public boolean m61747g() {
            return this.f69232b != null;
        }

        public int hashCode() {
            Object obj = this.f69232b;
            int iHashCode = obj != null ? 1 + obj.hashCode() : 1;
            Boolean bool = this.f69233c;
            return bool != null ? iHashCode + bool.hashCode() : iHashCode;
        }

        /* JADX INFO: renamed from: i */
        public boolean m61748i(boolean z2) {
            Boolean bool = this.f69233c;
            return bool == null ? z2 : bool.booleanValue();
        }

        /* JADX INFO: renamed from: j */
        public Value m61749j(Object obj) {
            if (obj == null) {
                if (this.f69232b == null) {
                    return this;
                }
            } else if (obj.equals(this.f69232b)) {
                return this;
            }
            return new Value(obj, this.f69233c);
        }

        /* JADX INFO: renamed from: k */
        public Value m61750k(Boolean bool) {
            if (bool == null) {
                if (this.f69233c == null) {
                    return this;
                }
            } else if (bool.equals(this.f69233c)) {
                return this;
            }
            return new Value(this.f69232b, bool);
        }

        public String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.f69232b, this.f69233c);
        }
    }

    OptBoolean useInput() default OptBoolean.DEFAULT;

    String value() default "";
}
