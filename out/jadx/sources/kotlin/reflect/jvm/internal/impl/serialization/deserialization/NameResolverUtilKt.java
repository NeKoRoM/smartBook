package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes3.dex */
public final class NameResolverUtilKt {
    /* JADX INFO: renamed from: a */
    public static final ClassId m156852a(NameResolver nameResolver, int i3) {
        Intrinsics.m151744j(nameResolver, "<this>");
        ClassId classIdM155618f = ClassId.m155618f(nameResolver.mo155391a(i3), nameResolver.mo155392b(i3));
        Intrinsics.m151743i(classIdM155618f, "fromString(getQualifiedC… isLocalClassName(index))");
        return classIdM155618f;
    }

    /* JADX INFO: renamed from: b */
    public static final Name m156853b(NameResolver nameResolver, int i3) {
        Intrinsics.m151744j(nameResolver, "<this>");
        Name nameM155662e = Name.m155662e(nameResolver.getString(i3));
        Intrinsics.m151743i(nameM155662e, "guessByFirstCharacter(getString(index))");
        return nameM155662e;
    }
}
