package com.json;

import android.os.Handler;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.ironsource.js */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0012\u0018\u00002\u00020\u0001:\u0001\u0005B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0016¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/js;", "Lcom/ironsource/wn;", "", "c", "Lcom/ironsource/js$a;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "e", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "J", "timeout", "timePassed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "resumeTimeStamp", "pausedTimeStamp", "com/ironsource/js$b", "f", "Lcom/ironsource/js$b;", "safeTask", "()J", "remainingTime", "Ljava/lang/Runnable;", "task", "<init>", "(Landroid/os/Handler;Ljava/lang/Runnable;J)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13637js implements InterfaceC14222wn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Handler handler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long timeout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long timePassed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long resumeTimeStamp;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long pausedTimeStamp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final b safeTask;

    /* JADX INFO: renamed from: com.ironsource.js$a, reason: from toString */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/js$a;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "remainingTime", "timePassed", "", "toString", "", "hashCode", "other", "", "equals", "J", "c", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "<init>", "(JJ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Status {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long remainingTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final long timePassed;

        public Status(long j3, long j4) {
            this.remainingTime = j3;
            this.timePassed = j4;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Status m95567a(Status status, long j3, long j4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j3 = status.remainingTime;
            }
            if ((i3 & 2) != 0) {
                j4 = status.timePassed;
            }
            return status.m95569a(j3, j4);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getRemainingTime() {
            return this.remainingTime;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Status m95569a(long remainingTime, long timePassed) {
            return new Status(remainingTime, timePassed);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getTimePassed() {
            return this.timePassed;
        }

        /* JADX INFO: renamed from: c */
        public final long m95571c() {
            return this.remainingTime;
        }

        /* JADX INFO: renamed from: d */
        public final long m95572d() {
            return this.timePassed;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Status)) {
                return false;
            }
            Status status = (Status) other;
            return this.remainingTime == status.remainingTime && this.timePassed == status.timePassed;
        }

        public int hashCode() {
            return (AbstractC3742q.m42684a(this.remainingTime) * 31) + AbstractC3742q.m42684a(this.timePassed);
        }

        @NotNull
        public String toString() {
            return "Status(remainingTime=" + this.remainingTime + ", timePassed=" + this.timePassed + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.js$b */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/js$b", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f100871a;

        b(Runnable runnable) {
            this.f100871a = runnable;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            this.f100871a.run();
        }
    }

    public C13637js(@NotNull Handler handler, @NotNull Runnable task, long j3) {
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(task, "task");
        this.handler = handler;
        this.timeout = j3;
        this.safeTask = new b(task);
        this.pausedTimeStamp = m95562c();
        mo95564a();
    }

    /* JADX INFO: renamed from: c */
    private final long m95562c() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: d */
    private final long m95563d() {
        return this.timeout - this.timePassed;
    }

    @Override // com.json.InterfaceC14222wn
    @NotNull
    /* JADX INFO: renamed from: a */
    public Status mo95564a() {
        if (m95566e()) {
            this.resumeTimeStamp = m95562c();
            this.pausedTimeStamp = 0L;
            this.handler.postDelayed(this.safeTask, m95563d());
        }
        return new Status(m95563d(), this.timePassed);
    }

    @Override // com.json.InterfaceC14222wn
    @NotNull
    /* JADX INFO: renamed from: b */
    public Status mo95565b() {
        if (!m95566e()) {
            long jM95562c = m95562c();
            this.pausedTimeStamp = jM95562c;
            this.timePassed += jM95562c - this.resumeTimeStamp;
            this.handler.removeCallbacks(this.safeTask);
        }
        return new Status(m95563d(), this.timePassed);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m95566e() {
        return this.pausedTimeStamp > 0;
    }
}
