package com.google.firebase.database.android;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.connection.PersistentConnectionImpl;
import com.google.firebase.database.core.EventTarget;
import com.google.firebase.database.core.Platform;
import com.google.firebase.database.core.RunLoop;
import com.google.firebase.database.core.persistence.DefaultPersistenceManager;
import com.google.firebase.database.core.persistence.LRUCachePolicy;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.DefaultRunLoop;
import com.google.firebase.database.logging.AndroidLogger;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidPlatform implements Platform {

    /* JADX INFO: renamed from: a */
    private final Context f90036a;

    /* JADX INFO: renamed from: b */
    private final Set f90037b = new HashSet();

    /* JADX INFO: renamed from: c */
    private final FirebaseApp f90038c;

    public AndroidPlatform(FirebaseApp firebaseApp) {
        this.f90038c = firebaseApp;
        if (firebaseApp != null) {
            this.f90036a = firebaseApp.m82279k();
            return;
        }
        Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        Log.e("FirebaseDatabase", "ERROR: You must call FirebaseApp.initializeApp() before using Firebase Database.");
        Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        throw new RuntimeException("You need to call FirebaseApp.initializeApp() before using Firebase Database.");
    }

    @Override // com.google.firebase.database.core.Platform
    /* JADX INFO: renamed from: a */
    public EventTarget mo83773a(com.google.firebase.database.core.Context context) {
        return new AndroidEventTarget();
    }

    @Override // com.google.firebase.database.core.Platform
    /* JADX INFO: renamed from: b */
    public Logger mo83774b(com.google.firebase.database.core.Context context, Logger.Level level, List list) {
        return new AndroidLogger(level, list);
    }

    @Override // com.google.firebase.database.core.Platform
    /* JADX INFO: renamed from: c */
    public PersistenceManager mo83775c(com.google.firebase.database.core.Context context, String str) {
        String strM84165x = context.m84165x();
        String str2 = str + "_" + strM84165x;
        if (!this.f90037b.contains(str2)) {
            this.f90037b.add(str2);
            return new DefaultPersistenceManager(context, new SqlPersistenceStorageEngine(this.f90036a, context, str2), new LRUCachePolicy(context.m84161s()));
        }
        throw new DatabaseException("SessionPersistenceKey '" + strM84165x + "' has already been used.");
    }

    @Override // com.google.firebase.database.core.Platform
    /* JADX INFO: renamed from: d */
    public File mo83776d() {
        return this.f90036a.getApplicationContext().getDir("sslcache", 0);
    }

    @Override // com.google.firebase.database.core.Platform
    /* JADX INFO: renamed from: e */
    public PersistentConnection mo83777e(com.google.firebase.database.core.Context context, ConnectionContext connectionContext, HostInfo hostInfo, PersistentConnection.Delegate delegate) {
        final PersistentConnectionImpl persistentConnectionImpl = new PersistentConnectionImpl(connectionContext, hostInfo, delegate);
        this.f90038c.m82276g(new FirebaseApp.BackgroundStateChangeListener() { // from class: com.google.firebase.database.android.AndroidPlatform.2
            @Override // com.google.firebase.FirebaseApp.BackgroundStateChangeListener
            public void onBackgroundStateChanged(boolean z2) {
                if (z2) {
                    persistentConnectionImpl.mo83948o("app_in_background");
                } else {
                    persistentConnectionImpl.mo83949p("app_in_background");
                }
            }
        });
        return persistentConnectionImpl;
    }

    @Override // com.google.firebase.database.core.Platform
    /* JADX INFO: renamed from: f */
    public String mo83778f(com.google.firebase.database.core.Context context) {
        return Build.VERSION.SDK_INT + "/Android";
    }

    @Override // com.google.firebase.database.core.Platform
    /* JADX INFO: renamed from: g */
    public RunLoop mo83779g(com.google.firebase.database.core.Context context) {
        final LogWrapper logWrapperM84159q = context.m84159q("RunLoop");
        return new DefaultRunLoop() { // from class: com.google.firebase.database.android.AndroidPlatform.1
            @Override // com.google.firebase.database.core.utilities.DefaultRunLoop
            /* JADX INFO: renamed from: g */
            public void mo83780g(final Throwable th) {
                final String strM84537h = DefaultRunLoop.m84537h(th);
                logWrapperM84159q.m84762c(strM84537h, th);
                new Handler(AndroidPlatform.this.f90036a.getMainLooper()).post(new Runnable() { // from class: com.google.firebase.database.android.AndroidPlatform.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new RuntimeException(strM84537h, th);
                    }
                });
                m84538d().shutdownNow();
            }
        };
    }
}
