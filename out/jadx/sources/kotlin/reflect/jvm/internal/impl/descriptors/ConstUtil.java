package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes4.dex */
public final class ConstUtil {

    /* JADX INFO: renamed from: a */
    public static final ConstUtil f176740a = new ConstUtil();

    private ConstUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m152688a(KotlinType type) {
        Intrinsics.m151744j(type, "type");
        return ConstUtilKt.m152689a(type);
    }
}
