package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes3.dex */
public final class AbstractBinaryClassAnnotationLoaderKt {
    /* JADX INFO: renamed from: a */
    public static final MemberSignature m154089a(ProtoBuf.Property proto, NameResolver nameResolver, TypeTable typeTable, boolean z2, boolean z3, boolean z4) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f178629d;
        Intrinsics.m151743i(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m155394a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        if (z2) {
            JvmMemberSignature.Field fieldM155613c = JvmProtoBufUtil.f178743a.m155613c(proto, nameResolver, typeTable, z4);
            if (fieldM155613c == null) {
                return null;
            }
            return MemberSignature.f177929b.m154193b(fieldM155613c);
        }
        if (!z3 || !jvmPropertySignature.m155489F()) {
            return null;
        }
        MemberSignature.Companion companion = MemberSignature.f177929b;
        JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM155484A = jvmPropertySignature.m155484A();
        Intrinsics.m151743i(jvmMethodSignatureM155484A, "signature.syntheticMethod");
        return companion.m154194c(nameResolver, jvmMethodSignatureM155484A);
    }
}
