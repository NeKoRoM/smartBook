package com.google.mlkit.p202nl.translate;

import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.OnLifecycleEvent;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface Translator extends Closeable, LifecycleObserver {
    /* JADX INFO: renamed from: c0 */
    Task mo87880c0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();

    /* JADX INFO: renamed from: o0 */
    Task mo87881o0(String str);
}
