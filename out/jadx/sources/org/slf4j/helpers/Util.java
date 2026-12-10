package org.slf4j.helpers;

import com.json.mediationsdk.metadata.C13781a;
import java.io.PrintStream;

/* JADX INFO: loaded from: classes2.dex */
public final class Util {

    /* JADX INFO: renamed from: a */
    private static ClassContextSecurityManager f187565a;

    /* JADX INFO: renamed from: b */
    private static boolean f187566b;

    /* JADX INFO: loaded from: classes.dex */
    private static final class ClassContextSecurityManager extends SecurityManager {
        private ClassContextSecurityManager() {
        }

        @Override // java.lang.SecurityManager
        protected Class[] getClassContext() {
            return super.getClassContext();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Class m165328a() {
        int i3;
        ClassContextSecurityManager classContextSecurityManagerM165329b = m165329b();
        if (classContextSecurityManagerM165329b == null) {
            return null;
        }
        Class[] classContext = classContextSecurityManagerM165329b.getClassContext();
        String name = Util.class.getName();
        int i4 = 0;
        while (i4 < classContext.length && !name.equals(classContext[i4].getName())) {
            i4++;
        }
        if (i4 >= classContext.length || (i3 = i4 + 2) >= classContext.length) {
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i3];
    }

    /* JADX INFO: renamed from: b */
    private static ClassContextSecurityManager m165329b() {
        ClassContextSecurityManager classContextSecurityManager = f187565a;
        if (classContextSecurityManager != null) {
            return classContextSecurityManager;
        }
        if (f187566b) {
            return null;
        }
        ClassContextSecurityManager classContextSecurityManagerM165332e = m165332e();
        f187565a = classContextSecurityManagerM165332e;
        f187566b = true;
        return classContextSecurityManagerM165332e;
    }

    /* JADX INFO: renamed from: c */
    public static final void m165330c(String str) {
        System.err.println("SLF4J: " + str);
    }

    /* JADX INFO: renamed from: d */
    public static final void m165331d(String str, Throwable th) {
        PrintStream printStream = System.err;
        printStream.println(str);
        printStream.println("Reported exception:");
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: e */
    private static ClassContextSecurityManager m165332e() {
        try {
            return new ClassContextSecurityManager();
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m165333f(String str) {
        String strM165334g = m165334g(str);
        if (strM165334g == null) {
            return false;
        }
        return strM165334g.equalsIgnoreCase(C13781a.f101796g);
    }

    /* JADX INFO: renamed from: g */
    public static String m165334g(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null input");
        }
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
