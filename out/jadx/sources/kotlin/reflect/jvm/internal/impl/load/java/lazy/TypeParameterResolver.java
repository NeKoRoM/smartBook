package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

/* JADX INFO: loaded from: classes8.dex */
public interface TypeParameterResolver {

    /* JADX INFO: loaded from: classes3.dex */
    public static final class EMPTY implements TypeParameterResolver {

        /* JADX INFO: renamed from: a */
        public static final EMPTY f177554a = new EMPTY();

        private EMPTY() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver
        /* JADX INFO: renamed from: a */
        public TypeParameterDescriptor mo153633a(JavaTypeParameter javaTypeParameter) {
            Intrinsics.m151744j(javaTypeParameter, "javaTypeParameter");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    TypeParameterDescriptor mo153633a(JavaTypeParameter javaTypeParameter);
}
