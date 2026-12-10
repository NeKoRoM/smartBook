package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.internal.zzt;
import com.google.android.play.core.review.internal.zzw;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"RestrictedApi"})
public final class zzi {

    /* JADX INFO: renamed from: c */
    private static final com.google.android.play.core.review.internal.zzi f85720c = new com.google.android.play.core.review.internal.zzi("ReviewService");

    /* JADX INFO: renamed from: a */
    zzt f85721a;

    /* JADX INFO: renamed from: b */
    private final String f85722b;

    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.play.core.review.zze] */
    public zzi(Context context) {
        this.f85722b = context.getPackageName();
        if (zzw.m79064a(context)) {
            this.f85721a = new zzt(context, f85720c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), new Object() { // from class: com.google.android.play.core.review.zze
            }, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Task m79068a() {
        String str = this.f85722b;
        com.google.android.play.core.review.internal.zzi zziVar = f85720c;
        zziVar.m79035c("requestInAppReview (%s)", str);
        if (this.f85721a == null) {
            zziVar.m79033a("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.forException(new ReviewException(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f85721a.m79060s(new zzf(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
