package com.arkivanov.essenty.lifecycle;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u000fR\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/LifecycleRegistryImpl;", "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "initialState", "<init>", "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;)V", "required", "", "c", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "callbacks", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;)V", "a", "onCreate", "()V", "onStart", C14170v8.h.f104203u0, C14170v8.h.f104201t0, "onStop", "onDestroy", "", "Ljava/util/Set;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "_state", "getState", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "state", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LifecycleRegistryImpl implements LifecycleRegistry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Set callbacks;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Lifecycle.State _state;

    public LifecycleRegistryImpl(Lifecycle.State initialState) {
        Intrinsics.m151744j(initialState, "initialState");
        this.callbacks = SetsKt.m151242e();
        this._state = initialState;
    }

    /* JADX INFO: renamed from: c */
    private final void m55139c(Lifecycle.State required) {
        if (this._state == required) {
            return;
        }
        throw new IllegalStateException(("Expected state " + required + " but was " + this._state).toString());
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: a */
    public void mo54881a(Lifecycle.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        this.callbacks = SetsKt.m151248k(this.callbacks, callbacks);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: b */
    public void mo54882b(Lifecycle.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        if (this.callbacks.contains(callbacks)) {
            throw new IllegalStateException("Already subscribed");
        }
        this.callbacks = SetsKt.m151250m(this.callbacks, callbacks);
        Lifecycle.State state = this._state;
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            callbacks.onCreate();
        }
        if (state.compareTo(Lifecycle.State.STARTED) >= 0) {
            callbacks.onStart();
        }
        if (state.compareTo(Lifecycle.State.RESUMED) >= 0) {
            callbacks.onResume();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: getState, reason: from getter */
    public Lifecycle.State get_state() {
        return this._state;
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onCreate() {
        m55139c(Lifecycle.State.INITIALIZED);
        this._state = Lifecycle.State.CREATED;
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onCreate();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onDestroy() {
        m55139c(Lifecycle.State.CREATED);
        this._state = Lifecycle.State.DESTROYED;
        Iterator it = CollectionsKt.m151109W0(this.callbacks).iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onDestroy();
        }
        this.callbacks = SetsKt.m151242e();
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onPause() {
        m55139c(Lifecycle.State.RESUMED);
        this._state = Lifecycle.State.STARTED;
        Iterator it = CollectionsKt.m151109W0(this.callbacks).iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onPause();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onResume() {
        m55139c(Lifecycle.State.STARTED);
        this._state = Lifecycle.State.RESUMED;
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onResume();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onStart() {
        m55139c(Lifecycle.State.CREATED);
        this._state = Lifecycle.State.STARTED;
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onStart();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onStop() {
        m55139c(Lifecycle.State.STARTED);
        this._state = Lifecycle.State.CREATED;
        Iterator it = CollectionsKt.m151109W0(this.callbacks).iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onStop();
        }
    }
}
