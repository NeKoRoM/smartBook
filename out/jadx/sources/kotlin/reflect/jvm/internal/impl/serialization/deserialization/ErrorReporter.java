package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public interface ErrorReporter {

    /* JADX INFO: renamed from: a */
    public static final ErrorReporter f179469a = new ErrorReporter() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter.1
        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m156831c(int i3) {
            Object[] objArr = new Object[3];
            if (i3 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i3 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter
        /* JADX INFO: renamed from: a */
        public void mo153182a(CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m156831c(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter
        /* JADX INFO: renamed from: b */
        public void mo153183b(ClassDescriptor classDescriptor, List list) {
            if (classDescriptor == null) {
                m156831c(0);
            }
            if (list == null) {
                m156831c(1);
            }
        }
    };

    /* JADX INFO: renamed from: a */
    void mo153182a(CallableMemberDescriptor callableMemberDescriptor);

    /* JADX INFO: renamed from: b */
    void mo153183b(ClassDescriptor classDescriptor, List list);
}
