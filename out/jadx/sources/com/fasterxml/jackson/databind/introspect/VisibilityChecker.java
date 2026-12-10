package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public interface VisibilityChecker<T extends VisibilityChecker<T>> {

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.introspect.VisibilityChecker$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C95051 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70983a;

        static {
            int[] iArr = new int[PropertyAccessor.values().length];
            f70983a = iArr;
            try {
                iArr[PropertyAccessor.GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70983a[PropertyAccessor.SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70983a[PropertyAccessor.CREATOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70983a[PropertyAccessor.FIELD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70983a[PropertyAccessor.IS_GETTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70983a[PropertyAccessor.ALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class Std implements VisibilityChecker<Std>, Serializable {

        /* JADX INFO: renamed from: h */
        protected static final Std f70984h;

        /* JADX INFO: renamed from: i */
        protected static final Std f70985i;

        /* JADX INFO: renamed from: b */
        protected final JsonAutoDetect.Visibility f70986b;

        /* JADX INFO: renamed from: c */
        protected final JsonAutoDetect.Visibility f70987c;

        /* JADX INFO: renamed from: d */
        protected final JsonAutoDetect.Visibility f70988d;

        /* JADX INFO: renamed from: f */
        protected final JsonAutoDetect.Visibility f70989f;

        /* JADX INFO: renamed from: g */
        protected final JsonAutoDetect.Visibility f70990g;

        static {
            JsonAutoDetect.Visibility visibility = JsonAutoDetect.Visibility.PUBLIC_ONLY;
            JsonAutoDetect.Visibility visibility2 = JsonAutoDetect.Visibility.ANY;
            f70984h = new Std(visibility, visibility, visibility2, visibility2, visibility);
            f70985i = new Std(visibility, visibility, visibility, visibility, visibility);
        }

        public Std(JsonAutoDetect.Visibility visibility) {
            if (visibility != JsonAutoDetect.Visibility.DEFAULT) {
                this.f70986b = visibility;
                this.f70987c = visibility;
                this.f70988d = visibility;
                this.f70989f = visibility;
                this.f70990g = visibility;
                return;
            }
            Std std = f70984h;
            this.f70986b = std.f70986b;
            this.f70987c = std.f70987c;
            this.f70988d = std.f70988d;
            this.f70989f = std.f70989f;
            this.f70990g = std.f70990g;
        }

        public Std(JsonAutoDetect.Visibility visibility, JsonAutoDetect.Visibility visibility2, JsonAutoDetect.Visibility visibility3, JsonAutoDetect.Visibility visibility4, JsonAutoDetect.Visibility visibility5) {
            this.f70986b = visibility;
            this.f70987c = visibility2;
            this.f70988d = visibility3;
            this.f70989f = visibility4;
            this.f70990g = visibility5;
        }

        /* JADX INFO: renamed from: p */
        private JsonAutoDetect.Visibility m64736p(JsonAutoDetect.Visibility visibility, JsonAutoDetect.Visibility visibility2) {
            return visibility2 == JsonAutoDetect.Visibility.DEFAULT ? visibility : visibility2;
        }

        /* JADX INFO: renamed from: r */
        public static Std m64737r() {
            return f70985i;
        }

        /* JADX INFO: renamed from: s */
        public static Std m64738s() {
            return f70984h;
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public Std mo64726d(JsonAutoDetect.Visibility visibility) {
            if (visibility == JsonAutoDetect.Visibility.DEFAULT) {
                visibility = f70984h.f70989f;
            }
            JsonAutoDetect.Visibility visibility2 = visibility;
            return this.f70989f == visibility2 ? this : new Std(this.f70986b, this.f70987c, this.f70988d, visibility2, this.f70990g);
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Std mo64732k(JsonAutoDetect.Visibility visibility) {
            if (visibility == JsonAutoDetect.Visibility.DEFAULT) {
                visibility = f70984h.f70990g;
            }
            JsonAutoDetect.Visibility visibility2 = visibility;
            return this.f70990g == visibility2 ? this : new Std(this.f70986b, this.f70987c, this.f70988d, this.f70989f, visibility2);
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Std mo64730i(JsonAutoDetect.Visibility visibility) {
            if (visibility == JsonAutoDetect.Visibility.DEFAULT) {
                visibility = f70984h.f70986b;
            }
            JsonAutoDetect.Visibility visibility2 = visibility;
            return this.f70986b == visibility2 ? this : new Std(visibility2, this.f70987c, this.f70988d, this.f70989f, this.f70990g);
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public Std mo64729g(JsonAutoDetect.Visibility visibility) {
            if (visibility == JsonAutoDetect.Visibility.DEFAULT) {
                visibility = f70984h.f70987c;
            }
            JsonAutoDetect.Visibility visibility2 = visibility;
            return this.f70987c == visibility2 ? this : new Std(this.f70986b, visibility2, this.f70988d, this.f70989f, this.f70990g);
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public Std mo64723a(JsonAutoDetect.Value value) {
            return value != null ? m64746q(m64736p(this.f70986b, value.m61754d()), m64736p(this.f70987c, value.m61755e()), m64736p(this.f70988d, value.m61756f()), m64736p(this.f70989f, value.m61752b()), m64736p(this.f70990g, value.m61753c())) : this;
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public Std mo64735o(JsonAutoDetect.Visibility visibility) {
            if (visibility == JsonAutoDetect.Visibility.DEFAULT) {
                visibility = f70984h.f70988d;
            }
            JsonAutoDetect.Visibility visibility2 = visibility;
            return this.f70988d == visibility2 ? this : new Std(this.f70986b, this.f70987c, visibility2, this.f70989f, this.f70990g);
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public Std mo64727e(PropertyAccessor propertyAccessor, JsonAutoDetect.Visibility visibility) {
            switch (C95051.f70983a[propertyAccessor.ordinal()]) {
                case 1:
                    return mo64730i(visibility);
                case 2:
                    return mo64735o(visibility);
                case 3:
                    return mo64726d(visibility);
                case 4:
                    return mo64732k(visibility);
                case 5:
                    return mo64729g(visibility);
                case 6:
                    return m64752y(visibility);
                default:
                    return this;
            }
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: b */
        public boolean mo64724b(AnnotatedMember annotatedMember) {
            return m64747t(annotatedMember.mo64451n());
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: c */
        public boolean mo64725c(AnnotatedMethod annotatedMethod) {
            return m64750w(annotatedMethod.mo64412b());
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: j */
        public boolean mo64731j(AnnotatedMethod annotatedMethod) {
            return m64749v(annotatedMethod.mo64412b());
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: m */
        public boolean mo64733m(AnnotatedField annotatedField) {
            return m64748u(annotatedField.mo64412b());
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: n */
        public boolean mo64734n(AnnotatedMethod annotatedMethod) {
            return m64751x(annotatedMethod.mo64412b());
        }

        /* JADX INFO: renamed from: q */
        protected Std m64746q(JsonAutoDetect.Visibility visibility, JsonAutoDetect.Visibility visibility2, JsonAutoDetect.Visibility visibility3, JsonAutoDetect.Visibility visibility4, JsonAutoDetect.Visibility visibility5) {
            return (visibility == this.f70986b && visibility2 == this.f70987c && visibility3 == this.f70988d && visibility4 == this.f70989f && visibility5 == this.f70990g) ? this : new Std(visibility, visibility2, visibility3, visibility4, visibility5);
        }

        /* JADX INFO: renamed from: t */
        public boolean m64747t(Member member) {
            return this.f70989f.m61757a(member);
        }

        public String toString() {
            return String.format("[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]", this.f70986b, this.f70987c, this.f70988d, this.f70989f, this.f70990g);
        }

        /* JADX INFO: renamed from: u */
        public boolean m64748u(Field field) {
            return this.f70990g.m61757a(field);
        }

        /* JADX INFO: renamed from: v */
        public boolean m64749v(Method method) {
            return this.f70986b.m61757a(method);
        }

        /* JADX INFO: renamed from: w */
        public boolean m64750w(Method method) {
            return this.f70987c.m61757a(method);
        }

        /* JADX INFO: renamed from: x */
        public boolean m64751x(Method method) {
            return this.f70988d.m61757a(method);
        }

        /* JADX INFO: renamed from: y */
        public Std m64752y(JsonAutoDetect.Visibility visibility) {
            return visibility == JsonAutoDetect.Visibility.DEFAULT ? f70984h : new Std(visibility);
        }

        @Override // com.fasterxml.jackson.databind.introspect.VisibilityChecker
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public Std mo64728f(JsonAutoDetect jsonAutoDetect) {
            return jsonAutoDetect != null ? m64746q(m64736p(this.f70986b, jsonAutoDetect.getterVisibility()), m64736p(this.f70987c, jsonAutoDetect.isGetterVisibility()), m64736p(this.f70988d, jsonAutoDetect.setterVisibility()), m64736p(this.f70989f, jsonAutoDetect.creatorVisibility()), m64736p(this.f70990g, jsonAutoDetect.fieldVisibility())) : this;
        }
    }

    /* JADX INFO: renamed from: a */
    VisibilityChecker mo64723a(JsonAutoDetect.Value value);

    /* JADX INFO: renamed from: b */
    boolean mo64724b(AnnotatedMember annotatedMember);

    /* JADX INFO: renamed from: c */
    boolean mo64725c(AnnotatedMethod annotatedMethod);

    /* JADX INFO: renamed from: d */
    VisibilityChecker mo64726d(JsonAutoDetect.Visibility visibility);

    /* JADX INFO: renamed from: e */
    VisibilityChecker mo64727e(PropertyAccessor propertyAccessor, JsonAutoDetect.Visibility visibility);

    /* JADX INFO: renamed from: f */
    VisibilityChecker mo64728f(JsonAutoDetect jsonAutoDetect);

    /* JADX INFO: renamed from: g */
    VisibilityChecker mo64729g(JsonAutoDetect.Visibility visibility);

    /* JADX INFO: renamed from: i */
    VisibilityChecker mo64730i(JsonAutoDetect.Visibility visibility);

    /* JADX INFO: renamed from: j */
    boolean mo64731j(AnnotatedMethod annotatedMethod);

    /* JADX INFO: renamed from: k */
    VisibilityChecker mo64732k(JsonAutoDetect.Visibility visibility);

    /* JADX INFO: renamed from: m */
    boolean mo64733m(AnnotatedField annotatedField);

    /* JADX INFO: renamed from: n */
    boolean mo64734n(AnnotatedMethod annotatedMethod);

    /* JADX INFO: renamed from: o */
    VisibilityChecker mo64735o(JsonAutoDetect.Visibility visibility);
}
