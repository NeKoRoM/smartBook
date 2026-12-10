package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Platform {

    /* JADX INFO: renamed from: a */
    private static final Logger f86036a = Logger.getLogger(Platform.class.getName());

    /* JADX INFO: renamed from: b */
    private static final PatternCompiler f86037b = m79282d();

    /* JADX INFO: loaded from: classes10.dex */
    private static final class JdkPatternCompiler implements PatternCompiler {
        private JdkPatternCompiler() {
        }

        @Override // com.google.common.base.PatternCompiler
        /* JADX INFO: renamed from: a */
        public CommonPattern mo79278a(String str) {
            return new JdkPattern(Pattern.compile(str));
        }
    }

    /* JADX INFO: renamed from: a */
    static CommonPattern m79279a(String str) {
        Preconditions.m79303q(str);
        return f86037b.mo79278a(str);
    }

    /* JADX INFO: renamed from: b */
    static String m79280b(String str) {
        if (m79284f(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    static String m79281c(double d3) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d3));
    }

    /* JADX INFO: renamed from: d */
    private static PatternCompiler m79282d() {
        return new JdkPatternCompiler();
    }

    /* JADX INFO: renamed from: e */
    static String m79283e(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: f */
    static boolean m79284f(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    static long m79285g() {
        return System.nanoTime();
    }
}
