package androidx.view.result;

import androidx.core.app.ActivityOptionsCompat;
import androidx.view.result.contract.ActivityResultContract;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Landroidx/activity/result/ActivityResultCallerLauncher;", "I", "O", "Landroidx/activity/result/ActivityResultLauncher;", "", "input", "Landroidx/core/app/ActivityOptionsCompat;", "options", "f", "(Lkotlin/Unit;Landroidx/core/app/ActivityOptionsCompat;)V", "c", "()V", "a", "Landroidx/activity/result/ActivityResultLauncher;", "getLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "launcher", "Landroidx/activity/result/contract/ActivityResultContract;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/activity/result/contract/ActivityResultContract;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/activity/result/contract/ActivityResultContract;", "callerContract", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "callerInput", "activity-ktx_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ActivityResultCallerLauncher<I, O> extends ActivityResultLauncher<Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ActivityResultLauncher launcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ActivityResultContract callerContract;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object callerInput;

    @Override // androidx.view.result.ActivityResultLauncher
    /* JADX INFO: renamed from: c */
    public void mo373c() {
        this.launcher.mo373c();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ActivityResultContract getCallerContract() {
        return this.callerContract;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Object getCallerInput() {
        return this.callerInput;
    }

    @Override // androidx.view.result.ActivityResultLauncher
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo372b(Unit input, ActivityOptionsCompat options) {
        this.launcher.mo372b(this.callerInput, options);
    }
}
