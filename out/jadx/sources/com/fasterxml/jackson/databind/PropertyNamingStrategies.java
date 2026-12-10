package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import java.io.Serializable;

/* JADX INFO: loaded from: classes12.dex */
public abstract class PropertyNamingStrategies implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final PropertyNamingStrategy f70176b = new LowerCamelCaseStrategy();

    /* JADX INFO: renamed from: c */
    public static final PropertyNamingStrategy f70177c = new UpperCamelCaseStrategy();

    /* JADX INFO: renamed from: d */
    public static final PropertyNamingStrategy f70178d = new SnakeCaseStrategy();

    /* JADX INFO: renamed from: f */
    public static final PropertyNamingStrategy f70179f = new UpperSnakeCaseStrategy();

    /* JADX INFO: renamed from: g */
    public static final PropertyNamingStrategy f70180g = new LowerCaseStrategy();

    /* JADX INFO: renamed from: h */
    public static final PropertyNamingStrategy f70181h = new KebabCaseStrategy();

    /* JADX INFO: renamed from: i */
    public static final PropertyNamingStrategy f70182i = new LowerDotCaseStrategy();

    public static class KebabCaseStrategy extends NamingBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategies.NamingBase
        /* JADX INFO: renamed from: e */
        public String mo63339e(String str) {
            return m63344f(str, '-');
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class LowerCamelCaseStrategy extends NamingBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategies.NamingBase
        /* JADX INFO: renamed from: e */
        public String mo63339e(String str) {
            return str;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class LowerCaseStrategy extends NamingBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategies.NamingBase
        /* JADX INFO: renamed from: e */
        public String mo63339e(String str) {
            return str.toLowerCase();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class LowerDotCaseStrategy extends NamingBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategies.NamingBase
        /* JADX INFO: renamed from: e */
        public String mo63339e(String str) {
            return m63344f(str, '.');
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class NamingBase extends PropertyNamingStrategy {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: a */
        public String mo63340a(MapperConfig mapperConfig, AnnotatedParameter annotatedParameter, String str) {
            return mo63339e(str);
        }

        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: b */
        public String mo63341b(MapperConfig mapperConfig, AnnotatedField annotatedField, String str) {
            return mo63339e(str);
        }

        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: c */
        public String mo63342c(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String str) {
            return mo63339e(str);
        }

        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategy
        /* JADX INFO: renamed from: d */
        public String mo63343d(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String str) {
            return mo63339e(str);
        }

        /* JADX INFO: renamed from: e */
        public abstract String mo63339e(String str);

        /* JADX INFO: renamed from: f */
        protected String m63344f(String str, char c3) {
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
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class SnakeCaseStrategy extends NamingBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategies.NamingBase
        /* JADX INFO: renamed from: e */
        public String mo63339e(String str) {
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
    public static class UpperCamelCaseStrategy extends NamingBase {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategies.NamingBase
        /* JADX INFO: renamed from: e */
        public String mo63339e(String str) {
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

    /* JADX INFO: loaded from: classes14.dex */
    public static class UpperSnakeCaseStrategy extends SnakeCaseStrategy {
        @Override // com.fasterxml.jackson.databind.PropertyNamingStrategies.SnakeCaseStrategy, com.fasterxml.jackson.databind.PropertyNamingStrategies.NamingBase
        /* JADX INFO: renamed from: e */
        public String mo63339e(String str) {
            if (super.mo63339e(str) == null) {
                return null;
            }
            return super.mo63339e(str).toUpperCase();
        }
    }
}
