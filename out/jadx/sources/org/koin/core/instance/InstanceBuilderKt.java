package org.koin.core.instance;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.logger.Level;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.scope.Scope;
import org.koin.ext.KClassExtKt;
import org.koin.p423mp.KoinPlatformTimeTools;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\r\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/koin/core/scope/Scope;", "Lkotlin/reflect/KClass;", "kClass", "Lorg/koin/core/parameter/ParametersHolder;", "params", "c", "(Lorg/koin/core/scope/Scope;Lkotlin/reflect/KClass;Lorg/koin/core/parameter/ParametersHolder;)Ljava/lang/Object;", "", "args", "Ljava/lang/reflect/Constructor;", "constructor", "a", "([Ljava/lang/Object;Ljava/lang/reflect/Constructor;)Ljava/lang/Object;", "scope", "parameters", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/reflect/Constructor;Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)[Ljava/lang/Object;", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InstanceBuilderKt {
    /* JADX INFO: renamed from: a */
    private static final Object m165022a(Object[] objArr, Constructor constructor) {
        Object objNewInstance = objArr.length == 0 ? constructor.newInstance(null) : constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        Intrinsics.m151741g(objNewInstance);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: b */
    private static final Object[] m165023b(Constructor constructor, Scope scope, final ParametersHolder parametersHolder) throws NoBeanDefFoundException {
        int length = constructor.getParameterTypes().length;
        if (length == 0) {
            return new Object[0];
        }
        Object[] objArr = new Object[length];
        for (int i3 = 0; i3 < length; i3++) {
            objArr[i3] = Unit.f175455a;
        }
        for (int i4 = 0; i4 < length; i4++) {
            Class<?> cls = constructor.getParameterTypes()[i4];
            Intrinsics.m151741g(cls);
            KClass kClassM151693e = JvmClassMappingKt.m151693e(cls);
            Object objM165192i = scope.m165192i(kClassM151693e, null, new Function0<ParametersHolder>() { // from class: org.koin.core.instance.InstanceBuilderKt$getArguments$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ParametersHolder invoke() {
                    return parametersHolder;
                }
            });
            if (objM165192i == null && (objM165192i = parametersHolder.mo164973e(kClassM151693e)) == null) {
                throw new NoBeanDefFoundException("No definition found for class '" + kClassM151693e + '\'');
            }
            objArr[i4] = objM165192i;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m165024c(Scope scope, KClass kClass, ParametersHolder params) throws NoBeanDefFoundException {
        Object[] objArrM165023b;
        Object objM165022a;
        Intrinsics.m151744j(scope, "<this>");
        Intrinsics.m151744j(kClass, "kClass");
        Intrinsics.m151744j(params, "params");
        Level level = scope.m165191h().getCom.applovin.sdk.AppLovinEventTypes.USER_COMPLETED_LEVEL java.lang.String();
        Level level2 = Level.DEBUG;
        if (level == level2) {
            scope.m165191h().m165039a("|- creating new instance - " + KClassExtKt.m165208a(kClass));
        }
        Constructor<?>[] constructors = JvmClassMappingKt.m151690b(kClass).getConstructors();
        Intrinsics.m151743i(constructors, "getConstructors(...)");
        Constructor constructor = (Constructor) ArraysKt.m150996q0(constructors);
        if (constructor == null) {
            throw new IllegalStateException(("No constructor found for class '" + KClassExtKt.m165208a(kClass) + '\'').toString());
        }
        if (scope.m165191h().getCom.applovin.sdk.AppLovinEventTypes.USER_COMPLETED_LEVEL java.lang.String() == level2) {
            KoinPlatformTimeTools koinPlatformTimeTools = KoinPlatformTimeTools.f187485a;
            Pair pair = new Pair(m165023b(constructor, scope, params), Double.valueOf((koinPlatformTimeTools.m165214a() - koinPlatformTimeTools.m165214a()) / 1000000.0d));
            Pair pair2 = new Pair(pair.getFirst(), Double.valueOf(((Number) pair.getSecond()).doubleValue()));
            objArrM165023b = (Object[]) pair2.getFirst();
            double dDoubleValue = ((Number) pair2.getSecond()).doubleValue();
            scope.m165191h().m165039a("|- got arguments in " + dDoubleValue + " ms");
        } else {
            objArrM165023b = m165023b(constructor, scope, params);
        }
        if (scope.m165191h().getCom.applovin.sdk.AppLovinEventTypes.USER_COMPLETED_LEVEL java.lang.String() == level2) {
            KoinPlatformTimeTools koinPlatformTimeTools2 = KoinPlatformTimeTools.f187485a;
            Pair pair3 = new Pair(m165022a(objArrM165023b, constructor), Double.valueOf((koinPlatformTimeTools2.m165214a() - koinPlatformTimeTools2.m165214a()) / 1000000.0d));
            Pair pair4 = new Pair(pair3.getFirst(), Double.valueOf(((Number) pair3.getSecond()).doubleValue()));
            objM165022a = pair4.getFirst();
            double dDoubleValue2 = ((Number) pair4.getSecond()).doubleValue();
            scope.m165191h().m165039a("|- created instance in " + dDoubleValue2 + " ms");
        } else {
            objM165022a = m165022a(objArrM165023b, constructor);
        }
        Intrinsics.m151742h(objM165022a, "null cannot be cast to non-null type T of org.koin.core.instance.InstanceBuilderKt.newInstance");
        return objM165022a;
    }
}
