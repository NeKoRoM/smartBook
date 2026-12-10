package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

/* JADX INFO: loaded from: classes12.dex */
public interface ModuleVisibilityHelper {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class EMPTY implements ModuleVisibilityHelper {

        /* JADX INFO: renamed from: a */
        public static final EMPTY f180134a = new EMPTY();

        private EMPTY() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper
        /* JADX INFO: renamed from: a */
        public boolean mo157670a(DeclarationDescriptor what, DeclarationDescriptor from) {
            Intrinsics.m151744j(what, "what");
            Intrinsics.m151744j(from, "from");
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo157670a(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2);
}
