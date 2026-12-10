package com.google.firebase.database.core;

import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.connection.HostInfo;
import com.google.firebase.database.connection.PersistentConnection;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.logging.Logger;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public interface Platform {
    /* JADX INFO: renamed from: a */
    EventTarget mo83773a(Context context);

    /* JADX INFO: renamed from: b */
    Logger mo83774b(Context context, Logger.Level level, List list);

    /* JADX INFO: renamed from: c */
    PersistenceManager mo83775c(Context context, String str);

    /* JADX INFO: renamed from: d */
    File mo83776d();

    /* JADX INFO: renamed from: e */
    PersistentConnection mo83777e(Context context, ConnectionContext connectionContext, HostInfo hostInfo, PersistentConnection.Delegate delegate);

    /* JADX INFO: renamed from: f */
    String mo83778f(Context context);

    /* JADX INFO: renamed from: g */
    RunLoop mo83779g(Context context);
}
