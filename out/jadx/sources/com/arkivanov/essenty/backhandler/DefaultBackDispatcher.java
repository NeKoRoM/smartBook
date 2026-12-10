package com.arkivanov.essenty.backhandler;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\fJ2\u0010\u0013\u001a\u00020\u00042!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00040\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\"R(\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u000e0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010%R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010\u0011\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0016¨\u0006*"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/DefaultBackDispatcher;", "Lcom/arkivanov/essenty/backhandler/BackDispatcher;", "<init>", "()V", "", "j", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "callback", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/essenty/backhandler/BackCallback;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/backhandler/BackCallback;)V", "e", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isEnabled", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "(Lkotlin/jvm/functions/Function1;)V", "c", "()Z", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "backEvent", "g", "(Lcom/arkivanov/essenty/backhandler/BackEvent;)Z", "f", "(Lcom/arkivanov/essenty/backhandler/BackEvent;)V", "h", "", "Ljava/util/Set;", "set", "Lcom/arkivanov/essenty/backhandler/DefaultBackDispatcher$ProgressData;", "Lcom/arkivanov/essenty/backhandler/DefaultBackDispatcher$ProgressData;", "progressData", "enabledChangedListeners", "Z", "hasEnabledCallback", "Lkotlin/jvm/functions/Function1;", "onCallbackEnabledChanged", "ProgressData", "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultBackDispatcher implements BackDispatcher {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ProgressData progressData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean hasEnabledCallback;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Set set = SetsKt.m151242e();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Set enabledChangedListeners = SetsKt.m151242e();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function1 onCallbackEnabledChanged = new Function1<Boolean, Unit>() { // from class: com.arkivanov.essenty.backhandler.DefaultBackDispatcher$onCallbackEnabledChanged$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m55109b(boolean z2) {
            this.f61766g.m55105j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m55109b(((Boolean) obj).booleanValue());
            return Unit.f175455a;
        }
    };

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/DefaultBackDispatcher$ProgressData;", "", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "startEvent", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "callback", "<init>", "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lcom/arkivanov/essenty/backhandler/BackCallback;)V", "a", "Lcom/arkivanov/essenty/backhandler/BackEvent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/arkivanov/essenty/backhandler/BackEvent;", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "()Lcom/arkivanov/essenty/backhandler/BackCallback;", "c", "(Lcom/arkivanov/essenty/backhandler/BackCallback;)V", "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class ProgressData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final BackEvent startEvent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private BackCallback callback;

        public ProgressData(BackEvent startEvent, BackCallback backCallback) {
            Intrinsics.m151744j(startEvent, "startEvent");
            this.startEvent = startEvent;
            this.callback = backCallback;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final BackCallback getCallback() {
            return this.callback;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final BackEvent getStartEvent() {
            return this.startEvent;
        }

        /* JADX INFO: renamed from: c */
        public final void m55108c(BackCallback backCallback) {
            this.callback = backCallback;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m55105j() {
        boolean zIsEnabled = isEnabled();
        if (this.hasEnabledCallback != zIsEnabled) {
            this.hasEnabledCallback = zIsEnabled;
            Iterator it = this.enabledChangedListeners.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(Boolean.valueOf(zIsEnabled));
            }
        }
    }

    @Override // com.arkivanov.essenty.backhandler.BackDispatcher
    /* JADX INFO: renamed from: a */
    public void mo55094a(Function1 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.enabledChangedListeners = SetsKt.m151250m(this.enabledChangedListeners, listener);
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandler
    /* JADX INFO: renamed from: b */
    public void mo54649b(BackCallback callback) {
        Intrinsics.m151744j(callback, "callback");
        if (this.set.contains(callback)) {
            throw new IllegalStateException("Callback is already registered");
        }
        this.set = SetsKt.m151250m(this.set, callback);
        callback.m55087b(this.onCallbackEnabledChanged);
        m55105j();
    }

    @Override // com.arkivanov.essenty.backhandler.BackDispatcher
    /* JADX INFO: renamed from: c */
    public boolean mo55095c() {
        BackCallback backCallbackM55112a;
        ProgressData progressData = this.progressData;
        if (progressData == null || (backCallbackM55112a = progressData.getCallback()) == null) {
            backCallbackM55112a = UtilsKt.m55112a(this.set);
        }
        this.progressData = null;
        if (backCallbackM55112a != null) {
            backCallbackM55112a.mo54850e();
        }
        return backCallbackM55112a != null;
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandler
    /* JADX INFO: renamed from: d */
    public boolean mo54650d(BackCallback callback) {
        Intrinsics.m151744j(callback, "callback");
        return this.set.contains(callback);
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandler
    /* JADX INFO: renamed from: e */
    public void mo54651e(BackCallback callback) {
        Intrinsics.m151744j(callback, "callback");
        if (!this.set.contains(callback)) {
            throw new IllegalStateException("Callback is not registered");
        }
        this.set = SetsKt.m151248k(this.set, callback);
        callback.m55090i(this.onCallbackEnabledChanged);
        ProgressData progressData = this.progressData;
        if (Intrinsics.m151739e(callback, progressData != null ? progressData.getCallback() : null)) {
            ProgressData progressData2 = this.progressData;
            if (progressData2 != null) {
                progressData2.m55108c(null);
            }
            callback.mo54851f();
        }
        m55105j();
    }

    @Override // com.arkivanov.essenty.backhandler.BackDispatcher
    /* JADX INFO: renamed from: f */
    public void mo55096f(BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        ProgressData progressData = this.progressData;
        if (progressData == null) {
            return;
        }
        if (progressData.getCallback() == null) {
            progressData.m55108c(UtilsKt.m55112a(this.set));
            BackCallback callback = progressData.getCallback();
            if (callback != null) {
                callback.mo54853h(progressData.getStartEvent());
            }
        }
        BackCallback callback2 = progressData.getCallback();
        if (callback2 != null) {
            callback2.mo54852g(backEvent);
        }
    }

    @Override // com.arkivanov.essenty.backhandler.BackDispatcher
    /* JADX INFO: renamed from: g */
    public boolean mo55097g(BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        BackCallback backCallbackM55112a = UtilsKt.m55112a(this.set);
        if (backCallbackM55112a == null) {
            return false;
        }
        this.progressData = new ProgressData(backEvent, backCallbackM55112a);
        backCallbackM55112a.mo54853h(backEvent);
        return true;
    }

    @Override // com.arkivanov.essenty.backhandler.BackDispatcher
    /* JADX INFO: renamed from: h */
    public void mo55098h() {
        BackCallback callback;
        ProgressData progressData = this.progressData;
        if (progressData != null && (callback = progressData.getCallback()) != null) {
            callback.mo54851f();
        }
        this.progressData = null;
    }

    @Override // com.arkivanov.essenty.backhandler.BackDispatcher
    public boolean isEnabled() {
        Set set = this.set;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((BackCallback) it.next()).m55089d()) {
                return true;
            }
        }
        return false;
    }
}
