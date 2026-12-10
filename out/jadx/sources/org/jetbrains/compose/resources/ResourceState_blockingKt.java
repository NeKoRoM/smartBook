package org.jetbrains.compose.resources;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a]\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001ae\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "key1", "key2", "Lkotlin/Function0;", "getDefault", "Lkotlin/Function2;", "Lorg/jetbrains/compose/resources/ResourceEnvironment;", "Lkotlin/coroutines/Continuation;", "block", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "key3", "a", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ResourceState_blockingKt {
    /* JADX INFO: renamed from: a */
    public static final State m163700a(Object key1, Object key2, Object key3, Function0 getDefault, Function2 block, Composer composer, int i3) {
        Intrinsics.m151744j(key1, "key1");
        Intrinsics.m151744j(key2, "key2");
        Intrinsics.m151744j(key3, "key3");
        Intrinsics.m151744j(getDefault, "getDefault");
        Intrinsics.m151744j(block, "block");
        composer.mo14936q(-1116698203);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1116698203, i3, -1, "org.jetbrains.compose.resources.rememberResourceState (ResourceState.blocking.kt:41)");
        }
        ResourceEnvironment resourceEnvironmentMo163618a = ((ComposeEnvironment) composer.mo14900C(ResourceEnvironmentKt.m163674e())).mo163618a(composer, 0);
        composer.mo14936q(406061423);
        boolean zMo14935p = composer.mo14935p(key1) | composer.mo14935p(key2) | composer.mo14935p(key3) | composer.mo14935p(resourceEnvironmentMo163618a);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(BuildersKt__BuildersKt.m158290b(null, new ResourceState_blockingKt$rememberResourceState$3$1(block, resourceEnvironmentMo163618a, null), 1, null), null, 2, null);
            composer.mo14902E(objMo14909L);
        }
        MutableState mutableState = (MutableState) objMo14909L;
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return mutableState;
    }

    /* JADX INFO: renamed from: b */
    public static final State m163701b(Object key1, Object key2, Function0 getDefault, Function2 block, Composer composer, int i3) {
        Intrinsics.m151744j(key1, "key1");
        Intrinsics.m151744j(key2, "key2");
        Intrinsics.m151744j(getDefault, "getDefault");
        Intrinsics.m151744j(block, "block");
        composer.mo14936q(1165507973);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1165507973, i3, -1, "org.jetbrains.compose.resources.rememberResourceState (ResourceState.blocking.kt:25)");
        }
        ResourceEnvironment resourceEnvironmentMo163618a = ((ComposeEnvironment) composer.mo14900C(ResourceEnvironmentKt.m163674e())).mo163618a(composer, 0);
        composer.mo14936q(406048553);
        boolean zMo14935p = composer.mo14935p(key1) | composer.mo14935p(key2) | composer.mo14935p(resourceEnvironmentMo163618a);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(BuildersKt__BuildersKt.m158290b(null, new ResourceState_blockingKt$rememberResourceState$2$1(block, resourceEnvironmentMo163618a, null), 1, null), null, 2, null);
            composer.mo14902E(objMo14909L);
        }
        MutableState mutableState = (MutableState) objMo14909L;
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return mutableState;
    }
}
