package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jdk14.JDK14Util;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultAccessorNamingStrategy extends AccessorNamingStrategy {

    /* JADX INFO: renamed from: b */
    protected final MapperConfig f70897b;

    /* JADX INFO: renamed from: c */
    protected final AnnotatedClass f70898c;

    /* JADX INFO: renamed from: d */
    protected final BaseNameValidator f70899d;

    /* JADX INFO: renamed from: f */
    protected final boolean f70900f;

    /* JADX INFO: renamed from: g */
    protected final String f70901g;

    /* JADX INFO: renamed from: h */
    protected final String f70902h;

    /* JADX INFO: renamed from: i */
    protected final String f70903i;

    /* JADX INFO: loaded from: classes11.dex */
    public interface BaseNameValidator {
        /* JADX INFO: renamed from: a */
        boolean mo64590a(char c3, String str, int i3);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class FirstCharBasedValidator implements BaseNameValidator {

        /* JADX INFO: renamed from: a */
        private final boolean f70904a;

        /* JADX INFO: renamed from: b */
        private final boolean f70905b;

        @Override // com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy.BaseNameValidator
        /* JADX INFO: renamed from: a */
        public boolean mo64590a(char c3, String str, int i3) {
            if (Character.isLetter(c3)) {
                return this.f70904a || !Character.isLowerCase(c3);
            }
            return this.f70905b;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class Provider extends AccessorNamingStrategy.Provider implements Serializable {

        /* JADX INFO: renamed from: b */
        protected final String f70906b;

        /* JADX INFO: renamed from: c */
        protected final String f70907c;

        /* JADX INFO: renamed from: d */
        protected final String f70908d;

        /* JADX INFO: renamed from: f */
        protected final String f70909f;

        /* JADX INFO: renamed from: g */
        protected final BaseNameValidator f70910g;

        public Provider() {
            this("set", "with", "get", "is", null);
        }

        protected Provider(String str, String str2, String str3, String str4, BaseNameValidator baseNameValidator) {
            this.f70906b = str;
            this.f70907c = str2;
            this.f70908d = str3;
            this.f70909f = str4;
            this.f70910g = baseNameValidator;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy.Provider
        /* JADX INFO: renamed from: a */
        public AccessorNamingStrategy mo64409a(MapperConfig mapperConfig, AnnotatedClass annotatedClass, BeanDescription beanDescription) {
            AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63499E() ? mapperConfig.m63508g() : null;
            JsonPOJOBuilder.Value valueMo62865G = annotationIntrospectorM63508g != null ? annotationIntrospectorM63508g.mo62865G(annotatedClass) : null;
            return new DefaultAccessorNamingStrategy(mapperConfig, annotatedClass, valueMo62865G == null ? this.f70907c : valueMo62865G.f70248b, this.f70908d, this.f70909f, this.f70910g);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy.Provider
        /* JADX INFO: renamed from: b */
        public AccessorNamingStrategy mo64410b(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
            return new DefaultAccessorNamingStrategy(mapperConfig, annotatedClass, this.f70906b, this.f70908d, this.f70909f, this.f70910g);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy.Provider
        /* JADX INFO: renamed from: c */
        public AccessorNamingStrategy mo64411c(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
            return new RecordNaming(mapperConfig, annotatedClass);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class RecordNaming extends DefaultAccessorNamingStrategy {

        /* JADX INFO: renamed from: j */
        protected final Set f70911j;

        public RecordNaming(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
            super(mapperConfig, annotatedClass, null, "get", "is", null);
            this.f70911j = new HashSet();
            for (String str : JDK14Util.m64756b(annotatedClass.mo64414d())) {
                this.f70911j.add(str);
            }
        }

        @Override // com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy, com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
        /* JADX INFO: renamed from: c */
        public String mo64407c(AnnotatedMethod annotatedMethod, String str) {
            return this.f70911j.contains(str) ? str : super.mo64407c(annotatedMethod, str);
        }
    }

    protected DefaultAccessorNamingStrategy(MapperConfig mapperConfig, AnnotatedClass annotatedClass, String str, String str2, String str3, BaseNameValidator baseNameValidator) {
        this.f70897b = mapperConfig;
        this.f70898c = annotatedClass;
        this.f70900f = mapperConfig.m63500F(MapperFeature.USE_STD_BEAN_NAMING);
        this.f70903i = str;
        this.f70901g = str2;
        this.f70902h = str3;
        this.f70899d = baseNameValidator;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
    /* JADX INFO: renamed from: a */
    public String mo64405a(AnnotatedMethod annotatedMethod, String str) {
        if (this.f70902h == null) {
            return null;
        }
        Class clsMo64414d = annotatedMethod.mo64414d();
        if ((clsMo64414d == Boolean.class || clsMo64414d == Boolean.TYPE) && str.startsWith(this.f70902h)) {
            return this.f70900f ? m64589i(str, 2) : m64588g(str, 2);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
    /* JADX INFO: renamed from: b */
    public String mo64406b(AnnotatedMethod annotatedMethod, String str) {
        String str2 = this.f70903i;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        return this.f70900f ? m64589i(str, this.f70903i.length()) : m64588g(str, this.f70903i.length());
    }

    @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
    /* JADX INFO: renamed from: c */
    public String mo64407c(AnnotatedMethod annotatedMethod, String str) {
        String str2 = this.f70901g;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        if ("getCallbacks".equals(str)) {
            if (m64586e(annotatedMethod)) {
                return null;
            }
        } else if ("getMetaClass".equals(str) && m64587f(annotatedMethod)) {
            return null;
        }
        return this.f70900f ? m64589i(str, this.f70901g.length()) : m64588g(str, this.f70901g.length());
    }

    @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
    /* JADX INFO: renamed from: d */
    public String mo64408d(AnnotatedField annotatedField, String str) {
        return str;
    }

    /* JADX INFO: renamed from: e */
    protected boolean m64586e(AnnotatedMethod annotatedMethod) {
        Class clsMo64414d = annotatedMethod.mo64414d();
        if (!clsMo64414d.isArray()) {
            return false;
        }
        String name = clsMo64414d.getComponentType().getName();
        if (name.contains(".cglib")) {
            return name.startsWith("net.sf.cglib") || name.startsWith("org.hibernate.repackage.cglib") || name.startsWith("org.springframework.cglib");
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    protected boolean m64587f(AnnotatedMethod annotatedMethod) {
        return annotatedMethod.mo64414d().getName().startsWith("groovy.lang");
    }

    /* JADX INFO: renamed from: g */
    protected String m64588g(String str, int i3) {
        int length = str.length();
        if (length == i3) {
            return null;
        }
        char cCharAt = str.charAt(i3);
        BaseNameValidator baseNameValidator = this.f70899d;
        if (baseNameValidator != null && !baseNameValidator.mo64590a(cCharAt, str, i3)) {
            return null;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i3);
        }
        StringBuilder sb = new StringBuilder(length - i3);
        sb.append(lowerCase);
        while (true) {
            i3++;
            if (i3 >= length) {
                break;
            }
            char cCharAt2 = str.charAt(i3);
            char lowerCase2 = Character.toLowerCase(cCharAt2);
            if (cCharAt2 == lowerCase2) {
                sb.append((CharSequence) str, i3, length);
                break;
            }
            sb.append(lowerCase2);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    protected String m64589i(String str, int i3) {
        int length = str.length();
        if (length == i3) {
            return null;
        }
        char cCharAt = str.charAt(i3);
        BaseNameValidator baseNameValidator = this.f70899d;
        if (baseNameValidator != null && !baseNameValidator.mo64590a(cCharAt, str, i3)) {
            return null;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i3);
        }
        int i4 = i3 + 1;
        if (i4 < length && Character.isUpperCase(str.charAt(i4))) {
            return str.substring(i3);
        }
        StringBuilder sb = new StringBuilder(length - i3);
        sb.append(lowerCase);
        sb.append((CharSequence) str, i4, length);
        return sb.toString();
    }
}
