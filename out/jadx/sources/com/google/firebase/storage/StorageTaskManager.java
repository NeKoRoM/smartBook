package com.google.firebase.storage;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class StorageTaskManager {

    /* JADX INFO: renamed from: c */
    private static final StorageTaskManager f92460c = new StorageTaskManager();

    /* JADX INFO: renamed from: a */
    private final Map f92461a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Object f92462b = new Object();

    StorageTaskManager() {
    }

    /* JADX INFO: renamed from: b */
    static StorageTaskManager m86961b() {
        return f92460c;
    }

    /* JADX INFO: renamed from: a */
    public void m86962a(StorageTask storageTask) {
        synchronized (this.f92462b) {
            this.f92461a.put(storageTask.mo86851z().toString(), new WeakReference(storageTask));
        }
    }
}
