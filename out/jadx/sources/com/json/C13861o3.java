package com.json;

import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ProcessLifecycleOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.o3 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/o3;", "Lcom/ironsource/g4;", "Lcom/ironsource/ij;", "observer", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13861o3 implements InterfaceC13503g4 {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.ironsource.o3$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/o3$a;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "", "onStateChanged", "", "other", "", "equals", "", "hashCode", "Lcom/ironsource/ij;", "a", "Lcom/ironsource/ij;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/ij;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    static final class a implements LifecycleEventObserver {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC13592ij listener;

        /* JADX INFO: renamed from: com.ironsource.o3$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class C28354a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f102378a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f102378a = iArr;
            }
        }

        public a(@NotNull InterfaceC13592ij listener) {
            Intrinsics.m151744j(listener, "listener");
            this.listener = listener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97189a(Lifecycle.Event event, a this$0) {
            Intrinsics.m151744j(event, "$event");
            Intrinsics.m151744j(this$0, "this$0");
            int i3 = C28354a.f102378a[event.ordinal()];
            if (i3 == 1) {
                this$0.listener.mo95363c();
                return;
            }
            if (i3 == 2) {
                this$0.listener.mo95361a();
            } else if (i3 == 3) {
                this$0.listener.mo95364d();
            } else {
                if (i3 != 4) {
                    return;
                }
                this$0.listener.mo95362b();
            }
        }

        public boolean equals(@Nullable Object other) {
            InterfaceC13592ij interfaceC13592ij = this.listener;
            a aVar = other instanceof a ? (a) other : null;
            return Intrinsics.m151739e(interfaceC13592ij, aVar != null ? aVar.listener : null);
        }

        public int hashCode() {
            return this.listener.hashCode();
        }

        @Override // androidx.p504lifecycle.LifecycleEventObserver
        public void onStateChanged(@NotNull LifecycleOwner source, @NotNull final Lifecycle.Event event) {
            Intrinsics.m151744j(source, "source");
            Intrinsics.m151744j(event, "event");
            IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, new Runnable() { // from class: com.ironsource.qy
                @Override // java.lang.Runnable
                public final void run() {
                    C13861o3.a.m97189a(event, this);
                }
            }, 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m97185c(InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "$observer");
        ProcessLifecycleOwner.INSTANCE.m31413a().getLifecycle().mo31327a(new a(observer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m97186d(InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "$observer");
        ProcessLifecycleOwner.INSTANCE.m31413a().getLifecycle().mo31330d(new a(observer));
    }

    @Override // com.json.InterfaceC13503g4
    /* JADX INFO: renamed from: a */
    public void mo94597a(@NotNull final InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new Runnable() { // from class: com.ironsource.oy
            @Override // java.lang.Runnable
            public final void run() {
                C13861o3.m97185c(observer);
            }
        }, 0L, 2, null);
    }

    @Override // com.json.InterfaceC13503g4
    /* JADX INFO: renamed from: b */
    public void mo94598b(@NotNull final InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new Runnable() { // from class: com.ironsource.py
            @Override // java.lang.Runnable
            public final void run() {
                C13861o3.m97186d(observer);
            }
        }, 0L, 2, null);
    }
}
