package io.ktor.util.network;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0019\u0010\u0005\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0019\u0010\t\u001a\u00020\u0006*\u00060\u0000j\u0002`\u00018F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b*\n\u0010\n\"\u00020\u00002\u00020\u0000*\n\u0010\f\"\u00020\u000b2\u00020\u000b¨\u0006\r"}, m150671d2 = {"Ljava/net/SocketAddress;", "Lio/ktor/util/network/NetworkAddress;", "", "a", "(Ljava/net/SocketAddress;)Ljava/lang/String;", "hostname", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/net/SocketAddress;)I", "port", "NetworkAddress", "Ljava/nio/channels/UnresolvedAddressException;", "UnresolvedAddressException", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NetworkAddressJvmKt {
    /* JADX INFO: renamed from: a */
    public static final String m148225a(SocketAddress socketAddress) {
        InetAddress address;
        String hostName;
        Intrinsics.m151744j(socketAddress, "<this>");
        boolean z2 = socketAddress instanceof InetSocketAddress;
        String hostName2 = null;
        InetSocketAddress inetSocketAddress = z2 ? (InetSocketAddress) socketAddress : null;
        if (inetSocketAddress != null && (hostName = inetSocketAddress.getHostName()) != null) {
            return hostName;
        }
        InetSocketAddress inetSocketAddress2 = z2 ? (InetSocketAddress) socketAddress : null;
        if (inetSocketAddress2 != null && (address = inetSocketAddress2.getAddress()) != null) {
            hostName2 = address.getHostName();
        }
        return hostName2 == null ? "" : hostName2;
    }

    /* JADX INFO: renamed from: b */
    public static final int m148226b(SocketAddress socketAddress) {
        Intrinsics.m151744j(socketAddress, "<this>");
        InetSocketAddress inetSocketAddress = socketAddress instanceof InetSocketAddress ? (InetSocketAddress) socketAddress : null;
        if (inetSocketAddress != null) {
            return inetSocketAddress.getPort();
        }
        return 0;
    }
}
