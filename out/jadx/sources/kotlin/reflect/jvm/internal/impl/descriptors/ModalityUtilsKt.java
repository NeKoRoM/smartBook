package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ModalityUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m152770a(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        return classDescriptor.mo152525i() == Modality.FINAL && classDescriptor.getKind() != ClassKind.ENUM_CLASS;
    }
}
