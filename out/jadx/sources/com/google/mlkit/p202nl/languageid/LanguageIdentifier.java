package com.google.mlkit.p202nl.languageid;

import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;

/* JADX INFO: loaded from: classes8.dex */
public interface LanguageIdentifier extends Closeable, LifecycleObserver, OptionalModuleApi {
    /* JADX INFO: renamed from: E0 */
    Task mo87856E0(String str);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();
}
