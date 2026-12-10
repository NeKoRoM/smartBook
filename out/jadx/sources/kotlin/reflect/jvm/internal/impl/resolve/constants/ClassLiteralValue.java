package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ClassLiteralValue {

    /* JADX INFO: renamed from: a */
    private final ClassId f179235a;

    /* JADX INFO: renamed from: b */
    private final int f179236b;

    public ClassLiteralValue(ClassId classId, int i3) {
        Intrinsics.m151744j(classId, "classId");
        this.f179235a = classId;
        this.f179236b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m156562a() {
        return this.f179235a;
    }

    /* JADX INFO: renamed from: b */
    public final int m156563b() {
        return this.f179236b;
    }

    /* JADX INFO: renamed from: c */
    public final int m156564c() {
        return this.f179236b;
    }

    /* JADX INFO: renamed from: d */
    public final ClassId m156565d() {
        return this.f179235a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassLiteralValue)) {
            return false;
        }
        ClassLiteralValue classLiteralValue = (ClassLiteralValue) obj;
        return Intrinsics.m151739e(this.f179235a, classLiteralValue.f179235a) && this.f179236b == classLiteralValue.f179236b;
    }

    public int hashCode() {
        return (this.f179235a.hashCode() * 31) + this.f179236b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i3 = this.f179236b;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append("kotlin/Array<");
        }
        sb.append(this.f179235a);
        int i5 = this.f179236b;
        for (int i6 = 0; i6 < i5; i6++) {
            sb.append(">");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
