package com.google.android.play.core.review.testing;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;

/* JADX INFO: loaded from: classes10.dex */
public class FakeReviewManager implements ReviewManager {

    /* JADX INFO: renamed from: a */
    private final Context f85707a;

    /* JADX INFO: renamed from: b */
    private ReviewInfo f85708b;

    /* JADX INFO: renamed from: c */
    private int f85709c;

    @Override // com.google.android.play.core.review.ReviewManager
    /* JADX INFO: renamed from: a */
    public Task mo79024a() {
        ReviewInfo reviewInfoM79022d = ReviewInfo.m79022d(PendingIntent.getBroadcast(this.f85707a, 0, new Intent(), Build.VERSION.SDK_INT >= 23 ? 67108864 : 0), false);
        this.f85708b = reviewInfoM79022d;
        return Tasks.forResult(reviewInfoM79022d);
    }

    @Override // com.google.android.play.core.review.ReviewManager
    /* JADX INFO: renamed from: b */
    public Task mo79025b(Activity activity, ReviewInfo reviewInfo) {
        if (reviewInfo != this.f85708b) {
            return Tasks.forException(new ReviewException(-2));
        }
        this.f85709c++;
        return Tasks.forResult(null);
    }
}
