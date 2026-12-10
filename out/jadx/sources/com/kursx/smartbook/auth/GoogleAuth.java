package com.kursx.smartbook.auth;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.IntentSenderRequest;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/auth/GoogleAuth;", "", "<init>", "()V", "Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;", "Landroid/app/Activity;", "activity", "", "c", "(Landroid/app/Activity;)V", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/IntentSenderRequest;", "googleAuthLauncher", "e", "(Landroid/app/Activity;Landroidx/activity/result/ActivityResultLauncher;)V", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleAuth {

    /* JADX INFO: renamed from: a */
    public static final GoogleAuth f105764a = new GoogleAuth();

    private GoogleAuth() {
    }

    /* JADX INFO: renamed from: b */
    private final GoogleSignInOptions m100131b() {
        GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken("323275754072-2i5g04ll3j02bik6h9hniti8o5996nbm.apps.googleusercontent.com").requestEmail().build();
        Intrinsics.m151743i(googleSignInOptionsBuild, "build(...)");
        return googleSignInOptionsBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m100132d(GoogleSignInClient googleSignInClient, Task task) {
        Intrinsics.m151744j(task, "task");
        if (task.isSuccessful()) {
            googleSignInClient.revokeAccess();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m100133c(Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        final GoogleSignInClient client = GoogleSignIn.getClient(activity, m100131b());
        Intrinsics.m151743i(client, "getClient(...)");
        client.signOut().addOnCompleteListener(activity, new OnCompleteListener() { // from class: com.kursx.smartbook.auth.a
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                GoogleAuth.m100132d(client, task);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m100134e(Activity activity, ActivityResultLauncher googleAuthLauncher) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(googleAuthLauncher, "googleAuthLauncher");
        try {
            GoogleSignInClient client = GoogleSignIn.getClient(activity, m100131b());
            Intrinsics.m151743i(client, "getClient(...)");
            Intent signInIntent = client.getSignInIntent();
            Intrinsics.m151743i(signInIntent, "getSignInIntent(...)");
            PendingIntent activity2 = Build.VERSION.SDK_INT >= 23 ? PendingIntent.getActivity(activity, 0, signInIntent, 67108864) : PendingIntent.getActivity(activity, 0, signInIntent, 1073741824);
            Intrinsics.m151741g(activity2);
            googleAuthLauncher.m420a(new IntentSenderRequest.Builder(activity2).m438a());
        } catch (HttpException e3) {
            LoggerKt.m108356c(new SmartBookHttpException(e3, "GoogleAuth"), null, 2, null);
        } catch (Exception e4) {
            LoggerKt.m108356c(e4, null, 2, null);
        }
    }
}
