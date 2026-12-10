package com.arkivanov.essenty.lifecycle;

import androidx.p504lifecycle.LifecycleObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\rj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/EssentyLifecycleInterop;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle;", "delegate", "<init>", "(Landroidx/lifecycle/Lifecycle;)V", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "callbacks", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;)V", "a", "Landroidx/lifecycle/Lifecycle;", "Ljava/util/HashMap;", "Landroidx/lifecycle/LifecycleObserver;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "observerMap", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "getState", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "state", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class EssentyLifecycleInterop implements Lifecycle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.p504lifecycle.Lifecycle delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HashMap observerMap;

    public EssentyLifecycleInterop(androidx.p504lifecycle.Lifecycle delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        this.delegate = delegate;
        this.observerMap = new HashMap();
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: a */
    public void mo54881a(Lifecycle.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        LifecycleObserver lifecycleObserver = (LifecycleObserver) this.observerMap.remove(callbacks);
        if (lifecycleObserver != null) {
            this.delegate.mo31330d(lifecycleObserver);
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: b */
    public void mo54882b(final Lifecycle.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        if (this.observerMap.containsKey(callbacks)) {
            throw new IllegalStateException("Already subscribed");
        }
        AndroidLifecycleObserver androidLifecycleObserver = new AndroidLifecycleObserver(callbacks, new Function0<Unit>() { // from class: com.arkivanov.essenty.lifecycle.EssentyLifecycleInterop$subscribe$observer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168345invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168345invoke() {
                this.f61777g.observerMap.remove(callbacks);
            }
        });
        this.observerMap.put(callbacks, androidLifecycleObserver);
        this.delegate.mo31327a(androidLifecycleObserver);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: getState */
    public Lifecycle.State get_state() {
        return AndroidExtKt.m55122c(this.delegate.getState());
    }
}
