package org.slf4j;

import com.json.C14170v8;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.event.SubstituteLoggingEvent;
import org.slf4j.helpers.NOPLoggerFactory;
import org.slf4j.helpers.SubstituteLogger;
import org.slf4j.helpers.SubstituteLoggerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticLoggerBinder;

/* JADX INFO: loaded from: classes9.dex */
public final class LoggerFactory {

    /* JADX INFO: renamed from: a */
    static volatile int f187513a;

    /* JADX INFO: renamed from: b */
    static final SubstituteLoggerFactory f187514b = new SubstituteLoggerFactory();

    /* JADX INFO: renamed from: c */
    static final NOPLoggerFactory f187515c = new NOPLoggerFactory();

    /* JADX INFO: renamed from: d */
    static boolean f187516d = Util.m165333f("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: e */
    private static final String[] f187517e = {"1.6", "1.7"};

    /* JADX INFO: renamed from: f */
    private static String f187518f = "org/slf4j/impl/StaticLoggerBinder.class";

    /* JADX INFO: renamed from: a */
    private static final void m165251a() {
        Set setM165256f;
        try {
            try {
                if (m165262l()) {
                    setM165256f = null;
                } else {
                    setM165256f = m165256f();
                    m165270t(setM165256f);
                }
                StaticLoggerBinder.m165341c();
                f187513a = 3;
                m165269s(setM165256f);
            } catch (Exception e3) {
                m165255e(e3);
                throw new IllegalStateException("Unexpected initialization failure", e3);
            } catch (NoClassDefFoundError e4) {
                if (!m165263m(e4.getMessage())) {
                    m165255e(e4);
                    throw e4;
                }
                f187513a = 4;
                Util.m165330c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                Util.m165330c("Defaulting to no-operation (NOP) logger implementation");
                Util.m165330c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
            } catch (NoSuchMethodError e5) {
                String message = e5.getMessage();
                if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                    f187513a = 2;
                    Util.m165330c("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                    Util.m165330c("Your binding is version 1.5.5 or earlier.");
                    Util.m165330c("Upgrade your binding to version 1.6.x.");
                }
                throw e5;
            }
            m165266p();
        } catch (Throwable th) {
            m165266p();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m165252b(SubstituteLoggingEvent substituteLoggingEvent, int i3) {
        if (substituteLoggingEvent.m165283a().m165319o()) {
            m165253c(i3);
        } else {
            if (substituteLoggingEvent.m165283a().m165320p()) {
                return;
            }
            m165254d();
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m165253c(int i3) {
        Util.m165330c("A number (" + i3 + ") of logging calls during the initialization phase have been intercepted and are");
        Util.m165330c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        Util.m165330c("See also http://www.slf4j.org/codes.html#replay");
    }

    /* JADX INFO: renamed from: d */
    private static void m165254d() {
        Util.m165330c("The following set of substitute loggers may have been accessed");
        Util.m165330c("during the initialization phase. Logging calls during this");
        Util.m165330c("phase were not honored. However, subsequent logging calls to these");
        Util.m165330c("loggers will work as normally expected.");
        Util.m165330c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    /* JADX INFO: renamed from: e */
    static void m165255e(Throwable th) {
        f187513a = 2;
        Util.m165331d("Failed to instantiate SLF4J LoggerFactory", th);
    }

    /* JADX INFO: renamed from: f */
    static Set m165256f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = LoggerFactory.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f187518f) : classLoader.getResources(f187518f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e3) {
            Util.m165331d("Error getting resources from path", e3);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: g */
    private static void m165257g() {
        SubstituteLoggerFactory substituteLoggerFactory = f187514b;
        synchronized (substituteLoggerFactory) {
            try {
                substituteLoggerFactory.m165327e();
                for (SubstituteLogger substituteLogger : substituteLoggerFactory.m165326d()) {
                    substituteLogger.m165323s(m165260j(substituteLogger.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static ILoggerFactory m165258h() {
        if (f187513a == 0) {
            synchronized (LoggerFactory.class) {
                try {
                    if (f187513a == 0) {
                        f187513a = 1;
                        m165265o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i3 = f187513a;
        if (i3 == 1) {
            return f187514b;
        }
        if (i3 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i3 == 3) {
            return StaticLoggerBinder.m165341c().m165342a();
        }
        if (i3 == 4) {
            return f187515c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    /* JADX INFO: renamed from: i */
    public static Logger m165259i(Class cls) {
        Class clsM165328a;
        Logger loggerM165260j = m165260j(cls.getName());
        if (f187516d && (clsM165328a = Util.m165328a()) != null && m165264n(cls, clsM165328a)) {
            Util.m165330c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", loggerM165260j.getName(), clsM165328a.getName()));
            Util.m165330c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return loggerM165260j;
    }

    /* JADX INFO: renamed from: j */
    public static Logger m165260j(String str) {
        return m165258h().mo165238a(str);
    }

    /* JADX INFO: renamed from: k */
    private static boolean m165261k(Set set) {
        return set.size() > 1;
    }

    /* JADX INFO: renamed from: l */
    private static boolean m165262l() {
        String strM165334g = Util.m165334g("java.vendor.url");
        if (strM165334g == null) {
            return false;
        }
        return strM165334g.toLowerCase().contains("android");
    }

    /* JADX INFO: renamed from: m */
    private static boolean m165263m(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    /* JADX INFO: renamed from: n */
    private static boolean m165264n(Class cls, Class cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: o */
    private static final void m165265o() {
        m165251a();
        if (f187513a == 3) {
            m165271u();
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m165266p() {
        m165257g();
        m165267q();
        f187514b.m165324b();
    }

    /* JADX INFO: renamed from: q */
    private static void m165267q() {
        LinkedBlockingQueue linkedBlockingQueueM165325c = f187514b.m165325c();
        int size = linkedBlockingQueueM165325c.size();
        ArrayList<SubstituteLoggingEvent> arrayList = new ArrayList(128);
        int i3 = 0;
        while (linkedBlockingQueueM165325c.drainTo(arrayList, 128) != 0) {
            for (SubstituteLoggingEvent substituteLoggingEvent : arrayList) {
                m165268r(substituteLoggingEvent);
                int i4 = i3 + 1;
                if (i3 == 0) {
                    m165252b(substituteLoggingEvent, size);
                }
                i3 = i4;
            }
            arrayList.clear();
        }
    }

    /* JADX INFO: renamed from: r */
    private static void m165268r(SubstituteLoggingEvent substituteLoggingEvent) {
        if (substituteLoggingEvent == null) {
            return;
        }
        SubstituteLogger substituteLoggerM165283a = substituteLoggingEvent.m165283a();
        String name = substituteLoggerM165283a.getName();
        if (substituteLoggerM165283a.m165321q()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (substituteLoggerM165283a.m165320p()) {
            return;
        }
        if (substituteLoggerM165283a.m165319o()) {
            substituteLoggerM165283a.m165322r(substituteLoggingEvent);
        } else {
            Util.m165330c(name);
        }
    }

    /* JADX INFO: renamed from: s */
    private static void m165269s(Set set) {
        if (set == null || !m165261k(set)) {
            return;
        }
        Util.m165330c("Actual binding is of type [" + StaticLoggerBinder.m165341c().m165343b() + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: t */
    private static void m165270t(Set set) {
        if (m165261k(set)) {
            Util.m165330c("Class path contains multiple SLF4J bindings.");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                Util.m165330c("Found binding in [" + ((URL) it.next()) + C14170v8.i.f104248e);
            }
            Util.m165330c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* JADX INFO: renamed from: u */
    private static final void m165271u() {
        try {
            String str = StaticLoggerBinder.f187569c;
            boolean z2 = false;
            for (String str2 : f187517e) {
                if (str.startsWith(str2)) {
                    z2 = true;
                }
            }
            if (z2) {
                return;
            }
            Util.m165330c("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f187517e).toString());
            Util.m165330c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            Util.m165331d("Unexpected problem occured during version sanity check", th);
        }
    }
}
