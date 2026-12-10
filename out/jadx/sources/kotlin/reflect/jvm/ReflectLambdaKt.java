package kotlin.reflect.jvm;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.jvm.internal.EmptyContainerForLocal;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"R", "Lkotlin/Function;", "Lkotlin/reflect/KFunction;", "a", "(Lkotlin/Function;)Lkotlin/reflect/KFunction;", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReflectLambdaKt {
    /* JADX INFO: renamed from: a */
    public static final KFunction m152000a(Function function) {
        Intrinsics.m151744j(function, "<this>");
        Metadata metadata = (Metadata) function.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrM150670d1 = metadata.m150670d1();
        if (strArrM150670d1.length == 0) {
            strArrM150670d1 = null;
        }
        if (strArrM150670d1 == null) {
            return null;
        }
        Pair pairM155607j = JvmProtoBufUtil.m155607j(strArrM150670d1, metadata.m150671d2());
        JvmNameResolver jvmNameResolver = (JvmNameResolver) pairM155607j.getFirst();
        ProtoBuf.Function function2 = (ProtoBuf.Function) pairM155607j.getSecond();
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(metadata.m150673mv(), (metadata.m150675xi() & 8) != 0);
        Class<?> cls = function.getClass();
        ProtoBuf.TypeTable typeTableM154744k0 = function2.m154744k0();
        Intrinsics.m151743i(typeTableM154744k0, "proto.typeTable");
        return new KFunctionImpl(EmptyContainerForLocal.f176144f, (SimpleFunctionDescriptor) UtilKt.m152286h(cls, function2, jvmNameResolver, new TypeTable(typeTableM154744k0), jvmMetadataVersion, ReflectLambdaKt$reflect$descriptor$1.f176128b));
    }
}
