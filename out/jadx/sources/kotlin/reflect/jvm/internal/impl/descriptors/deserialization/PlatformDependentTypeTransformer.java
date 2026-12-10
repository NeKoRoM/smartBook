package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes6.dex */
public interface PlatformDependentTypeTransformer {

    /* JADX INFO: loaded from: classes8.dex */
    public static final class None implements PlatformDependentTypeTransformer {

        /* JADX INFO: renamed from: a */
        public static final None f176927a = new None();

        private None() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentTypeTransformer
        /* JADX INFO: renamed from: a */
        public SimpleType mo152875a(ClassId classId, SimpleType computedType) {
            Intrinsics.m151744j(classId, "classId");
            Intrinsics.m151744j(computedType, "computedType");
            return computedType;
        }
    }

    /* JADX INFO: renamed from: a */
    SimpleType mo152875a(ClassId classId, SimpleType simpleType);
}
