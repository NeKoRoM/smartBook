package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.bf */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/bf;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "(Ljava/lang/Object;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13323bf<T> {

    /* JADX INFO: renamed from: com.ironsource.bf$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\rR$\u0010\f\u001a\u0004\u0018\u00018\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/bf$a;", "ListenerType", "Lcom/ironsource/bf;", "Ljava/lang/Runnable;", "runnable", "", "predicate", "", "a", "", "instanceId", PglCryptUtils.KEY_MESSAGE, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static class a<ListenerType> implements InterfaceC13323bf<ListenerType> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private ListenerType listener;

        /* JADX INFO: renamed from: com.ironsource.bf$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/bf$a$a", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class C28344a extends AbstractRunnableC14298yp {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Runnable f99392a;

            C28344a(Runnable runnable) {
                this.f99392a = runnable;
            }

            @Override // com.json.AbstractRunnableC14298yp
            /* JADX INFO: renamed from: a */
            public void mo93692a() {
                this.f99392a.run();
            }
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m93687a(a aVar, Runnable runnable, boolean z2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeOnUIThreadIfConditionMet");
            }
            if ((i3 & 2) != 0) {
                z2 = true;
            }
            aVar.m93689a(runnable, z2);
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final ListenerType m93688a() {
            return this.listener;
        }

        @Override // com.json.InterfaceC13323bf
        /* JADX INFO: renamed from: a */
        public void mo93686a(ListenerType listener) {
            this.listener = listener;
        }

        /* JADX INFO: renamed from: a */
        public final void m93689a(@NotNull Runnable runnable, boolean predicate) {
            Intrinsics.m151744j(runnable, "runnable");
            if (predicate) {
                IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C28344a(runnable), 0L, 2, null);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m93690a(@NotNull String instanceId, @NotNull String message) {
            Intrinsics.m151744j(instanceId, "instanceId");
            Intrinsics.m151744j(message, "message");
            IronLog.CALLBACK.info(message + " instanceId=" + instanceId);
        }

        /* JADX INFO: renamed from: b */
        public final void m93691b(@Nullable ListenerType listenertype) {
            this.listener = listenertype;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo93686a(T listener);
}
