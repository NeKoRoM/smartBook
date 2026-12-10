package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.xn */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H&R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\u0005\u0010\bR$\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0005\u0010\u0015¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/xn;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/yn;", "a", "Lcom/ironsource/yn;", "()Lcom/ironsource/yn;", "(Lcom/ironsource/yn;)V", "countdown", "", "<set-?>", "J", "c", "()J", "pausedTimeStamp", "", "value", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "(Z)V", "isPaused", "<init>", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC14259xn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private InterfaceC14296yn countdown;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long pausedTimeStamp;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isPaused;

    public AbstractC14259xn() {
        this(false, 1, null);
    }

    public AbstractC14259xn(boolean z2) {
        this.isPaused = z2;
    }

    public /* synthetic */ AbstractC14259xn(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final InterfaceC14296yn getCountdown() {
        return this.countdown;
    }

    /* JADX INFO: renamed from: a */
    public final void m98964a(@Nullable InterfaceC14296yn interfaceC14296yn) {
        this.countdown = interfaceC14296yn;
    }

    /* JADX INFO: renamed from: a */
    public final void m98965a(boolean z2) {
        this.isPaused = z2;
        if (!z2) {
            InterfaceC14296yn interfaceC14296yn = this.countdown;
            if (interfaceC14296yn != null) {
                interfaceC14296yn.mo98474b(this);
                return;
            }
            return;
        }
        this.pausedTimeStamp = System.currentTimeMillis();
        InterfaceC14296yn interfaceC14296yn2 = this.countdown;
        if (interfaceC14296yn2 != null) {
            interfaceC14296yn2.mo98473a(this);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract String mo94040b();

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getPausedTimeStamp() {
        return this.pausedTimeStamp;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }
}
