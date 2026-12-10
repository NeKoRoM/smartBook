package kotlinx.coroutines.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004j\u0002`\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a5\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004j\u0002`\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\r\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\"\u0010\u0010\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0082\u0010¢\u0006\u0004\b\u0010\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016*(\b\u0002\u0010\u0018\"\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00042\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004¨\u0006\u0019"}, m150671d2 = {"", "E", "Ljava/lang/Class;", "clz", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Ctor;", "g", "(Ljava/lang/Class;)Lkotlin/jvm/functions/Function1;", "block", "o", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "", "defaultValue", C13832nb.f102296q, "(Ljava/lang/Class;I)I", "accumulator", "l", "a", "I", "throwableFields", "Lkotlinx/coroutines/internal/CtorCache;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/internal/CtorCache;", "ctorCache", "Ctor", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExceptionsConstructorKt {

    /* JADX INFO: renamed from: a */
    private static final int f182234a = m159422n(Throwable.class, -1);

    /* JADX INFO: renamed from: b */
    private static final CtorCache f182235b;

    static {
        CtorCache ctorCache;
        try {
            ctorCache = FastServiceLoaderKt.m159426a() ? WeakMapCtorCache.f182296a : ClassValueCtorCache.f182217a;
        } catch (Throwable unused) {
            ctorCache = WeakMapCtorCache.f182296a;
        }
        f182235b = ctorCache;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Function1 m159415g(Class cls) {
        Object next;
        Function1 function1;
        Pair pairM150704a;
        ExceptionsConstructorKt$createConstructor$nullResult$1 exceptionsConstructorKt$createConstructor$nullResult$1 = new Function1() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$nullResult$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable th) {
                return null;
            }
        };
        if (f182234a != m159422n(cls, 0)) {
            return exceptionsConstructorKt$createConstructor$nullResult$1;
        }
        Constructor<?>[] constructors = cls.getConstructors();
        ArrayList arrayList = new ArrayList(constructors.length);
        int length = constructors.length;
        int i3 = 0;
        while (true) {
            next = null;
            if (i3 >= length) {
                break;
            }
            final Constructor<?> constructor = constructors[i3];
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length2 = parameterTypes.length;
            if (length2 == 0) {
                pairM150704a = TuplesKt.m150704a(m159423o(new Function1() { // from class: kotlinx.coroutines.internal.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ExceptionsConstructorKt.m159419k(constructor, (Throwable) obj);
                    }
                }), 0);
            } else if (length2 == 1) {
                Class<?> cls2 = parameterTypes[0];
                if (Intrinsics.m151739e(cls2, String.class)) {
                    pairM150704a = TuplesKt.m150704a(m159423o(new Function1() { // from class: kotlinx.coroutines.internal.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ExceptionsConstructorKt.m159417i(constructor, (Throwable) obj);
                        }
                    }), 2);
                } else {
                    pairM150704a = Intrinsics.m151739e(cls2, Throwable.class) ? TuplesKt.m150704a(m159423o(new Function1() { // from class: kotlinx.coroutines.internal.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ExceptionsConstructorKt.m159418j(constructor, (Throwable) obj);
                        }
                    }), 1) : TuplesKt.m150704a(null, -1);
                }
            } else if (length2 != 2) {
                pairM150704a = TuplesKt.m150704a(null, -1);
            } else {
                pairM150704a = (Intrinsics.m151739e(parameterTypes[0], String.class) && Intrinsics.m151739e(parameterTypes[1], Throwable.class)) ? TuplesKt.m150704a(m159423o(new Function1() { // from class: kotlinx.coroutines.internal.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ExceptionsConstructorKt.m159416h(constructor, (Throwable) obj);
                    }
                }), 3) : TuplesKt.m150704a(null, -1);
            }
            arrayList.add(pairM150704a);
            i3++;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Pair) next).m150682f()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Pair) next2).m150682f()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        Pair pair = (Pair) next;
        return (pair == null || (function1 = (Function1) pair.m150681e()) == null) ? exceptionsConstructorKt$createConstructor$nullResult$1 : function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Throwable m159416h(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th.getMessage(), th);
        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) objNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Throwable m159417i(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th.getMessage());
        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable th2 = (Throwable) objNewInstance;
        th2.initCause(th);
        return th2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Throwable m159418j(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th);
        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) objNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Throwable m159419k(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(null);
        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable th2 = (Throwable) objNewInstance;
        th2.initCause(th);
        return th2;
    }

    /* JADX INFO: renamed from: l */
    private static final int m159420l(Class cls, int i3) {
        do {
            int i4 = 0;
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i4++;
                }
            }
            i3 += i4;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i3;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ int m159421m(Class cls, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return m159420l(cls, i3);
    }

    /* JADX INFO: renamed from: n */
    private static final int m159422n(Class cls, int i3) {
        Object objM150685b;
        JvmClassMappingKt.m151693e(cls);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Integer.valueOf(m159421m(cls, 0, 1, null)));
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

    /* JADX INFO: renamed from: o */
    private static final Function1 m159423o(final Function1 function1) {
        return new Function1() { // from class: kotlinx.coroutines.internal.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExceptionsConstructorKt.m159424p(function1, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Throwable m159424p(Function1 function1, Throwable th) {
        Object objM150685b;
        try {
            Result.Companion companion = Result.INSTANCE;
            Throwable th2 = (Throwable) function1.invoke(th);
            if (!Intrinsics.m151739e(th.getMessage(), th2.getMessage()) && !Intrinsics.m151739e(th2.getMessage(), th.toString())) {
                th2 = null;
            }
            objM150685b = Result.m150685b(th2);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th3));
        }
        return (Throwable) (Result.m150690g(objM150685b) ? null : objM150685b);
    }
}
