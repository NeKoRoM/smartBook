package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes9.dex */
public interface FlexibleTypeDeserializer {

    /* JADX INFO: loaded from: classes11.dex */
    public static final class ThrowException implements FlexibleTypeDeserializer {

        /* JADX INFO: renamed from: a */
        public static final ThrowException f179470a = new ThrowException();

        private ThrowException() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer
        /* JADX INFO: renamed from: a */
        public KotlinType mo154142a(ProtoBuf.Type proto, String flexibleId, SimpleType lowerBound, SimpleType upperBound) {
            Intrinsics.m151744j(proto, "proto");
            Intrinsics.m151744j(flexibleId, "flexibleId");
            Intrinsics.m151744j(lowerBound, "lowerBound");
            Intrinsics.m151744j(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    /* JADX INFO: renamed from: a */
    KotlinType mo154142a(ProtoBuf.Type type, String str, SimpleType simpleType, SimpleType simpleType2);
}
