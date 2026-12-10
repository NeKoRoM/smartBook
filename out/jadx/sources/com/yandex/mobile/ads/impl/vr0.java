package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.analytics.AbstractC2590b3;
import androidx.media3.exoplayer.analytics.AbstractC2609f2;
import androidx.media3.exoplayer.analytics.AbstractC2645m3;
import androidx.media3.exoplayer.analytics.AbstractC2664q2;
import androidx.media3.exoplayer.analytics.AbstractC2665q3;
import androidx.media3.exoplayer.analytics.AbstractC2670r3;
import androidx.media3.exoplayer.analytics.AbstractC2683u1;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.drm.C17571c;
import com.monetization.ads.exo.drm.DrmInitData;
import com.monetization.ads.exo.drm.InterfaceC17575e;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
public final class vr0 implements InterfaceC22492tb, dc1 {

    /* JADX INFO: renamed from: A */
    private boolean f160237A;

    /* JADX INFO: renamed from: a */
    private final Context f160238a;

    /* JADX INFO: renamed from: b */
    private final C22343qx f160239b;

    /* JADX INFO: renamed from: c */
    private final PlaybackSession f160240c;

    /* JADX INFO: renamed from: i */
    @Nullable
    private String f160246i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private PlaybackMetrics.Builder f160247j;

    /* JADX INFO: renamed from: k */
    private int f160248k;

    /* JADX INFO: renamed from: n */
    @Nullable
    private xb1 f160251n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private C22651b f160252o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private C22651b f160253p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private C22651b f160254q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private k80 f160255r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private k80 f160256s;

    /* JADX INFO: renamed from: t */
    @Nullable
    private k80 f160257t;

    /* JADX INFO: renamed from: u */
    private boolean f160258u;

    /* JADX INFO: renamed from: v */
    private int f160259v;

    /* JADX INFO: renamed from: w */
    private boolean f160260w;

    /* JADX INFO: renamed from: x */
    private int f160261x;

    /* JADX INFO: renamed from: y */
    private int f160262y;

    /* JADX INFO: renamed from: z */
    private int f160263z;

    /* JADX INFO: renamed from: e */
    private final cy1.C21441d f160242e = new cy1.C21441d();

    /* JADX INFO: renamed from: f */
    private final cy1.C21439b f160243f = new cy1.C21439b();

    /* JADX INFO: renamed from: h */
    private final HashMap<String, Long> f160245h = new HashMap<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, Long> f160244g = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final long f160241d = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: l */
    private int f160249l = 0;

