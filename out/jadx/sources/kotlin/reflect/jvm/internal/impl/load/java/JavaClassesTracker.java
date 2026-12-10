package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public interface JavaClassesTracker {

    public static final class Default implements JavaClassesTracker {

        /* JADX INFO: renamed from: a */
        public static final Default f177322a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker
        /* JADX INFO: renamed from: a */
        public void mo153392a(JavaClassDescriptor classDescriptor) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo153392a(JavaClassDescriptor javaClassDescriptor);
}
