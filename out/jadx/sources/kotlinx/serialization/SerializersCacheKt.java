package kotlinx.serialization;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.CachingKt;
import kotlinx.serialization.internal.ParametrizedSerializerCache;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.SerializerCache;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\"(\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\"\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0017\u0010\u0014\"\"\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00198\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u0014\"\"\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00198\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u0012\u0004\b\u001f\u0010\u0014¨\u0006!"}, m150671d2 = {"Lkotlin/reflect/KClass;", "", "clazz", "", "isNullable", "Lkotlinx/serialization/KSerializer;", "m", "(Lkotlin/reflect/KClass;Z)Lkotlinx/serialization/KSerializer;", "", "Lkotlin/reflect/KType;", "types", "Lkotlin/Result;", C13832nb.f102296q, "(Lkotlin/reflect/KClass;Ljava/util/List;Z)Ljava/lang/Object;", "Lkotlinx/serialization/internal/SerializerCache;", "a", "Lkotlinx/serialization/internal/SerializerCache;", "getSERIALIZERS_CACHE", "()Lkotlinx/serialization/internal/SerializerCache;", "getSERIALIZERS_CACHE$annotations", "()V", "SERIALIZERS_CACHE", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getSERIALIZERS_CACHE_NULLABLE$annotations", "SERIALIZERS_CACHE_NULLABLE", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "c", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "getPARAMETRIZED_SERIALIZERS_CACHE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getPARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE", "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SerializersCacheKt {

    /* JADX INFO: renamed from: a */
    private static final SerializerCache f182558a = CachingKt.m160066a(new Function1() { // from class: kotlinx.serialization.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SerializersCacheKt.m159850k((KClass) obj);
        }
    });

    /* JADX INFO: renamed from: b */
    private static final SerializerCache f182559b = CachingKt.m160066a(new Function1() { // from class: kotlinx.serialization.g
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SerializersCacheKt.m159851l((KClass) obj);
        }
    });

    /* JADX INFO: renamed from: c */
    private static final ParametrizedSerializerCache f182560c = CachingKt.m160067b(new Function2() { // from class: kotlinx.serialization.h
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return SerializersCacheKt.m159846g((KClass) obj, (List) obj2);
        }
    });

    /* JADX INFO: renamed from: d */
    private static final ParametrizedSerializerCache f182561d = CachingKt.m160067b(new Function2() { // from class: kotlinx.serialization.i
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return SerializersCacheKt.m159848i((KClass) obj, (List) obj2);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final KSerializer m159846g(KClass clazz, final List types) {
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(types, "types");
        List listM159862i = SerializersKt.m159862i(SerializersModuleBuildersKt.m160773a(), types, true);
        Intrinsics.m151741g(listM159862i);
        return SerializersKt.m159854a(clazz, listM159862i, new Function0() { // from class: kotlinx.serialization.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SerializersCacheKt.m159847h(types);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final KClassifier m159847h(List types) {
        Intrinsics.m151744j(types, "$types");
        return ((KType) types.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final KSerializer m159848i(KClass clazz, final List types) {
        KSerializer kSerializerM159916u;
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(types, "types");
        List listM159862i = SerializersKt.m159862i(SerializersModuleBuildersKt.m160773a(), types, true);
        Intrinsics.m151741g(listM159862i);
        KSerializer kSerializerM159854a = SerializersKt.m159854a(clazz, listM159862i, new Function0() { // from class: kotlinx.serialization.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SerializersCacheKt.m159849j(types);
            }
        });
        if (kSerializerM159854a == null || (kSerializerM159916u = BuiltinSerializersKt.m159916u(kSerializerM159854a)) == null) {
            return null;
        }
        return kSerializerM159916u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final KClassifier m159849j(List types) {
        Intrinsics.m151744j(types, "$types");
        return ((KType) types.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final KSerializer m159850k(KClass it) {
        Intrinsics.m151744j(it, "it");
        KSerializer kSerializerM159858e = SerializersKt.m159858e(it);
        if (kSerializerM159858e != null) {
            return kSerializerM159858e;
        }
        if (PlatformKt.m160214k(it)) {
            return new PolymorphicSerializer(it);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final KSerializer m159851l(KClass it) {
        KSerializer kSerializerM159916u;
        Intrinsics.m151744j(it, "it");
        KSerializer kSerializerM159858e = SerializersKt.m159858e(it);
        if (kSerializerM159858e == null) {
            kSerializerM159858e = PlatformKt.m160214k(it) ? new PolymorphicSerializer(it) : null;
        }
        if (kSerializerM159858e == null || (kSerializerM159916u = BuiltinSerializersKt.m159916u(kSerializerM159858e)) == null) {
            return null;
        }
        return kSerializerM159916u;
    }

    /* JADX INFO: renamed from: m */
    public static final KSerializer m159852m(KClass clazz, boolean z2) {
        Intrinsics.m151744j(clazz, "clazz");
        if (z2) {
            return f182559b.mo160077a(clazz);
        }
        KSerializer kSerializerMo160077a = f182558a.mo160077a(clazz);
        if (kSerializerMo160077a != null) {
            return kSerializerMo160077a;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final Object m159853n(KClass clazz, List types, boolean z2) {
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(types, "types");
        return !z2 ? f182560c.mo160079a(clazz, types) : f182561d.mo160079a(clazz, types);
    }
}
