package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class ReflectJavaRecordComponent extends ReflectJavaMember implements JavaRecordComponent {

    /* JADX INFO: renamed from: a */
    private final Object f177238a;

    public ReflectJavaRecordComponent(Object recordComponent) {
        Intrinsics.m151744j(recordComponent, "recordComponent");
        this.f177238a = recordComponent;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMember
    /* JADX INFO: renamed from: Q */
    public Member mo153280Q() throws IllegalAccessException, InvocationTargetException {
        Method methodM153196c = Java16RecordComponentsLoader.f177188a.m153196c(this.f177238a);
        if (methodM153196c != null) {
            return methodM153196c;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent
    /* JADX INFO: renamed from: b */
    public boolean mo153301b() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent
    public JavaType getType() throws IllegalAccessException, InvocationTargetException {
        Class clsM153197d = Java16RecordComponentsLoader.f177188a.m153197d(this.f177238a);
        if (clsM153197d != null) {
            return new ReflectJavaClassifierType(clsM153197d);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
