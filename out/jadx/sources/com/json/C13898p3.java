package com.json;

import com.json.lifecycle.C13703b;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.p3 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/p3;", "Lcom/ironsource/xn;", "", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/lifecycle/b;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/lifecycle/b;", "lifeCycleObserver", "Lcom/ironsource/ij;", "Lcom/ironsource/ij;", "lifecycleListener", "<init>", "(Lcom/ironsource/lifecycle/b;)V", "f", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13898p3 extends AbstractC14259xn {

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final String f102474g = "AppLifecycleTrigger";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13703b lifeCycleObserver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13592ij lifecycleListener;

    /* JADX INFO: renamed from: com.ironsource.p3$b */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, m150671d2 = {"com/ironsource/p3$b", "Lcom/ironsource/ij;", "", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13592ij {
        b() {
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: a */
        public void mo95361a() {
            C13898p3.this.m98965a(false);
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: b */
        public void mo95362b() {
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: c */
        public void mo95363c() {
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: d */
        public void mo95364d() {
            C13898p3.this.m98965a(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13898p3(@NotNull C13703b lifeCycleObserver) {
        super(false, 1, null);
        Intrinsics.m151744j(lifeCycleObserver, "lifeCycleObserver");
        this.lifeCycleObserver = lifeCycleObserver;
        b bVar = new b();
        this.lifecycleListener = bVar;
        lifeCycleObserver.m95897a(bVar);
        m98965a(lifeCycleObserver.m95903e());
    }

    @Override // com.json.AbstractC14259xn
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo94040b() {
        return f102474g;
    }

    /* JADX INFO: renamed from: e */
    public final void m97366e() {
        this.lifeCycleObserver.m95899b(this.lifecycleListener);
    }
}
