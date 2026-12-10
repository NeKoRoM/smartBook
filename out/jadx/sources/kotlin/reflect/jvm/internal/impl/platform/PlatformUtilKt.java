package kotlin.reflect.jvm.internal.impl.platform;

import com.unity3d.services.UnityAdsConstants;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class PlatformUtilKt {
    /* JADX INFO: renamed from: a */
    public static final String m155709a(TargetPlatform targetPlatform) {
        Intrinsics.m151744j(targetPlatform, "<this>");
        return CollectionsKt.m151091E0(targetPlatform.m155713b(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null);
    }
}
