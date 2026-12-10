package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.CallableId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes2.dex */
public final class SuspendFunctionTypeUtilKt {

    /* JADX INFO: renamed from: a */
    public static final FqName f179532a = new FqName("kotlin.suspend");

    /* JADX INFO: renamed from: b */
    public static final CallableId f179533b;

    static {
        FqName fqName = StandardNames.f176493v;
        Name nameM155663g = Name.m155663g("suspend");
        Intrinsics.m151743i(nameM155663g, "identifier(\"suspend\")");
        f179533b = new CallableId(fqName, nameM155663g);
    }
}
