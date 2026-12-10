package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes3.dex */
public final class FunctionClassScope extends GivenFunctionsMemberScope {

    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176636a;

        static {
            int[] iArr = new int[FunctionClassKind.values().length];
            try {
                iArr[FunctionClassKind.f176625h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FunctionClassKind.f176626i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f176636a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassScope(StorageManager storageManager, FunctionClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    /* JADX INFO: renamed from: i */
    protected List mo152555i() {
        ClassDescriptor classDescriptorM156705l = m156705l();
        Intrinsics.m151742h(classDescriptorM156705l, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        int i3 = WhenMappings.f176636a[((FunctionClassDescriptor) classDescriptorM156705l).m152515Q0().ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? CollectionsKt.m151042n() : CollectionsKt.m151033e(FunctionInvokeDescriptor.f176637G.m152561a((FunctionClassDescriptor) m156705l(), true));
        }
        return CollectionsKt.m151033e(FunctionInvokeDescriptor.f176637G.m152561a((FunctionClassDescriptor) m156705l(), false));
    }
}
