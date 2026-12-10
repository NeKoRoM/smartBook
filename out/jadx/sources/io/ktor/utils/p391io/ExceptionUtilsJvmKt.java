package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\bj\u0004\u0018\u0001`\t2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\"\u0010\u0012\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\f2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0082\u0010¢\u0006\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016\":\u0010\u001b\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00000\f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\bj\u0002`\t0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a*(\b\u0002\u0010\u001c\"\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b2\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b¨\u0006\u001d"}, m150671d2 = {"", "E", "exception", "cause", "e", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Ljava/lang/reflect/Constructor;", "constructor", "Lkotlin/Function1;", "Lio/ktor/utils/io/Ctor;", "a", "(Ljava/lang/reflect/Constructor;)Lkotlin/jvm/functions/Function1;", "Ljava/lang/Class;", "", "defaultValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Class;I)I", "accumulator", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "throwableFields", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "cacheLock", "Ljava/util/WeakHashMap;", "c", "Ljava/util/WeakHashMap;", "exceptionCtors", "Ctor", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ExceptionUtilsJvmKt {

    /* JADX INFO: renamed from: a */
    private static final int f170054a = m148680d(Throwable.class, -1);

    /* JADX INFO: renamed from: b */
    private static final ReentrantReadWriteLock f170055b = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c */
    private static final WeakHashMap f170056c = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    private static final Function1 m148677a(final Constructor constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Throwable invoke(Throwable e3) {
                    Object objM150685b;
                    Intrinsics.m151744j(e3, "e");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Object objNewInstance = constructor.newInstance(null);
                        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                        Throwable th = (Throwable) objNewInstance;
                        th.initCause(e3);
                        objM150685b = Result.m150685b(th);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM150685b = Result.m150685b(ResultKt.m150694a(th2));
                    }
                    return (Throwable) (Result.m150690g(objM150685b) ? null : objM150685b);
                }
            };
        }
        if (length != 1) {
            if (length == 2 && Intrinsics.m151739e(parameterTypes[0], String.class) && Intrinsics.m151739e(parameterTypes[1], Throwable.class)) {
                return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Throwable invoke(Throwable e3) {
                        Object objM150685b;
                        Intrinsics.m151744j(e3, "e");
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Object objNewInstance = constructor.newInstance(e3.getMessage(), e3);
                            Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            objM150685b = Result.m150685b((Throwable) objNewInstance);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM150685b = Result.m150685b(ResultKt.m150694a(th));
                        }
                        if (Result.m150690g(objM150685b)) {
                            objM150685b = null;
                        }
                        return (Throwable) objM150685b;
                    }
                };
            }
            return null;
        }
        Class<?> cls = parameterTypes[0];
        if (Intrinsics.m151739e(cls, Throwable.class)) {
            return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Throwable invoke(Throwable e3) {
                    Object objM150685b;
                    Intrinsics.m151744j(e3, "e");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Object objNewInstance = constructor.newInstance(e3);
                        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                        objM150685b = Result.m150685b((Throwable) objNewInstance);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM150685b = Result.m150685b(ResultKt.m150694a(th));
                    }
                    if (Result.m150690g(objM150685b)) {
                        objM150685b = null;
                    }
                    return (Throwable) objM150685b;
                }
            };
        }
        if (Intrinsics.m151739e(cls, String.class)) {
            return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Throwable invoke(Throwable e3) {
                    Object objM150685b;
                    Intrinsics.m151744j(e3, "e");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Object objNewInstance = constructor.newInstance(e3.getMessage());
                        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                        Throwable th = (Throwable) objNewInstance;
                        th.initCause(e3);
                        objM150685b = Result.m150685b(th);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM150685b = Result.m150685b(ResultKt.m150694a(th2));
                    }
                    if (Result.m150690g(objM150685b)) {
                        objM150685b = null;
                    }
                    return (Throwable) objM150685b;
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static final int m148678b(Class cls, int i3) {
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.m151743i(declaredFields, "declaredFields");
            int i4 = 0;
            for (Field field : declaredFields) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i4++;
                }
            }
            i3 += i4;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i3;
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m148679c(Class cls, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return m148678b(cls, i3);
    }

    /* JADX INFO: renamed from: d */
    private static final int m148680d(Class cls, int i3) {
        Object objM150685b;
        JvmClassMappingKt.m151693e(cls);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Integer.valueOf(m148679c(cls, 0, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (Result.m150690g(objM150685b)) {
            objM150685b = numValueOf;
        }
        return ((Number) objM150685b).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final Throwable m148681e(Throwable exception, Throwable cause) {
        Object objM150685b;
        Intrinsics.m151744j(exception, "exception");
        Intrinsics.m151744j(cause, "cause");
        if (exception instanceof CopyableThrowable) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(((CopyableThrowable) exception).mo147801a());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            return (Throwable) (Result.m150690g(objM150685b) ? null : objM150685b);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f170055b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            Function1 function1 = (Function1) f170056c.get(exception.getClass());
            lock.unlock();
            if (function1 != null) {
                return (Throwable) function1.invoke(exception);
            }
            int i3 = 0;
            if (f170054a != m148680d(exception.getClass(), 0)) {
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i4 = 0; i4 < readHoldCount; i4++) {
                    lock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    f170056c.put(exception.getClass(), new Function1() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$4$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Void invoke(Throwable it) {
                            Intrinsics.m151744j(it, "it");
                            return null;
                        }
                    });
                    Unit unit = Unit.f175455a;
                    while (i3 < readHoldCount) {
                        lock2.lock();
                        i3++;
                    }
                    return null;
                } finally {
                    while (i3 < readHoldCount) {
                        lock2.lock();
                        i3++;
                    }
                    writeLock.unlock();
                }
            }
            Constructor<?>[] constructors = exception.getClass().getConstructors();
            Intrinsics.m151743i(constructors, "exception.javaClass.constructors");
            Function1 function1M148677a = null;
            for (Constructor constructor : ArraysKt.m150985k1(constructors, new Comparator() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ComparisonsKt.m151394d(Integer.valueOf(((Constructor) obj2).getParameterTypes().length), Integer.valueOf(((Constructor) obj).getParameterTypes().length));
                }
            })) {
                Intrinsics.m151743i(constructor, "constructor");
                function1M148677a = m148677a(constructor);
                if (function1M148677a != null) {
                    break;
                }
            }
            ReentrantReadWriteLock reentrantReadWriteLock2 = f170055b;
            ReentrantReadWriteLock.ReadLock lock3 = reentrantReadWriteLock2.readLock();
            int readHoldCount2 = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
            for (int i5 = 0; i5 < readHoldCount2; i5++) {
                lock3.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
            writeLock2.lock();
            try {
                f170056c.put(exception.getClass(), function1M148677a == null ? new Function1() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$5$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Void invoke(Throwable it) {
                        Intrinsics.m151744j(it, "it");
                        return null;
                    }
                } : function1M148677a);
                Unit unit2 = Unit.f175455a;
                while (i3 < readHoldCount2) {
                    lock3.lock();
                    i3++;
                }
                writeLock2.unlock();
                if (function1M148677a != null) {
                    return (Throwable) function1M148677a.invoke(cause);
                }
                return null;
            } catch (Throwable th2) {
                while (i3 < readHoldCount2) {
                    lock3.lock();
                    i3++;
                }
                writeLock2.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            lock.unlock();
            throw th3;
        }
    }
}
