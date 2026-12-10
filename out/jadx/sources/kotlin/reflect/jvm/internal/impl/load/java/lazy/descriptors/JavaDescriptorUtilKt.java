package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

/* JADX INFO: loaded from: classes12.dex */
public final class JavaDescriptorUtilKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m153647a(PropertyDescriptor propertyDescriptor) {
        Intrinsics.m151744j(propertyDescriptor, "<this>");
        return propertyDescriptor.getGetter() == null;
    }
}
