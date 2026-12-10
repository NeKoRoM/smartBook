package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"RestrictedApi"})
public final class zzd implements ReviewManager {

    /* JADX INFO: renamed from: a */
    private final zzi f85713a;

    /* JADX INFO: renamed from: b */
    private final Handler f85714b = new Handler(Looper.getMainLooper());

    zzd(zzi zziVar) {
        this.f85713a = zziVar;
    }

    @Override // com.google.android.play.core.review.ReviewManager
    /* JADX INFO: renamed from: a */
    public final Task mo79024a() {
        return this.f85713a.m79068a();
    }

    @Override // com.google.android.play.core.review.ReviewManager
    /* JADX INFO: renamed from: b */
    public final Task mo79025b(Activity activity, ReviewInfo reviewInfo) {
        if (reviewInfo.zzb()) {
            return Tasks.forResult(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", reviewInfo.mo79023c());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new zzc(this, this.f85714b, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.getTask();
    }
}
