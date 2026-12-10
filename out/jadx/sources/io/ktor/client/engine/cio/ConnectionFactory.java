package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.BuildersKt;
import io.ktor.network.sockets.InetSocketAddress;
import io.ktor.network.sockets.Socket;
import io.ktor.network.sockets.SocketBuilder;
import io.ktor.util.collections.ConcurrentMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001J6\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00150\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, m150671d2 = {"Lio/ktor/client/engine/cio/ConnectionFactory;", "", "Lio/ktor/network/sockets/InetSocketAddress;", "address", "Lkotlin/Function1;", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "", "Lkotlin/ExtensionFunctionType;", "configuration", "Lio/ktor/network/sockets/Socket;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/InetSocketAddress;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lio/ktor/network/sockets/InetSocketAddress;)V", "Lio/ktor/network/selector/SelectorManager;", "a", "Lio/ktor/network/selector/SelectorManager;", "selector", "", "I", "addressConnectionsLimit", "Lkotlinx/coroutines/sync/Semaphore;", "Lkotlinx/coroutines/sync/Semaphore;", "limit", "Lio/ktor/util/collections/ConcurrentMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/util/collections/ConcurrentMap;", "addressLimit", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConnectionFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SelectorManager selector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int addressConnectionsLimit;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Semaphore limit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ConcurrentMap addressLimit;

    /* JADX WARN: Code duplicated, block: B:32:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v5, types: [io.ktor.util.collections.ConcurrentMap] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.ktor.network.sockets.SocketAddress] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v6, types: [io.ktor.network.sockets.TcpSocketBuilder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [io.ktor.network.sockets.InetSocketAddress, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [io.ktor.client.engine.cio.ConnectionFactory] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final Object m146186b(InetSocketAddress inetSocketAddress, Function1 function1, Continuation continuation) {
        ConnectionFactory$connect$1 connectionFactory$connect$1;
        final ConnectionFactory connectionFactory;
        ?? r9;
        ?? r8;
        ?? r2;
        Semaphore semaphore;
        ?? r10;
        ConnectionFactory connectionFactory2;
        if (continuation instanceof ConnectionFactory$connect$1) {
            connectionFactory$connect$1 = (ConnectionFactory$connect$1) continuation;
            int i3 = connectionFactory$connect$1.f166533r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                connectionFactory$connect$1.f166533r = i3 - Integer.MIN_VALUE;
            } else {
                connectionFactory$connect$1 = new ConnectionFactory$connect$1(this, continuation);
            }
        } else {
            connectionFactory$connect$1 = new ConnectionFactory$connect$1(this, continuation);
        }
        Object objM147717d = connectionFactory$connect$1.f166531p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = connectionFactory$connect$1.f166533r;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    Function1 function2 = (Function1) connectionFactory$connect$1.f166529n;
                    InetSocketAddress inetSocketAddress2 = (InetSocketAddress) connectionFactory$connect$1.f166528m;
                    connectionFactory = (ConnectionFactory) connectionFactory$connect$1.f166527l;
                    ResultKt.m150695b(objM147717d);
                    r8 = inetSocketAddress2;
                    r9 = function2;
                } else if (i4 == 2) {
                    Semaphore semaphore2 = (Semaphore) connectionFactory$connect$1.f166530o;
                    Function1 function3 = (Function1) connectionFactory$connect$1.f166529n;
                    InetSocketAddress inetSocketAddress3 = (InetSocketAddress) connectionFactory$connect$1.f166528m;
                    ConnectionFactory connectionFactory3 = (ConnectionFactory) connectionFactory$connect$1.f166527l;
                    ResultKt.m150695b(objM147717d);
                    r10 = function3;
                    connectionFactory2 = connectionFactory3;
                    r2 = inetSocketAddress3;
                    semaphore = semaphore2;
                    ?? M147678d = ((SocketBuilder) BuildersKt.m147601b(BuildersKt.m147600a(connectionFactory2.selector))).m147678d();
                    connectionFactory$connect$1.f166527l = connectionFactory2;
                    connectionFactory$connect$1.f166528m = semaphore;
                    connectionFactory$connect$1.f166529n = null;
                    connectionFactory$connect$1.f166530o = null;
                    connectionFactory$connect$1.f166533r = 3;
                    objM147717d = M147678d.m147717d(r2, r10, connectionFactory$connect$1);
                    inetSocketAddress = semaphore;
                    function1 = connectionFactory2;
                    if (objM147717d == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Semaphore semaphore3 = (Semaphore) connectionFactory$connect$1.f166528m;
                    ConnectionFactory connectionFactory4 = (ConnectionFactory) connectionFactory$connect$1.f166527l;
                    ResultKt.m150695b(objM147717d);
                    inetSocketAddress = semaphore3;
                    function1 = connectionFactory4;
                }
                return (Socket) objM147717d;
            }
            ResultKt.m150695b(objM147717d);
            Semaphore semaphore4 = this.limit;
            connectionFactory$connect$1.f166527l = this;
            connectionFactory$connect$1.f166528m = inetSocketAddress;
            connectionFactory$connect$1.f166529n = function1;
            connectionFactory$connect$1.f166533r = 1;
            if (semaphore4.mo159738c(connectionFactory$connect$1) == objF) {
                return objF;
            }
            connectionFactory = this;
            r8 = inetSocketAddress;
            r9 = function1;
            Semaphore semaphore5 = (Semaphore) connectionFactory.addressLimit.m148187b(r8, new Function0<Semaphore>() { // from class: io.ktor.client.engine.cio.ConnectionFactory$connect$addressSemaphore$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Semaphore invoke() {
                    return SemaphoreKt.m159761b(this.f166535g.addressConnectionsLimit, 0, 2, null);
                }
            });
            connectionFactory$connect$1.f166527l = connectionFactory;
            connectionFactory$connect$1.f166528m = r8;
            connectionFactory$connect$1.f166529n = r9;
            connectionFactory$connect$1.f166530o = semaphore5;
            connectionFactory$connect$1.f166533r = 2;
            if (semaphore5.mo159738c(connectionFactory$connect$1) == objF) {
                return objF;
            }
            ConnectionFactory connectionFactory5 = connectionFactory;
            r2 = r8;
            semaphore = semaphore5;
            r10 = r9;
            connectionFactory2 = connectionFactory5;
            ?? M147678d2 = ((SocketBuilder) BuildersKt.m147601b(BuildersKt.m147600a(connectionFactory2.selector))).m147678d();
            connectionFactory$connect$1.f166527l = connectionFactory2;
            connectionFactory$connect$1.f166528m = semaphore;
            connectionFactory$connect$1.f166529n = null;
            connectionFactory$connect$1.f166530o = null;
            connectionFactory$connect$1.f166533r = 3;
            objM147717d = M147678d2.m147717d(r2, r10, connectionFactory$connect$1);
            inetSocketAddress = semaphore;
            function1 = connectionFactory2;
            if (objM147717d == objF) {
                return objF;
            }
            return (Socket) objM147717d;
        } catch (Throwable th) {
            inetSocketAddress.release();
            function1.limit.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m146187c(InetSocketAddress address) {
        Intrinsics.m151744j(address, "address");
        Object obj = this.addressLimit.get(address);
        Intrinsics.m151741g(obj);
        ((Semaphore) obj).release();
        this.limit.release();
    }
}
