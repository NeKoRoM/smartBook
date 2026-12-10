package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes13.dex */
public abstract class KotlinTypeRefiner extends AbstractTypeRefiner {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Default extends KotlinTypeRefiner {

        /* JADX INFO: renamed from: a */
        public static final Default f179911a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* JADX INFO: renamed from: b */
        public ClassDescriptor mo157497b(ClassId classId) {
            Intrinsics.m151744j(classId, "classId");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* JADX INFO: renamed from: c */
        public MemberScope mo157498c(ClassDescriptor classDescriptor, Function0 compute) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            Intrinsics.m151744j(compute, "compute");
            return (MemberScope) compute.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* JADX INFO: renamed from: d */
        public boolean mo157499d(ModuleDescriptor moduleDescriptor) {
            Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* JADX INFO: renamed from: e */
        public boolean mo157500e(TypeConstructor typeConstructor) {
            Intrinsics.m151744j(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* JADX INFO: renamed from: g */
        public Collection mo157502g(ClassDescriptor classDescriptor) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            Collection collectionMo152897i = classDescriptor.mo152527m().mo152897i();
            Intrinsics.m151743i(collectionMo152897i, "classDescriptor.typeConstructor.supertypes");
            return collectionMo152897i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public KotlinType mo157160a(KotlinTypeMarker type) {
            Intrinsics.m151744j(type, "type");
            return (KotlinType) type;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor mo157501f(DeclarationDescriptor descriptor) {
            Intrinsics.m151744j(descriptor, "descriptor");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract ClassDescriptor mo157497b(ClassId classId);

    /* JADX INFO: renamed from: c */
    public abstract MemberScope mo157498c(ClassDescriptor classDescriptor, Function0 function0);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo157499d(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo157500e(TypeConstructor typeConstructor);

    /* JADX INFO: renamed from: f */
    public abstract ClassifierDescriptor mo157501f(DeclarationDescriptor declarationDescriptor);

    /* JADX INFO: renamed from: g */
    public abstract Collection mo157502g(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: h */
    public abstract KotlinType mo157160a(KotlinTypeMarker kotlinTypeMarker);
}
