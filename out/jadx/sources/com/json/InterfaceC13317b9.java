package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.b9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00052\u00020\u0001:\u0004\u0005\u0006\u0007\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/b9;", "", "Lcom/ironsource/b9$d;", "callback", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13317b9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f99379a;

    /* JADX INFO: renamed from: com.ironsource.b9$a */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/b9$a;", "Lcom/ironsource/b9;", "Lcom/ironsource/b9$d;", "callback", "", "a", "Lcom/ironsource/id;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/id;", "config", "Lcom/ironsource/mt;", "c", "Lcom/ironsource/mt;", "timer", "Ljava/util/concurrent/atomic/AtomicBoolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/concurrent/atomic/AtomicBoolean;", "isProcessing", "<init>", "(Lcom/ironsource/id;Lcom/ironsource/mt;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13317b9 {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC13586id config;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC13813mt timer;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final AtomicBoolean isProcessing;

        /* JADX INFO: renamed from: com.ironsource.b9$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/b9$a$a", "Lcom/ironsource/mt$a;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class C28343a implements InterfaceC13813mt.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ d f99376a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ a f99377b;

            C28343a(d dVar, a aVar) {
                this.f99376a = dVar;
                this.f99377b = aVar;
            }

            @Override // com.json.InterfaceC13813mt.a
            /* JADX INFO: renamed from: a */
            public void mo93659a() {
                this.f99376a.mo93662a(new InterfaceC13740md.Failure(new InterfaceC13622jd.a(this.f99377b.config.getRecoveryStrategy())));
                this.f99377b.isProcessing.set(false);
            }
        }

        public a(@NotNull InterfaceC13586id config, @NotNull InterfaceC13813mt timer) {
            Intrinsics.m151744j(config, "config");
            Intrinsics.m151744j(timer, "timer");
            this.config = config;
            this.timer = timer;
            this.isProcessing = new AtomicBoolean(false);
        }

        @Override // com.json.InterfaceC13317b9
        /* JADX INFO: renamed from: a */
        public synchronized void mo93655a() {
            this.timer.cancel();
            this.isProcessing.set(false);
        }

        @Override // com.json.InterfaceC13317b9
        /* JADX INFO: renamed from: a */
        public synchronized void mo93656a(@NotNull d callback) {
            Intrinsics.m151744j(callback, "callback");
            if (this.isProcessing.compareAndSet(false, true)) {
                this.timer.mo97025a(new C28343a(callback, this));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.b9$b */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/b9$b;", "Lcom/ironsource/b9;", "Lcom/ironsource/b9$d;", "callback", "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13317b9 {

        /* JADX INFO: renamed from: b */
        @NotNull
        public static final b f99378b = new b();

        private b() {
        }

        @Override // com.json.InterfaceC13317b9
        /* JADX INFO: renamed from: a */
        public void mo93655a() {
        }

        @Override // com.json.InterfaceC13317b9
        /* JADX INFO: renamed from: a */
        public void mo93656a(@NotNull d callback) {
            Intrinsics.m151744j(callback, "callback");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.b9$c, reason: from kotlin metadata */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/b9$c;", "", "Lcom/ironsource/kd;", "featureFlag", "Lcom/ironsource/b9;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f99379a = new Companion();

        private Companion() {
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC13317b9 m93660a() {
            return b.f99378b;
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC13317b9 m93661a(@NotNull C13659kd featureFlag) {
            Intrinsics.m151744j(featureFlag, "featureFlag");
            if (!featureFlag.mo94386c()) {
                return b.f99378b;
            }
            C13549hd c13549hd = new C13549hd(featureFlag);
            InterfaceC13813mt.b bVar = new InterfaceC13813mt.b();
            bVar.m97029b(c13549hd.getTimeoutInMills());
            bVar.m97027a(c13549hd.getTimeoutInMills());
            return new a(c13549hd, new InterfaceC13813mt.d().mo97030a(bVar));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.b9$d */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/b9$d;", "", "Lcom/ironsource/md;", "result", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo93662a(@NotNull InterfaceC13740md result);
    }

    /* JADX INFO: renamed from: a */
    void mo93655a();

    /* JADX INFO: renamed from: a */
    void mo93656a(@NotNull d callback);
}
