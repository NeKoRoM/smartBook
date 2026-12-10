package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class RtspClient implements Closeable {

    /* JADX INFO: renamed from: b */
    private final SessionInfoListener f78322b;

    /* JADX INFO: renamed from: c */
    private final PlaybackEventListener f78323c;

    /* JADX INFO: renamed from: d */
    private final String f78324d;

    /* JADX INFO: renamed from: f */
    private final SocketFactory f78325f;

    /* JADX INFO: renamed from: g */
    private final boolean f78326g;

    /* JADX INFO: renamed from: k */
    private Uri f78330k;

    /* JADX INFO: renamed from: m */
    private RtspMessageUtil.RtspAuthUserInfo f78332m;

    /* JADX INFO: renamed from: n */
    private String f78333n;

    /* JADX INFO: renamed from: o */
    private KeepAliveMonitor f78334o;

    /* JADX INFO: renamed from: p */
    private RtspAuthenticationInfo f78335p;

    /* JADX INFO: renamed from: r */
    private boolean f78337r;

    /* JADX INFO: renamed from: s */
    private boolean f78338s;

    /* JADX INFO: renamed from: t */
    private boolean f78339t;

    /* JADX INFO: renamed from: h */
    private final ArrayDeque f78327h = new ArrayDeque();

    /* JADX INFO: renamed from: i */
    private final SparseArray f78328i = new SparseArray();

    /* JADX INFO: renamed from: j */
    private final MessageSender f78329j = new MessageSender();

    /* JADX INFO: renamed from: l */
    private RtspMessageChannel f78331l = new RtspMessageChannel(new MessageListener());

    /* JADX INFO: renamed from: u */
    private long f78340u = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: q */
    private int f78336q = -1;

    private final class KeepAliveMonitor implements Runnable, Closeable {

        /* JADX INFO: renamed from: b */
        private final Handler f78341b = Util.m74062w();

        /* JADX INFO: renamed from: c */
        private final long f78342c;

        /* JADX INFO: renamed from: d */
        private boolean f78343d;

        public KeepAliveMonitor(long j3) {
            this.f78342c = j3;
        }

        /* JADX INFO: renamed from: a */
        public void m71917a() {
            if (this.f78343d) {
                return;
            }
            this.f78343d = true;
            this.f78341b.postDelayed(this, this.f78342c);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f78343d = false;
            this.f78341b.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            RtspClient.this.f78329j.m71937e(RtspClient.this.f78330k, RtspClient.this.f78333n);
            this.f78341b.postDelayed(this, this.f78342c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    final class MessageListener implements RtspMessageChannel.MessageListener {

        /* JADX INFO: renamed from: a */
        private final Handler f78345a = Util.m74062w();

        public MessageListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void m71922h(List list) {
            RtspClient.this.m71901r0(list);
            if (RtspMessageUtil.m72066e(list)) {
                m71921g(list);
            } else {
                m71920f(list);
            }
        }

        /* JADX INFO: renamed from: f */
        private void m71920f(List list) {
            RtspClient.this.f78329j.m71936d(Integer.parseInt((String) Assertions.m73586e(RtspMessageUtil.m72072k(list).f78448c.m71950d("CSeq"))));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        private void m71921g(List list) {
            ImmutableList immutableListM80208z;
            RtspResponse rtspResponseM72073l = RtspMessageUtil.m72073l(list);
            int i3 = Integer.parseInt((String) Assertions.m73586e(rtspResponseM72073l.f78451b.m71950d("CSeq")));
            RtspRequest rtspRequest = (RtspRequest) RtspClient.this.f78328i.get(i3);
            if (rtspRequest == null) {
                return;
            }
            RtspClient.this.f78328i.remove(i3);
            int i4 = rtspRequest.f78447b;
            try {
                try {
                    int i5 = rtspResponseM72073l.f78450a;
                    if (i5 == 200) {
                        switch (i4) {
                            case 1:
                            case 3:
                            case 7:
                            case 8:
                            case 9:
                            case 11:
                            case 12:
                                return;
                            case 2:
                                m71923i(new RtspDescribeResponse(rtspResponseM72073l.f78451b, i5, SessionDescriptionParser.m72114b(rtspResponseM72073l.f78452c)));
                                return;
                            case 4:
                                m71924j(new RtspOptionsResponse(i5, RtspMessageUtil.m72071j(rtspResponseM72073l.f78451b.m71950d("Public"))));
                                return;
                            case 5:
                                m71925k();
                                return;
                            case 6:
                                String strM71950d = rtspResponseM72073l.f78451b.m71950d(Command.HTTP_HEADER_RANGE);
                                RtspSessionTiming rtspSessionTimingM72083d = strM71950d == null ? RtspSessionTiming.f78453c : RtspSessionTiming.m72083d(strM71950d);
                                try {
                                    String strM71950d2 = rtspResponseM72073l.f78451b.m71950d("RTP-Info");
                                    immutableListM80208z = strM71950d2 == null ? ImmutableList.m80208z() : RtspTrackTiming.m72086a(strM71950d2, RtspClient.this.f78330k);
                                } catch (ParserException unused) {
                                    immutableListM80208z = ImmutableList.m80208z();
                                }
                                m71926l(new RtspPlayResponse(rtspResponseM72073l.f78450a, rtspSessionTimingM72083d, immutableListM80208z));
                                return;
                            case 10:
                                String strM71950d3 = rtspResponseM72073l.f78451b.m71950d("Session");
                                String strM71950d4 = rtspResponseM72073l.f78451b.m71950d("Transport");
                                if (strM71950d3 == null || strM71950d4 == null) {
                                    throw ParserException.m67976c("Missing mandatory session or transport header", null);
                                }
                                m71927m(new RtspSetupResponse(rtspResponseM72073l.f78450a, RtspMessageUtil.m72074m(strM71950d3), strM71950d4));
                                return;
                            default:
                                throw new IllegalStateException();
                        }
                    }
                    if (i5 == 401) {
                        if (RtspClient.this.f78332m == null || RtspClient.this.f78338s) {
                            RtspClient.this.m71892j0(new RtspMediaSource.RtspPlaybackException(RtspMessageUtil.m72081t(i4) + " " + rtspResponseM72073l.f78450a));
                            return;
                        }
                        ImmutableList immutableListM71951e = rtspResponseM72073l.f78451b.m71951e("WWW-Authenticate");
                        if (immutableListM71951e.isEmpty()) {
                            throw ParserException.m67976c("Missing WWW-Authenticate header in a 401 response.", null);
                        }
                        for (int i6 = 0; i6 < immutableListM71951e.size(); i6++) {
                            RtspClient.this.f78335p = RtspMessageUtil.m72076o((String) immutableListM71951e.get(i6));
                            if (RtspClient.this.f78335p.f78318a == 2) {
                                break;
                            }
                        }
                        RtspClient.this.f78329j.m71934b();
                        RtspClient.this.f78338s = true;
                        return;
                    }
                    if (i5 == 461) {
                        String str = RtspMessageUtil.m72081t(i4) + " " + rtspResponseM72073l.f78450a;
                        RtspClient.this.m71892j0((i4 != 10 || ((String) Assertions.m73586e(rtspRequest.f78448c.m71950d("Transport"))).contains("TCP")) ? new RtspMediaSource.RtspPlaybackException(str) : new RtspMediaSource.RtspUdpUnsupportedTransportException(str));
                        return;
                    }
                    if (i5 != 301 && i5 != 302) {
                        RtspClient.this.m71892j0(new RtspMediaSource.RtspPlaybackException(RtspMessageUtil.m72081t(i4) + " " + rtspResponseM72073l.f78450a));
                        return;
                    }
                    if (RtspClient.this.f78336q != -1) {
                        RtspClient.this.f78336q = 0;
                    }
                    String strM71950d5 = rtspResponseM72073l.f78451b.m71950d(HttpHeaders.LOCATION);
                    if (strM71950d5 == null) {
                        RtspClient.this.f78322b.mo71945b("Redirection without new location.", null);
                        return;
                    }
                    Uri uri = Uri.parse(strM71950d5);
                    RtspClient.this.f78330k = RtspMessageUtil.m72077p(uri);
                    RtspClient.this.f78332m = RtspMessageUtil.m72075n(uri);
                    RtspClient.this.f78329j.m71935c(RtspClient.this.f78330k, RtspClient.this.f78333n);
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    RtspClient.this.m71892j0(new RtspMediaSource.RtspPlaybackException(e));
                }
            } catch (ParserException e4) {
                e = e4;
                RtspClient.this.m71892j0(new RtspMediaSource.RtspPlaybackException(e));
            }
        }

        /* JADX INFO: renamed from: i */
        private void m71923i(RtspDescribeResponse rtspDescribeResponse) {
            RtspSessionTiming rtspSessionTimingM72083d = RtspSessionTiming.f78453c;
            String str = (String) rtspDescribeResponse.f78352c.f78463a.get("range");
            if (str != null) {
                try {
                    rtspSessionTimingM72083d = RtspSessionTiming.m72083d(str);
                } catch (ParserException e3) {
                    RtspClient.this.f78322b.mo71945b("SDP format error.", e3);
                    return;
                }
            }
            ImmutableList immutableListM71888h0 = RtspClient.m71888h0(rtspDescribeResponse, RtspClient.this.f78330k);
            if (immutableListM71888h0.isEmpty()) {
                RtspClient.this.f78322b.mo71945b("No playable track.", null);
            } else {
                RtspClient.this.f78322b.mo71946g(rtspSessionTimingM72083d, immutableListM71888h0);
                RtspClient.this.f78337r = true;
            }
        }

        /* JADX INFO: renamed from: j */
        private void m71924j(RtspOptionsResponse rtspOptionsResponse) {
            if (RtspClient.this.f78334o != null) {
                return;
            }
            if (RtspClient.m71908z0(rtspOptionsResponse.f78442b)) {
                RtspClient.this.f78329j.m71935c(RtspClient.this.f78330k, RtspClient.this.f78333n);
            } else {
                RtspClient.this.f78322b.mo71945b("DESCRIBE not supported.", null);
            }
        }

        /* JADX INFO: renamed from: k */
        private void m71925k() {
            Assertions.m73588g(RtspClient.this.f78336q == 2);
            RtspClient.this.f78336q = 1;
            RtspClient.this.f78339t = false;
            if (RtspClient.this.f78340u != C16907C.TIME_UNSET) {
                RtspClient rtspClient = RtspClient.this;
                rtspClient.m71912G0(Util.m74032h1(rtspClient.f78340u));
            }
        }

        /* JADX INFO: renamed from: l */
        private void m71926l(RtspPlayResponse rtspPlayResponse) {
            boolean z2 = true;
            if (RtspClient.this.f78336q != 1 && RtspClient.this.f78336q != 2) {
                z2 = false;
            }
            Assertions.m73588g(z2);
            RtspClient.this.f78336q = 2;
            if (RtspClient.this.f78334o == null) {
                RtspClient rtspClient = RtspClient.this;
                rtspClient.f78334o = rtspClient.new KeepAliveMonitor(30000L);
                RtspClient.this.f78334o.m71917a();
            }
            RtspClient.this.f78340u = C16907C.TIME_UNSET;
            RtspClient.this.f78323c.mo71943d(Util.m73960B0(rtspPlayResponse.f78444b.f78455a), rtspPlayResponse.f78445c);
        }

        /* JADX INFO: renamed from: m */
        private void m71927m(RtspSetupResponse rtspSetupResponse) {
            Assertions.m73588g(RtspClient.this.f78336q != -1);
            RtspClient.this.f78336q = 1;
            RtspClient.this.f78333n = rtspSetupResponse.f78458b.f78439a;
            RtspClient.this.m71890i0();
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo71928a(List list, Exception exc) {
            AbstractC10108h.m72119b(this, list, exc);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        /* JADX INFO: renamed from: b */
        public void mo71929b(final List list) {
            this.f78345a.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f78501b.m71922h(list);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo71930c(Exception exc) {
            AbstractC10108h.m72118a(this, exc);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private final class MessageSender {

        /* JADX INFO: renamed from: a */
        private int f78347a;

        /* JADX INFO: renamed from: b */
        private RtspRequest f78348b;

        private MessageSender() {
        }

        /* JADX INFO: renamed from: a */
        private RtspRequest m71931a(int i3, String str, Map map, Uri uri) {
            String str2 = RtspClient.this.f78324d;
            int i4 = this.f78347a;
            this.f78347a = i4 + 1;
            RtspHeaders.Builder builder = new RtspHeaders.Builder(str2, str, i4);
            if (RtspClient.this.f78335p != null) {
                Assertions.m73590i(RtspClient.this.f78332m);
                try {
                    builder.m71953b(HttpHeaders.AUTHORIZATION, RtspClient.this.f78335p.m71873a(RtspClient.this.f78332m, uri, i3));
                } catch (ParserException e3) {
                    RtspClient.this.m71892j0(new RtspMediaSource.RtspPlaybackException(e3));
                }
            }
            builder.m71955d(map);
            return new RtspRequest(uri, i3, builder.m71956e(), "");
        }

        /* JADX INFO: renamed from: h */
        private void m71932h(RtspRequest rtspRequest) {
            int i3 = Integer.parseInt((String) Assertions.m73586e(rtspRequest.f78448c.m71950d("CSeq")));
            Assertions.m73588g(RtspClient.this.f78328i.get(i3) == null);
            RtspClient.this.f78328i.append(i3, rtspRequest);
            ImmutableList immutableListM72078q = RtspMessageUtil.m72078q(rtspRequest);
            RtspClient.this.m71901r0(immutableListM72078q);
            RtspClient.this.f78331l.m72047g(immutableListM72078q);
            this.f78348b = rtspRequest;
        }

        /* JADX INFO: renamed from: i */
        private void m71933i(RtspResponse rtspResponse) {
            ImmutableList immutableListM72079r = RtspMessageUtil.m72079r(rtspResponse);
            RtspClient.this.m71901r0(immutableListM72079r);
            RtspClient.this.f78331l.m72047g(immutableListM72079r);
        }

        /* JADX INFO: renamed from: b */
        public void m71934b() {
            Assertions.m73590i(this.f78348b);
            ImmutableListMultimap immutableListMultimapM71949b = this.f78348b.f78448c.m71949b();
            HashMap map = new HashMap();
            for (String str : immutableListMultimapM71949b.keySet()) {
                if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals(HttpHeaders.AUTHORIZATION)) {
                    map.put(str, (String) Iterables.m80393i(immutableListMultimapM71949b.mo80227s((Object) str)));
                }
            }
            m71932h(m71931a(this.f78348b.f78447b, RtspClient.this.f78333n, map, this.f78348b.f78446a));
        }

        /* JADX INFO: renamed from: c */
        public void m71935c(Uri uri, String str) {
            m71932h(m71931a(2, str, ImmutableMap.m80234p(), uri));
        }

        /* JADX INFO: renamed from: d */
        public void m71936d(int i3) {
            m71933i(new RtspResponse(405, new RtspHeaders.Builder(RtspClient.this.f78324d, RtspClient.this.f78333n, i3).m71956e()));
            this.f78347a = Math.max(this.f78347a, i3 + 1);
        }

        /* JADX INFO: renamed from: e */
        public void m71937e(Uri uri, String str) {
            m71932h(m71931a(4, str, ImmutableMap.m80234p(), uri));
        }

        /* JADX INFO: renamed from: f */
        public void m71938f(Uri uri, String str) {
            Assertions.m73588g(RtspClient.this.f78336q == 2);
            m71932h(m71931a(5, str, ImmutableMap.m80234p(), uri));
            RtspClient.this.f78339t = true;
        }

        /* JADX INFO: renamed from: g */
        public void m71939g(Uri uri, long j3, String str) {
            boolean z2 = true;
            if (RtspClient.this.f78336q != 1 && RtspClient.this.f78336q != 2) {
                z2 = false;
            }
            Assertions.m73588g(z2);
            m71932h(m71931a(6, str, ImmutableMap.m80235q(Command.HTTP_HEADER_RANGE, RtspSessionTiming.m72082b(j3)), uri));
        }

        /* JADX INFO: renamed from: j */
        public void m71940j(Uri uri, String str, String str2) {
            RtspClient.this.f78336q = 0;
            m71932h(m71931a(10, str2, ImmutableMap.m80235q("Transport", str), uri));
        }

        /* JADX INFO: renamed from: k */
        public void m71941k(Uri uri, String str) {
            if (RtspClient.this.f78336q == -1 || RtspClient.this.f78336q == 0) {
                return;
            }
            RtspClient.this.f78336q = 0;
            m71932h(m71931a(12, str, ImmutableMap.m80234p(), uri));
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface PlaybackEventListener {
        /* JADX INFO: renamed from: c */
        void mo71942c();

        /* JADX INFO: renamed from: d */
        void mo71943d(long j3, ImmutableList immutableList);

        /* JADX INFO: renamed from: f */
        void mo71944f(RtspMediaSource.RtspPlaybackException rtspPlaybackException);
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RtspState {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface SessionInfoListener {
        /* JADX INFO: renamed from: b */
        void mo71945b(String str, Throwable th);

        /* JADX INFO: renamed from: g */
        void mo71946g(RtspSessionTiming rtspSessionTiming, ImmutableList immutableList);
    }

    public RtspClient(SessionInfoListener sessionInfoListener, PlaybackEventListener playbackEventListener, String str, Uri uri, SocketFactory socketFactory, boolean z2) {
        this.f78322b = sessionInfoListener;
        this.f78323c = playbackEventListener;
        this.f78324d = str;
        this.f78325f = socketFactory;
        this.f78326g = z2;
        this.f78330k = RtspMessageUtil.m72077p(uri);
        this.f78332m = RtspMessageUtil.m72075n(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h0 */
    public static ImmutableList m71888h0(RtspDescribeResponse rtspDescribeResponse, Uri uri) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i3 = 0; i3 < rtspDescribeResponse.f78352c.f78464b.size(); i3++) {
            MediaDescription mediaDescription = (MediaDescription) rtspDescribeResponse.f78352c.f78464b.get(i3);
            if (RtpPayloadFormat.m71869c(mediaDescription)) {
                builder.mo80186a(new RtspMediaTrack(rtspDescribeResponse.f78350a, mediaDescription, uri));
            }
        }
        return builder.m80218m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public void m71890i0() {
        RtspMediaPeriod.RtpLoadInfo rtpLoadInfo = (RtspMediaPeriod.RtpLoadInfo) this.f78327h.pollFirst();
        if (rtpLoadInfo == null) {
            this.f78323c.mo71942c();
        } else {
            this.f78329j.m71940j(rtpLoadInfo.m72010c(), rtpLoadInfo.m72011d(), this.f78333n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public void m71892j0(Throwable th) {
        RtspMediaSource.RtspPlaybackException rtspPlaybackException = th instanceof RtspMediaSource.RtspPlaybackException ? (RtspMediaSource.RtspPlaybackException) th : new RtspMediaSource.RtspPlaybackException(th);
        if (this.f78337r) {
            this.f78323c.mo71944f(rtspPlaybackException);
        } else {
            this.f78322b.mo71945b(Strings.m79368d(th.getMessage()), th);
        }
    }

    /* JADX INFO: renamed from: k0 */
    private Socket m71894k0(Uri uri) {
        Assertions.m73582a(uri.getHost() != null);
        return this.f78325f.createSocket((String) Assertions.m73586e(uri.getHost()), uri.getPort() > 0 ? uri.getPort() : 554);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public void m71901r0(List list) {
        if (this.f78326g) {
            Log.m73735b("RtspClient", Joiner.m79244i("\n").m79248e(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static boolean m71908z0(List list) {
        return list.isEmpty() || list.contains(2);
    }

    /* JADX INFO: renamed from: B0 */
    public void m71909B0(List list) {
        this.f78327h.addAll(list);
        m71890i0();
    }

    /* JADX INFO: renamed from: D0 */
    public void m71910D0() {
        this.f78336q = 1;
    }

    /* JADX INFO: renamed from: F0 */
    public void m71911F0() throws IOException {
        try {
            this.f78331l.m72045d(m71894k0(this.f78330k));
            this.f78329j.m71937e(this.f78330k, this.f78333n);
        } catch (IOException e3) {
            Util.m74044n(this.f78331l);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m71912G0(long j3) {
        this.f78329j.m71939g(this.f78330k, j3, (String) Assertions.m73586e(this.f78333n));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        KeepAliveMonitor keepAliveMonitor = this.f78334o;
        if (keepAliveMonitor != null) {
            keepAliveMonitor.close();
            this.f78334o = null;
            this.f78329j.m71941k(this.f78330k, (String) Assertions.m73586e(this.f78333n));
        }
        this.f78331l.close();
    }

    /* JADX INFO: renamed from: l0 */
    public int m71913l0() {
        return this.f78336q;
    }

    /* JADX INFO: renamed from: s0 */
    public void m71914s0(int i3, RtspMessageChannel.InterleavedBinaryDataListener interleavedBinaryDataListener) {
        this.f78331l.m72046e(i3, interleavedBinaryDataListener);
    }

    /* JADX INFO: renamed from: w0 */
    public void m71915w0() {
        try {
            close();
            RtspMessageChannel rtspMessageChannel = new RtspMessageChannel(new MessageListener());
            this.f78331l = rtspMessageChannel;
            rtspMessageChannel.m72045d(m71894k0(this.f78330k));
            this.f78333n = null;
            this.f78338s = false;
            this.f78335p = null;
        } catch (IOException e3) {
            this.f78323c.mo71944f(new RtspMediaSource.RtspPlaybackException(e3));
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m71916y0(long j3) {
        if (this.f78336q == 2 && !this.f78339t) {
            this.f78329j.m71938f(this.f78330k, (String) Assertions.m73586e(this.f78333n));
        }
        this.f78340u = j3;
    }
}
