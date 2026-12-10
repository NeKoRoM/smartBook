package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes7.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonAutoDetect {

    /* JADX INFO: renamed from: com.fasterxml.jackson.annotation.JsonAutoDetect$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C94761 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f69234a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f69235b;

        static {
            int[] iArr = new int[PropertyAccessor.values().length];
            f69235b = iArr;
            try {
                iArr[PropertyAccessor.CREATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69235b[PropertyAccessor.FIELD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69235b[PropertyAccessor.GETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69235b[PropertyAccessor.IS_GETTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69235b[PropertyAccessor.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f69235b[PropertyAccessor.SETTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f69235b[PropertyAccessor.ALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[Visibility.values().length];
            f69234a = iArr2;
            try {
                iArr2[Visibility.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f69234a[Visibility.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f69234a[Visibility.NON_PRIVATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f69234a[Visibility.PROTECTED_AND_PUBLIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f69234a[Visibility.PUBLIC_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class Value implements JacksonAnnotationValue<JsonAutoDetect>, Serializable {

        /* JADX INFO: renamed from: h */
        private static final Visibility f69236h;

        /* JADX INFO: renamed from: i */
        protected static final Value f69237i;

        /* JADX INFO: renamed from: j */
        protected static final Value f69238j;

        /* JADX INFO: renamed from: b */
        protected final Visibility f69239b;

        /* JADX INFO: renamed from: c */
        protected final Visibility f69240c;

        /* JADX INFO: renamed from: d */
        protected final Visibility f69241d;

        /* JADX INFO: renamed from: f */
        protected final Visibility f69242f;

        /* JADX INFO: renamed from: g */
        protected final Visibility f69243g;

        static {
            Visibility visibility = Visibility.PUBLIC_ONLY;
            f69236h = visibility;
            f69237i = new Value(visibility, visibility, visibility, Visibility.ANY, visibility);
            Visibility visibility2 = Visibility.DEFAULT;
            f69238j = new Value(visibility2, visibility2, visibility2, visibility2, visibility2);
        }

        private Value(Visibility visibility, Visibility visibility2, Visibility visibility3, Visibility visibility4, Visibility visibility5) {
            this.f69239b = visibility;
            this.f69240c = visibility2;
            this.f69241d = visibility3;
            this.f69242f = visibility4;
            this.f69243g = visibility5;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m61751a(Value value, Value value2) {
            return value.f69239b == value2.f69239b && value.f69240c == value2.f69240c && value.f69241d == value2.f69241d && value.f69242f == value2.f69242f && value.f69243g == value2.f69243g;
        }

        /* JADX INFO: renamed from: b */
        public Visibility m61752b() {
            return this.f69243g;
        }

        /* JADX INFO: renamed from: c */
        public Visibility m61753c() {
            return this.f69239b;
        }

        /* JADX INFO: renamed from: d */
        public Visibility m61754d() {
            return this.f69240c;
        }

        /* JADX INFO: renamed from: e */
        public Visibility m61755e() {
            return this.f69241d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && m61751a(this, (Value) obj);
        }

        /* JADX INFO: renamed from: f */
        public Visibility m61756f() {
            return this.f69242f;
        }

        public int hashCode() {
            return ((this.f69239b.ordinal() + 1) ^ (((this.f69240c.ordinal() * 3) - (this.f69241d.ordinal() * 7)) + (this.f69242f.ordinal() * 11))) ^ (this.f69243g.ordinal() * 13);
        }

        public String toString() {
            return String.format("JsonAutoDetect.Value(fields=%s,getters=%s,isGetters=%s,setters=%s,creators=%s)", this.f69239b, this.f69240c, this.f69241d, this.f69242f, this.f69243g);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum Visibility {
        ANY,
        NON_PRIVATE,
        PROTECTED_AND_PUBLIC,
        PUBLIC_ONLY,
        NONE,
        DEFAULT;

        /* JADX INFO: renamed from: a */
        public boolean m61757a(Member member) {
            int i3 = C94761.f69234a[ordinal()];
            if (i3 == 1) {
                return true;
            }
            if (i3 == 3) {
                return !Modifier.isPrivate(member.getModifiers());
            }
            if (i3 != 4) {
                if (i3 != 5) {
                    return false;
                }
            } else if (Modifier.isProtected(member.getModifiers())) {
                return true;
            }
            return Modifier.isPublic(member.getModifiers());
        }
    }

    Visibility creatorVisibility() default Visibility.DEFAULT;

    Visibility fieldVisibility() default Visibility.DEFAULT;

    Visibility getterVisibility() default Visibility.DEFAULT;

    Visibility isGetterVisibility() default Visibility.DEFAULT;

    Visibility setterVisibility() default Visibility.DEFAULT;
}
