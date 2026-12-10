package kotlinx.serialization;

import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"kotlinx/serialization/SerializersKt__SerializersJvmKt", "kotlinx/serialization/SerializersKt__SerializersKt"}, m150672k = 4, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SerializersKt {
    /* JADX INFO: renamed from: a */
    public static final KSerializer m159854a(KClass kClass, List list, Function0 function0) {
        return SerializersKt__SerializersKt.m159875e(kClass, list, function0);
    }

    /* JADX INFO: renamed from: b */
    public static final KSerializer m159855b(KClass kClass) {
        return SerializersKt__SerializersKt.m159876f(kClass);
    }

    /* JADX INFO: renamed from: c */
    public static final KSerializer m159856c(SerializersModule serializersModule, Type type) {
        return SerializersKt__SerializersJvmKt.m159866d(serializersModule, type);
    }

    /* JADX INFO: renamed from: d */
    public static final KSerializer m159857d(SerializersModule serializersModule, KType kType) {
        return SerializersKt__SerializersKt.m159877g(serializersModule, kType);
    }

    /* JADX INFO: renamed from: e */
    public static final KSerializer m159858e(KClass kClass) {
        return SerializersKt__SerializersKt.m159880j(kClass);
    }

    /* JADX INFO: renamed from: f */
    public static final KSerializer m159859f(KType kType) {
        return SerializersKt__SerializersKt.m159881k(kType);
    }

    /* JADX INFO: renamed from: g */
    public static final KSerializer m159860g(SerializersModule serializersModule, Type type) {
        return SerializersKt__SerializersJvmKt.m159869g(serializersModule, type);
    }

    /* JADX INFO: renamed from: h */
    public static final KSerializer m159861h(SerializersModule serializersModule, KType kType) {
        return SerializersKt__SerializersKt.m159882l(serializersModule, kType);
    }

    /* JADX INFO: renamed from: i */
    public static final List m159862i(SerializersModule serializersModule, List list, boolean z2) {
        return SerializersKt__SerializersKt.m159883m(serializersModule, list, z2);
    }
}
