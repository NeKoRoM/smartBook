package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonSetter {

    /* JADX INFO: loaded from: classes3.dex */
    public static class Value implements JacksonAnnotationValue<JsonSetter>, Serializable {

        /* JADX INFO: renamed from: d */
        protected static final Value f69314d;

        /* JADX INFO: renamed from: b */
        private final Nulls f69315b;

        /* JADX INFO: renamed from: c */
        private final Nulls f69316c;

        static {
            Nulls nulls = Nulls.DEFAULT;
            f69314d = new Value(nulls, nulls);
        }

        protected Value(Nulls nulls, Nulls nulls2) {
            this.f69315b = nulls;
            this.f69316c = nulls2;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m61814a(Nulls nulls, Nulls nulls2) {
            Nulls nulls3 = Nulls.DEFAULT;
            return nulls == nulls3 && nulls2 == nulls3;
        }

        /* JADX INFO: renamed from: b */
        public static Value m61815b(Nulls nulls, Nulls nulls2) {
            if (nulls == null) {
                nulls = Nulls.DEFAULT;
            }
            if (nulls2 == null) {
                nulls2 = Nulls.DEFAULT;
            }
            return m61814a(nulls, nulls2) ? f69314d : new Value(nulls, nulls2);
        }

        /* JADX INFO: renamed from: c */
        public static Value m61816c() {
            return f69314d;
        }

        /* JADX INFO: renamed from: d */
        public static Value m61817d(JsonSetter jsonSetter) {
            return jsonSetter == null ? f69314d : m61815b(jsonSetter.nulls(), jsonSetter.contentNulls());
        }

        /* JADX INFO: renamed from: e */
        public Nulls m61818e() {
            return this.f69316c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            Value value = (Value) obj;
            return value.f69315b == this.f69315b && value.f69316c == this.f69316c;
        }

        /* JADX INFO: renamed from: f */
        public Nulls m61819f() {
            Nulls nulls = this.f69316c;
            if (nulls == Nulls.DEFAULT) {
                return null;
            }
            return nulls;
        }

        /* JADX INFO: renamed from: g */
        public Nulls m61820g() {
            Nulls nulls = this.f69315b;
            if (nulls == Nulls.DEFAULT) {
                return null;
            }
            return nulls;
        }

        public int hashCode() {
            return this.f69315b.ordinal() + (this.f69316c.ordinal() << 2);
        }

        /* JADX INFO: renamed from: i */
        public Value m61821i(Value value) {
            if (value == null || value == f69314d) {
                return this;
            }
            Nulls nulls = value.f69315b;
            Nulls nulls2 = value.f69316c;
            Nulls nulls3 = Nulls.DEFAULT;
            if (nulls == nulls3) {
                nulls = this.f69315b;
            }
            if (nulls2 == nulls3) {
                nulls2 = this.f69316c;
            }
            return (nulls == this.f69315b && nulls2 == this.f69316c) ? this : m61815b(nulls, nulls2);
        }

        public String toString() {
            return String.format("JsonSetter.Value(valueNulls=%s,contentNulls=%s)", this.f69315b, this.f69316c);
        }
    }

    Nulls contentNulls() default Nulls.DEFAULT;

    Nulls nulls() default Nulls.DEFAULT;

    String value() default "";
}
