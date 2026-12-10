package androidx.p504lifecycle;

import androidx.annotation.RestrictTo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u00110\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR2\u0010 \u001a \u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b0\u001f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d¨\u0006!"}, m150671d2 = {"Landroidx/lifecycle/Lifecycling;", "", "<init>", "()V", "object", "Landroidx/lifecycle/LifecycleEventObserver;", "f", "(Ljava/lang/Object;)Landroidx/lifecycle/LifecycleEventObserver;", "Ljava/lang/reflect/Constructor;", "Landroidx/lifecycle/GeneratedAdapter;", "constructor", "a", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)Landroidx/lifecycle/GeneratedAdapter;", "Ljava/lang/Class;", "klass", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Class;)I", "g", "", "e", "(Ljava/lang/Class;)Z", "", "className", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "Ljava/util/Map;", "callbackCache", "", "classToAdapters", "lifecycle-common"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
public final class Lifecycling {

    /* JADX INFO: renamed from: a */
    public static final Lifecycling f38224a = new Lifecycling();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Map callbackCache = new HashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Map classToAdapters = new HashMap();

    private Lifecycling() {
    }

    /* JADX INFO: renamed from: a */
    private final GeneratedAdapter m31366a(Constructor constructor, Object object) {
        try {
            Object objNewInstance = constructor.newInstance(object);
            Intrinsics.m151743i(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            return (GeneratedAdapter) objNewInstance;
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private final Constructor m31367b(Class klass) {
        try {
            Package r2 = klass.getPackage();
            String name = klass.getCanonicalName();
            String fullPackage = r2 != null ? r2.getName() : "";
            Intrinsics.m151743i(fullPackage, "fullPackage");
            if (fullPackage.length() != 0) {
                Intrinsics.m151743i(name, "name");
                name = name.substring(fullPackage.length() + 1);
                Intrinsics.m151743i(name, "this as java.lang.String).substring(startIndex)");
            }
            Intrinsics.m151743i(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strM31368c = m31368c(name);
            if (fullPackage.length() != 0) {
                strM31368c = fullPackage + '.' + strM31368c;
            }
            Class<?> cls = Class.forName(strM31368c);
            Intrinsics.m151742h(cls, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls.getDeclaredConstructor(klass);
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m31368c(String className) {
        Intrinsics.m151744j(className, "className");
        return StringsKt.m157963J(className, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    /* JADX INFO: renamed from: d */
    private final int m31369d(Class klass) {
        Map map = callbackCache;
        Integer num = (Integer) map.get(klass);
        if (num != null) {
            return num.intValue();
        }
        int iM31372g = m31372g(klass);
        map.put(klass, Integer.valueOf(iM31372g));
        return iM31372g;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m31370e(Class klass) {
        return klass != null && LifecycleObserver.class.isAssignableFrom(klass);
    }

    /* JADX INFO: renamed from: f */
    public static final LifecycleEventObserver m31371f(Object object) {
        Intrinsics.m151744j(object, "object");
        boolean z2 = object instanceof LifecycleEventObserver;
        boolean z3 = object instanceof DefaultLifecycleObserver;
        if (z2 && z3) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, (LifecycleEventObserver) object);
        }
        if (z3) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, null);
        }
        if (z2) {
            return (LifecycleEventObserver) object;
        }
        Class<?> cls = object.getClass();
        Lifecycling lifecycling = f38224a;
        if (lifecycling.m31369d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(object);
        }
        Object obj = classToAdapters.get(cls);
        Intrinsics.m151741g(obj);
        List list = (List) obj;
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(lifecycling.m31366a((Constructor) list.get(0), object));
        }
        int size = list.size();
        GeneratedAdapter[] generatedAdapterArr = new GeneratedAdapter[size];
        for (int i3 = 0; i3 < size; i3++) {
            generatedAdapterArr[i3] = f38224a.m31366a((Constructor) list.get(i3), object);
        }
        return new CompositeGeneratedAdaptersObserver(generatedAdapterArr);
    }

    /* JADX INFO: renamed from: g */
    private final int m31372g(Class klass) {
        ArrayList arrayList;
        if (klass.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorM31367b = m31367b(klass);
        if (constructorM31367b != null) {
            classToAdapters.put(klass, CollectionsKt.m151033e(constructorM31367b));
            return 2;
        }
        if (ClassesInfoCache.f38107c.m31295d(klass)) {
            return 1;
        }
        Class superclass = klass.getSuperclass();
        if (m31370e(superclass)) {
            Intrinsics.m151743i(superclass, "superclass");
            if (m31369d(superclass) == 1) {
                return 1;
            }
            Object obj = classToAdapters.get(superclass);
            Intrinsics.m151741g(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = klass.getInterfaces();
        Intrinsics.m151743i(interfaces, "klass.interfaces");
        for (Class<?> intrface : interfaces) {
            if (m31370e(intrface)) {
                Intrinsics.m151743i(intrface, "intrface");
                if (m31369d(intrface) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = classToAdapters.get(intrface);
                Intrinsics.m151741g(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        classToAdapters.put(klass, arrayList);
        return 2;
    }
}
