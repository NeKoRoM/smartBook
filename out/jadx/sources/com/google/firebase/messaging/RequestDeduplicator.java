package com.google.firebase.messaging;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
class RequestDeduplicator {

    /* JADX INFO: renamed from: a */
    private final Executor f91208a;

    /* JADX INFO: renamed from: b */
    private final Map f91209b = new ArrayMap();

    interface GetTokenRequest {
        Task start();
    }

    RequestDeduplicator(Executor executor) {
        this.f91208a = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Task m85456c(String str, Task task) {
        synchronized (this) {
            this.f91209b.remove(str);
        }
        return task;
    }

    /* JADX INFO: renamed from: b */
    synchronized Task m85457b(final String str, GetTokenRequest getTokenRequest) {
        Task task = (Task) this.f91209b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task taskContinueWithTask = getTokenRequest.start().continueWithTask(this.f91208a, new Continuation() { // from class: com.google.firebase.messaging.b0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return this.f91275a.m85456c(str, task2);
            }
        });
        this.f91209b.put(str, taskContinueWithTask);
        return taskContinueWithTask;
    }
}
