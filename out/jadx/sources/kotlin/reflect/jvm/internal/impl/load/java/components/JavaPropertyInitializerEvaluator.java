package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaPropertyInitializerEvaluator {

    /* JADX INFO: loaded from: classes10.dex */
    public static final class DoNothing implements JavaPropertyInitializerEvaluator {

        /* JADX INFO: renamed from: a */
        public static final DoNothing f177469a = new DoNothing();

        private DoNothing() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator
        /* JADX INFO: renamed from: a */
        public ConstantValue mo153539a(JavaField field, PropertyDescriptor descriptor) {
            Intrinsics.m151744j(field, "field");
            Intrinsics.m151744j(descriptor, "descriptor");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    ConstantValue mo153539a(JavaField javaField, PropertyDescriptor propertyDescriptor);
}
