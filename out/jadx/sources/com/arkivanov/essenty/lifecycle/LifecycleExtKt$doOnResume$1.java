package com.arkivanov.essenty.lifecycle;

import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"com/arkivanov/essenty/lifecycle/LifecycleExtKt$doOnResume$1", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "", C14170v8.h.f104203u0, "()V", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 176)
@SourceDebugExtension
public final class LifecycleExtKt$doOnResume$1 implements Lifecycle.Callbacks {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ boolean f61792a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Lifecycle f61793b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function0 f61794c;

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onCreate() {
        Lifecycle.Callbacks.DefaultImpls.m55124a(this);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onDestroy() {
        Lifecycle.Callbacks.DefaultImpls.m55125b(this);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onPause() {
        Lifecycle.Callbacks.DefaultImpls.m55126c(this);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onResume() {
        if (this.f61792a) {
            this.f61793b.mo54881a(this);
        }
        this.f61794c.invoke();
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onStart() {
        Lifecycle.Callbacks.DefaultImpls.m55128e(this);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onStop() {
        Lifecycle.Callbacks.DefaultImpls.m55129f(this);
    }
}
