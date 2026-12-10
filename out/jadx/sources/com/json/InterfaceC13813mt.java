package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.mt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0005\u0005\u0007\b\t\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mt;", "", "Lcom/ironsource/mt$a;", "callback", "", "a", "cancel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13813mt {

    /* JADX INFO: renamed from: com.ironsource.mt$a */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mt$a;", "", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo93659a();
    }

    /* JADX INFO: renamed from: com.ironsource.mt$b */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0005\u0010\u0007R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0003\u0010\u0007¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/mt$b;", "", "", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "(J)V", IronSourceConstants.EVENTS_DURATION, "countDownInterval", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private long duration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private long countDownInterval;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCountDownInterval() {
            return this.countDownInterval;
        }

        /* JADX INFO: renamed from: a */
        public final void m97027a(long j3) {
            this.countDownInterval = j3;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: b */
        public final void m97029b(long j3) {
            this.duration = j3;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mt$c */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mt$c;", "", "Lcom/ironsource/mt$b;", "timerConfig", "Lcom/ironsource/mt;", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface c {
        @NotNull
        /* JADX INFO: renamed from: a */
        InterfaceC13813mt mo97030a(@NotNull b timerConfig);
    }

    /* JADX INFO: renamed from: com.ironsource.mt$d */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/mt$d;", "Lcom/ironsource/mt$c;", "Lcom/ironsource/mt$b;", "timerConfig", "Lcom/ironsource/mt;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class d implements c {
        @Override // com.json.InterfaceC13813mt.c
        @NotNull
        /* JADX INFO: renamed from: a */
        public InterfaceC13813mt mo97030a(@NotNull b timerConfig) {
            Intrinsics.m151744j(timerConfig, "timerConfig");
            return new e(new C13887ot(timerConfig.getDuration()));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mt$e */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/mt$e;", "Lcom/ironsource/mt;", "Lcom/ironsource/mt$a;", "callback", "", "a", "cancel", "Lcom/ironsource/ot;", "Lcom/ironsource/ot;", "timer", "<init>", "(Lcom/ironsource/ot;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    private static final class e implements InterfaceC13813mt {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final C13887ot timer;

        /* JADX INFO: renamed from: com.ironsource.mt$e$a */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/mt$e$a", "Lcom/ironsource/ot$a;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class a implements C13887ot.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ a f102193a;

            a(a aVar) {
                this.f102193a = aVar;
            }

            @Override // com.json.C13887ot.a
            /* JADX INFO: renamed from: a */
            public void mo97031a() {
                this.f102193a.mo93659a();
            }
        }

        public e(@NotNull C13887ot timer) {
            Intrinsics.m151744j(timer, "timer");
            this.timer = timer;
        }

        @Override // com.json.InterfaceC13813mt
        /* JADX INFO: renamed from: a */
        public void mo97025a(@NotNull a callback) {
            Intrinsics.m151744j(callback, "callback");
            this.timer.m97336a((C13887ot.a) new a(callback));
        }

        @Override // com.json.InterfaceC13813mt
        public void cancel() {
            this.timer.m97337e();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo97025a(@NotNull a callback);

    void cancel();
}
