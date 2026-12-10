package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
@WorkerThread
public class ModelLoader {

    /* JADX INFO: renamed from: a */
    private static final GmsLogger f93392a = new GmsLogger("ModelLoader", "");

    /* JADX INFO: loaded from: classes14.dex */
    @KeepForSdk
    public interface ModelContentHandler {
    }

    /* JADX INFO: loaded from: classes14.dex */
    @KeepForSdk
    public interface ModelLoadingLogger {
    }

    /* JADX INFO: loaded from: classes14.dex */
    @KeepForSdk
    protected enum ModelLoadingState {
        NO_MODEL_LOADED,
        REMOTE_MODEL_LOADED,
        LOCAL_MODEL_LOADED
    }
}
