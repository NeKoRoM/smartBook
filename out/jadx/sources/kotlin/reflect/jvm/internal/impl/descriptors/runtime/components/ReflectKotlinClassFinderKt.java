package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
public final class ReflectKotlinClassFinderKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final String m153180b(ClassId classId) {
        String strM155631b = classId.m155625i().m155631b();
        Intrinsics.m151743i(strM155631b, "relativeClassName.asString()");
        String strI = StringsKt.m157962I(strM155631b, '.', '$', false, 4, null);
        if (classId.m155624h().m155633d()) {
            return strI;
        }
        return classId.m155624h() + '.' + strI;
    }
}
