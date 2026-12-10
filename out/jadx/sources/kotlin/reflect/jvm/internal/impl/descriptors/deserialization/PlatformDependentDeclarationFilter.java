package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

/* JADX INFO: loaded from: classes9.dex */
public interface PlatformDependentDeclarationFilter {

    /* JADX INFO: loaded from: classes14.dex */
    public static final class All implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a */
        public static final All f176924a = new All();

        private All() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
        /* JADX INFO: renamed from: a */
        public boolean mo152633a(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class NoPlatformDependent implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a */
        public static final NoPlatformDependent f176925a = new NoPlatformDependent();

        private NoPlatformDependent() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
        /* JADX INFO: renamed from: a */
        public boolean mo152633a(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().mo152859X1(PlatformDependentDeclarationFilterKt.m152874a());
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo152633a(ClassDescriptor classDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor);
}
