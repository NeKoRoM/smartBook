package io.ktor.client.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.net.Proxy;
import java.net.SocketAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003*\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0019\u0010\t\u001a\u00020\u0006*\u00060\u0000j\u0002`\u00018F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b*\n\u0010\n\"\u00020\u00002\u00020\u0000¨\u0006\u000b"}, m150671d2 = {"Ljava/net/Proxy;", "Lio/ktor/client/engine/ProxyConfig;", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/NetworkAddress;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/net/Proxy;)Ljava/net/SocketAddress;", "Lio/ktor/client/engine/ProxyType;", "a", "(Ljava/net/Proxy;)Lio/ktor/client/engine/ProxyType;", "type", "ProxyConfig", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ProxyConfigJvmKt {

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f166476a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.SOCKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f166476a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ProxyType m146166a(Proxy proxy) {
        Intrinsics.m151744j(proxy, "<this>");
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : WhenMappings.f166476a[type.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? ProxyType.UNKNOWN : ProxyType.HTTP;
        }
        return ProxyType.SOCKS;
    }

    /* JADX INFO: renamed from: b */
    public static final SocketAddress m146167b(Proxy proxy) {
        Intrinsics.m151744j(proxy, "<this>");
        SocketAddress socketAddressAddress = proxy.address();
        Intrinsics.m151743i(socketAddressAddress, "address()");
        return socketAddressAddress;
    }
}