    /* JADX INFO: renamed from: m */
    private int f160250m = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vr0$a */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class C22650a {

        /* JADX INFO: renamed from: a */
        public final int f160264a;

        /* JADX INFO: renamed from: b */
        public final int f160265b;

        public C22650a(int i3, int i4) {
            this.f160264a = i3;
            this.f160265b = i4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vr0$b */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class C22651b {

        /* JADX INFO: renamed from: a */
        public final k80 f160266a;

        /* JADX INFO: renamed from: b */
        public final int f160267b;

        /* JADX INFO: renamed from: c */
        public final String f160268c;

        public C22651b(k80 k80Var, int i3, String str) {
            this.f160266a = k80Var;
            this.f160267b = i3;
            this.f160268c = str;
        }
    }

    private vr0(Context context, PlaybackSession playbackSession) {
        this.f160238a = context.getApplicationContext();
        this.f160240c = playbackSession;
        C22343qx c22343qx = new C22343qx();
        this.f160239b = c22343qx;
        c22343qx.m140180a(this);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static vr0 m142218a(Context context) {
        MediaMetricsManager mediaMetricsManagerM34504a = AbstractC2670r3.m34504a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM34504a == null) {
            return null;
        }
        return new vr0(context, mediaMetricsManagerM34504a.createPlaybackSession());
    }

    /* JADX INFO: renamed from: a */
    private void m142219a() {
        PlaybackMetrics.Builder builder = this.f160247j;
        if (builder != null && this.f160237A) {
            builder.setAudioUnderrunCount(this.f160263z);
            this.f160247j.setVideoFramesDropped(this.f160261x);
            this.f160247j.setVideoFramesPlayed(this.f160262y);
            Long l2 = this.f160244g.get(this.f160246i);
            this.f160247j.setNetworkTransferDurationMillis(l2 == null ? 0L : l2.longValue());
            Long l3 = this.f160245h.get(this.f160246i);
            this.f160247j.setNetworkBytesRead(l3 == null ? 0L : l3.longValue());
            this.f160247j.setStreamSource((l3 == null || l3.longValue() <= 0) ? 0 : 1);
            this.f160240c.reportPlaybackMetrics(this.f160247j.build());
        }
        this.f160247j = null;
        this.f160246i = null;
        this.f160263z = 0;
        this.f160261x = 0;
        this.f160262y = 0;
        this.f160255r = null;
        this.f160256s = null;
        this.f160257t = null;
        this.f160237A = false;
    }

    /* JADX INFO: renamed from: a */
    private void m142220a(int i3, long j3, @Nullable k80 k80Var, int i4) {
        int i5;
        TrackChangeEvent.Builder timeSinceCreatedMillis = AbstractC2683u1.m34509a(i3).setTimeSinceCreatedMillis(j3 - this.f160241d);
        if (k80Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i4 != 1) {
                i5 = 3;
                if (i4 != 2) {
                    i5 = i4 != 3 ? 1 : 4;
                }
            } else {
                i5 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i5);
            String str = k80Var.f154454l;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = k80Var.f154455m;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = k80Var.f154452j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i6 = k80Var.f154451i;
            if (i6 != -1) {
                timeSinceCreatedMillis.setBitrate(i6);
            }
            int i7 = k80Var.f154460r;
            if (i7 != -1) {
                timeSinceCreatedMillis.setWidth(i7);
            }
            int i8 = k80Var.f154461s;
            if (i8 != -1) {
                timeSinceCreatedMillis.setHeight(i8);
            }
            int i9 = k80Var.f154468z;
            if (i9 != -1) {
                timeSinceCreatedMillis.setChannelCount(i9);
            }
            int i10 = k80Var.f154437A;
            if (i10 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i10);
            }
            String str4 = k80Var.f154446d;
            if (str4 != null) {
                int i11 = u12.f159069a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f3 = k80Var.f154462t;
            if (f3 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f3);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f160237A = true;
        this.f160240c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    @RequiresNonNull
    /* JADX INFO: renamed from: a */
    private void m142221a(cy1 cy1Var, @Nullable ds0.C21498b c21498b) {
        int iMo135128a;
        PlaybackMetrics.Builder builder = this.f160247j;
        if (c21498b == null || (iMo135128a = cy1Var.mo135128a(c21498b.f161997a)) == -1) {
            return;
        }
        int i3 = 0;
        cy1Var.mo135133a(iMo135128a, this.f160243f, false);
        cy1Var.mo135135a(this.f160243f.f151188d, this.f160242e, 0L);
        rr0.C22401g c22401g = this.f160242e.f151203d.f157883c;
        if (c22401g != null) {
            int iM141280a = u12.m141280a(c22401g.f157931a, c22401g.f157932b);
            if (iM141280a == 0) {
                i3 = 3;
            } else if (iM141280a != 1) {
                i3 = iM141280a != 2 ? 1 : 4;
            } else {
                i3 = 5;
            }
        }
        builder.setStreamType(i3);
        cy1.C21441d c21441d = this.f160242e;
        if (c21441d.f151214o != C16907C.TIME_UNSET && !c21441d.f151212m && !c21441d.f151209j && !c21441d.m135163a()) {
            builder.setMediaDurationMillis(u12.m141309b(this.f160242e.f151214o));
        }
        builder.setPlaybackType(this.f160242e.m135163a() ? 2 : 1);
        this.f160237A = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m142222a(int i3) {
        if (i3 == 1) {
            this.f160258u = true;
        }
        this.f160248k = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m142223a(C21297aw c21297aw) {
        this.f160261x += c21297aw.f150096g;
        this.f160262y += c21297aw.f150094e;
    }

    /* JADX INFO: renamed from: a */
    public final void m142224a(d82 d82Var) {
        C22651b c22651b = this.f160252o;
        if (c22651b != null) {
            k80 k80Var = c22651b.f160266a;
            if (k80Var.f154461s == -1) {
                this.f160252o = new C22651b(k80Var.m137954a().m138047o(d82Var.f151330b).m138038f(d82Var.f151331c).m138026a(), c22651b.f160267b, c22651b.f160268c);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0191  */
    /* JADX WARN: Code duplicated, block: B:115:0x0194  */
    /* JADX WARN: Code duplicated, block: B:116:0x0197  */
    /* JADX WARN: Code duplicated, block: B:225:0x0359  */
    /* JADX WARN: Code duplicated, block: B:230:0x0368  */
    /* JADX WARN: Code duplicated, block: B:231:0x036b  */
    /* JADX WARN: Code duplicated, block: B:232:0x036e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0371  */
    /* JADX WARN: Code duplicated, block: B:244:0x03cd  */
    /* JADX INFO: renamed from: a */
    public final void m142225a(gc1 gc1Var, InterfaceC22492tb.b bVar) {
        int i3;
        boolean z2;
        C22650a c22650a;
        C22650a c22650a2;
        C22650a c22650a3;
        C22650a c22650a4;
        C22650a c22650a5;
        char c3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DrmInitData drmInitData;
        int i9;
        if (bVar.m141035a() == 0) {
            return;
        }
        for (int i10 = 0; i10 < bVar.m141035a(); i10++) {
            int iM141037b = bVar.m141037b(i10);
            InterfaceC22492tb.a aVarM141038c = bVar.m141038c(iM141037b);
            if (iM141037b == 0) {
                this.f160239b.m140185d(aVarM141038c);
            } else if (iM141037b == 11) {
                this.f160239b.m140182a(aVarM141038c, this.f160248k);
            } else {
                this.f160239b.m140184c(aVarM141038c);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bVar.m141036a(0)) {
            InterfaceC22492tb.a aVarM141038c2 = bVar.m141038c(0);
            if (this.f160247j != null) {
                m142221a(aVarM141038c2.f158714b, aVarM141038c2.f158716d);
            }
        }
        if (bVar.m141036a(2) && this.f160247j != null) {
            a12<sz1.C22472a> a12VarListIterator = gc1Var.getCurrentTracks().m140900a().listIterator(0);
            loop1: while (true) {
                if (!a12VarListIterator.hasNext()) {
                    drmInitData = null;
                    break;
                }
                sz1.C22472a next = a12VarListIterator.next();
                for (int i11 = 0; i11 < next.f158532b; i11++) {
                    if (next.m140907b(i11) && (drmInitData = next.m140905a(i11).f154458p) != null) {
                        break loop1;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder builder = this.f160247j;
                int i12 = u12.f159069a;
                int i13 = 0;
                while (true) {
                    if (i13 >= drmInitData.f127357e) {
                        i9 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.m116088a(i13).f127359c;
                    if (uuid.equals(C22074mk.f155560d)) {
                        i9 = 3;
                        break;
                    } else if (uuid.equals(C22074mk.f155561e)) {
                        i9 = 2;
                        break;
                    } else {
                        if (uuid.equals(C22074mk.f155559c)) {
                            i9 = 6;
                            break;
                        }
                        i13++;
                    }
                }
                builder.setDrmType(i9);
            }
        }
        if (bVar.m141036a(1011)) {
            this.f160263z++;
        }
        xb1 xb1Var = this.f160251n;
        if (xb1Var == null) {
            i4 = 1;
        } else {
            Context context = this.f160238a;
            boolean z3 = this.f160259v == 4;
            if (xb1Var.f160832b == 1001) {
                c22650a5 = new C22650a(20, 0);
            } else {
                if (xb1Var instanceof t20) {
                    t20 t20Var = (t20) xb1Var;
                    z2 = t20Var.f158564d == 1;
                    i3 = t20Var.f158568h;
                } else {
                    i3 = 0;
                    z2 = false;
                }
                Throwable cause = xb1Var.getCause();
                cause.getClass();
                char c4 = 6004;
                int i14 = 27;
                if (!(cause instanceof IOException)) {
                    int i15 = 24;
                    if (z2 && (i3 == 0 || i3 == 1)) {
                        c22650a3 = new C22650a(35, 0);
                    } else if (z2 && i3 == 3) {
                        c22650a3 = new C22650a(15, 0);
                    } else if (z2 && i3 == 2) {
                        c22650a3 = new C22650a(23, 0);
                    } else {
                        if (cause instanceof vq0.C22647b) {
                            c22650a2 = new C22650a(13, u12.m141282a(((vq0.C22647b) cause).f160229e));
                        } else if (cause instanceof sq0) {
                            c22650a2 = new C22650a(14, u12.m141282a(((sq0) cause).f158430b));
                        } else if (cause instanceof OutOfMemoryError) {
                            c22650a2 = new C22650a(14, 0);
                        } else if (cause instanceof InterfaceC22887zf.b) {
                            c22650a2 = new C22650a(17, ((InterfaceC22887zf.b) cause).f161873b);
                        } else if (cause instanceof InterfaceC22887zf.e) {
                            c22650a2 = new C22650a(18, ((InterfaceC22887zf.e) cause).f161876b);
                        } else if (u12.f159069a < 16 || !(cause instanceof MediaCodec.CryptoException)) {
                            c22650a = new C22650a(22, 0);
                        } else {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            if (errorCode != 2 && errorCode != 4) {
                                if (errorCode != 10) {
                                    if (errorCode != 7) {
                                        if (errorCode != 8) {
                                            switch (errorCode) {
                                                case 15:
                                                    c4 = 6003;
                                                    break;
                                                case 16:
                                                case 18:
                                                    break;
                                                case 17:
                                                case 19:
                                                case 20:
                                                case 21:
                                                case 22:
                                                    break;
                                                default:
                                                    switch (errorCode) {
                                                        case 24:
                                                        case 25:
                                                        case 26:
                                                        case 27:
                                                        case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                                            c4 = 6002;
                                                            break;
                                                        default:
                                                            c4 = 6006;
                                                            break;
                                                    }
                                                    break;
                                            }
                                        } else {
                                            c4 = 6003;
                                        }
                                    }
                                }
                                switch (c4) {
                                    case 6002:
                                        break;
                                    case 6003:
                                        i15 = 28;
                                        break;
                                    case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION /* 6004 */:
                                        i15 = 25;
                                        break;
                                    case 6005:
                                        i15 = 26;
                                        break;
                                    default:
                                        i15 = 27;
                                        break;
                                }
                                c22650a = new C22650a(i15, errorCode);
                            }
                            c4 = 6005;
                            switch (c4) {
                                case 6002:
                                    break;
                                case 6003:
                                    i15 = 28;
                                    break;
                                case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION /* 6004 */:
                                    i15 = 25;
                                    break;
                                case 6005:
                                    i15 = 26;
                                    break;
                                default:
                                    i15 = 27;
                                    break;
                            }
                            c22650a = new C22650a(i15, errorCode);
                        }
                        c22650a = c22650a2;
                    }
                    c22650a = c22650a3;
                } else if (cause instanceof pd0) {
                    c22650a5 = new C22650a(5, ((pd0) cause).f156681e);
                } else {
                    if ((cause instanceof od0) || (cause instanceof ga1)) {
                        c22650a4 = new C22650a(z3 ? 10 : 11, 0);
                    } else {
                        boolean z4 = cause instanceof nd0;
                        if (z4 || (cause instanceof q02.C22284a)) {
                            if (k71.m137940a(context).m137947a() == 1) {
                                c22650a5 = new C22650a(3, 0);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    c22650a4 = new C22650a(6, 0);
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    c22650a4 = new C22650a(7, 0);
                                } else {
                                    c22650a4 = (z4 && ((nd0) cause).f155870d == 1) ? new C22650a(4, 0) : new C22650a(8, 0);
                                }
                            }
                        } else if (xb1Var.f160832b == 1002) {
                            c22650a5 = new C22650a(21, 0);
                        } else if (cause instanceof InterfaceC17575e.a) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            int i16 = u12.f159069a;
                            if (i16 >= 21 && (cause3 instanceof MediaDrm.MediaDrmStateException)) {
                                int iM141282a = u12.m141282a(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                if (iM141282a == 2 || iM141282a == 4) {
                                    c3 = 6005;
                                } else if (iM141282a == 10) {
                                    c3 = 6004;
                                } else if (iM141282a == 7) {
                                    c3 = 6005;
                                } else if (iM141282a != 8) {
                                    switch (iM141282a) {
                                        case 15:
                                            c3 = 6003;
                                            break;
                                        case 16:
                                        case 18:
                                            c3 = 6005;
                                            break;
                                        case 17:
                                        case 19:
                                        case 20:
                                        case 21:
                                        case 22:
                                            c3 = 6004;
                                            break;
                                        default:
                                            switch (iM141282a) {
                                                case 24:
                                                case 25:
                                                case 26:
                                                case 27:
                                                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                                    c3 = 6002;
                                                    break;
                                                default:
                                                    c3 = 6006;
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    c3 = 6003;
                                }
                                switch (c3) {
                                    case 6002:
                                        i14 = 24;
                                        break;
                                    case 6003:
                                        i14 = 28;
                                        break;
                                    case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION /* 6004 */:
                                        i14 = 25;
                                        break;
                                    case 6005:
                                        i14 = 26;
                                        break;
                                }
                                c22650a = new C22650a(i14, iM141282a);
                            } else if (i16 >= 23 && AbstractC2665q3.m34502a(cause3)) {
                                c22650a5 = new C22650a(27, 0);
                            } else if (i16 >= 18 && (cause3 instanceof NotProvisionedException)) {
                                c22650a5 = new C22650a(24, 0);
                            } else if (i16 >= 18 && (cause3 instanceof DeniedByServerException)) {
                                c22650a5 = new C22650a(29, 0);
                            } else if (cause3 instanceof c12) {
                                c22650a5 = new C22650a(23, 0);
                            } else {
                                c22650a5 = cause3 instanceof C17571c.d ? new C22650a(28, 0) : new C22650a(30, 0);
                            }
                        } else if ((cause instanceof j70.C21848c) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            c22650a5 = (u12.f159069a >= 21 && (cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new C22650a(32, 0) : new C22650a(31, 0);
                        } else {
                            c22650a5 = new C22650a(9, 0);
                        }
                    }
                    c22650a = c22650a4;
                }
                this.f160240c.reportPlaybackErrorEvent(AbstractC2590b3.m34472a().setTimeSinceCreatedMillis(jElapsedRealtime - this.f160241d).setErrorCode(c22650a.f160264a).setSubErrorCode(c22650a.f160265b).setException(xb1Var).build());
                i4 = 1;
                this.f160237A = true;
                this.f160251n = null;
            }
            c22650a = c22650a5;
            this.f160240c.reportPlaybackErrorEvent(AbstractC2590b3.m34472a().setTimeSinceCreatedMillis(jElapsedRealtime - this.f160241d).setErrorCode(c22650a.f160264a).setSubErrorCode(c22650a.f160265b).setException(xb1Var).build());
            i4 = 1;
            this.f160237A = true;
            this.f160251n = null;
        }
        if (bVar.m141036a(2)) {
            sz1 currentTracks = gc1Var.getCurrentTracks();
            boolean zM140901a = currentTracks.m140901a(2);
            boolean zM140901a2 = currentTracks.m140901a(i4);
            boolean zM140901a3 = currentTracks.m140901a(3);
            if (zM140901a || zM140901a2 || zM140901a3) {
                if (zM140901a || u12.m141302a(this.f160255r, (Object) null)) {
                    i5 = 10;
                    i6 = 3;
                } else {
                    int i17 = this.f160255r == null ? 1 : 0;
                    this.f160255r = null;
                    i5 = 10;
                    i6 = 3;
                    m142220a(1, jElapsedRealtime, null, i17);
                }
                if (!zM140901a2 && !u12.m141302a(this.f160256s, (Object) null)) {
                    int i18 = this.f160256s == null ? 1 : 0;
                    this.f160256s = null;
                    m142220a(0, jElapsedRealtime, null, i18);
                }
                if (!zM140901a3 && !u12.m141302a(this.f160257t, (Object) null)) {
                    int i19 = this.f160257t == null ? 1 : 0;
                    this.f160257t = null;
                    m142220a(2, jElapsedRealtime, null, i19);
                }
            } else {
                i5 = 10;
                i6 = 3;
            }
        } else {
            i5 = 10;
            i6 = 3;
        }
        C22651b c22651b = this.f160252o;
        if (c22651b != null && c22651b.f160268c.equals(this.f160239b.m140183b())) {
            C22651b c22651b2 = this.f160252o;
            k80 k80Var = c22651b2.f160266a;
            if (k80Var.f154461s != -1) {
                int i20 = c22651b2.f160267b;
                if (!u12.m141302a(this.f160255r, k80Var)) {
                    int i21 = (this.f160255r == null && i20 == 0) ? 1 : i20;
                    this.f160255r = k80Var;
                    m142220a(1, jElapsedRealtime, k80Var, i21);
                }
                this.f160252o = null;
            }
        }
        C22651b c22651b3 = this.f160253p;
        if (c22651b3 != null && c22651b3.f160268c.equals(this.f160239b.m140183b())) {
            C22651b c22651b4 = this.f160253p;
            k80 k80Var2 = c22651b4.f160266a;
            int i22 = c22651b4.f160267b;
            if (!u12.m141302a(this.f160256s, k80Var2)) {
                int i23 = (this.f160256s == null && i22 == 0) ? 1 : i22;
                this.f160256s = k80Var2;
                m142220a(0, jElapsedRealtime, k80Var2, i23);
            }
            this.f160253p = null;
        }
        C22651b c22651b5 = this.f160254q;
        if (c22651b5 != null && c22651b5.f160268c.equals(this.f160239b.m140183b())) {
            C22651b c22651b6 = this.f160254q;
            k80 k80Var3 = c22651b6.f160266a;
            int i24 = c22651b6.f160267b;
            if (!u12.m141302a(this.f160257t, k80Var3)) {
                int i25 = (this.f160257t == null && i24 == 0) ? 1 : i24;
                this.f160257t = k80Var3;
                m142220a(2, jElapsedRealtime, k80Var3, i25);
            }
            this.f160254q = null;
        }
        switch (k71.m137940a(this.f160238a).m137947a()) {
            case 0:
                i7 = 0;
                break;
            case 1:
                i7 = 9;
                break;
            case 2:
                i7 = 2;
                break;
            case 3:
                i7 = 4;
                break;
            case 4:
                i7 = 5;
                break;
            case 5:
                i7 = 6;
                break;
            case 6:
            case 8:
            default:
                i7 = 1;
                break;
            case 7:
                i7 = 3;
                break;
            case 9:
                i7 = 8;
                break;
            case 10:
                i7 = 7;
                break;
        }
        if (i7 != this.f160250m) {
            this.f160250m = i7;
            this.f160240c.reportNetworkEvent(AbstractC2609f2.m34479a().setNetworkType(i7).setTimeSinceCreatedMillis(jElapsedRealtime - this.f160241d).build());
        }
        if (gc1Var.getPlaybackState() != 2) {
            this.f160258u = false;
        }
        if (gc1Var.mo136641a() == null) {
            this.f160260w = false;
        } else if (bVar.m141036a(i5)) {
            this.f160260w = true;
        }
        int playbackState = gc1Var.getPlaybackState();
        if (this.f160258u) {
            i8 = 5;
        } else if (this.f160260w) {
            i8 = 13;
        } else if (playbackState == 4) {
            i8 = 11;
        } else if (playbackState == 2) {
            int i26 = this.f160249l;
            if (i26 == 0 || i26 == 2) {
                i8 = 2;
            } else if (gc1Var.getPlayWhenReady()) {
                i8 = gc1Var.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            } else {
                i8 = 7;
            }
        } else if (playbackState != i6) {
            i8 = (playbackState != 1 || this.f160249l == 0) ? this.f160249l : 12;
        } else if (gc1Var.getPlayWhenReady()) {
            i8 = gc1Var.getPlaybackSuppressionReason() != 0 ? 9 : 3;
        } else {
            i8 = 4;
        }
        if (this.f160249l != i8) {
            this.f160249l = i8;
            this.f160237A = true;
            this.f160240c.reportPlaybackStateEvent(AbstractC2645m3.m34494a().setState(this.f160249l).setTimeSinceCreatedMillis(jElapsedRealtime - this.f160241d).build());
        }
        if (bVar.m141036a(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED)) {
            this.f160239b.m140181a(bVar.m141038c(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142226a(InterfaceC22492tb.a aVar, int i3, long j3) {
        ds0.C21498b c21498b = aVar.f158716d;
        if (c21498b != null) {
            String strM140179a = this.f160239b.m140179a(aVar.f158714b, c21498b);
            Long l2 = this.f160245h.get(strM140179a);
            Long l3 = this.f160244g.get(strM140179a);
            this.f160245h.put(strM140179a, Long.valueOf((l2 == null ? 0L : l2.longValue()) + j3));
            this.f160244g.put(strM140179a, Long.valueOf((l3 != null ? l3.longValue() : 0L) + ((long) i3)));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142227a(InterfaceC22492tb.a aVar, tr0 tr0Var) {
        if (aVar.f158716d == null) {
            return;
        }
        k80 k80Var = tr0Var.f158913c;
        k80Var.getClass();
        int i3 = tr0Var.f158914d;
        C22343qx c22343qx = this.f160239b;
        cy1 cy1Var = aVar.f158714b;
        ds0.C21498b c21498b = aVar.f158716d;
        c21498b.getClass();
        C22651b c22651b = new C22651b(k80Var, i3, c22343qx.m140179a(cy1Var, c21498b));
        int i4 = tr0Var.f158912b;
        if (i4 != 0) {
            if (i4 == 1) {
                this.f160253p = c22651b;
                return;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    return;
                }
                this.f160254q = c22651b;
                return;
            }
        }
        this.f160252o = c22651b;
    }

    /* JADX INFO: renamed from: a */
    public final void m142228a(InterfaceC22492tb.a aVar, String str) {
        ds0.C21498b c21498b = aVar.f158716d;
        if (c21498b == null || !c21498b.m143605a()) {
            m142219a();
            this.f160246i = str;
            this.f160247j = AbstractC2664q2.m34501a().setPlayerName("ExoPlayerLib").setPlayerVersion("2.18.1");
            m142221a(aVar.f158714b, aVar.f158716d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142229a(tr0 tr0Var) {
        this.f160259v = tr0Var.f158911a;
    }

    /* JADX INFO: renamed from: a */
    public final void m142230a(xb1 xb1Var) {
        this.f160251n = xb1Var;
    }

    /* JADX INFO: renamed from: b */
    public final LogSessionId m142231b() {
        return this.f160240c.getSessionId();
    }

    /* JADX INFO: renamed from: b */
    public final void m142232b(InterfaceC22492tb.a aVar, String str) {
        ds0.C21498b c21498b = aVar.f158716d;
        if ((c21498b == null || !c21498b.m143605a()) && str.equals(this.f160246i)) {
            m142219a();
        }
        this.f160244g.remove(str);
        this.f160245h.remove(str);
    }
}
