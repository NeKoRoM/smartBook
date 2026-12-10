package p000a;

import com.dynatrace.android.agent.DTXAction;
import com.dynatrace.android.agent.Dynatrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: a.m */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class C0125m {
    /* JADX INFO: renamed from: a */
    public static void m115a(EnumC0095j actionName, Object obj) {
        Intrinsics.m151744j(actionName, "actionName");
        DTXAction dTXActionM61038c = Dynatrace.m61038c(actionName.f551b);
        dTXActionM61038c.reportEvent(String.valueOf(obj));
        dTXActionM61038c.mo60995d();
    }
}
