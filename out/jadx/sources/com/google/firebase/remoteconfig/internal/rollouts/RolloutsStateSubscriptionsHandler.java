package com.google.firebase.remoteconfig.internal.rollouts;

import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class RolloutsStateSubscriptionsHandler {

    /* JADX INFO: renamed from: a */
    private ConfigCacheClient f92050a;

    /* JADX INFO: renamed from: b */
    private RolloutsStateFactory f92051b;

    /* JADX INFO: renamed from: c */
    private Executor f92052c;

    /* JADX INFO: renamed from: d */
    private Set f92053d = Collections.newSetFromMap(new ConcurrentHashMap());

    public RolloutsStateSubscriptionsHandler(ConfigCacheClient configCacheClient, RolloutsStateFactory rolloutsStateFactory, Executor executor) {
        this.f92050a = configCacheClient;
        this.f92051b = rolloutsStateFactory;
        this.f92052c = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m86641f(Task task, final RolloutsStateSubscriber rolloutsStateSubscriber, ConfigContainer configContainer) {
        try {
            ConfigContainer configContainer2 = (ConfigContainer) task.getResult();
            if (configContainer2 != null) {
                final RolloutsState rolloutsStateM86635b = this.f92051b.m86635b(configContainer2);
                this.f92052c.execute(new Runnable() { // from class: y.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        rolloutsStateSubscriber.mo82691a(rolloutsStateM86635b);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e3) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e3);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m86642g(ConfigContainer configContainer) {
        try {
            final RolloutsState rolloutsStateM86635b = this.f92051b.m86635b(configContainer);
            for (final RolloutsStateSubscriber rolloutsStateSubscriber : this.f92053d) {
                this.f92052c.execute(new Runnable() { // from class: y.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        rolloutsStateSubscriber.mo82691a(rolloutsStateM86635b);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e3) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e3);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m86643h(final RolloutsStateSubscriber rolloutsStateSubscriber) {
        this.f92053d.add(rolloutsStateSubscriber);
        final Task taskM86473e = this.f92050a.m86473e();
        taskM86473e.addOnSuccessListener(this.f92052c, new OnSuccessListener() { // from class: y.a
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f195334a.m86641f(taskM86473e, rolloutsStateSubscriber, (ConfigContainer) obj);
            }
        });
    }
}
