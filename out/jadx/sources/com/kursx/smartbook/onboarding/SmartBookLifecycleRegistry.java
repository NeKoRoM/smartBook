package com.kursx.smartbook.onboarding;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.lifecycle.LifecycleRegistry;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\rR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/onboarding/SmartBookLifecycleRegistry;", "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "required", "", "c", "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;)V", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "callbacks", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;)V", "a", "onCreate", "()V", "onStart", C14170v8.h.f104203u0, C14170v8.h.f104201t0, "onStop", "onDestroy", "", "Ljava/util/Set;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "_state", "getState", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "state", "onboarding_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SmartBookLifecycleRegistry implements LifecycleRegistry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Set callbacks;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Lifecycle.State _state;

    /* JADX INFO: renamed from: c */
    private final void m104606c(Lifecycle.State required) {
        Lifecycle.State state = this._state;
        if (state == required) {
            return;
        }
        throw new IllegalStateException(("Expected state " + required + " but was " + state).toString());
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
        m104606c(Lifecycle.State.INITIALIZED);
        this._state = Lifecycle.State.CREATED;
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onCreate();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onDestroy() {
        m104606c(Lifecycle.State.CREATED);
        this._state = Lifecycle.State.DESTROYED;
        Iterator it = CollectionsKt.m151109W0(this.callbacks).iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onDestroy();
        }
        this.callbacks = SetsKt.m151242e();
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onPause() {
        m104606c(Lifecycle.State.RESUMED);
        this._state = Lifecycle.State.STARTED;
        Iterator it = CollectionsKt.m151109W0(this.callbacks).iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onPause();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onResume() {
        m104606c(Lifecycle.State.STARTED);
        this._state = Lifecycle.State.RESUMED;
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onResume();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onStart() {
        m104606c(Lifecycle.State.CREATED);
        this._state = Lifecycle.State.STARTED;
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onStart();
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onStop() {
        m104606c(Lifecycle.State.STARTED);
        this._state = Lifecycle.State.CREATED;
        Iterator it = CollectionsKt.m151109W0(this.callbacks).iterator();
        while (it.hasNext()) {
            ((Lifecycle.Callbacks) it.next()).onStop();
        }
    }
}
