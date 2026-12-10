package io.ktor.network.sockets;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000  2\u00020\u0001:\u0006#$%&'(B\u001f\b\u0004\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0000H ¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\"\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e\u0082\u0001\u0003)*\f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions;", "", "", "customOptions", "<init>", "(Ljava/util/Map;)V", "a", "()Lio/ktor/network/sockets/SocketOptions;", "from", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/SocketOptions;)V", "Lio/ktor/network/sockets/SocketOptions$PeerSocketOptions;", "g", "()Lio/ktor/network/sockets/SocketOptions$PeerSocketOptions;", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "Lio/ktor/network/sockets/TypeOfService;", "B", "f", "()B", "setTypeOfService-SNCuOGA", "(B)V", "typeOfService", "", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "setReuseAddress", "(Z)V", "reuseAddress", "e", "setReusePort", "reusePort", "AcceptorOptions", "Companion", "GeneralSocketOptions", "PeerSocketOptions", "TCPClientSocketOptions", "UDPSocketOptions", "Lio/ktor/network/sockets/SocketOptions$AcceptorOptions;", "Lio/ktor/network/sockets/SocketOptions$GeneralSocketOptions;", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class SocketOptions {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map customOptions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private byte typeOfService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean reuseAddress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean reusePort;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$AcceptorOptions;", "Lio/ktor/network/sockets/SocketOptions;", "", "", "customOptions", "<init>", "(Ljava/util/Map;)V", "h", "()Lio/ktor/network/sockets/SocketOptions$AcceptorOptions;", "", "f", "I", "getBacklogSize", "()I", "setBacklogSize", "(I)V", "backlogSize", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class AcceptorOptions extends SocketOptions {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int backlogSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AcceptorOptions(Map customOptions) {
            super(customOptions, null);
            Intrinsics.m151744j(customOptions, "customOptions");
            this.backlogSize = 511;
        }

        @Override // io.ktor.network.sockets.SocketOptions
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public AcceptorOptions mo147683a() {
            AcceptorOptions acceptorOptions = new AcceptorOptions(new HashMap(getCustomOptions()));
            acceptorOptions.mo147684b(this);
            return acceptorOptions;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$Companion;", "", "<init>", "()V", "Lio/ktor/network/sockets/SocketOptions;", "a", "()Lio/ktor/network/sockets/SocketOptions;", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SocketOptions m147691a() {
            return new GeneralSocketOptions(new HashMap());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$GeneralSocketOptions;", "Lio/ktor/network/sockets/SocketOptions;", "", "", "customOptions", "<init>", "(Ljava/util/Map;)V", "h", "()Lio/ktor/network/sockets/SocketOptions$GeneralSocketOptions;", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private static final class GeneralSocketOptions extends SocketOptions {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeneralSocketOptions(Map customOptions) {
            super(customOptions, null);
            Intrinsics.m151744j(customOptions, "customOptions");
        }

        @Override // io.ktor.network.sockets.SocketOptions
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public GeneralSocketOptions mo147683a() {
            GeneralSocketOptions generalSocketOptions = new GeneralSocketOptions(new HashMap(getCustomOptions()));
            generalSocketOptions.mo147684b(this);
            return generalSocketOptions;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$PeerSocketOptions;", "Lio/ktor/network/sockets/SocketOptions;", "", "", "customOptions", "<init>", "(Ljava/util/Map;)V", "from", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/SocketOptions;)V", "h", "()Lio/ktor/network/sockets/SocketOptions$PeerSocketOptions;", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", CampaignEx.JSON_KEY_AD_K, "()Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "", "f", "I", "j", "()I", "setSendBufferSize", "(I)V", "sendBufferSize", "g", "i", "setReceiveBufferSize", "receiveBufferSize", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static class PeerSocketOptions extends SocketOptions {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int sendBufferSize;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private int receiveBufferSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PeerSocketOptions(Map customOptions) {
            super(customOptions, null);
            Intrinsics.m151744j(customOptions, "customOptions");
            this.sendBufferSize = -1;
            this.receiveBufferSize = -1;
        }

        @Override // io.ktor.network.sockets.SocketOptions
        /* JADX INFO: renamed from: b */
        protected void mo147684b(SocketOptions from) {
            Intrinsics.m151744j(from, "from");
            super.mo147684b(from);
            if (from instanceof PeerSocketOptions) {
                PeerSocketOptions peerSocketOptions = (PeerSocketOptions) from;
                this.sendBufferSize = peerSocketOptions.sendBufferSize;
                this.receiveBufferSize = peerSocketOptions.receiveBufferSize;
            }
        }

        @Override // io.ktor.network.sockets.SocketOptions
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public PeerSocketOptions mo147683a() {
            PeerSocketOptions peerSocketOptions = new PeerSocketOptions(new HashMap(getCustomOptions()));
            peerSocketOptions.mo147684b(this);
            return peerSocketOptions;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getReceiveBufferSize() {
            return this.receiveBufferSize;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getSendBufferSize() {
            return this.sendBufferSize;
        }

        /* JADX INFO: renamed from: k */
        public final TCPClientSocketOptions m147696k() {
            TCPClientSocketOptions tCPClientSocketOptions = new TCPClientSocketOptions(new HashMap(getCustomOptions()));
            mo147684b(this);
            return tCPClientSocketOptions;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "Lio/ktor/network/sockets/SocketOptions$PeerSocketOptions;", "", "", "customOptions", "<init>", "(Ljava/util/Map;)V", "Lio/ktor/network/sockets/SocketOptions;", "from", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/SocketOptions;)V", "l", "()Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "", "h", "Z", "o", "()Z", CampaignEx.JSON_KEY_AD_Q, "(Z)V", "noDelay", "", "i", "I", C13832nb.f102296q, "()I", "setLingerSeconds", "(I)V", "lingerSeconds", "j", "Ljava/lang/Boolean;", "m", "()Ljava/lang/Boolean;", "setKeepAlive", "(Ljava/lang/Boolean;)V", "keepAlive", "", CampaignEx.JSON_KEY_AD_K, "J", TtmlNode.TAG_P, "()J", "r", "(J)V", "socketTimeout", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class TCPClientSocketOptions extends PeerSocketOptions {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private boolean noDelay;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private int lingerSeconds;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private Boolean keepAlive;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private long socketTimeout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TCPClientSocketOptions(Map customOptions) {
            super(customOptions);
            Intrinsics.m151744j(customOptions, "customOptions");
            this.noDelay = true;
            this.lingerSeconds = -1;
            this.socketTimeout = Long.MAX_VALUE;
        }

        @Override // io.ktor.network.sockets.SocketOptions.PeerSocketOptions, io.ktor.network.sockets.SocketOptions
        /* JADX INFO: renamed from: b */
        protected void mo147684b(SocketOptions from) {
            Intrinsics.m151744j(from, "from");
            super.mo147684b(from);
            if (from instanceof TCPClientSocketOptions) {
                TCPClientSocketOptions tCPClientSocketOptions = (TCPClientSocketOptions) from;
                this.noDelay = tCPClientSocketOptions.noDelay;
                this.lingerSeconds = tCPClientSocketOptions.lingerSeconds;
                this.keepAlive = tCPClientSocketOptions.keepAlive;
            }
        }

        @Override // io.ktor.network.sockets.SocketOptions.PeerSocketOptions
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public TCPClientSocketOptions mo147683a() {
            TCPClientSocketOptions tCPClientSocketOptions = new TCPClientSocketOptions(new HashMap(getCustomOptions()));
            tCPClientSocketOptions.mo147684b(this);
            return tCPClientSocketOptions;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final Boolean getKeepAlive() {
            return this.keepAlive;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final int getLingerSeconds() {
            return this.lingerSeconds;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getNoDelay() {
            return this.noDelay;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final long getSocketTimeout() {
            return this.socketTimeout;
        }

        /* JADX INFO: renamed from: q */
        public final void m147702q(boolean z2) {
            this.noDelay = z2;
        }

        /* JADX INFO: renamed from: r */
        public final void m147703r(long j3) {
            this.socketTimeout = j3;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "Lio/ktor/network/sockets/SocketOptions$PeerSocketOptions;", "", "", "customOptions", "<init>", "(Ljava/util/Map;)V", "Lio/ktor/network/sockets/SocketOptions;", "from", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/SocketOptions;)V", "l", "()Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "", "h", "Z", "m", "()Z", "setBroadcast", "(Z)V", "broadcast", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class UDPSocketOptions extends PeerSocketOptions {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private boolean broadcast;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UDPSocketOptions(Map customOptions) {
            super(customOptions);
            Intrinsics.m151744j(customOptions, "customOptions");
        }

        @Override // io.ktor.network.sockets.SocketOptions.PeerSocketOptions, io.ktor.network.sockets.SocketOptions
        /* JADX INFO: renamed from: b */
        protected void mo147684b(SocketOptions from) {
            Intrinsics.m151744j(from, "from");
            super.mo147684b(from);
            if (from instanceof UDPSocketOptions) {
                this.broadcast = ((UDPSocketOptions) from).broadcast;
            }
        }

        @Override // io.ktor.network.sockets.SocketOptions.PeerSocketOptions
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public UDPSocketOptions mo147683a() {
            UDPSocketOptions uDPSocketOptions = new UDPSocketOptions(new HashMap(getCustomOptions()));
            uDPSocketOptions.mo147684b(this);
            return uDPSocketOptions;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getBroadcast() {
            return this.broadcast;
        }
    }

    private SocketOptions(Map map) {
        this.customOptions = map;
        this.typeOfService = TypeOfService.INSTANCE.m147729a();
    }

    public /* synthetic */ SocketOptions(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    /* JADX INFO: renamed from: a */
    public abstract SocketOptions mo147683a();

    /* JADX INFO: renamed from: b */
    protected void mo147684b(SocketOptions from) {
        Intrinsics.m151744j(from, "from");
        this.typeOfService = from.typeOfService;
        this.reuseAddress = from.reuseAddress;
        this.reusePort = from.reusePort;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    protected final Map getCustomOptions() {
        return this.customOptions;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getReuseAddress() {
        return this.reuseAddress;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getReusePort() {
        return this.reusePort;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final byte getTypeOfService() {
        return this.typeOfService;
    }

    /* JADX INFO: renamed from: g */
    public final PeerSocketOptions m147689g() {
        PeerSocketOptions peerSocketOptions = new PeerSocketOptions(new HashMap(this.customOptions));
        mo147684b(this);
        return peerSocketOptions;
    }
}
