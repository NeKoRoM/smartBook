package androidx.view.result;

import android.content.Context;
import android.content.Intent;
import androidx.view.result.contract.ActivityResultContract;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u000b\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"I", "O", "androidx/activity/result/ActivityResultCallerLauncher$resultContract$2$1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/activity/result/ActivityResultCallerLauncher$resultContract$2$1;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class ActivityResultCallerLauncher$resultContract$2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ActivityResultCallerLauncher f1586g;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1] */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C03551 invoke() {
        final ActivityResultCallerLauncher activityResultCallerLauncher = this.f1586g;
        return new ActivityResultContract<Unit, Object>() { // from class: androidx.activity.result.ActivityResultCallerLauncher$resultContract$2.1
            @Override // androidx.view.result.contract.ActivityResultContract
            /* JADX INFO: renamed from: c */
            public Object mo418c(int resultCode, Intent intent) {
                return activityResultCallerLauncher.getCallerContract().mo418c(resultCode, intent);
            }

            @Override // androidx.view.result.contract.ActivityResultContract
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Intent mo417a(Context context, Unit input) {
                return activityResultCallerLauncher.getCallerContract().mo417a(context, activityResultCallerLauncher.getCallerInput());
            }
        };
    }
}
