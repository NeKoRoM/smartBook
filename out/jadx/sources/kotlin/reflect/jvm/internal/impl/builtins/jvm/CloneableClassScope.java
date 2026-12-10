package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes6.dex */
public final class CloneableClassScope extends GivenFunctionsMemberScope {

    /* JADX INFO: renamed from: e */
    public static final Companion f176638e = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final Name f176639f;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Name m152563a() {
            return CloneableClassScope.f176639f;
        }
    }

    static {
        Name nameM155663g = Name.m155663g("clone");
        Intrinsics.m151743i(nameM155663g, "identifier(\"clone\")");
        f176639f = nameM155663g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneableClassScope(StorageManager storageManager, ClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    /* JADX INFO: renamed from: i */
    protected List mo152555i() {
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM153115h1 = SimpleFunctionDescriptorImpl.m153115h1(m156705l(), Annotations.f176841A8.m152862b(), f176639f, CallableMemberDescriptor.Kind.DECLARATION, SourceElement.f176800a);
        simpleFunctionDescriptorImplM153115h1.mo152964N0(null, m156705l().mo152683U(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), DescriptorUtilsKt.m156621j(m156705l()).m152443i(), Modality.OPEN, DescriptorVisibilities.f176744c);
        return CollectionsKt.m151033e(simpleFunctionDescriptorImplM153115h1);
    }
}
