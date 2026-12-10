package kotlin.reflect.jvm.internal.impl.storage;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public class LockBasedStorageManager implements StorageManager {

    /* JADX INFO: renamed from: d */
    private static final String f179696d = StringsKt.m158036k1(LockBasedStorageManager.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e */
    public static final StorageManager f179697e = new LockBasedStorageManager("NO_LOCKS", ExceptionHandlingStrategy.f179706a, EmptySimpleLock.f179695b) { // from class: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.1
        /* JADX INFO: renamed from: j */
        private static /* synthetic */ void m157066j(int i3) {
            String str = i3 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i3 != 1 ? 3 : 2];
            if (i3 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i3 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i3 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i3 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager
        /* JADX INFO: renamed from: p */
        protected RecursionDetectedResult mo157065p(String str, Object obj) {
            if (str == null) {
                m157066j(0);
            }
            RecursionDetectedResult recursionDetectedResultM157088a = RecursionDetectedResult.m157088a();
            if (recursionDetectedResultM157088a == null) {
                m157066j(1);
            }
            return recursionDetectedResultM157088a;
        }
    };

    /* JADX INFO: renamed from: a */
    protected final SimpleLock f179698a;

    /* JADX INFO: renamed from: b */
    private final ExceptionHandlingStrategy f179699b;

    /* JADX INFO: renamed from: c */
    private final String f179700c;

    /* JADX INFO: loaded from: classes10.dex */
    private static class CacheWithNotNullValuesBasedOnMemoizedFunction<K, V> extends CacheWithNullableValuesBasedOnMemoizedFunction<K, V> implements CacheWithNotNullValues<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private CacheWithNotNullValuesBasedOnMemoizedFunction(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap) {
            super(concurrentMap);
            if (lockBasedStorageManager == null) {
                m157071c(0);
            }
            if (concurrentMap == null) {
                m157071c(1);
            }
        }

        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m157071c(int i3) {
            String str = i3 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i3 != 3 ? 3 : 2];
            if (i3 == 1) {
                objArr[0] = "map";
            } else if (i3 == 2) {
                objArr[0] = "computation";
            } else if (i3 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i3 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i3 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i3 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.CacheWithNullableValuesBasedOnMemoizedFunction, kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues
        /* JADX INFO: renamed from: b */
        public Object mo157047b(Object obj, Function0 function0) {
            if (function0 == null) {
                m157071c(2);
            }
            Object objMo157047b = super.mo157047b(obj, function0);
            if (objMo157047b == null) {
                m157071c(3);
            }
            return objMo157047b;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class CacheWithNullableValuesBasedOnMemoizedFunction<K, V> extends MapBasedMemoizedFunction<KeyWithComputation<K, V>, V> implements CacheWithNullableValues<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private CacheWithNullableValuesBasedOnMemoizedFunction(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, new Function1<KeyWithComputation<K, V>, V>() { // from class: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.CacheWithNullableValuesBasedOnMemoizedFunction.1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Object invoke(KeyWithComputation keyWithComputation) {
                    return keyWithComputation.f179708b.invoke();
                }
            });
            if (lockBasedStorageManager == null) {
                m157072c(0);
            }
            if (concurrentMap == null) {
                m157072c(1);
            }
        }

        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m157072c(int i3) {
            Object[] objArr = new Object[3];
            if (i3 == 1) {
                objArr[0] = "map";
            } else if (i3 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i3 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: b */
        public Object mo157047b(Object obj, Function0 function0) {
            if (function0 == null) {
                m157072c(2);
            }
            return invoke(new KeyWithComputation(obj, function0));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface ExceptionHandlingStrategy {

        /* JADX INFO: renamed from: a */
        public static final ExceptionHandlingStrategy f179706a = new ExceptionHandlingStrategy() { // from class: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.ExceptionHandlingStrategy.1
            /* JADX INFO: renamed from: b */
            private static /* synthetic */ void m157075b(int i3) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.ExceptionHandlingStrategy
            /* JADX INFO: renamed from: a */
            public RuntimeException mo157074a(Throwable th) {
                if (th == null) {
                    m157075b(0);
                }
                throw ExceptionUtilsKt.m157714b(th);
            }
        };

        /* JADX INFO: renamed from: a */
        RuntimeException mo157074a(Throwable th);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class KeyWithComputation<K, V> {

        /* JADX INFO: renamed from: a */
        private final Object f179707a;

        /* JADX INFO: renamed from: b */
        private final Function0 f179708b;

        public KeyWithComputation(Object obj, Function0 function0) {
            this.f179707a = obj;
            this.f179708b = function0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f179707a.equals(((KeyWithComputation) obj).f179707a);
        }

        public int hashCode() {
            return this.f179707a.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class LockBasedLazyValue<T> implements NullableLazyValue<T> {

        /* JADX INFO: renamed from: b */
        private final LockBasedStorageManager f179709b;

        /* JADX INFO: renamed from: c */
        private final Function0 f179710c;

        /* JADX INFO: renamed from: d */
        private volatile Object f179711d;

        public LockBasedLazyValue(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            if (lockBasedStorageManager == null) {
                m157077b(0);
            }
            if (function0 == null) {
                m157077b(1);
            }
            this.f179711d = NotValue.NOT_COMPUTED;
            this.f179709b = lockBasedStorageManager;
            this.f179710c = function0;
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m157077b(int i3) {
            String str = (i3 == 2 || i3 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i3 == 2 || i3 == 3) ? 2 : 3];
            if (i3 == 1) {
                objArr[0] = "computable";
            } else if (i3 == 2 || i3 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i3 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i3 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i3 != 2 && i3 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 != 2 && i3 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: c */
        protected void mo157078c(Object obj) {
        }

        /* JADX INFO: renamed from: f */
        protected RecursionDetectedResult mo157068f(boolean z2) {
            RecursionDetectedResult recursionDetectedResultMo157065p = this.f179709b.mo157065p("in a lazy value", null);
            if (recursionDetectedResultMo157065p == null) {
                m157077b(2);
            }
            return recursionDetectedResultMo157065p;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke;
            RecursionDetectedResult recursionDetectedResultMo157068f;
            Object obj = this.f179711d;
            if (!(obj instanceof NotValue)) {
                return WrappedValues.m157742f(obj);
            }
            this.f179709b.f179698a.lock();
            try {
                Object obj2 = this.f179711d;
                if (obj2 instanceof NotValue) {
                    NotValue notValue = NotValue.COMPUTING;
                    if (obj2 == notValue) {
                        this.f179711d = NotValue.RECURSION_WAS_DETECTED;
                        RecursionDetectedResult recursionDetectedResultMo157068f2 = mo157068f(true);
                        if (!recursionDetectedResultMo157068f2.m157091c()) {
                            objInvoke = recursionDetectedResultMo157068f2.m157090b();
                        } else if (obj2 == NotValue.RECURSION_WAS_DETECTED) {
                            recursionDetectedResultMo157068f = mo157068f(false);
                            if (recursionDetectedResultMo157068f.m157091c()) {
                                this.f179711d = notValue;
                                try {
                                    objInvoke = this.f179710c.invoke();
                                    mo157078c(objInvoke);
                                    this.f179711d = objInvoke;
                                } catch (Throwable th) {
                                    if (ExceptionUtilsKt.m157713a(th)) {
                                        this.f179711d = NotValue.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f179711d == NotValue.COMPUTING) {
                                        this.f179711d = WrappedValues.m157739c(th);
                                    }
                                    throw this.f179709b.f179699b.mo157074a(th);
                                }
                            } else {
                                objInvoke = recursionDetectedResultMo157068f.m157090b();
                            }
                        } else {
                            this.f179711d = notValue;
                            objInvoke = this.f179710c.invoke();
                            mo157078c(objInvoke);
                            this.f179711d = objInvoke;
                        }
                    } else if (obj2 == NotValue.RECURSION_WAS_DETECTED) {
                        recursionDetectedResultMo157068f = mo157068f(false);
                        if (recursionDetectedResultMo157068f.m157091c()) {
                            objInvoke = recursionDetectedResultMo157068f.m157090b();
                        } else {
                            this.f179711d = notValue;
                            objInvoke = this.f179710c.invoke();
                            mo157078c(objInvoke);
                            this.f179711d = objInvoke;
                        }
                    } else {
                        this.f179711d = notValue;
                        objInvoke = this.f179710c.invoke();
                        mo157078c(objInvoke);
                        this.f179711d = objInvoke;
                    }
                } else {
                    objInvoke = WrappedValues.m157742f(obj2);
                }
                this.f179709b.f179698a.unlock();
                return objInvoke;
            } catch (Throwable th2) {
                this.f179709b.f179698a.unlock();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: j */
        public boolean m157079j() {
            return (this.f179711d == NotValue.NOT_COMPUTED || this.f179711d == NotValue.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static abstract class LockBasedLazyValueWithPostCompute<T> extends LockBasedLazyValue<T> {

        /* JADX INFO: renamed from: f */
        private volatile SingleThreadValue f179712f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LockBasedLazyValueWithPostCompute(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                m157080b(0);
            }
            if (function0 == null) {
                m157080b(1);
            }
            this.f179712f = null;
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m157080b(int i3) {
            Object[] objArr = new Object[3];
            if (i3 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValue
        /* JADX INFO: renamed from: c */
        protected final void mo157078c(Object obj) {
            this.f179712f = new SingleThreadValue(obj);
            try {
                mo157070g(obj);
            } finally {
                this.f179712f = null;
            }
        }

        /* JADX INFO: renamed from: g */
        protected abstract void mo157070g(Object obj);

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValue, kotlin.jvm.functions.Function0
        public Object invoke() {
            SingleThreadValue singleThreadValue = this.f179712f;
            return (singleThreadValue == null || !singleThreadValue.m157095b()) ? super.invoke() : singleThreadValue.m157094a();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class LockBasedNotNullLazyValue<T> extends LockBasedLazyValue<T> implements NotNullLazyValue<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LockBasedNotNullLazyValue(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                m157081b(0);
            }
            if (function0 == null) {
                m157081b(1);
            }
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m157081b(int i3) {
            String str = i3 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i3 != 2 ? 3 : 2];
            if (i3 == 1) {
                objArr[0] = "computable";
            } else if (i3 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i3 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i3 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValue, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                m157081b(2);
            }
            return objInvoke;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static abstract class LockBasedNotNullLazyValueWithPostCompute<T> extends LockBasedLazyValueWithPostCompute<T> implements NotNullLazyValue<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LockBasedNotNullLazyValueWithPostCompute(LockBasedStorageManager lockBasedStorageManager, Function0 function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                m157082b(0);
            }
            if (function0 == null) {
                m157082b(1);
            }
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m157082b(int i3) {
            String str = i3 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i3 != 2 ? 3 : 2];
            if (i3 == 1) {
                objArr[0] = "computable";
            } else if (i3 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i3 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i3 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValueWithPostCompute, kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValue, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                m157082b(2);
            }
            return objInvoke;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNullable<K, V> {

        /* JADX INFO: renamed from: b */
        private final LockBasedStorageManager f179713b;

        /* JADX INFO: renamed from: c */
        private final ConcurrentMap f179714c;

        /* JADX INFO: renamed from: d */
        private final Function1 f179715d;

        public MapBasedMemoizedFunction(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, Function1 function1) {
            if (lockBasedStorageManager == null) {
                m157083c(0);
            }
            if (concurrentMap == null) {
                m157083c(1);
            }
            if (function1 == null) {
                m157083c(2);
            }
            this.f179713b = lockBasedStorageManager;
            this.f179714c = concurrentMap;
            this.f179715d = function1;
        }

        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m157083c(int i3) {
            String str = (i3 == 3 || i3 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i3 == 3 || i3 == 4) ? 2 : 3];
            if (i3 == 1) {
                objArr[0] = "map";
            } else if (i3 == 2) {
                objArr[0] = "compute";
            } else if (i3 == 3 || i3 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i3 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i3 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i3 != 3 && i3 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 != 3 && i3 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: f */
        private AssertionError m157084f(Object obj, Object obj2) {
            AssertionError assertionError = (AssertionError) LockBasedStorageManager.m157053q(new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f179713b));
            if (assertionError == null) {
                m157083c(4);
            }
            return assertionError;
        }

        /* JADX INFO: renamed from: g */
        protected RecursionDetectedResult m157085g(Object obj, boolean z2) {
            RecursionDetectedResult recursionDetectedResultMo157065p = this.f179713b.mo157065p("", obj);
            if (recursionDetectedResultMo157065p == null) {
                m157083c(3);
            }
            return recursionDetectedResultMo157065p;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
          0x003e: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v17 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x0087, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:42:0x00a4, B:43:0x00a5, B:44:0x00af, B:45:0x00b0, B:46:0x00b7, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:49:0x0018, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0042 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x0087, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:42:0x00a4, B:43:0x00a5, B:44:0x00af, B:45:0x00b0, B:46:0x00b7, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:49:0x0018, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x0087, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:42:0x00a4, B:43:0x00a5, B:44:0x00af, B:45:0x00b0, B:46:0x00b7, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:49:0x0018, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #0 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x0087, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:42:0x00a4, B:43:0x00a5, B:44:0x00af, B:45:0x00b0, B:46:0x00b7, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:49:0x0018, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0071  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #1 {all -> 0x007e, blocks: (B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:50:0x005a, outer: #0 }] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            AssertionError assertionErrorM157084f;
            Object objInvoke;
            Object objPut;
            Object objM157740d;
            RecursionDetectedResult recursionDetectedResultM157085g;
            Object obj2 = this.f179714c.get(obj);
            if (obj2 != null && obj2 != NotValue.COMPUTING) {
                return WrappedValues.m157740d(obj2);
            }
            this.f179713b.f179698a.lock();
            try {
                Object obj3 = this.f179714c.get(obj);
                NotValue notValue = NotValue.COMPUTING;
                if (obj3 == notValue) {
                    obj3 = NotValue.RECURSION_WAS_DETECTED;
                    RecursionDetectedResult recursionDetectedResultM157085g2 = m157085g(obj, true);
                    if (!recursionDetectedResultM157085g2.m157091c()) {
                        objM157740d = recursionDetectedResultM157085g2.m157090b();
                    } else if (obj3 == NotValue.RECURSION_WAS_DETECTED) {
                        recursionDetectedResultM157085g = m157085g(obj, false);
                        if (!recursionDetectedResultM157085g.m157091c()) {
                            objM157740d = recursionDetectedResultM157085g.m157090b();
                        } else {
                            if (obj3 != null) {
                                assertionErrorM157084f = null;
                                try {
                                    this.f179714c.put(obj, notValue);
                                    objInvoke = this.f179715d.invoke(obj);
                                    objPut = this.f179714c.put(obj, WrappedValues.m157738b(objInvoke));
                                    if (objPut == notValue) {
                                        this.f179713b.f179698a.unlock();
                                        return objInvoke;
                                    }
                                    assertionErrorM157084f = m157084f(obj, objPut);
                                    throw assertionErrorM157084f;
                                } catch (Throwable th) {
                                    if (ExceptionUtilsKt.m157713a(th)) {
                                        this.f179714c.remove(obj);
                                        throw th;
                                    }
                                    if (th == assertionErrorM157084f) {
                                        throw this.f179713b.f179699b.mo157074a(th);
                                    }
                                    Object objPut2 = this.f179714c.put(obj, WrappedValues.m157739c(th));
                                    if (objPut2 != NotValue.COMPUTING) {
                                        throw m157084f(obj, objPut2);
                                    }
                                    throw this.f179713b.f179699b.mo157074a(th);
                                }
                            }
                            objM157740d = WrappedValues.m157740d(obj3);
                        }
                    } else {
                        if (obj3 != null) {
                            assertionErrorM157084f = null;
                            this.f179714c.put(obj, notValue);
                            objInvoke = this.f179715d.invoke(obj);
                            objPut = this.f179714c.put(obj, WrappedValues.m157738b(objInvoke));
                            if (objPut == notValue) {
                                this.f179713b.f179698a.unlock();
                                return objInvoke;
                            }
                            assertionErrorM157084f = m157084f(obj, objPut);
                            throw assertionErrorM157084f;
                        }
                        objM157740d = WrappedValues.m157740d(obj3);
                    }
                } else if (obj3 == NotValue.RECURSION_WAS_DETECTED) {
                    recursionDetectedResultM157085g = m157085g(obj, false);
                    if (!recursionDetectedResultM157085g.m157091c()) {
                        objM157740d = recursionDetectedResultM157085g.m157090b();
                    } else {
                        if (obj3 != null) {
                            assertionErrorM157084f = null;
                            this.f179714c.put(obj, notValue);
                            objInvoke = this.f179715d.invoke(obj);
                            objPut = this.f179714c.put(obj, WrappedValues.m157738b(objInvoke));
                            if (objPut == notValue) {
                                this.f179713b.f179698a.unlock();
                                return objInvoke;
                            }
                            assertionErrorM157084f = m157084f(obj, objPut);
                            throw assertionErrorM157084f;
                        }
                        objM157740d = WrappedValues.m157740d(obj3);
                    }
                } else {
                    if (obj3 != null) {
                        assertionErrorM157084f = null;
                        this.f179714c.put(obj, notValue);
                        objInvoke = this.f179715d.invoke(obj);
                        objPut = this.f179714c.put(obj, WrappedValues.m157738b(objInvoke));
                        if (objPut == notValue) {
                            this.f179713b.f179698a.unlock();
                            return objInvoke;
                        }
                        assertionErrorM157084f = m157084f(obj, objPut);
                        throw assertionErrorM157084f;
                    }
                    objM157740d = WrappedValues.m157740d(obj3);
                }
                this.f179713b.f179698a.unlock();
                return objM157740d;
            } catch (Throwable th2) {
                this.f179713b.f179698a.unlock();
                throw th2;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable
        /* JADX INFO: renamed from: v */
        public boolean mo157086v(Object obj) {
            Object obj2 = this.f179714c.get(obj);
            return (obj2 == null || obj2 == NotValue.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class MapBasedMemoizedFunctionToNotNull<K, V> extends MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNotNull<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapBasedMemoizedFunctionToNotNull(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, Function1 function1) {
            super(lockBasedStorageManager, concurrentMap, function1);
            if (lockBasedStorageManager == null) {
                m157087c(0);
            }
            if (concurrentMap == null) {
                m157087c(1);
            }
            if (function1 == null) {
                m157087c(2);
            }
        }

        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m157087c(int i3) {
            String str = i3 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i3 != 3 ? 3 : 2];
            if (i3 == 1) {
                objArr[0] = "map";
            } else if (i3 == 2) {
                objArr[0] = "compute";
            } else if (i3 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i3 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i3 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.MapBasedMemoizedFunction, kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            Object objInvoke = super.invoke(obj);
            if (objInvoke == null) {
                m157087c(3);
            }
            return objInvoke;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private enum NotValue {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class RecursionDetectedResult<T> {

        /* JADX INFO: renamed from: a */
        private final Object f179720a;

        /* JADX INFO: renamed from: b */
        private final boolean f179721b;

        private RecursionDetectedResult(Object obj, boolean z2) {
            this.f179720a = obj;
            this.f179721b = z2;
        }

        /* JADX INFO: renamed from: a */
        public static RecursionDetectedResult m157088a() {
            return new RecursionDetectedResult(null, true);
        }

        /* JADX INFO: renamed from: d */
        public static RecursionDetectedResult m157089d(Object obj) {
            return new RecursionDetectedResult(obj, false);
        }

        /* JADX INFO: renamed from: b */
        public Object m157090b() {
            return this.f179720a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m157091c() {
            return this.f179721b;
        }

        public String toString() {
            return m157091c() ? "FALL_THROUGH" : String.valueOf(this.f179720a);
        }
    }

    public LockBasedStorageManager(String str) {
        this(str, (Runnable) null, (Function1) null);
    }

    public LockBasedStorageManager(String str, Runnable runnable, Function1 function1) {
        this(str, ExceptionHandlingStrategy.f179706a, SimpleLock.f179722a.m157093a(runnable, function1));
    }

    private LockBasedStorageManager(String str, ExceptionHandlingStrategy exceptionHandlingStrategy, SimpleLock simpleLock) {
        if (str == null) {
            m157049j(4);
        }
        if (exceptionHandlingStrategy == null) {
            m157049j(5);
        }
        if (simpleLock == null) {
            m157049j(6);
        }
        this.f179698a = simpleLock;
        this.f179699b = exceptionHandlingStrategy;
        this.f179700c = str;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX INFO: renamed from: j */
    private static /* synthetic */ void m157049j(int i3) {
        String str = (i3 == 10 || i3 == 13 || i3 == 20 || i3 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 10 || i3 == 13 || i3 == 20 || i3 == 37) ? 2 : 3];
        if (i3 == 1 || i3 == 3 || i3 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i3 != 6) {
            switch (i3) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case 11:
                case 14:
                case 16:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = "map";
                    break;
                case 23:
                case 24:
                case 26:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    objArr[0] = "computable";
                    break;
                case 29:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case C24020c9.f164483J /* 35 */:
                    objArr[0] = "source";
                    break;
                case 36:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i3 == 10 || i3 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i3 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i3 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                objArr[2] = "compute";
                break;
            case C24020c9.f164483J /* 35 */:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 10 && i3 != 13 && i3 != 20 && i3 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: m */
    private static ConcurrentMap m157052m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static Throwable m157053q(Throwable th) {
        if (th == null) {
            m157049j(36);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i3 = 0;
        while (i3 < length) {
            if (!stackTrace[i3].getClassName().startsWith(f179696d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i3, length);
                th.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return th;
            }
            i3++;
        }
        i3 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i3, length);
        th.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return th;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: a */
    public NotNullLazyValue mo157054a(Function0 function0, final Object obj) {
        if (function0 == null) {
            m157049j(26);
        }
        if (obj == null) {
            m157049j(27);
        }
        return new LockBasedNotNullLazyValue<Object>(this, function0) { // from class: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.4
            /* JADX INFO: renamed from: b */
            private static /* synthetic */ void m157067b(int i3) {
                throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValue
            /* JADX INFO: renamed from: f */
            protected RecursionDetectedResult mo157068f(boolean z2) {
                RecursionDetectedResult recursionDetectedResultM157089d = RecursionDetectedResult.m157089d(obj);
                if (recursionDetectedResultM157089d == null) {
                    m157067b(0);
                }
                return recursionDetectedResultM157089d;
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: b */
    public NotNullLazyValue mo157055b(Function0 function0, final Function1 function1, final Function1 function2) {
        if (function0 == null) {
            m157049j(28);
        }
        if (function2 == null) {
            m157049j(29);
        }
        return new LockBasedNotNullLazyValueWithPostCompute<Object>(this, function0) { // from class: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.5
            /* JADX INFO: renamed from: b */
            private static /* synthetic */ void m157069b(int i3) {
                String str = i3 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                Object[] objArr = new Object[i3 != 2 ? 2 : 3];
                if (i3 != 2) {
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
                } else {
                    objArr[0] = "value";
                }
                if (i3 != 2) {
                    objArr[1] = "recursionDetected";
                } else {
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
                }
                if (i3 == 2) {
                    objArr[2] = "doPostCompute";
                }
                String str2 = String.format(str, objArr);
                if (i3 == 2) {
                    throw new IllegalArgumentException(str2);
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValue
            /* JADX INFO: renamed from: f */
            protected RecursionDetectedResult mo157068f(boolean z2) {
                Function1 function3 = function1;
                if (function3 == null) {
                    RecursionDetectedResult recursionDetectedResultMo157068f = super.mo157068f(z2);
                    if (recursionDetectedResultMo157068f == null) {
                        m157069b(0);
                    }
                    return recursionDetectedResultMo157068f;
                }
                RecursionDetectedResult recursionDetectedResultM157089d = RecursionDetectedResult.m157089d(function3.invoke(Boolean.valueOf(z2)));
                if (recursionDetectedResultM157089d == null) {
                    m157069b(1);
                }
                return recursionDetectedResultM157089d;
            }

            @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValueWithPostCompute
            /* JADX INFO: renamed from: g */
            protected void mo157070g(Object obj) {
                if (obj == null) {
                    m157069b(2);
                }
                function2.invoke(obj);
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: c */
    public MemoizedFunctionToNullable mo157056c(Function1 function1) {
        if (function1 == null) {
            m157049j(19);
        }
        MemoizedFunctionToNullable memoizedFunctionToNullableM157064o = m157064o(function1, m157052m());
        if (memoizedFunctionToNullableM157064o == null) {
            m157049j(20);
        }
        return memoizedFunctionToNullableM157064o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: d */
    public CacheWithNotNullValues mo157057d() {
        return new CacheWithNotNullValuesBasedOnMemoizedFunction(m157052m());
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: e */
    public NotNullLazyValue mo157058e(Function0 function0) {
        if (function0 == null) {
            m157049j(23);
        }
        return new LockBasedNotNullLazyValue(this, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: f */
    public Object mo157059f(Function0 function0) {
        if (function0 == null) {
            m157049j(34);
        }
        this.f179698a.lock();
        try {
            Object objInvoke = function0.invoke();
            this.f179698a.unlock();
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw this.f179699b.mo157074a(th);
            } catch (Throwable th2) {
                this.f179698a.unlock();
                throw th2;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: g */
    public NullableLazyValue mo157060g(Function0 function0) {
        if (function0 == null) {
            m157049j(30);
        }
        return new LockBasedLazyValue(this, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: h */
    public CacheWithNullableValues mo157061h() {
        return new CacheWithNullableValuesBasedOnMemoizedFunction(m157052m());
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* JADX INFO: renamed from: i */
    public MemoizedFunctionToNotNull mo157062i(Function1 function1) {
        if (function1 == null) {
            m157049j(9);
        }
        MemoizedFunctionToNotNull memoizedFunctionToNotNullM157063n = m157063n(function1, m157052m());
        if (memoizedFunctionToNotNullM157063n == null) {
            m157049j(10);
        }
        return memoizedFunctionToNotNullM157063n;
    }

    /* JADX INFO: renamed from: n */
    public MemoizedFunctionToNotNull m157063n(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            m157049j(14);
        }
        if (concurrentMap == null) {
            m157049j(15);
        }
        return new MapBasedMemoizedFunctionToNotNull(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: o */
    public MemoizedFunctionToNullable m157064o(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            m157049j(21);
        }
        if (concurrentMap == null) {
            m157049j(22);
        }
        return new MapBasedMemoizedFunction(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: p */
    protected RecursionDetectedResult mo157065p(String str, Object obj) {
        String str2;
        if (str == null) {
            m157049j(35);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Recursion detected ");
        sb.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb.append(str2);
        sb.append(" under ");
        sb.append(this);
        throw ((AssertionError) m157053q(new AssertionError(sb.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f179700c + ")";
    }
}
