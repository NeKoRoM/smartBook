package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\f\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Ljava/nio/channels/SelectableChannel;", "", "c", "(Ljava/nio/channels/SelectableChannel;)V", "Lio/ktor/network/sockets/SocketOptions;", "options", "a", "(Ljava/nio/channels/SelectableChannel;Lio/ktor/network/sockets/SocketOptions;)V", "", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "java7NetworkApisAvailable", "ktor-network"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class JavaSocketOptionsKt {

    /* JADX INFO: renamed from: a */
    private static final boolean f168568a;

    static {
        boolean z2;
        try {
            Class.forName("java.net.StandardSocketOptions");
            z2 = true;
        } catch (ClassNotFoundException unused) {
            z2 = false;
        }
        f168568a = z2;
    }

    /* JADX INFO: renamed from: a */
    public static final void m147654a(SelectableChannel selectableChannel, SocketOptions options) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.m151744j(selectableChannel, "<this>");
        Intrinsics.m151744j(options, "options");
        if (selectableChannel instanceof SocketChannel) {
            if (!TypeOfService.m147725d(options.getTypeOfService(), TypeOfService.INSTANCE.m147729a())) {
                if (f168568a) {
                    ((SocketChannel) selectableChannel).setOption((SocketOption<Integer>) ((SocketOption<Object>) StandardSocketOptions.IP_TOS), Integer.valueOf(options.getTypeOfService() & 255));
                } else {
                    ((SocketChannel) selectableChannel).socket().setTrafficClass(options.getTypeOfService() & 255);
                }
            }
            if (options.getReuseAddress()) {
                if (f168568a) {
                    ((SocketChannel) selectableChannel).setOption((SocketOption<Boolean>) ((SocketOption<Object>) StandardSocketOptions.SO_REUSEADDR), Boolean.TRUE);
                } else {
                    ((SocketChannel) selectableChannel).socket().setReuseAddress(true);
                }
            }
            if (options.getReusePort()) {
                SocketOptionsPlatformCapabilities.f168610a.m147709c((SocketChannel) selectableChannel);
            }
            if (options instanceof SocketOptions.PeerSocketOptions) {
                SocketOptions.PeerSocketOptions peerSocketOptions = (SocketOptions.PeerSocketOptions) options;
                Integer numValueOf = Integer.valueOf(peerSocketOptions.getReceiveBufferSize());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (f168568a) {
                        ((SocketChannel) selectableChannel).setOption((SocketOption<Integer>) ((SocketOption<Object>) StandardSocketOptions.SO_RCVBUF), Integer.valueOf(iIntValue));
                    } else {
                        ((SocketChannel) selectableChannel).socket().setReceiveBufferSize(iIntValue);
                    }
                }
                Integer numValueOf2 = Integer.valueOf(peerSocketOptions.getSendBufferSize());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    int iIntValue2 = numValueOf2.intValue();
                    if (f168568a) {
                        ((SocketChannel) selectableChannel).setOption((SocketOption<Integer>) ((SocketOption<Object>) StandardSocketOptions.SO_SNDBUF), Integer.valueOf(iIntValue2));
                    } else {
                        ((SocketChannel) selectableChannel).socket().setSendBufferSize(iIntValue2);
                    }
                }
            }
            if (options instanceof SocketOptions.TCPClientSocketOptions) {
                SocketOptions.TCPClientSocketOptions tCPClientSocketOptions = (SocketOptions.TCPClientSocketOptions) options;
                Integer numValueOf3 = Integer.valueOf(tCPClientSocketOptions.getLingerSeconds());
                if (numValueOf3.intValue() < 0) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    int iIntValue3 = numValueOf3.intValue();
                    if (f168568a) {
                        ((SocketChannel) selectableChannel).setOption((SocketOption<Integer>) ((SocketOption<Object>) StandardSocketOptions.SO_LINGER), Integer.valueOf(iIntValue3));
                    } else {
                        ((SocketChannel) selectableChannel).socket().setSoLinger(true, iIntValue3);
                    }
                }
                Boolean keepAlive = tCPClientSocketOptions.getKeepAlive();
                if (keepAlive != null) {
                    boolean zBooleanValue = keepAlive.booleanValue();
                    if (f168568a) {
                        ((SocketChannel) selectableChannel).setOption((SocketOption<Boolean>) ((SocketOption<Object>) StandardSocketOptions.SO_KEEPALIVE), keepAlive);
                    } else {
                        ((SocketChannel) selectableChannel).socket().setKeepAlive(zBooleanValue);
                    }
                }
                if (f168568a) {
                    ((SocketChannel) selectableChannel).setOption((SocketOption<Boolean>) ((SocketOption<Object>) StandardSocketOptions.TCP_NODELAY), Boolean.valueOf(tCPClientSocketOptions.getNoDelay()));
                } else {
                    ((SocketChannel) selectableChannel).socket().setTcpNoDelay(tCPClientSocketOptions.getNoDelay());
                }
            }
        }
        if (selectableChannel instanceof ServerSocketChannel) {
            if (options.getReuseAddress()) {
                if (f168568a) {
                    ((ServerSocketChannel) selectableChannel).setOption((SocketOption<Boolean>) ((SocketOption<Object>) StandardSocketOptions.SO_REUSEADDR), Boolean.TRUE);
                } else {
                    ((ServerSocketChannel) selectableChannel).socket().setReuseAddress(true);
                }
            }
            if (options.getReusePort()) {
                SocketOptionsPlatformCapabilities.f168610a.m147708b((ServerSocketChannel) selectableChannel);
            }
        }
        if (selectableChannel instanceof DatagramChannel) {
            if (!TypeOfService.m147725d(options.getTypeOfService(), TypeOfService.INSTANCE.m147729a())) {
                if (f168568a) {
                    ((DatagramChannel) selectableChannel).setOption((SocketOption<Integer>) ((SocketOption<Object>) StandardSocketOptions.IP_TOS), Integer.valueOf(options.getTypeOfService() & 255));
                } else {
                    ((DatagramChannel) selectableChannel).socket().setTrafficClass(options.getTypeOfService() & 255);
                }
            }
            if (options.getReuseAddress()) {
                if (f168568a) {
                    ((DatagramChannel) selectableChannel).setOption((SocketOption<Boolean>) ((SocketOption<Object>) StandardSocketOptions.SO_REUSEADDR), Boolean.TRUE);
                } else {
                    ((DatagramChannel) selectableChannel).socket().setReuseAddress(true);
                }
            }
            if (options.getReusePort()) {
                SocketOptionsPlatformCapabilities.f168610a.m147707a((DatagramChannel) selectableChannel);
            }
            if (options instanceof SocketOptions.UDPSocketOptions) {
                if (f168568a) {
                    ((DatagramChannel) selectableChannel).setOption((SocketOption<Boolean>) ((SocketOption<Object>) StandardSocketOptions.SO_BROADCAST), Boolean.valueOf(((SocketOptions.UDPSocketOptions) options).getBroadcast()));
                } else {
                    ((DatagramChannel) selectableChannel).socket().setBroadcast(((SocketOptions.UDPSocketOptions) options).getBroadcast());
                }
            }
            if (options instanceof SocketOptions.PeerSocketOptions) {
                SocketOptions.PeerSocketOptions peerSocketOptions2 = (SocketOptions.PeerSocketOptions) options;
                Integer numValueOf4 = Integer.valueOf(peerSocketOptions2.getReceiveBufferSize());
                if (numValueOf4.intValue() <= 0) {
                    numValueOf4 = null;
                }
                if (numValueOf4 != null) {
                    int iIntValue4 = numValueOf4.intValue();
                    if (f168568a) {
                        ((DatagramChannel) selectableChannel).setOption((SocketOption<Integer>) ((SocketOption<Object>) StandardSocketOptions.SO_RCVBUF), Integer.valueOf(iIntValue4));
                    } else {
                        ((DatagramChannel) selectableChannel).socket().setReceiveBufferSize(iIntValue4);
                    }
                }
                Integer numValueOf5 = Integer.valueOf(peerSocketOptions2.getSendBufferSize());
                Integer num = numValueOf5.intValue() > 0 ? numValueOf5 : null;
                if (num != null) {
                    int iIntValue5 = num.intValue();
                    if (f168568a) {
                        ((DatagramChannel) selectableChannel).setOption((SocketOption<Integer>) ((SocketOption<Object>) StandardSocketOptions.SO_SNDBUF), Integer.valueOf(iIntValue5));
                    } else {
                        ((DatagramChannel) selectableChannel).socket().setSendBufferSize(iIntValue5);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m147655b() {
        return f168568a;
    }

    /* JADX INFO: renamed from: c */
    public static final void m147656c(SelectableChannel selectableChannel) throws IOException {
        Intrinsics.m151744j(selectableChannel, "<this>");
        selectableChannel.configureBlocking(false);
    }
}
