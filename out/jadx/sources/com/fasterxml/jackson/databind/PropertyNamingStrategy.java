package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class PropertyNamingStrategy implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final PropertyNamingStrategy f70183b = new PropertyNamingStrategy();

    /* JADX INFO: renamed from: c */
    public static final PropertyNamingStrategy f70184c;

    /* JADX INFO: renamed from: d */
    public static final PropertyNamingStrategy f70185d;

    /* JADX INFO: renamed from: f */
    public static final PropertyNamingStrategy f70186f;

    /* JADX INFO: renamed from: g */
    public static final PropertyNamingStrategy f70187g;

    /* JADX INFO: renamed from: h */
    public static final PropertyNamingStrategy f70188h;

    /* JADX INFO: renamed from: i */
    public static final PropertyNamingStrategy f70189i;

    /* JADX INFO: renamed from: j */
    public static final PropertyNamingStrategy f70190j;

    /* JADX INFO: loaded from: classes7.dex */
    @Deprecated
    public static class KebabCaseStrategy extends PropertyNamingStrategyBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy.PropertyNamingStrategyBase
        /* JADX INFO: renamed from: e */
        public String mo63345e(String str) {
            return PropertyNamingStrategyBase.m63346f(str, '-');
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static class LowerCaseStrategy extends PropertyNamingStrategyBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy.PropertyNamingStrategyBase
        /* JADX INFO: renamed from: e */
        public String mo63345e(String str) {
            return str.toLowerCase();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Deprecated
    public static class LowerCaseWithUnderscoresStrategy extends SnakeCaseStrategy {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Deprecated
    public static class LowerDotCaseStrategy extends PropertyNamingStrategyBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy.PropertyNamingStrategyBase
        /* JADX INFO: renamed from: e */
        public String mo63345e(String str) {
            return PropertyNamingStrategyBase.m63346f(str, '.');
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Deprecated
    public static class PascalCaseStrategy extends UpperCamelCaseStrategy {
    }

    @Deprecated
    public static abstract class PropertyNamingStrategyBase extends PropertyNamingStrategy {
        /* JADX INFO: renamed from: f */
        protected static String m63346f(String str, char c3) {
            int length;
            if (str == null || (length = str.length()) == 0) {
                return str;
            }
            StringBuilder sb = new StringBuilder((length >> 1) + length);
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                char lowerCase = Character.toLowerCase(cCharAt);
                if (lowerCase == cCharAt) {
                    if (i3 > 1) {
                        sb.insert(sb.length() - 1, c3);
                    }
                    i3 = 0;
                } else {
                    if (i3 == 0 && i4 > 0) {
                        sb.append(c3);
                    }
                    i3++;
                }
                sb.append(lowerCase);
            }
            return sb.toString();
        }

        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: a */
        public String mo63340a(MapperConfig mapperConfig, AnnotatedParameter annotatedParameter, String str) {
            return mo63345e(str);
        }

        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: b */
        public String mo63341b(MapperConfig mapperConfig, AnnotatedField annotatedField, String str) {
            return mo63345e(str);
        }

        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: c */
        public String mo63342c(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String str) {
            return mo63345e(str);
        }

        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: d */
        public String mo63343d(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String str) {
            return mo63345e(str);
        }

        /* JADX INFO: renamed from: e */
        public abstract String mo63345e(String str);
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Deprecated
    public static class SnakeCaseStrategy extends PropertyNamingStrategyBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy.PropertyNamingStrategyBase
        /* JADX INFO: renamed from: e */
        public String mo63345e(String str) {
            if (str == null) {
                return str;
            }
            int length = str.length();
            StringBuilder sb = new StringBuilder(length * 2);
            int i3 = 0;
            boolean z2 = false;
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                if (i4 > 0 || cCharAt != '_') {
                    if (Character.isUpperCase(cCharAt)) {
                        if (!z2 && i3 > 0 && sb.charAt(i3 - 1) != '_') {
                            sb.append('_');
                            i3++;
                        }
                        cCharAt = Character.toLowerCase(cCharAt);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb.append(cCharAt);
                    i3++;
                }
            }
            return i3 > 0 ? sb.toString() : str;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static class UpperCamelCaseStrategy extends PropertyNamingStrategyBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy.PropertyNamingStrategyBase
        /* JADX INFO: renamed from: e */
        public String mo63345e(String str) {
            char cCharAt;
            char upperCase;
            if (str == null || str.isEmpty() || cCharAt == (upperCase = Character.toUpperCase((cCharAt = str.charAt(0))))) {
                return str;
            }
            StringBuilder sb = new StringBuilder(str);
            sb.setCharAt(0, upperCase);
            return sb.toString();
        }
    }

    static {
        UpperCamelCaseStrategy upperCamelCaseStrategy = new UpperCamelCaseStrategy();
        f70184c = upperCamelCaseStrategy;
        SnakeCaseStrategy snakeCaseStrategy = new SnakeCaseStrategy();
        f70185d = snakeCaseStrategy;
        f70186f = new LowerCaseStrategy();
        f70187g = new KebabCaseStrategy();
        f70188h = new LowerDotCaseStrategy();
        f70189i = snakeCaseStrategy;
        f70190j = upperCamelCaseStrategy;
    }

    /* JADX INFO: renamed from: a */
    public String mo63340a(MapperConfig mapperConfig, AnnotatedParameter annotatedParameter, String str) {
        return str;
    }

    /* JADX INFO: renamed from: b */
    public String mo63341b(MapperConfig mapperConfig, AnnotatedField annotatedField, String str) {
        return str;
    }

    /* JADX INFO: renamed from: c */
    public String mo63342c(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String str) {
        return str;
    }

    /* JADX INFO: renamed from: d */
    public String mo63343d(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String str) {
        return str;
    }
}
