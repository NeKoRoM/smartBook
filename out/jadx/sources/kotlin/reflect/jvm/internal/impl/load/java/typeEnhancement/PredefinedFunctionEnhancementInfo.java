package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public final class PredefinedFunctionEnhancementInfo {

    /* JADX INFO: renamed from: a */
    private final TypeEnhancementInfo f177806a;

    /* JADX INFO: renamed from: b */
    private final List f177807b;

    public PredefinedFunctionEnhancementInfo(TypeEnhancementInfo typeEnhancementInfo, List parametersInfo) {
        Intrinsics.m151744j(parametersInfo, "parametersInfo");
        this.f177806a = typeEnhancementInfo;
        this.f177807b = parametersInfo;
    }

    /* JADX INFO: renamed from: a */
    public final List m153997a() {
        return this.f177807b;
    }

    /* JADX INFO: renamed from: b */
    public final TypeEnhancementInfo m153998b() {
        return this.f177806a;
    }
}
