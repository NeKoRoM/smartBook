package io.ktor.network.selector;

import java.io.Closeable;
import java.nio.channels.SelectableChannel;
import kotlin.Metadata;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lio/ktor/network/selector/Selectable;", "Ljava/io/Closeable;", "Lkotlinx/coroutines/DisposableHandle;", "Lio/ktor/network/selector/SelectInterest;", "interest", "", "state", "", "e0", "(Lio/ktor/network/selector/SelectInterest;Z)V", "Lio/ktor/network/selector/InterestSuspensionsMap;", "R0", "()Lio/ktor/network/selector/InterestSuspensionsMap;", "suspensions", "isClosed", "()Z", "", "f1", "()I", "interestedOps", "Ljava/nio/channels/SelectableChannel;", "y", "()Ljava/nio/channels/SelectableChannel;", "channel", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface Selectable extends Closeable, DisposableHandle {
    /* JADX INFO: renamed from: R0 */
    InterestSuspensionsMap mo147575R0();

    /* JADX INFO: renamed from: e0 */
    void mo147576e0(SelectInterest interest, boolean state);

    /* JADX INFO: renamed from: f1 */
    int mo147577f1();

    boolean isClosed();

    /* JADX INFO: renamed from: y */
    SelectableChannel mo147578y();
}
