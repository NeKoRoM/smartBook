package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes12.dex */
public final class JavaFlexibleTypeDeserializer implements FlexibleTypeDeserializer {

    /* JADX INFO: renamed from: a */
    public static final JavaFlexibleTypeDeserializer f177896a = new JavaFlexibleTypeDeserializer();

    private JavaFlexibleTypeDeserializer() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer
    /* JADX INFO: renamed from: a */
    public KotlinType mo154142a(ProtoBuf.Type proto, String flexibleId, SimpleType lowerBound, SimpleType upperBound) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(flexibleId, "flexibleId");
        Intrinsics.m151744j(lowerBound, "lowerBound");
        Intrinsics.m151744j(upperBound, "upperBound");
        if (Intrinsics.m151739e(flexibleId, "kotlin.jvm.PlatformType")) {
            return proto.m155935u(JvmProtoBuf.f178632g) ? new RawTypeImpl(lowerBound, upperBound) : KotlinTypeFactory.m157223d(lowerBound, upperBound);
        }
        return ErrorUtils.m157577d(ErrorTypeKind.f180013L, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
