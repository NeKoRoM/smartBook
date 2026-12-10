package io.appmetrica.analytics.coreutils.internal.reflection;

import com.google.android.gms.ads.RequestConfiguration;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J\"\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\u0005\u0010\tJ,\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007J\u0016\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007J=\u0010\u0011\u001a\u00020\f2\u0010\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000e2\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00070\u000e\"\u0006\u0012\u0002\b\u00030\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lio/appmetrica/analytics/coreutils/internal/reflection/ReflectionUtils;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "className", "loadAndInstantiateClassWithDefaultConstructor", "(Ljava/lang/String;)Ljava/lang/Object;", "Ljava/lang/Class;", "targetType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "loadClass", "findClass", "", "detectClassExists", "", "args", "expected", "isArgumentsOfClasses", "([Ljava/lang/Object;[Ljava/lang/Class;)Z", "core-utils_release"}, m150672k = 1, m150673mv = {1, 6, 0})
public final class ReflectionUtils {

    @NotNull
    public static final ReflectionUtils INSTANCE = new ReflectionUtils();

    private ReflectionUtils() {
    }

    @JvmStatic
    public static final boolean detectClassExists(@NotNull String className) {
        return findClass(className) != null;
    }

    @JvmStatic
    @Nullable
    public static final Class<?> findClass(@NotNull String className) {
        try {
            return Class.forName(className, false, ReflectionUtils.class.getClassLoader());
        } catch (Throwable unused) {
            return null;
        }
    }

    @JvmStatic
    public static final boolean isArgumentsOfClasses(@NotNull Object[] args, @NotNull Class<?>... expected) {
        if (args.length != expected.length) {
            return false;
        }
        int length = args.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            Object obj = args[i3];
            int i5 = i4 + 1;
            if (obj == null || !expected[i4].isAssignableFrom(obj.getClass())) {
                return false;
            }
            i3++;
            i4 = i5;
        }
        return true;
    }

    @JvmStatic
    public static final /* synthetic */ <T> T loadAndInstantiateClassWithDefaultConstructor(String className) {
        Intrinsics.m151750p(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return (T) loadAndInstantiateClassWithDefaultConstructor(className, Object.class);
    }

    @JvmStatic
    @Nullable
    public static final <T> T loadAndInstantiateClassWithDefaultConstructor(@NotNull String className, @NotNull Class<T> targetType) {
        Constructor<T> constructor;
        try {
            Class clsLoadClass = loadClass(className, targetType);
            if (clsLoadClass == null || (constructor = clsLoadClass.getConstructor(null)) == null) {
                return null;
            }
            return constructor.newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final <T> Class<T> loadClass(@NotNull String className, @NotNull Class<T> targetType) {
        try {
            Class<T> cls = (Class<T>) Class.forName(className);
            if (targetType.isAssignableFrom(cls)) {
                return cls;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
