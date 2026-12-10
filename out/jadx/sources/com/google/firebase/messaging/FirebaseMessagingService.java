package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.Rpc;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseMessagingService extends EnhancedIntentService {

    /* JADX INFO: renamed from: i */
    private static final Queue f91189i = new ArrayDeque(10);

    /* JADX INFO: renamed from: h */
    private Rpc f91190h;

    /* JADX INFO: renamed from: l */
    private boolean m85338l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Queue queue = f91189i;
        if (!queue.contains(str)) {
            if (queue.size() >= 10) {
                queue.remove();
            }
            queue.add(str);
            return false;
        }
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        Log.d("FirebaseMessaging", "Received duplicate message: " + str);
        return true;
    }

    /* JADX INFO: renamed from: m */
    private void m85339m(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.remove("androidx.content.wakelockid");
        if (NotificationParams.m85411t(extras)) {
            NotificationParams notificationParams = new NotificationParams(extras);
            ExecutorService executorServiceM85288e = FcmExecutors.m85288e();
            try {
                if (new DisplayNotification(this, notificationParams, executorServiceM85288e).m85259a()) {
                    executorServiceM85288e.shutdown();
                    return;
                } else {
                    executorServiceM85288e.shutdown();
                    if (MessagingAnalytics.m85373D(intent)) {
                        MessagingAnalytics.m85397w(intent);
                    }
                }
            } catch (Throwable th) {
                executorServiceM85288e.shutdown();
                throw th;
            }
        }
        m85345r(new RemoteMessage(extras));
    }

    /* JADX INFO: renamed from: n */
    private String m85340n(Intent intent) {
        String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    /* JADX INFO: renamed from: o */
    private Rpc m85341o(Context context) {
        if (this.f91190h == null) {
            this.f91190h = new Rpc(context.getApplicationContext());
        }
        return this.f91190h;
    }

    /* JADX INFO: renamed from: p */
    private void m85342p(Intent intent) {
        if (!m85338l(intent.getStringExtra("google.message_id"))) {
            m85343v(intent);
        }
        m85341o(this).messageHandled(new CloudMessage(intent));
    }

    /* JADX INFO: renamed from: v */
    private void m85343v(Intent intent) {
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra) {
            case "deleted_messages":
                m85344q();
                break;
            case "gcm":
                MessagingAnalytics.m85399y(intent);
                m85339m(intent);
                break;
            case "send_error":
                m85348u(m85340n(intent), new SendException(intent.getStringExtra("error")));
                break;
            case "send_event":
                m85346s(intent.getStringExtra("google.message_id"));
                break;
            default:
                Log.w("FirebaseMessaging", "Received message with unknown type: " + stringExtra);
                break;
        }
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    /* JADX INFO: renamed from: e */
    protected Intent mo85267e(Intent intent) {
        return ServiceStarter.m85460b().m85462c();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    /* JADX INFO: renamed from: f */
    public void mo85268f(Intent intent) {
        String action = intent.getAction();
        if ("com.google.android.c2dm.intent.RECEIVE".equals(action) || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            m85342p(intent);
            return;
        }
        if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
            m85347t(intent.getStringExtra("token"));
            return;
        }
        Log.d("FirebaseMessaging", "Unknown intent action: " + intent.getAction());
    }

    /* JADX INFO: renamed from: q */
    public void m85344q() {
    }

    /* JADX INFO: renamed from: r */
    public void m85345r(RemoteMessage remoteMessage) {
    }

    /* JADX INFO: renamed from: s */
    public void m85346s(String str) {
    }

    /* JADX INFO: renamed from: t */
    public void m85347t(String str) {
    }

    /* JADX INFO: renamed from: u */
    public void m85348u(String str, Exception exc) {
    }
}
