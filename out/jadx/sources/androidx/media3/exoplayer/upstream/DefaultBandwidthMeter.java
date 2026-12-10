package androidx.media3.exoplayer.upstream;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {

    /* JADX INFO: renamed from: p */
    public static final ImmutableList f43445p = ImmutableList.m80197D(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: q */
    public static final ImmutableList f43446q = ImmutableList.m80197D(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: r */
    public static final ImmutableList f43447r = ImmutableList.m80197D(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: s */
    public static final ImmutableList f43448s = ImmutableList.m80197D(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: t */
    public static final ImmutableList f43449t = ImmutableList.m80197D(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: u */
    public static final ImmutableList f43450u = ImmutableList.m80197D(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: v */
    private static DefaultBandwidthMeter f43451v;

    /* JADX INFO: renamed from: a */
    private final ImmutableMap f43452a;

    /* JADX INFO: renamed from: b */
    private final BandwidthMeter.EventListener.EventDispatcher f43453b;

    /* JADX INFO: renamed from: c */
    private final Clock f43454c;

    /* JADX INFO: renamed from: d */
    private final boolean f43455d;

    /* JADX INFO: renamed from: e */
    private final SlidingPercentile f43456e;

    /* JADX INFO: renamed from: f */
    private int f43457f;

    /* JADX INFO: renamed from: g */
    private long f43458g;

    /* JADX INFO: renamed from: h */
    private long f43459h;

    /* JADX INFO: renamed from: i */
    private long f43460i;

    /* JADX INFO: renamed from: j */
    private long f43461j;

    /* JADX INFO: renamed from: k */
    private long f43462k;

    /* JADX INFO: renamed from: l */
    private long f43463l;

    /* JADX INFO: renamed from: m */
    private int f43464m;

    /* JADX INFO: renamed from: n */
    private boolean f43465n;

    /* JADX INFO: renamed from: o */
    private int f43466o;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final Context f43467a;

        /* JADX INFO: renamed from: b */
        private Map f43468b;

        /* JADX INFO: renamed from: c */
        private int f43469c;

        /* JADX INFO: renamed from: d */
        private Clock f43470d;

        /* JADX INFO: renamed from: e */
        private boolean f43471e;

        public Builder(Context context) {
            this.f43467a = context == null ? null : context.getApplicationContext();
            this.f43468b = m36767b(Util.m32951O(context));
            this.f43469c = 2000;
            this.f43470d = Clock.f39840a;
            this.f43471e = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        private static Map m36767b(String str) {
            int[] iArrM36761k = DefaultBandwidthMeter.m36761k(str);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            ImmutableList immutableList = DefaultBandwidthMeter.f43445p;
            map.put(2, (Long) immutableList.get(iArrM36761k[0]));
            map.put(3, (Long) DefaultBandwidthMeter.f43446q.get(iArrM36761k[1]));
            map.put(4, (Long) DefaultBandwidthMeter.f43447r.get(iArrM36761k[2]));
            map.put(5, (Long) DefaultBandwidthMeter.f43448s.get(iArrM36761k[3]));
            map.put(10, (Long) DefaultBandwidthMeter.f43449t.get(iArrM36761k[4]));
            map.put(9, (Long) DefaultBandwidthMeter.f43450u.get(iArrM36761k[5]));
            map.put(7, (Long) immutableList.get(iArrM36761k[0]));
            return map;
        }

        /* JADX INFO: renamed from: a */
        public DefaultBandwidthMeter m36768a() {
            return new DefaultBandwidthMeter(this.f43467a, this.f43468b, this.f43469c, this.f43470d, this.f43471e);
        }
    }

    private DefaultBandwidthMeter(Context context, Map map, int i3, Clock clock, boolean z2) {
        this.f43452a = ImmutableMap.m80233c(map);
        this.f43453b = new BandwidthMeter.EventListener.EventDispatcher();
        this.f43456e = new SlidingPercentile(i3);
        this.f43454c = clock;
        this.f43455d = z2;
        if (context == null) {
            this.f43464m = 0;
            this.f43462k = m36762l(0);
            return;
        }
        NetworkTypeObserver networkTypeObserverM32798d = NetworkTypeObserver.m32798d(context);
        int iM32804f = networkTypeObserverM32798d.m32804f();
        this.f43464m = iM32804f;
        this.f43462k = m36762l(iM32804f);
        networkTypeObserverM32798d.m32805i(new NetworkTypeObserver.Listener() { // from class: androidx.media3.exoplayer.upstream.d
            @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
            /* JADX INFO: renamed from: a */
            public final void mo32807a(int i4) {
                this.f43525a.m36766p(i4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0011  */
    /* JADX INFO: renamed from: k */
    public static int[] m36761k(String str) {
        byte b3 = 4;
        str.hashCode();
        switch (str.hashCode()) {
            case 2083:
                if (!str.equals("AD")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 2084:
                if (!str.equals("AE")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 2085:
                if (!str.equals("AF")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 2086:
                if (!str.equals("AG")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 2088:
                if (!str.equals("AI")) {
                    b3 = -1;
                }
                break;
            case 2091:
                if (!str.equals("AL")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 2092:
                if (!str.equals("AM")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 2094:
                if (!str.equals("AO")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 2096:
                if (!str.equals("AQ")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 2097:
                if (!str.equals("AR")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 2098:
                if (!str.equals("AS")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 2099:
                if (!str.equals("AT")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 2100:
                if (!str.equals("AU")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case IronSourceConstants.IS_CHECK_READY_FALSE /* 2102 */:
                if (!str.equals("AW")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case IronSourceConstants.IS_CHECK_CAPPED_TRUE /* 2103 */:
                if (!str.equals("AX")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 2105:
                if (!str.equals("AZ")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR /* 2111 */:
                if (!str.equals("BA")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_DISPLAYED /* 2112 */:
                if (!str.equals("BB")) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_CLICKED /* 2114 */:
                if (!str.equals("BD")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_INFO_CHANGED /* 2115 */:
                if (!str.equals("BE")) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 2116:
                if (!str.equals("BF")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 2117:
                if (!str.equals("BG")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 2118:
                if (!str.equals("BH")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 2119:
                if (!str.equals("BI")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 2120:
                if (!str.equals("BJ")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case 2122:
                if (!str.equals("BL")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 2123:
                if (!str.equals("BM")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 2124:
                if (!str.equals("BN")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 2125:
                if (!str.equals("BO")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 2127:
                if (!str.equals("BQ")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 2128:
                if (!str.equals("BR")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 2129:
                if (!str.equals("BS")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 2130:
                if (!str.equals("BT")) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 2133:
                if (!str.equals("BW")) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 2135:
                if (!str.equals("BY")) {
                    b3 = -1;
                } else {
                    b3 = 34;
                }
                break;
            case 2136:
                if (!str.equals("BZ")) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case 2142:
                if (!str.equals("CA")) {
                    b3 = -1;
                } else {
                    b3 = 36;
                }
                break;
            case 2145:
                if (!str.equals("CD")) {
                    b3 = -1;
                } else {
                    b3 = 37;
                }
                break;
            case 2147:
                if (!str.equals("CF")) {
                    b3 = -1;
                } else {
                    b3 = 38;
                }
                break;
            case 2148:
                if (!str.equals("CG")) {
                    b3 = -1;
                } else {
                    b3 = 39;
                }
                break;
            case 2149:
                if (!str.equals("CH")) {
                    b3 = -1;
                } else {
                    b3 = 40;
                }
                break;
            case 2150:
                if (!str.equals("CI")) {
                    b3 = -1;
                } else {
                    b3 = 41;
                }
                break;
            case 2152:
                if (!str.equals("CK")) {
                    b3 = -1;
                } else {
                    b3 = 42;
                }
                break;
            case 2153:
                if (!str.equals("CL")) {
                    b3 = -1;
                } else {
                    b3 = 43;
                }
                break;
            case 2154:
                if (!str.equals("CM")) {
                    b3 = -1;
                } else {
                    b3 = 44;
                }
                break;
            case 2155:
                if (!str.equals("CN")) {
                    b3 = -1;
                } else {
                    b3 = 45;
                }
                break;
            case 2156:
                if (!str.equals("CO")) {
                    b3 = -1;
                } else {
                    b3 = 46;
                }
                break;
            case 2159:
                if (!str.equals("CR")) {
                    b3 = -1;
                } else {
                    b3 = 47;
                }
                break;
            case 2162:
                if (!str.equals("CU")) {
                    b3 = -1;
                } else {
                    b3 = 48;
                }
                break;
            case 2163:
                if (!str.equals("CV")) {
                    b3 = -1;
                } else {
                    b3 = 49;
                }
                break;
            case 2164:
                if (!str.equals("CW")) {
                    b3 = -1;
                } else {
                    b3 = 50;
                }
                break;
            case 2165:
                if (!str.equals("CX")) {
                    b3 = -1;
                } else {
                    b3 = 51;
                }
                break;
            case 2166:
                if (!str.equals("CY")) {
                    b3 = -1;
                } else {
                    b3 = 52;
                }
                break;
            case 2167:
                if (!str.equals("CZ")) {
                    b3 = -1;
                } else {
                    b3 = 53;
                }
                break;
            case 2177:
                if (!str.equals("DE")) {
                    b3 = -1;
                } else {
                    b3 = 54;
                }
                break;
            case 2182:
                if (!str.equals("DJ")) {
                    b3 = -1;
                } else {
                    b3 = 55;
                }
                break;
            case 2183:
                if (!str.equals("DK")) {
                    b3 = -1;
                } else {
                    b3 = 56;
                }
                break;
            case 2185:
                if (!str.equals("DM")) {
                    b3 = -1;
                } else {
                    b3 = 57;
                }
                break;
            case 2187:
                if (!str.equals("DO")) {
                    b3 = -1;
                } else {
                    b3 = 58;
                }
                break;
            case 2198:
                if (!str.equals("DZ")) {
                    b3 = -1;
                } else {
                    b3 = 59;
                }
                break;
            case IronSourceConstants.IS_INSTANCE_INIT_FAILED /* 2206 */:
                if (!str.equals("EC")) {
                    b3 = -1;
                } else {
                    b3 = 60;
                }
                break;
            case 2208:
                if (!str.equals("EE")) {
                    b3 = -1;
                } else {
                    b3 = 61;
                }
                break;
            case 2210:
                if (!str.equals("EG")) {
                    b3 = -1;
                } else {
                    b3 = 62;
                }
                break;
            case 2221:
                if (!str.equals("ER")) {
                    b3 = -1;
                } else {
                    b3 = Utf8.REPLACEMENT_BYTE;
                }
                break;
            case 2222:
                if (!str.equals("ES")) {
                    b3 = -1;
                } else {
                    b3 = 64;
                }
                break;
            case 2223:
                if (!str.equals("ET")) {
                    b3 = -1;
                } else {
                    b3 = 65;
                }
                break;
            case 2243:
                if (!str.equals("FI")) {
                    b3 = -1;
                } else {
                    b3 = 66;
                }
                break;
            case 2244:
                if (!str.equals("FJ")) {
                    b3 = -1;
                } else {
                    b3 = 67;
                }
                break;
            case 2245:
                if (!str.equals("FK")) {
                    b3 = -1;
                } else {
                    b3 = 68;
                }
                break;
            case 2247:
                if (!str.equals("FM")) {
                    b3 = -1;
                } else {
                    b3 = 69;
                }
                break;
            case 2249:
                if (!str.equals("FO")) {
                    b3 = -1;
                } else {
                    b3 = 70;
                }
                break;
            case 2252:
                if (!str.equals("FR")) {
                    b3 = -1;
                } else {
                    b3 = 71;
                }
                break;
            case 2266:
                if (!str.equals("GA")) {
                    b3 = -1;
                } else {
                    b3 = 72;
                }
                break;
            case 2267:
                if (!str.equals("GB")) {
                    b3 = -1;
                } else {
                    b3 = 73;
                }
                break;
            case 2269:
                if (!str.equals("GD")) {
                    b3 = -1;
                } else {
                    b3 = 74;
                }
                break;
            case 2270:
                if (!str.equals("GE")) {
                    b3 = -1;
                } else {
                    b3 = 75;
                }
                break;
            case 2271:
                if (!str.equals("GF")) {
                    b3 = -1;
                } else {
                    b3 = 76;
                }
                break;
            case 2272:
                if (!str.equals("GG")) {
                    b3 = -1;
                } else {
                    b3 = 77;
                }
                break;
            case 2273:
                if (!str.equals("GH")) {
                    b3 = -1;
                } else {
                    b3 = 78;
                }
                break;
            case 2274:
                if (!str.equals("GI")) {
                    b3 = -1;
                } else {
                    b3 = 79;
                }
                break;
            case 2277:
                if (!str.equals("GL")) {
                    b3 = -1;
                } else {
                    b3 = 80;
                }
                break;
            case 2278:
                if (!str.equals("GM")) {
                    b3 = -1;
                } else {
                    b3 = 81;
                }
                break;
            case 2279:
                if (!str.equals("GN")) {
                    b3 = -1;
                } else {
                    b3 = 82;
                }
                break;
            case 2281:
                if (!str.equals("GP")) {
                    b3 = -1;
                } else {
                    b3 = 83;
                }
                break;
            case 2282:
                if (!str.equals("GQ")) {
                    b3 = -1;
                } else {
                    b3 = 84;
                }
                break;
            case 2283:
                if (!str.equals("GR")) {
                    b3 = -1;
                } else {
                    b3 = 85;
                }
                break;
            case 2285:
                if (!str.equals("GT")) {
                    b3 = -1;
                } else {
                    b3 = 86;
                }
                break;
            case 2286:
                if (!str.equals("GU")) {
                    b3 = -1;
                } else {
                    b3 = 87;
                }
                break;
            case 2288:
                if (!str.equals("GW")) {
                    b3 = -1;
                } else {
                    b3 = 88;
                }
                break;
            case 2290:
                if (!str.equals("GY")) {
                    b3 = -1;
                } else {
                    b3 = 89;
                }
                break;
            case 2307:
                if (!str.equals("HK")) {
                    b3 = -1;
                } else {
                    b3 = 90;
                }
                break;
            case 2314:
                if (!str.equals("HR")) {
                    b3 = -1;
                } else {
                    b3 = 91;
                }
                break;
            case 2316:
                if (!str.equals("HT")) {
                    b3 = -1;
                } else {
                    b3 = 92;
                }
                break;
            case 2317:
                if (!str.equals("HU")) {
                    b3 = -1;
                } else {
                    b3 = 93;
                }
                break;
            case 2331:
                if (!str.equals("ID")) {
                    b3 = -1;
                } else {
                    b3 = 94;
                }
                break;
            case 2332:
                if (!str.equals("IE")) {
                    b3 = -1;
                } else {
                    b3 = 95;
                }
                break;
            case 2339:
                if (!str.equals("IL")) {
                    b3 = -1;
                } else {
                    b3 = 96;
                }
                break;
            case 2340:
                if (!str.equals("IM")) {
                    b3 = -1;
                } else {
                    b3 = 97;
                }
                break;
            case 2341:
                if (!str.equals("IN")) {
                    b3 = -1;
                } else {
                    b3 = 98;
                }
                break;
            case 2342:
                if (!str.equals("IO")) {
                    b3 = -1;
                } else {
                    b3 = 99;
                }
                break;
            case 2344:
                if (!str.equals("IQ")) {
                    b3 = -1;
                } else {
                    b3 = 100;
                }
                break;
            case 2345:
                if (!str.equals("IR")) {
                    b3 = -1;
                } else {
                    b3 = 101;
                }
                break;
            case 2346:
                if (!str.equals(IronSourceConstants.INTERSTITIAL_EVENT_TYPE)) {
                    b3 = -1;
                } else {
                    b3 = 102;
                }
                break;
            case 2347:
                if (!str.equals("IT")) {
                    b3 = -1;
                } else {
                    b3 = 103;
                }
                break;
            case 2363:
                if (!str.equals("JE")) {
                    b3 = -1;
                } else {
                    b3 = 104;
                }
                break;
            case 2371:
                if (!str.equals("JM")) {
                    b3 = -1;
                } else {
                    b3 = 105;
                }
                break;
            case 2373:
                if (!str.equals("JO")) {
                    b3 = -1;
                } else {
                    b3 = 106;
                }
                break;
            case 2374:
                if (!str.equals("JP")) {
                    b3 = -1;
                } else {
                    b3 = 107;
                }
                break;
            case 2394:
                if (!str.equals("KE")) {
                    b3 = -1;
                } else {
                    b3 = 108;
                }
                break;
            case 2396:
                if (!str.equals("KG")) {
                    b3 = -1;
                } else {
                    b3 = 109;
                }
                break;
            case 2397:
                if (!str.equals("KH")) {
                    b3 = -1;
                } else {
                    b3 = 110;
                }
                break;
            case 2398:
                if (!str.equals("KI")) {
                    b3 = -1;
                } else {
                    b3 = 111;
                }
                break;
            case 2402:
                if (!str.equals("KM")) {
                    b3 = -1;
                } else {
                    b3 = 112;
                }
                break;
            case 2403:
                if (!str.equals("KN")) {
                    b3 = -1;
                } else {
                    b3 = 113;
                }
                break;
            case 2407:
                if (!str.equals("KR")) {
                    b3 = -1;
                } else {
                    b3 = 114;
                }
                break;
            case 2412:
                if (!str.equals("KW")) {
                    b3 = -1;
                } else {
                    b3 = 115;
                }
                break;
            case 2414:
                if (!str.equals("KY")) {
                    b3 = -1;
                } else {
                    b3 = 116;
                }
                break;
            case 2415:
                if (!str.equals("KZ")) {
                    b3 = -1;
                } else {
                    b3 = 117;
                }
                break;
            case 2421:
                if (!str.equals("LA")) {
                    b3 = -1;
                } else {
                    b3 = 118;
                }
                break;
            case 2422:
                if (!str.equals("LB")) {
                    b3 = -1;
                } else {
                    b3 = 119;
                }
                break;
            case 2423:
                if (!str.equals("LC")) {
                    b3 = -1;
                } else {
                    b3 = 120;
                }
                break;
            case 2429:
                if (!str.equals("LI")) {
                    b3 = -1;
                } else {
                    b3 = 121;
                }
                break;
            case 2431:
                if (!str.equals("LK")) {
                    b3 = -1;
                } else {
                    b3 = 122;
                }
                break;
            case 2438:
                if (!str.equals("LR")) {
                    b3 = -1;
                } else {
                    b3 = 123;
                }
                break;
            case 2439:
                if (!str.equals("LS")) {
                    b3 = -1;
                } else {
                    b3 = 124;
                }
                break;
            case 2440:
                if (!str.equals("LT")) {
                    b3 = -1;
                } else {
                    b3 = 125;
                }
                break;
            case 2441:
                if (!str.equals("LU")) {
                    b3 = -1;
                } else {
                    b3 = 126;
                }
                break;
            case 2442:
                if (!str.equals("LV")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DEL;
                }
                break;
            case 2445:
                if (!str.equals("LY")) {
                    b3 = -1;
                } else {
                    b3 = 128;
                }
                break;
            case 2452:
                if (!str.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_MA)) {
                    b3 = -1;
                } else {
                    b3 = 129;
                }
                break;
            case 2454:
                if (!str.equals("MC")) {
                    b3 = -1;
                } else {
                    b3 = 130;
                }
                break;
            case 2455:
                if (!str.equals("MD")) {
                    b3 = -1;
                } else {
                    b3 = 131;
                }
                break;
            case 2456:
                if (!str.equals("ME")) {
                    b3 = -1;
                } else {
                    b3 = 132;
                }
                break;
            case 2457:
                if (!str.equals("MF")) {
                    b3 = -1;
                } else {
                    b3 = 133;
                }
                break;
            case 2458:
                if (!str.equals("MG")) {
                    b3 = -1;
                } else {
                    b3 = 134;
                }
                break;
            case 2459:
                if (!str.equals("MH")) {
                    b3 = -1;
                } else {
                    b3 = 135;
                }
                break;
            case 2462:
                if (!str.equals("MK")) {
                    b3 = -1;
                } else {
                    b3 = 136;
                }
                break;
            case 2463:
                if (!str.equals("ML")) {
                    b3 = -1;
                } else {
                    b3 = 137;
                }
                break;
            case 2464:
                if (!str.equals("MM")) {
                    b3 = -1;
                } else {
                    b3 = 138;
                }
                break;
            case 2465:
                if (!str.equals("MN")) {
                    b3 = -1;
                } else {
                    b3 = 139;
                }
                break;
            case 2466:
                if (!str.equals("MO")) {
                    b3 = -1;
                } else {
                    b3 = 140;
                }
                break;
            case 2467:
                if (!str.equals("MP")) {
                    b3 = -1;
                } else {
                    b3 = 141;
                }
                break;
            case 2468:
                if (!str.equals("MQ")) {
                    b3 = -1;
                } else {
                    b3 = 142;
                }
                break;
            case 2469:
                if (!str.equals("MR")) {
                    b3 = -1;
                } else {
                    b3 = 143;
                }
                break;
            case 2470:
                if (!str.equals("MS")) {
                    b3 = -1;
                } else {
                    b3 = 144;
                }
                break;
            case 2471:
                if (!str.equals("MT")) {
                    b3 = -1;
                } else {
                    b3 = 145;
                }
                break;
            case 2472:
                if (!str.equals("MU")) {
                    b3 = -1;
                } else {
                    b3 = 146;
                }
                break;
            case 2473:
                if (!str.equals("MV")) {
                    b3 = -1;
                } else {
                    b3 = 147;
                }
                break;
            case 2474:
                if (!str.equals("MW")) {
                    b3 = -1;
                } else {
                    b3 = 148;
                }
                break;
            case 2475:
                if (!str.equals("MX")) {
                    b3 = -1;
                } else {
                    b3 = 149;
                }
                break;
            case 2476:
                if (!str.equals("MY")) {
                    b3 = -1;
                } else {
                    b3 = 150;
                }
                break;
            case 2477:
                if (!str.equals("MZ")) {
                    b3 = -1;
                } else {
                    b3 = 151;
                }
                break;
            case 2483:
                if (!str.equals("NA")) {
                    b3 = -1;
                } else {
                    b3 = 152;
                }
                break;
            case 2485:
                if (!str.equals("NC")) {
                    b3 = -1;
                } else {
                    b3 = 153;
                }
                break;
            case 2487:
                if (!str.equals("NE")) {
                    b3 = -1;
                } else {
                    b3 = 154;
                }
                break;
            case 2488:
                if (!str.equals("NF")) {
                    b3 = -1;
                } else {
                    b3 = 155;
                }
                break;
            case 2489:
                if (!str.equals("NG")) {
                    b3 = -1;
                } else {
                    b3 = 156;
                }
                break;
            case 2491:
                if (!str.equals("NI")) {
                    b3 = -1;
                } else {
                    b3 = 157;
                }
                break;
            case 2494:
                if (!str.equals("NL")) {
                    b3 = -1;
                } else {
                    b3 = 158;
                }
                break;
            case 2497:
                if (!str.equals("NO")) {
                    b3 = -1;
                } else {
                    b3 = 159;
                }
                break;
            case 2498:
                if (!str.equals("NP")) {
                    b3 = -1;
                } else {
                    b3 = 160;
                }
                break;
            case 2500:
                if (!str.equals("NR")) {
                    b3 = -1;
                } else {
                    b3 = 161;
                }
                break;
            case 2503:
                if (!str.equals("NU")) {
                    b3 = -1;
                } else {
                    b3 = 162;
                }
                break;
            case 2508:
                if (!str.equals("NZ")) {
                    b3 = -1;
                } else {
                    b3 = 163;
                }
                break;
            case 2526:
                if (!str.equals("OM")) {
                    b3 = -1;
                } else {
                    b3 = 164;
                }
                break;
            case 2545:
                if (!str.equals("PA")) {
                    b3 = -1;
                } else {
                    b3 = 165;
                }
                break;
            case 2549:
                if (!str.equals("PE")) {
                    b3 = -1;
                } else {
                    b3 = 166;
                }
                break;
            case 2550:
                if (!str.equals("PF")) {
                    b3 = -1;
                } else {
                    b3 = 167;
                }
                break;
            case 2551:
                if (!str.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_PG)) {
                    b3 = -1;
                } else {
                    b3 = 168;
                }
                break;
            case 2552:
                if (!str.equals("PH")) {
                    b3 = -1;
                } else {
                    b3 = 169;
                }
                break;
            case 2555:
                if (!str.equals("PK")) {
                    b3 = -1;
                } else {
                    b3 = 170;
                }
                break;
            case 2556:
                if (!str.equals("PL")) {
                    b3 = -1;
                } else {
                    b3 = 171;
                }
                break;
            case 2557:
                if (!str.equals("PM")) {
                    b3 = -1;
                } else {
                    b3 = 172;
                }
                break;
            case 2562:
                if (!str.equals("PR")) {
                    b3 = -1;
                } else {
                    b3 = 173;
                }
                break;
            case 2563:
                if (!str.equals("PS")) {
                    b3 = -1;
                } else {
                    b3 = 174;
                }
                break;
            case 2564:
                if (!str.equals("PT")) {
                    b3 = -1;
                } else {
                    b3 = 175;
                }
                break;
            case 2567:
                if (!str.equals("PW")) {
                    b3 = -1;
                } else {
                    b3 = 176;
                }
                break;
            case 2569:
                if (!str.equals("PY")) {
                    b3 = -1;
                } else {
                    b3 = 177;
                }
                break;
            case 2576:
                if (!str.equals("QA")) {
                    b3 = -1;
                } else {
                    b3 = 178;
                }
                break;
            case 2611:
                if (!str.equals("RE")) {
                    b3 = -1;
                } else {
                    b3 = 179;
                }
                break;
            case 2621:
                if (!str.equals("RO")) {
                    b3 = -1;
                } else {
                    b3 = 180;
                }
                break;
            case 2625:
                if (!str.equals("RS")) {
                    b3 = -1;
                } else {
                    b3 = 181;
                }
                break;
            case 2627:
                if (!str.equals("RU")) {
                    b3 = -1;
                } else {
                    b3 = 182;
                }
                break;
            case 2629:
                if (!str.equals("RW")) {
                    b3 = -1;
                } else {
                    b3 = 183;
                }
                break;
            case 2638:
                if (!str.equals("SA")) {
                    b3 = -1;
                } else {
                    b3 = 184;
                }
                break;
            case 2639:
                if (!str.equals("SB")) {
                    b3 = -1;
                } else {
                    b3 = 185;
                }
                break;
            case 2640:
                if (!str.equals("SC")) {
                    b3 = -1;
                } else {
                    b3 = 186;
                }
                break;
            case 2641:
                if (!str.equals("SD")) {
                    b3 = -1;
                } else {
                    b3 = 187;
                }
                break;
            case 2642:
                if (!str.equals("SE")) {
                    b3 = -1;
                } else {
                    b3 = 188;
                }
                break;
            case 2644:
                if (!str.equals("SG")) {
                    b3 = -1;
                } else {
                    b3 = 189;
                }
                break;
            case 2645:
                if (!str.equals("SH")) {
                    b3 = -1;
                } else {
                    b3 = 190;
                }
                break;
            case 2646:
                if (!str.equals("SI")) {
                    b3 = -1;
                } else {
                    b3 = 191;
                }
                break;
            case 2647:
                if (!str.equals("SJ")) {
                    b3 = -1;
                } else {
                    b3 = 192;
                }
                break;
            case 2648:
                if (!str.equals("SK")) {
                    b3 = -1;
                } else {
                    b3 = 193;
                }
                break;
            case 2649:
                if (!str.equals("SL")) {
                    b3 = -1;
                } else {
                    b3 = 194;
                }
                break;
            case 2650:
                if (!str.equals("SM")) {
                    b3 = -1;
                } else {
                    b3 = 195;
                }
                break;
            case 2651:
                if (!str.equals("SN")) {
                    b3 = -1;
                } else {
                    b3 = 196;
                }
                break;
            case 2652:
                if (!str.equals("SO")) {
                    b3 = -1;
                } else {
                    b3 = 197;
                }
                break;
            case 2655:
                if (!str.equals("SR")) {
                    b3 = -1;
                } else {
                    b3 = 198;
                }
                break;
            case 2656:
                if (!str.equals("SS")) {
                    b3 = -1;
                } else {
                    b3 = 199;
                }
                break;
            case 2657:
                if (!str.equals("ST")) {
                    b3 = -1;
                } else {
                    b3 = 200;
                }
                break;
            case 2659:
                if (!str.equals("SV")) {
                    b3 = -1;
                } else {
                    b3 = 201;
                }
                break;
            case 2661:
                if (!str.equals("SX")) {
                    b3 = -1;
                } else {
                    b3 = 202;
                }
                break;
            case 2662:
                if (!str.equals("SY")) {
                    b3 = -1;
                } else {
                    b3 = 203;
                }
                break;
            case 2663:
                if (!str.equals("SZ")) {
                    b3 = -1;
                } else {
                    b3 = 204;
                }
                break;
            case 2671:
                if (!str.equals("TC")) {
                    b3 = -1;
                } else {
                    b3 = 205;
                }
                break;
            case 2672:
                if (!str.equals("TD")) {
                    b3 = -1;
                } else {
                    b3 = 206;
                }
                break;
            case 2675:
                if (!str.equals("TG")) {
                    b3 = -1;
                } else {
                    b3 = 207;
                }
                break;
            case 2676:
                if (!str.equals("TH")) {
                    b3 = -1;
                } else {
                    b3 = 208;
                }
                break;
            case 2678:
                if (!str.equals("TJ")) {
                    b3 = -1;
                } else {
                    b3 = 209;
                }
                break;
            case 2680:
                if (!str.equals("TL")) {
                    b3 = -1;
                } else {
                    b3 = 210;
                }
                break;
            case 2681:
                if (!str.equals("TM")) {
                    b3 = -1;
                } else {
                    b3 = 211;
                }
                break;
            case 2682:
                if (!str.equals("TN")) {
                    b3 = -1;
                } else {
                    b3 = 212;
                }
                break;
            case 2683:
                if (!str.equals("TO")) {
                    b3 = -1;
                } else {
                    b3 = 213;
                }
                break;
            case 2686:
                if (!str.equals("TR")) {
                    b3 = -1;
                } else {
                    b3 = 214;
                }
                break;
            case 2688:
                if (!str.equals("TT")) {
                    b3 = -1;
                } else {
                    b3 = 215;
                }
                break;
            case 2690:
                if (!str.equals("TV")) {
                    b3 = -1;
                } else {
                    b3 = 216;
                }
                break;
            case 2691:
                if (!str.equals("TW")) {
                    b3 = -1;
                } else {
                    b3 = 217;
                }
                break;
            case 2694:
                if (!str.equals("TZ")) {
                    b3 = -1;
                } else {
                    b3 = 218;
                }
                break;
            case 2700:
                if (!str.equals("UA")) {
                    b3 = -1;
                } else {
                    b3 = 219;
                }
                break;
            case 2706:
                if (!str.equals("UG")) {
                    b3 = -1;
                } else {
                    b3 = 220;
                }
                break;
            case 2718:
                if (!str.equals("US")) {
                    b3 = -1;
                } else {
                    b3 = 221;
                }
                break;
            case 2724:
                if (!str.equals("UY")) {
                    b3 = -1;
                } else {
                    b3 = 222;
                }
                break;
            case 2725:
                if (!str.equals("UZ")) {
                    b3 = -1;
                } else {
                    b3 = 223;
                }
                break;
            case 2731:
                if (!str.equals("VA")) {
                    b3 = -1;
                } else {
                    b3 = 224;
                }
                break;
            case 2733:
                if (!str.equals("VC")) {
                    b3 = -1;
                } else {
                    b3 = 225;
                }
                break;
            case 2735:
                if (!str.equals("VE")) {
                    b3 = -1;
                } else {
                    b3 = 226;
                }
                break;
            case 2737:
                if (!str.equals("VG")) {
                    b3 = -1;
                } else {
                    b3 = 227;
                }
                break;
            case 2739:
                if (!str.equals("VI")) {
                    b3 = -1;
                } else {
                    b3 = 228;
                }
                break;
            case 2744:
                if (!str.equals("VN")) {
                    b3 = -1;
                } else {
                    b3 = 229;
                }
                break;
            case 2751:
                if (!str.equals("VU")) {
                    b3 = -1;
                } else {
                    b3 = 230;
                }
                break;
            case 2767:
                if (!str.equals("WF")) {
                    b3 = -1;
                } else {
                    b3 = 231;
                }
                break;
            case 2780:
                if (!str.equals("WS")) {
                    b3 = -1;
                } else {
                    b3 = 232;
                }
                break;
            case 2803:
                if (!str.equals("XK")) {
                    b3 = -1;
                } else {
                    b3 = 233;
                }
                break;
            case 2828:
                if (!str.equals("YE")) {
                    b3 = -1;
                } else {
                    b3 = 234;
                }
                break;
            case 2843:
                if (!str.equals("YT")) {
                    b3 = -1;
                } else {
                    b3 = 235;
                }
                break;
            case 2855:
                if (!str.equals("ZA")) {
                    b3 = -1;
                } else {
                    b3 = 236;
                }
                break;
            case 2867:
                if (!str.equals("ZM")) {
                    b3 = -1;
                } else {
                    b3 = 237;
                }
                break;
            case 2877:
                if (!str.equals("ZW")) {
                    b3 = -1;
                } else {
                    b3 = 238;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 4:
            case 17:
            case 29:
            case 50:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 113:
            case 116:
            case InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS /* 202 */:
            case 225:
                return new int[]{1, 2, 0, 0, 2, 2};
            case 1:
                return new int[]{1, 4, 2, 3, 4, 1};
            case 2:
            case 204:
                return new int[]{4, 4, 3, 4, 2, 2};
            case 3:
            case 41:
                return new int[]{2, 4, 3, 4, 2, 2};
            case 5:
                return new int[]{1, 1, 1, 2, 2, 2};
            case 6:
            case 165:
                return new int[]{2, 3, 2, 3, 2, 2};
            case 7:
                return new int[]{3, 4, 4, 3, 2, 2};
            case 8:
            case 63:
            case 162:
            case 186:
            case 190:
                return new int[]{4, 2, 2, 2, 2, 2};
            case 9:
                return new int[]{2, 2, 2, 2, 1, 2};
            case 10:
                return new int[]{2, 2, 3, 3, 2, 2};
            case 11:
            case 61:
            case 93:
            case 102:
            case 127:
            case 145:
            case 188:
                return new int[]{0, 0, 0, 0, 0, 2};
            case 12:
                return new int[]{0, 3, 1, 1, 3, 0};
            case 13:
                return new int[]{2, 2, 3, 4, 2, 2};
            case 14:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case 121:
            case 144:
            case 172:
            case 195:
            case 224:
                return new int[]{0, 2, 2, 2, 2, 2};
            case 15:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case 128:
            case 194:
                return new int[]{4, 2, 3, 3, 2, 2};
            case 16:
            case 106:
            case 214:
                return new int[]{1, 1, 1, 1, 2, 2};
            case 18:
                return new int[]{2, 1, 3, 2, 4, 2};
            case 19:
                return new int[]{0, 0, 1, 0, 1, 2};
            case 20:
            case 187:
            case InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED /* 203 */:
            case InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD /* 206 */:
                return new int[]{4, 3, 4, 4, 2, 2};
            case 21:
            case 175:
            case 191:
                return new int[]{0, 0, 0, 0, 1, 2};
            case 22:
                return new int[]{1, 3, 1, 3, 4, 2};
            case 23:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 92:
            case 154:
            case 226:
            case 234:
                return new int[]{4, 4, 4, 4, 2, 2};
            case 24:
                return new int[]{4, 4, 2, 3, 2, 2};
            case 25:
            case 141:
            case 177:
                return new int[]{1, 2, 2, 2, 2, 2};
            case 26:
                return new int[]{0, 2, 0, 0, 2, 2};
            case 27:
                return new int[]{3, 2, 0, 0, 2, 2};
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return new int[]{1, 2, 4, 4, 2, 2};
            case 30:
                return new int[]{1, 1, 1, 1, 2, 4};
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return new int[]{3, 2, 1, 1, 2, 2};
            case 32:
                return new int[]{3, 1, 2, 2, 3, 2};
            case 33:
                return new int[]{3, 2, 1, 0, 2, 2};
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return new int[]{1, 2, 3, 3, 2, 2};
            case C24020c9.f164483J /* 35 */:
            case 42:
                return new int[]{2, 2, 2, 1, 2, 2};
            case 36:
            case 219:
                return new int[]{0, 2, 1, 2, 3, 3};
            case 37:
            case 137:
                return new int[]{3, 3, 2, 2, 2, 2};
            case C24020c9.f164484K /* 38 */:
                return new int[]{4, 2, 4, 2, 2, 2};
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                return new int[]{3, 4, 3, 3, 2, 2};
            case 40:
                return new int[]{0, 1, 0, 0, 0, 2};
            case 43:
            case 208:
                return new int[]{0, 1, 2, 2, 2, 2};
            case 44:
            case 143:
                return new int[]{4, 3, 3, 4, 2, 2};
            case 45:
                return new int[]{2, 0, 1, 1, 3, 1};
            case 46:
                return new int[]{2, 3, 3, 2, 2, 2};
            case 47:
            case 157:
                return new int[]{2, 4, 4, 4, 2, 2};
            case 48:
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
            case 161:
            case 210:
                return new int[]{4, 2, 4, 4, 2, 2};
            case 49:
                return new int[]{2, 3, 0, 1, 2, 2};
            case IronSourceConstants.SET_USER_ID /* 52 */:
                return new int[]{1, 0, 1, 0, 0, 2};
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                return new int[]{0, 0, 2, 0, 1, 2};
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                return new int[]{0, 1, 4, 2, 2, 1};
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                return new int[]{0, 0, 2, 0, 0, 2};
            case 58:
            case 123:
                return new int[]{3, 4, 4, 4, 2, 2};
            case 59:
            case 209:
                return new int[]{3, 3, 4, 4, 2, 2};
            case C13864o6.f102389f /* 60 */:
                return new int[]{1, 3, 2, 1, 2, 2};
            case 64:
                return new int[]{0, 0, 0, 0, 1, 0};
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                return new int[]{4, 3, 4, 4, 4, 2};
            case 66:
                return new int[]{0, 0, 0, 1, 0, 2};
            case 67:
                return new int[]{3, 2, 2, 3, 2, 2};
            case 68:
            case 155:
            case PsExtractor.AUDIO_STREAM /* 192 */:
                return new int[]{3, 2, 2, 2, 2, 2};
            case 69:
                return new int[]{4, 2, 4, 0, 2, 2};
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                return new int[]{0, 2, 2, 0, 2, 2};
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                return new int[]{1, 1, 1, 1, 0, 2};
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                return new int[]{3, 4, 0, 0, 2, 2};
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                return new int[]{1, 1, 3, 2, 2, 2};
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                return new int[]{2, 2, 0, 0, 2, 2};
            case 75:
                return new int[]{1, 1, 0, 2, 2, 2};
            case 76:
                return new int[]{3, 2, 3, 3, 2, 2};
            case 77:
                return new int[]{0, 2, 1, 1, 2, 2};
            case 78:
                return new int[]{3, 3, 3, 2, 2, 2};
            case 79:
            case 97:
            case 104:
                return new int[]{0, 2, 0, 1, 2, 2};
            case 80:
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                return new int[]{1, 2, 2, 0, 2, 2};
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case 199:
                return new int[]{4, 3, 2, 4, 2, 2};
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                return new int[]{3, 4, 4, 2, 2, 2};
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                return new int[]{2, 1, 1, 3, 2, 2};
            case 85:
                return new int[]{1, 0, 0, 0, 1, 2};
            case 86:
                return new int[]{2, 1, 2, 1, 2, 2};
            case 87:
                return new int[]{2, 2, 4, 3, 3, 2};
            case 88:
                return new int[]{4, 4, 1, 2, 2, 2};
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                return new int[]{3, 1, 1, 3, 2, 2};
            case 90:
                return new int[]{0, 1, 0, 1, 1, 0};
            case 91:
            case BuildConfig.API_LEVEL /* 115 */:
                return new int[]{1, 0, 0, 0, 0, 2};
            case 94:
                return new int[]{3, 1, 3, 3, 2, 4};
            case 95:
                return new int[]{1, 1, 1, 1, 1, 2};
            case 96:
                return new int[]{1, 2, 2, 3, 4, 2};
            case 98:
                return new int[]{1, 1, 3, 2, 2, 3};
            case 99:
                return new int[]{3, 2, 2, 0, 2, 2};
            case 100:
                return new int[]{3, 2, 3, 2, 2, 2};
            case 101:
                return new int[]{4, 2, 3, 3, 4, 3};
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                return new int[]{0, 1, 1, 2, 1, 2};
            case 105:
                return new int[]{2, 4, 3, 1, 2, 2};
            case 107:
                return new int[]{0, 3, 2, 3, 4, 2};
            case 108:
                return new int[]{3, 2, 1, 1, 1, 2};
            case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                return new int[]{2, 1, 1, 2, 2, 2};
            case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                return new int[]{1, 0, 4, 2, 2, 2};
            case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
            case 230:
                return new int[]{4, 3, 3, 2, 2, 2};
            case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                return new int[]{0, 2, 2, 4, 4, 4};
            case 117:
                return new int[]{2, 1, 2, 2, 3, 2};
            case 118:
                return new int[]{1, 2, 1, 3, 2, 2};
            case 119:
                return new int[]{3, 1, 1, 2, 2, 2};
            case 120:
                return new int[]{2, 2, 1, 1, 2, 2};
            case 122:
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                return new int[]{3, 2, 3, 3, 4, 2};
            case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
            case 168:
                return new int[]{4, 3, 3, 3, 2, 2};
            case 125:
                return new int[]{0, 1, 0, 1, 0, 2};
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                return new int[]{4, 0, 3, 2, 1, 3};
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                return new int[]{3, 3, 1, 1, 2, 2};
            case 131:
                return new int[]{1, 0, 0, 0, 2, 2};
            case 132:
                return new int[]{2, 0, 0, 1, 3, 2};
            case 133:
                return new int[]{1, 2, 2, 3, 2, 2};
            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
            case 211:
            case 216:
            case 231:
                return new int[]{4, 2, 2, 4, 2, 2};
            case 136:
                return new int[]{1, 0, 0, 1, 3, 2};
            case 139:
                return new int[]{2, 0, 2, 2, 2, 2};
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                return new int[]{0, 2, 4, 4, 3, 1};
            case 142:
                return new int[]{2, 1, 2, 3, 2, 2};
            case 146:
                return new int[]{3, 1, 0, 2, 2, 2};
            case 147:
                return new int[]{3, 2, 1, 3, 4, 2};
            case 148:
                return new int[]{3, 2, 2, 1, 2, 2};
            case 149:
                return new int[]{2, 4, 4, 4, 3, 2};
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                return new int[]{1, 0, 4, 1, 1, 0};
            case 151:
            case 232:
                return new int[]{3, 1, 2, 2, 2, 2};
            case 152:
                return new int[]{3, 4, 3, 2, 2, 2};
            case 153:
            case 235:
                return new int[]{2, 3, 3, 4, 2, 2};
            case 156:
                return new int[]{3, 4, 2, 1, 2, 2};
            case 158:
                return new int[]{2, 1, 4, 3, 0, 4};
            case 159:
                return new int[]{0, 0, 3, 0, 0, 2};
            case 160:
                return new int[]{2, 2, 4, 3, 2, 2};
            case 163:
                return new int[]{0, 0, 1, 2, 4, 2};
            case 164:
                return new int[]{2, 3, 1, 2, 4, 2};
            case 166:
                return new int[]{1, 2, 4, 4, 3, 2};
            case 167:
                return new int[]{2, 2, 3, 1, 2, 2};
            case 169:
                return new int[]{2, 1, 2, 3, 2, 1};
            case 170:
                return new int[]{3, 3, 3, 3, 2, 2};
            case 171:
                return new int[]{1, 0, 2, 2, 4, 4};
            case 173:
                return new int[]{2, 0, 2, 1, 2, 0};
            case 174:
                return new int[]{3, 4, 1, 3, 2, 2};
            case 176:
                return new int[]{2, 2, 4, 1, 2, 2};
            case 178:
                return new int[]{1, 4, 4, 4, 4, 2};
            case 179:
                return new int[]{0, 3, 2, 3, 1, 2};
            case 180:
                return new int[]{0, 0, 1, 1, 3, 2};
            case 181:
                return new int[]{1, 0, 0, 1, 2, 2};
            case 182:
                return new int[]{1, 0, 0, 1, 3, 3};
            case 183:
                return new int[]{3, 3, 2, 0, 2, 2};
            case 184:
                return new int[]{3, 1, 1, 2, 2, 0};
            case 185:
            case 238:
                return new int[]{4, 2, 4, 3, 2, 2};
            case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                return new int[]{2, 3, 3, 3, 1, 1};
            case 193:
                return new int[]{0, 1, 1, 1, 2, 2};
            case 196:
                return new int[]{4, 4, 3, 2, 2, 2};
            case 197:
                return new int[]{2, 2, 3, 4, 4, 2};
            case 198:
                return new int[]{2, 4, 4, 1, 2, 2};
            case 200:
                return new int[]{2, 2, 1, 2, 2, 2};
            case InterfaceC13347c3.c.b.INSTANCE_LOAD /* 201 */:
                return new int[]{2, 3, 2, 1, 2, 2};
            case InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS /* 205 */:
                return new int[]{3, 2, 1, 2, 2, 2};
            case 207:
                return new int[]{3, 4, 1, 0, 2, 2};
            case 212:
                return new int[]{3, 1, 1, 1, 2, 2};
            case 213:
                return new int[]{3, 2, 4, 3, 2, 2};
            case 215:
                return new int[]{2, 4, 1, 0, 2, 2};
            case 217:
                return new int[]{0, 0, 0, 0, 0, 0};
            case 218:
                return new int[]{3, 4, 2, 1, 3, 2};
            case 220:
                return new int[]{3, 3, 2, 3, 4, 2};
            case 221:
                return new int[]{2, 2, 4, 1, 3, 1};
            case 222:
                return new int[]{2, 1, 1, 2, 1, 2};
            case 223:
                return new int[]{1, 2, 3, 4, 3, 2};
            case 227:
                return new int[]{2, 2, 1, 1, 2, 4};
            case 228:
                return new int[]{0, 2, 1, 2, 2, 2};
            case 229:
                return new int[]{0, 0, 1, 2, 2, 2};
            case 233:
                return new int[]{1, 2, 1, 1, 2, 2};
            case 236:
                return new int[]{2, 4, 2, 1, 1, 2};
            case 237:
                return new int[]{4, 4, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    /* JADX INFO: renamed from: l */
    private long m36762l(int i3) {
        Long l2 = (Long) this.f43452a.get(Integer.valueOf(i3));
        if (l2 == null) {
            l2 = (Long) this.f43452a.get(0);
        }
        if (l2 == null) {
            l2 = 1000000L;
        }
        return l2.longValue();
    }

    /* JADX INFO: renamed from: m */
    public static synchronized DefaultBandwidthMeter m36763m(Context context) {
        try {
            if (f43451v == null) {
                f43451v = new Builder(context).m36768a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f43451v;
    }

    /* JADX INFO: renamed from: n */
    private static boolean m36764n(DataSpec dataSpec, boolean z2) {
        return z2 && !dataSpec.m33126d(8);
    }

    /* JADX INFO: renamed from: o */
    private void m36765o(int i3, long j3, long j4) {
        if (i3 == 0 && j3 == 0 && j4 == this.f43463l) {
            return;
        }
        this.f43463l = j4;
        this.f43453b.m36667c(i3, j3, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public synchronized void m36766p(int i3) {
        int i4 = this.f43464m;
        if (i4 == 0 || this.f43455d) {
            if (this.f43465n) {
                i3 = this.f43466o;
            }
            if (i4 == i3) {
                return;
            }
            this.f43464m = i3;
            if (i3 != 1 && i3 != 0 && i3 != 8) {
                this.f43462k = m36762l(i3);
                long jElapsedRealtime = this.f43454c.elapsedRealtime();
                m36765o(this.f43457f > 0 ? (int) (jElapsedRealtime - this.f43458g) : 0, this.f43459h, this.f43462k);
                this.f43458g = jElapsedRealtime;
                this.f43459h = 0L;
                this.f43461j = 0L;
                this.f43460i = 0L;
                this.f43456e.m36811i();
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: a */
    public /* synthetic */ long mo35671a() {
        return AbstractC3025a.m36815a(this);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: b */
    public void mo35672b(BandwidthMeter.EventListener eventListener) {
        this.f43453b.m36668e(eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: c */
    public void mo35673c(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.m32644e(handler);
        Assertions.m32644e(eventListener);
        this.f43453b.m36666b(handler, eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: d */
    public TransferListener mo35674d() {
        return this;
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: e */
    public synchronized void mo33191e(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        try {
            if (m36764n(dataSpec, z2)) {
                if (this.f43457f == 0) {
                    this.f43458g = this.f43454c.elapsedRealtime();
                }
                this.f43457f++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: f */
    public synchronized void mo33192f(DataSource dataSource, DataSpec dataSpec, boolean z2, int i3) {
        if (m36764n(dataSpec, z2)) {
            this.f43459h += (long) i3;
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: g */
    public synchronized void mo33193g(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        try {
            if (m36764n(dataSpec, z2)) {
                Assertions.m32646g(this.f43457f > 0);
                long jElapsedRealtime = this.f43454c.elapsedRealtime();
                int i3 = (int) (jElapsedRealtime - this.f43458g);
                this.f43460i += (long) i3;
                long j3 = this.f43461j;
                long j4 = this.f43459h;
                this.f43461j = j3 + j4;
                if (i3 > 0) {
                    this.f43456e.m36809c((int) Math.sqrt(j4), (j4 * 8000.0f) / i3);
                    if (this.f43460i >= 2000 || this.f43461j >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                        this.f43462k = (long) this.f43456e.m36810f(0.5f);
                    }
                    m36765o(i3, this.f43459h, this.f43462k);
                    this.f43458g = jElapsedRealtime;
                    this.f43459h = 0L;
                }
                this.f43457f--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        return this.f43462k;
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: h */
    public void mo33194h(DataSource dataSource, DataSpec dataSpec, boolean z2) {
    }
}
