package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AccessorNamingStrategy {

    /* JADX INFO: loaded from: classes7.dex */
    public static class Base extends AccessorNamingStrategy implements Serializable {
        @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
        /* JADX INFO: renamed from: a */
        public String mo64405a(AnnotatedMethod annotatedMethod, String str) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
        /* JADX INFO: renamed from: b */
        public String mo64406b(AnnotatedMethod annotatedMethod, String str) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
        /* JADX INFO: renamed from: c */
        public String mo64407c(AnnotatedMethod annotatedMethod, String str) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy
        /* JADX INFO: renamed from: d */
        public String mo64408d(AnnotatedField annotatedField, String str) {
            return str;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class Provider implements Serializable {
        /* JADX INFO: renamed from: a */
        public abstract AccessorNamingStrategy mo64409a(MapperConfig mapperConfig, AnnotatedClass annotatedClass, BeanDescription beanDescription);

        /* JADX INFO: renamed from: b */
        public abstract AccessorNamingStrategy mo64410b(MapperConfig mapperConfig, AnnotatedClass annotatedClass);

        /* JADX INFO: renamed from: c */
        public abstract AccessorNamingStrategy mo64411c(MapperConfig mapperConfig, AnnotatedClass annotatedClass);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo64405a(AnnotatedMethod annotatedMethod, String str);

    /* JADX INFO: renamed from: b */
    public abstract String mo64406b(AnnotatedMethod annotatedMethod, String str);

    /* JADX INFO: renamed from: c */
    public abstract String mo64407c(AnnotatedMethod annotatedMethod, String str);

    /* JADX INFO: renamed from: d */
    public abstract String mo64408d(AnnotatedField annotatedField, String str);
}
