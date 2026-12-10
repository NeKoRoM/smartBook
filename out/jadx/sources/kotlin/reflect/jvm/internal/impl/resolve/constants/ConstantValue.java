package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ConstantValue<T> {

    /* JADX INFO: renamed from: a */
    private final Object f179237a;

    public ConstantValue(Object obj) {
        this.f179237a = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract KotlinType mo156556a(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: b */
    public Object mo156566b() {
        return this.f179237a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            Object objMo156566b = mo156566b();
            ConstantValue constantValue = obj instanceof ConstantValue ? (ConstantValue) obj : null;
            if (!Intrinsics.m151739e(objMo156566b, constantValue != null ? constantValue.mo156566b() : null)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Object objMo156566b = mo156566b();
        if (objMo156566b != null) {
            return objMo156566b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(mo156566b());
    }
}
