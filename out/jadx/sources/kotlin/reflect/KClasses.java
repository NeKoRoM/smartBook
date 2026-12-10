package kotlin.reflect;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "value", "a", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class KClasses {
    /* JADX INFO: renamed from: a */
    public static final Object m151933a(KClass kClass, Object obj) {
        Intrinsics.m151744j(kClass, "<this>");
        if (kClass.mo151713G(obj)) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + kClass.mo151720u());
    }
}
