package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityOptionsCompat {

    private static class ActivityOptionsCompatImpl extends ActivityOptionsCompat {

        /* JADX INFO: renamed from: a */
        private final ActivityOptions f35108a;

        ActivityOptionsCompatImpl(ActivityOptions activityOptions) {
            this.f35108a = activityOptions;
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* JADX INFO: renamed from: b */
        public Bundle mo26374b() {
            return this.f35108a.toBundle();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ActivityOptions m26375a(Activity activity, View view, String str) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, view, str);
        }

        @SafeVarargs
        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ActivityOptions m26376b(Activity activity, Pair<View, String>... pairArr) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static ActivityOptions m26377c() {
            return ActivityOptions.makeTaskLaunchBehind();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ActivityOptions m26378a() {
            return ActivityOptions.makeBasic();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ActivityOptions m26379b(View view, int i3, int i4, int i5, int i6) {
            return ActivityOptions.makeClipRevealAnimation(view, i3, i4, i5, i6);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m26380c(ActivityOptions activityOptions, PendingIntent pendingIntent) {
            activityOptions.requestUsageTimeReport(pendingIntent);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Rect m26381a(ActivityOptions activityOptions) {
            return activityOptions.getLaunchBounds();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ActivityOptions m26382b(ActivityOptions activityOptions, Rect rect) {
            return activityOptions.setLaunchBounds(rect);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ActivityOptions m26383a(ActivityOptions activityOptions, boolean z2) {
            return activityOptions.setShareIdentityEnabled(z2);
        }
    }

    protected ActivityOptionsCompat() {
    }

    /* JADX INFO: renamed from: a */
    public static ActivityOptionsCompat m26373a(Context context, int i3, int i4) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeCustomAnimation(context, i3, i4));
    }

    /* JADX INFO: renamed from: b */
    public Bundle mo26374b() {
        return null;
    }
}
