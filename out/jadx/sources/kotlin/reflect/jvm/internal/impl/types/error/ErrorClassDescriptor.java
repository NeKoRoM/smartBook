package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes2.dex */
public final class ErrorClassDescriptor extends ClassDescriptorImpl {
    /* JADX WARN: Illegal instructions before constructor call */
    public ErrorClassDescriptor(Name name) {
        Intrinsics.m151744j(name, "name");
        ErrorUtils errorUtils = ErrorUtils.f180078a;
        ModuleDescriptor moduleDescriptorM157586i = errorUtils.m157586i();
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List listN = CollectionsKt.m151042n();
        SourceElement sourceElement = SourceElement.f176800a;
        super(moduleDescriptorM157586i, name, modality, classKind, listN, sourceElement, false, LockBasedStorageManager.f179697e);
        ClassConstructorDescriptorImpl classConstructorDescriptorImplM152913j1 = ClassConstructorDescriptorImpl.m152913j1(this, Annotations.f176841A8.m152862b(), true, sourceElement);
        classConstructorDescriptorImplM152913j1.m152919m1(CollectionsKt.m151042n(), DescriptorVisibilities.f176745d);
        Intrinsics.m151743i(classConstructorDescriptorImplM152913j1, "create(this, Annotations…          )\n            }");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = classConstructorDescriptorImplM152913j1.getName().toString();
        Intrinsics.m151743i(string, "errorConstructor.name.toString()");
        MemberScope memberScopeM157576b = ErrorUtils.m157576b(errorScopeKind, string, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.f180067v0;
        classConstructorDescriptorImplM152913j1.m152975c1(new ErrorType(errorUtils.m157582e(errorTypeKind, new String[0]), memberScopeM157576b, errorTypeKind, null, false, new String[0], 24, null));
        m152923G0(memberScopeM157576b, SetsKt.m151241d(classConstructorDescriptorImplM152913j1), classConstructorDescriptorImplM152913j1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo152680c(TypeSubstitutor substitutor) {
        Intrinsics.m151744j(substitutor, "substitutor");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: S */
    public MemberScope mo152878S(TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(typeSubstitution, "typeSubstitution");
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = getName().toString();
        Intrinsics.m151743i(string, "name.toString()");
        return ErrorUtils.m157576b(errorScopeKind, string, typeSubstitution.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl
    public String toString() {
        String strM155666b = getName().m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        return strM155666b;
    }
}
