package io.ktor.network.selector;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.channels.SelectableChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lio/ktor/network/selector/SelectableBase;", "Lio/ktor/network/selector/Selectable;", "Ljava/nio/channels/SelectableChannel;", "channel", "<init>", "(Ljava/nio/channels/SelectableChannel;)V", "Lio/ktor/network/selector/SelectInterest;", "interest", "", "state", "", "e0", "(Lio/ktor/network/selector/SelectInterest;Z)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "dispose", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/nio/channels/SelectableChannel;", "y", "()Ljava/nio/channels/SelectableChannel;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isClosed", "Lio/ktor/network/selector/InterestSuspensionsMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/network/selector/InterestSuspensionsMap;", "R0", "()Lio/ktor/network/selector/InterestSuspensionsMap;", "suspensions", "Lkotlinx/atomicfu/AtomicInt;", "f", "Lkotlinx/atomicfu/AtomicInt;", "_interestedOps", "isClosed", "()Z", "", "f1", "()I", "interestedOps", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class SelectableBase implements Selectable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SelectableChannel channel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicBoolean _isClosed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final InterestSuspensionsMap suspensions;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicInt _interestedOps;

    public SelectableBase(SelectableChannel channel) {
        Intrinsics.m151744j(channel, "channel");
        this.channel = channel;
        this._isClosed = new AtomicBoolean(false);
        this.suspensions = new InterestSuspensionsMap();
        this._interestedOps = AtomicFU.m158219c(0);
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: R0, reason: from getter */
    public InterestSuspensionsMap getSuspensions() {
        return this.suspensions;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this._isClosed.compareAndSet(false, true)) {
            this._interestedOps.m158232h(0);
            InterestSuspensionsMap suspensions = getSuspensions();
            for (SelectInterest selectInterest : SelectInterest.INSTANCE.m147573a()) {
                CancellableContinuation cancellableContinuationM147544h = suspensions.m147544h(selectInterest);
                if (cancellableContinuationM147544h != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationM147544h.resumeWith(Result.m150685b(ResultKt.m150694a(new ClosedChannelCancellationException())));
                }
            }
        }
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public void dispose() {
        close();
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: e0 */
    public void mo147576e0(SelectInterest interest, boolean state) {
        int value;
        Intrinsics.m151744j(interest, "interest");
        int flag = interest.getFlag();
        do {
            value = this._interestedOps.getValue();
        } while (!this._interestedOps.m158226b(value, state ? value | flag : (~flag) & value));
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: f1 */
    public int mo147577f1() {
        return this._interestedOps.getValue();
    }

    @Override // io.ktor.network.selector.Selectable
    public boolean isClosed() {
        return this._isClosed.get();
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: y, reason: from getter */
    public SelectableChannel getChannel() {
        return this.channel;
    }
}
