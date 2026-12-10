package androidx.compose.p005ui.input.key;

import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.p420ws.WebSocketProtocol;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/input/key/Key;", "", "", "keyCode", C13832nb.f102296q, "(J)J", "", "r", "(J)Ljava/lang/String;", "", CampaignEx.JSON_KEY_AD_Q, "(J)I", "other", "", "o", "(JLjava/lang/Object;)Z", "a", "J", "getKeyCode", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class Key {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long keyCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f27580c = Key_androidKt.m19217a(0);

    /* JADX INFO: renamed from: d */
    private static final long f27586d = Key_androidKt.m19217a(1);

    /* JADX INFO: renamed from: e */
    private static final long f27592e = Key_androidKt.m19217a(2);

    /* JADX INFO: renamed from: f */
    private static final long f27598f = Key_androidKt.m19217a(3);

    /* JADX INFO: renamed from: g */
    private static final long f27604g = Key_androidKt.m19217a(4);

    /* JADX INFO: renamed from: h */
    private static final long f27610h = Key_androidKt.m19217a(259);

    /* JADX INFO: renamed from: i */
    private static final long f27616i = Key_androidKt.m19217a(260);

    /* JADX INFO: renamed from: j */
    private static final long f27622j = Key_androidKt.m19217a(261);

    /* JADX INFO: renamed from: k */
    private static final long f27628k = Key_androidKt.m19217a(262);

    /* JADX INFO: renamed from: l */
    private static final long f27634l = Key_androidKt.m19217a(263);

    /* JADX INFO: renamed from: m */
    private static final long f27640m = Key_androidKt.m19217a(280);

    /* JADX INFO: renamed from: n */
    private static final long f27646n = Key_androidKt.m19217a(281);

    /* JADX INFO: renamed from: o */
    private static final long f27652o = Key_androidKt.m19217a(282);

    /* JADX INFO: renamed from: p */
    private static final long f27658p = Key_androidKt.m19217a(283);

    /* JADX INFO: renamed from: q */
    private static final long f27664q = Key_androidKt.m19217a(5);

    /* JADX INFO: renamed from: r */
    private static final long f27670r = Key_androidKt.m19217a(6);

    /* JADX INFO: renamed from: s */
    private static final long f27676s = Key_androidKt.m19217a(19);

    /* JADX INFO: renamed from: t */
    private static final long f27682t = Key_androidKt.m19217a(20);

    /* JADX INFO: renamed from: u */
    private static final long f27688u = Key_androidKt.m19217a(21);

    /* JADX INFO: renamed from: v */
    private static final long f27694v = Key_androidKt.m19217a(22);

    /* JADX INFO: renamed from: w */
    private static final long f27700w = Key_androidKt.m19217a(23);

    /* JADX INFO: renamed from: x */
    private static final long f27706x = Key_androidKt.m19217a(268);

    /* JADX INFO: renamed from: y */
    private static final long f27712y = Key_androidKt.m19217a(269);

    /* JADX INFO: renamed from: z */
    private static final long f27718z = Key_androidKt.m19217a(270);

    /* JADX INFO: renamed from: A */
    private static final long f27436A = Key_androidKt.m19217a(271);

    /* JADX INFO: renamed from: B */
    private static final long f27442B = Key_androidKt.m19217a(24);

    /* JADX INFO: renamed from: C */
    private static final long f27448C = Key_androidKt.m19217a(25);

    /* JADX INFO: renamed from: D */
    private static final long f27454D = Key_androidKt.m19217a(26);

    /* JADX INFO: renamed from: E */
    private static final long f27459E = Key_androidKt.m19217a(27);

    /* JADX INFO: renamed from: F */
    private static final long f27464F = Key_androidKt.m19217a(28);

    /* JADX INFO: renamed from: G */
    private static final long f27469G = Key_androidKt.m19217a(7);

    /* JADX INFO: renamed from: H */
    private static final long f27474H = Key_androidKt.m19217a(8);

    /* JADX INFO: renamed from: I */
    private static final long f27479I = Key_androidKt.m19217a(9);

    /* JADX INFO: renamed from: J */
    private static final long f27484J = Key_androidKt.m19217a(10);

    /* JADX INFO: renamed from: K */
    private static final long f27489K = Key_androidKt.m19217a(11);

    /* JADX INFO: renamed from: L */
    private static final long f27494L = Key_androidKt.m19217a(12);

    /* JADX INFO: renamed from: M */
    private static final long f27499M = Key_androidKt.m19217a(13);

    /* JADX INFO: renamed from: N */
    private static final long f27504N = Key_androidKt.m19217a(14);

    /* JADX INFO: renamed from: O */
    private static final long f27509O = Key_androidKt.m19217a(15);

    /* JADX INFO: renamed from: P */
    private static final long f27514P = Key_androidKt.m19217a(16);

    /* JADX INFO: renamed from: Q */
    private static final long f27519Q = Key_androidKt.m19217a(81);

    /* JADX INFO: renamed from: R */
    private static final long f27524R = Key_androidKt.m19217a(69);

    /* JADX INFO: renamed from: S */
    private static final long f27529S = Key_androidKt.m19217a(17);

    /* JADX INFO: renamed from: T */
    private static final long f27534T = Key_androidKt.m19217a(70);

    /* JADX INFO: renamed from: U */
    private static final long f27539U = Key_androidKt.m19217a(18);

    /* JADX INFO: renamed from: V */
    private static final long f27544V = Key_androidKt.m19217a(29);

    /* JADX INFO: renamed from: W */
    private static final long f27549W = Key_androidKt.m19217a(30);

    /* JADX INFO: renamed from: X */
    private static final long f27554X = Key_androidKt.m19217a(31);

    /* JADX INFO: renamed from: Y */
    private static final long f27559Y = Key_androidKt.m19217a(32);

    /* JADX INFO: renamed from: Z */
    private static final long f27564Z = Key_androidKt.m19217a(33);

    /* JADX INFO: renamed from: a0 */
    private static final long f27569a0 = Key_androidKt.m19217a(34);

    /* JADX INFO: renamed from: b0 */
    private static final long f27575b0 = Key_androidKt.m19217a(35);

    /* JADX INFO: renamed from: c0 */
    private static final long f27581c0 = Key_androidKt.m19217a(36);

    /* JADX INFO: renamed from: d0 */
    private static final long f27587d0 = Key_androidKt.m19217a(37);

    /* JADX INFO: renamed from: e0 */
    private static final long f27593e0 = Key_androidKt.m19217a(38);

    /* JADX INFO: renamed from: f0 */
    private static final long f27599f0 = Key_androidKt.m19217a(39);

    /* JADX INFO: renamed from: g0 */
    private static final long f27605g0 = Key_androidKt.m19217a(40);

    /* JADX INFO: renamed from: h0 */
    private static final long f27611h0 = Key_androidKt.m19217a(41);

    /* JADX INFO: renamed from: i0 */
    private static final long f27617i0 = Key_androidKt.m19217a(42);

    /* JADX INFO: renamed from: j0 */
    private static final long f27623j0 = Key_androidKt.m19217a(43);

    /* JADX INFO: renamed from: k0 */
    private static final long f27629k0 = Key_androidKt.m19217a(44);

    /* JADX INFO: renamed from: l0 */
    private static final long f27635l0 = Key_androidKt.m19217a(45);

    /* JADX INFO: renamed from: m0 */
    private static final long f27641m0 = Key_androidKt.m19217a(46);

    /* JADX INFO: renamed from: n0 */
    private static final long f27647n0 = Key_androidKt.m19217a(47);

    /* JADX INFO: renamed from: o0 */
    private static final long f27653o0 = Key_androidKt.m19217a(48);

    /* JADX INFO: renamed from: p0 */
    private static final long f27659p0 = Key_androidKt.m19217a(49);

    /* JADX INFO: renamed from: q0 */
    private static final long f27665q0 = Key_androidKt.m19217a(50);

    /* JADX INFO: renamed from: r0 */
    private static final long f27671r0 = Key_androidKt.m19217a(51);

    /* JADX INFO: renamed from: s0 */
    private static final long f27677s0 = Key_androidKt.m19217a(52);

    /* JADX INFO: renamed from: t0 */
    private static final long f27683t0 = Key_androidKt.m19217a(53);

    /* JADX INFO: renamed from: u0 */
    private static final long f27689u0 = Key_androidKt.m19217a(54);

    /* JADX INFO: renamed from: v0 */
    private static final long f27695v0 = Key_androidKt.m19217a(55);

    /* JADX INFO: renamed from: w0 */
    private static final long f27701w0 = Key_androidKt.m19217a(56);

    /* JADX INFO: renamed from: x0 */
    private static final long f27707x0 = Key_androidKt.m19217a(57);

    /* JADX INFO: renamed from: y0 */
    private static final long f27713y0 = Key_androidKt.m19217a(58);

    /* JADX INFO: renamed from: z0 */
    private static final long f27719z0 = Key_androidKt.m19217a(59);

    /* JADX INFO: renamed from: A0 */
    private static final long f27437A0 = Key_androidKt.m19217a(60);

    /* JADX INFO: renamed from: B0 */
    private static final long f27443B0 = Key_androidKt.m19217a(61);

    /* JADX INFO: renamed from: C0 */
    private static final long f27449C0 = Key_androidKt.m19217a(62);

    /* JADX INFO: renamed from: D0 */
    private static final long f27455D0 = Key_androidKt.m19217a(63);

    /* JADX INFO: renamed from: E0 */
    private static final long f27460E0 = Key_androidKt.m19217a(64);

    /* JADX INFO: renamed from: F0 */
    private static final long f27465F0 = Key_androidKt.m19217a(65);

    /* JADX INFO: renamed from: G0 */
    private static final long f27470G0 = Key_androidKt.m19217a(66);

    /* JADX INFO: renamed from: H0 */
    private static final long f27475H0 = Key_androidKt.m19217a(67);

    /* JADX INFO: renamed from: I0 */
    private static final long f27480I0 = Key_androidKt.m19217a(InterfaceC13347c3.d.b.f99519j);

    /* JADX INFO: renamed from: J0 */
    private static final long f27485J0 = Key_androidKt.m19217a(InterfaceC13347c3.d.b.f99518i);

    /* JADX INFO: renamed from: K0 */
    private static final long f27490K0 = Key_androidKt.m19217a(113);

    /* JADX INFO: renamed from: L0 */
    private static final long f27495L0 = Key_androidKt.m19217a(IronSourceConstants.FIRST_INSTANCE_RESULT);

    /* JADX INFO: renamed from: M0 */
    private static final long f27500M0 = Key_androidKt.m19217a(BuildConfig.API_LEVEL);

    /* JADX INFO: renamed from: N0 */
    private static final long f27505N0 = Key_androidKt.m19217a(116);

    /* JADX INFO: renamed from: O0 */
    private static final long f27510O0 = Key_androidKt.m19217a(117);

    /* JADX INFO: renamed from: P0 */
    private static final long f27515P0 = Key_androidKt.m19217a(118);

    /* JADX INFO: renamed from: Q0 */
    private static final long f27520Q0 = Key_androidKt.m19217a(119);

    /* JADX INFO: renamed from: R0 */
    private static final long f27525R0 = Key_androidKt.m19217a(120);

    /* JADX INFO: renamed from: S0 */
    private static final long f27530S0 = Key_androidKt.m19217a(121);

    /* JADX INFO: renamed from: T0 */
    private static final long f27535T0 = Key_androidKt.m19217a(122);

    /* JADX INFO: renamed from: U0 */
    private static final long f27540U0 = Key_androidKt.m19217a(123);

    /* JADX INFO: renamed from: V0 */
    private static final long f27545V0 = Key_androidKt.m19217a(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);

    /* JADX INFO: renamed from: W0 */
    private static final long f27550W0 = Key_androidKt.m19217a(277);

    /* JADX INFO: renamed from: X0 */
    private static final long f27555X0 = Key_androidKt.m19217a(278);

    /* JADX INFO: renamed from: Y0 */
    private static final long f27560Y0 = Key_androidKt.m19217a(279);

    /* JADX INFO: renamed from: Z0 */
    private static final long f27565Z0 = Key_androidKt.m19217a(68);

    /* JADX INFO: renamed from: a1 */
    private static final long f27570a1 = Key_androidKt.m19217a(71);

    /* JADX INFO: renamed from: b1 */
    private static final long f27576b1 = Key_androidKt.m19217a(72);

    /* JADX INFO: renamed from: c1 */
    private static final long f27582c1 = Key_androidKt.m19217a(76);

    /* JADX INFO: renamed from: d1 */
    private static final long f27588d1 = Key_androidKt.m19217a(73);

    /* JADX INFO: renamed from: e1 */
    private static final long f27594e1 = Key_androidKt.m19217a(74);

    /* JADX INFO: renamed from: f1 */
    private static final long f27600f1 = Key_androidKt.m19217a(75);

    /* JADX INFO: renamed from: g1 */
    private static final long f27606g1 = Key_androidKt.m19217a(77);

    /* JADX INFO: renamed from: h1 */
    private static final long f27612h1 = Key_androidKt.m19217a(78);

    /* JADX INFO: renamed from: i1 */
    private static final long f27618i1 = Key_androidKt.m19217a(79);

    /* JADX INFO: renamed from: j1 */
    private static final long f27624j1 = Key_androidKt.m19217a(80);

    /* JADX INFO: renamed from: k1 */
    private static final long f27630k1 = Key_androidKt.m19217a(82);

    /* JADX INFO: renamed from: l1 */
    private static final long f27636l1 = Key_androidKt.m19217a(83);

    /* JADX INFO: renamed from: m1 */
    private static final long f27642m1 = Key_androidKt.m19217a(84);

    /* JADX INFO: renamed from: n1 */
    private static final long f27648n1 = Key_androidKt.m19217a(92);

    /* JADX INFO: renamed from: o1 */
    private static final long f27654o1 = Key_androidKt.m19217a(93);

    /* JADX INFO: renamed from: p1 */
    private static final long f27660p1 = Key_androidKt.m19217a(94);

    /* JADX INFO: renamed from: q1 */
    private static final long f27666q1 = Key_androidKt.m19217a(95);

    /* JADX INFO: renamed from: r1 */
    private static final long f27672r1 = Key_androidKt.m19217a(96);

    /* JADX INFO: renamed from: s1 */
    private static final long f27678s1 = Key_androidKt.m19217a(97);

    /* JADX INFO: renamed from: t1 */
    private static final long f27684t1 = Key_androidKt.m19217a(98);

    /* JADX INFO: renamed from: u1 */
    private static final long f27690u1 = Key_androidKt.m19217a(99);

    /* JADX INFO: renamed from: v1 */
    private static final long f27696v1 = Key_androidKt.m19217a(100);

    /* JADX INFO: renamed from: w1 */
    private static final long f27702w1 = Key_androidKt.m19217a(101);

    /* JADX INFO: renamed from: x1 */
    private static final long f27708x1 = Key_androidKt.m19217a(102);

    /* JADX INFO: renamed from: y1 */
    private static final long f27714y1 = Key_androidKt.m19217a(InterfaceC13347c3.d.b.f99513d);

    /* JADX INFO: renamed from: z1 */
    private static final long f27720z1 = Key_androidKt.m19217a(104);

    /* JADX INFO: renamed from: A1 */
    private static final long f27438A1 = Key_androidKt.m19217a(105);

    /* JADX INFO: renamed from: B1 */
    private static final long f27444B1 = Key_androidKt.m19217a(106);

    /* JADX INFO: renamed from: C1 */
    private static final long f27450C1 = Key_androidKt.m19217a(107);

    /* JADX INFO: renamed from: D1 */
    private static final long f27456D1 = Key_androidKt.m19217a(108);

    /* JADX INFO: renamed from: E1 */
    private static final long f27461E1 = Key_androidKt.m19217a(InterfaceC13347c3.d.b.f99516g);

    /* JADX INFO: renamed from: F1 */
    private static final long f27466F1 = Key_androidKt.m19217a(InterfaceC13347c3.d.b.f99517h);

    /* JADX INFO: renamed from: G1 */
    private static final long f27471G1 = Key_androidKt.m19217a(188);

    /* JADX INFO: renamed from: H1 */
    private static final long f27476H1 = Key_androidKt.m19217a(PsExtractor.PRIVATE_STREAM_1);

    /* JADX INFO: renamed from: I1 */
    private static final long f27481I1 = Key_androidKt.m19217a(190);

    /* JADX INFO: renamed from: J1 */
    private static final long f27486J1 = Key_androidKt.m19217a(191);

    /* JADX INFO: renamed from: K1 */
    private static final long f27491K1 = Key_androidKt.m19217a(PsExtractor.AUDIO_STREAM);

    /* JADX INFO: renamed from: L1 */
    private static final long f27496L1 = Key_androidKt.m19217a(193);

    /* JADX INFO: renamed from: M1 */
    private static final long f27501M1 = Key_androidKt.m19217a(194);

    /* JADX INFO: renamed from: N1 */
    private static final long f27506N1 = Key_androidKt.m19217a(195);

    /* JADX INFO: renamed from: O1 */
    private static final long f27511O1 = Key_androidKt.m19217a(196);

    /* JADX INFO: renamed from: P1 */
    private static final long f27516P1 = Key_androidKt.m19217a(197);

    /* JADX INFO: renamed from: Q1 */
    private static final long f27521Q1 = Key_androidKt.m19217a(198);

    /* JADX INFO: renamed from: R1 */
    private static final long f27526R1 = Key_androidKt.m19217a(199);

    /* JADX INFO: renamed from: S1 */
    private static final long f27531S1 = Key_androidKt.m19217a(200);

    /* JADX INFO: renamed from: T1 */
    private static final long f27536T1 = Key_androidKt.m19217a(InterfaceC13347c3.c.b.f99503b);

    /* JADX INFO: renamed from: U1 */
    private static final long f27541U1 = Key_androidKt.m19217a(InterfaceC13347c3.c.b.f99504c);

    /* JADX INFO: renamed from: V1 */
    private static final long f27546V1 = Key_androidKt.m19217a(InterfaceC13347c3.c.b.f99505d);

    /* JADX INFO: renamed from: W1 */
    private static final long f27551W1 = Key_androidKt.m19217a(125);

    /* JADX INFO: renamed from: X1 */
    private static final long f27556X1 = Key_androidKt.m19217a(131);

    /* JADX INFO: renamed from: Y1 */
    private static final long f27561Y1 = Key_androidKt.m19217a(132);

    /* JADX INFO: renamed from: Z1 */
    private static final long f27566Z1 = Key_androidKt.m19217a(133);

    /* JADX INFO: renamed from: a2 */
    private static final long f27571a2 = Key_androidKt.m19217a(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);

    /* JADX INFO: renamed from: b2 */
    private static final long f27577b2 = Key_androidKt.m19217a(TsExtractor.TS_STREAM_TYPE_E_AC3);

    /* JADX INFO: renamed from: c2 */
    private static final long f27583c2 = Key_androidKt.m19217a(136);

    /* JADX INFO: renamed from: d2 */
    private static final long f27589d2 = Key_androidKt.m19217a(137);

    /* JADX INFO: renamed from: e2 */
    private static final long f27595e2 = Key_androidKt.m19217a(TsExtractor.TS_STREAM_TYPE_DTS);

    /* JADX INFO: renamed from: f2 */
    private static final long f27601f2 = Key_androidKt.m19217a(139);

    /* JADX INFO: renamed from: g2 */
    private static final long f27607g2 = Key_androidKt.m19217a(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT);

    /* JADX INFO: renamed from: h2 */
    private static final long f27613h2 = Key_androidKt.m19217a(141);

    /* JADX INFO: renamed from: i2 */
    private static final long f27619i2 = Key_androidKt.m19217a(142);

    /* JADX INFO: renamed from: j2 */
    private static final long f27625j2 = Key_androidKt.m19217a(143);

    /* JADX INFO: renamed from: k2 */
    private static final long f27631k2 = Key_androidKt.m19217a(144);

    /* JADX INFO: renamed from: l2 */
    private static final long f27637l2 = Key_androidKt.m19217a(145);

    /* JADX INFO: renamed from: m2 */
    private static final long f27643m2 = Key_androidKt.m19217a(146);

    /* JADX INFO: renamed from: n2 */
    private static final long f27649n2 = Key_androidKt.m19217a(147);

    /* JADX INFO: renamed from: o2 */
    private static final long f27655o2 = Key_androidKt.m19217a(148);

    /* JADX INFO: renamed from: p2 */
    private static final long f27661p2 = Key_androidKt.m19217a(149);

    /* JADX INFO: renamed from: q2 */
    private static final long f27667q2 = Key_androidKt.m19217a(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);

    /* JADX INFO: renamed from: r2 */
    private static final long f27673r2 = Key_androidKt.m19217a(151);

    /* JADX INFO: renamed from: s2 */
    private static final long f27679s2 = Key_androidKt.m19217a(152);

    /* JADX INFO: renamed from: t2 */
    private static final long f27685t2 = Key_androidKt.m19217a(153);

    /* JADX INFO: renamed from: u2 */
    private static final long f27691u2 = Key_androidKt.m19217a(154);

    /* JADX INFO: renamed from: v2 */
    private static final long f27697v2 = Key_androidKt.m19217a(155);

    /* JADX INFO: renamed from: w2 */
    private static final long f27703w2 = Key_androidKt.m19217a(156);

    /* JADX INFO: renamed from: x2 */
    private static final long f27709x2 = Key_androidKt.m19217a(157);

    /* JADX INFO: renamed from: y2 */
    private static final long f27715y2 = Key_androidKt.m19217a(158);

    /* JADX INFO: renamed from: z2 */
    private static final long f27721z2 = Key_androidKt.m19217a(159);

    /* JADX INFO: renamed from: A2 */
    private static final long f27439A2 = Key_androidKt.m19217a(160);

    /* JADX INFO: renamed from: B2 */
    private static final long f27445B2 = Key_androidKt.m19217a(161);

    /* JADX INFO: renamed from: C2 */
    private static final long f27451C2 = Key_androidKt.m19217a(162);

    /* JADX INFO: renamed from: D2 */
    private static final long f27457D2 = Key_androidKt.m19217a(163);

    /* JADX INFO: renamed from: E2 */
    private static final long f27462E2 = Key_androidKt.m19217a(WebSocketProtocol.PAYLOAD_SHORT);

    /* JADX INFO: renamed from: F2 */
    private static final long f27467F2 = Key_androidKt.m19217a(127);

    /* JADX INFO: renamed from: G2 */
    private static final long f27472G2 = Key_androidKt.m19217a(85);

    /* JADX INFO: renamed from: H2 */
    private static final long f27477H2 = Key_androidKt.m19217a(86);

    /* JADX INFO: renamed from: I2 */
    private static final long f27482I2 = Key_androidKt.m19217a(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);

    /* JADX INFO: renamed from: J2 */
    private static final long f27487J2 = Key_androidKt.m19217a(87);

    /* JADX INFO: renamed from: K2 */
    private static final long f27492K2 = Key_androidKt.m19217a(88);

    /* JADX INFO: renamed from: L2 */
    private static final long f27497L2 = Key_androidKt.m19217a(89);

    /* JADX INFO: renamed from: M2 */
    private static final long f27502M2 = Key_androidKt.m19217a(90);

    /* JADX INFO: renamed from: N2 */
    private static final long f27507N2 = Key_androidKt.m19217a(128);

    /* JADX INFO: renamed from: O2 */
    private static final long f27512O2 = Key_androidKt.m19217a(222);

    /* JADX INFO: renamed from: P2 */
    private static final long f27517P2 = Key_androidKt.m19217a(TsExtractor.TS_STREAM_TYPE_AC3);

    /* JADX INFO: renamed from: Q2 */
    private static final long f27522Q2 = Key_androidKt.m19217a(226);

    /* JADX INFO: renamed from: R2 */
    private static final long f27527R2 = Key_androidKt.m19217a(272);

    /* JADX INFO: renamed from: S2 */
    private static final long f27532S2 = Key_androidKt.m19217a(FloatWebTemplateView.FLOAT_MINI_CARD);

    /* JADX INFO: renamed from: T2 */
    private static final long f27537T2 = Key_androidKt.m19217a(274);

    /* JADX INFO: renamed from: U2 */
    private static final long f27542U2 = Key_androidKt.m19217a(275);

    /* JADX INFO: renamed from: V2 */
    private static final long f27547V2 = Key_androidKt.m19217a(91);

    /* JADX INFO: renamed from: W2 */
    private static final long f27552W2 = Key_androidKt.m19217a(164);

    /* JADX INFO: renamed from: X2 */
    private static final long f27557X2 = Key_androidKt.m19217a(165);

    /* JADX INFO: renamed from: Y2 */
    private static final long f27562Y2 = Key_androidKt.m19217a(166);

    /* JADX INFO: renamed from: Z2 */
    private static final long f27567Z2 = Key_androidKt.m19217a(167);

    /* JADX INFO: renamed from: a3 */
    private static final long f27572a3 = Key_androidKt.m19217a(168);

    /* JADX INFO: renamed from: b3 */
    private static final long f27578b3 = Key_androidKt.m19217a(169);

    /* JADX INFO: renamed from: c3 */
    private static final long f27584c3 = Key_androidKt.m19217a(170);

    /* JADX INFO: renamed from: d3 */
    private static final long f27590d3 = Key_androidKt.m19217a(171);

    /* JADX INFO: renamed from: e3 */
    private static final long f27596e3 = Key_androidKt.m19217a(172);

    /* JADX INFO: renamed from: f3 */
    private static final long f27602f3 = Key_androidKt.m19217a(173);

    /* JADX INFO: renamed from: g3 */
    private static final long f27608g3 = Key_androidKt.m19217a(174);

    /* JADX INFO: renamed from: h3 */
    private static final long f27614h3 = Key_androidKt.m19217a(175);

    /* JADX INFO: renamed from: i3 */
    private static final long f27620i3 = Key_androidKt.m19217a(176);

    /* JADX INFO: renamed from: j3 */
    private static final long f27626j3 = Key_androidKt.m19217a(177);

    /* JADX INFO: renamed from: k3 */
    private static final long f27632k3 = Key_androidKt.m19217a(178);

    /* JADX INFO: renamed from: l3 */
    private static final long f27638l3 = Key_androidKt.m19217a(179);

    /* JADX INFO: renamed from: m3 */
    private static final long f27644m3 = Key_androidKt.m19217a(180);

    /* JADX INFO: renamed from: n3 */
    private static final long f27650n3 = Key_androidKt.m19217a(181);

    /* JADX INFO: renamed from: o3 */
    private static final long f27656o3 = Key_androidKt.m19217a(182);

    /* JADX INFO: renamed from: p3 */
    private static final long f27662p3 = Key_androidKt.m19217a(183);

    /* JADX INFO: renamed from: q3 */
    private static final long f27668q3 = Key_androidKt.m19217a(184);

    /* JADX INFO: renamed from: r3 */
    private static final long f27674r3 = Key_androidKt.m19217a(185);

    /* JADX INFO: renamed from: s3 */
    private static final long f27680s3 = Key_androidKt.m19217a(186);

    /* JADX INFO: renamed from: t3 */
    private static final long f27686t3 = Key_androidKt.m19217a(187);

    /* JADX INFO: renamed from: u3 */
    private static final long f27692u3 = Key_androidKt.m19217a(204);

    /* JADX INFO: renamed from: v3 */
    private static final long f27698v3 = Key_androidKt.m19217a(InterfaceC13347c3.c.b.f99507f);

    /* JADX INFO: renamed from: w3 */
    private static final long f27704w3 = Key_androidKt.m19217a(InterfaceC13347c3.c.b.f99508g);

    /* JADX INFO: renamed from: x3 */
    private static final long f27710x3 = Key_androidKt.m19217a(207);

    /* JADX INFO: renamed from: y3 */
    private static final long f27716y3 = Key_androidKt.m19217a(208);

    /* JADX INFO: renamed from: z3 */
    private static final long f27722z3 = Key_androidKt.m19217a(209);

    /* JADX INFO: renamed from: A3 */
    private static final long f27440A3 = Key_androidKt.m19217a(210);

    /* JADX INFO: renamed from: B3 */
    private static final long f27446B3 = Key_androidKt.m19217a(211);

    /* JADX INFO: renamed from: C3 */
    private static final long f27452C3 = Key_androidKt.m19217a(212);

    /* JADX INFO: renamed from: D3 */
    private static final long f27458D3 = Key_androidKt.m19217a(213);

    /* JADX INFO: renamed from: E3 */
    private static final long f27463E3 = Key_androidKt.m19217a(214);

    /* JADX INFO: renamed from: F3 */
    private static final long f27468F3 = Key_androidKt.m19217a(215);

    /* JADX INFO: renamed from: G3 */
    private static final long f27473G3 = Key_androidKt.m19217a(216);

    /* JADX INFO: renamed from: H3 */
    private static final long f27478H3 = Key_androidKt.m19217a(217);

    /* JADX INFO: renamed from: I3 */
    private static final long f27483I3 = Key_androidKt.m19217a(218);

    /* JADX INFO: renamed from: J3 */
    private static final long f27488J3 = Key_androidKt.m19217a(219);

    /* JADX INFO: renamed from: K3 */
    private static final long f27493K3 = Key_androidKt.m19217a(220);

    /* JADX INFO: renamed from: L3 */
    private static final long f27498L3 = Key_androidKt.m19217a(221);

    /* JADX INFO: renamed from: M3 */
    private static final long f27503M3 = Key_androidKt.m19217a(223);

    /* JADX INFO: renamed from: N3 */
    private static final long f27508N3 = Key_androidKt.m19217a(224);

    /* JADX INFO: renamed from: O3 */
    private static final long f27513O3 = Key_androidKt.m19217a(276);

    /* JADX INFO: renamed from: P3 */
    private static final long f27518P3 = Key_androidKt.m19217a(225);

    /* JADX INFO: renamed from: Q3 */
    private static final long f27523Q3 = Key_androidKt.m19217a(229);

    /* JADX INFO: renamed from: R3 */
    private static final long f27528R3 = Key_androidKt.m19217a(230);

    /* JADX INFO: renamed from: S3 */
    private static final long f27533S3 = Key_androidKt.m19217a(231);

    /* JADX INFO: renamed from: T3 */
    private static final long f27538T3 = Key_androidKt.m19217a(232);

    /* JADX INFO: renamed from: U3 */
    private static final long f27543U3 = Key_androidKt.m19217a(233);

    /* JADX INFO: renamed from: V3 */
    private static final long f27548V3 = Key_androidKt.m19217a(234);

    /* JADX INFO: renamed from: W3 */
    private static final long f27553W3 = Key_androidKt.m19217a(235);

    /* JADX INFO: renamed from: X3 */
    private static final long f27558X3 = Key_androidKt.m19217a(236);

    /* JADX INFO: renamed from: Y3 */
    private static final long f27563Y3 = Key_androidKt.m19217a(237);

    /* JADX INFO: renamed from: Z3 */
    private static final long f27568Z3 = Key_androidKt.m19217a(238);

    /* JADX INFO: renamed from: a4 */
    private static final long f27573a4 = Key_androidKt.m19217a(239);

    /* JADX INFO: renamed from: b4 */
    private static final long f27579b4 = Key_androidKt.m19217a(PsExtractor.VIDEO_STREAM_MASK);

    /* JADX INFO: renamed from: c4 */
    private static final long f27585c4 = Key_androidKt.m19217a(241);

    /* JADX INFO: renamed from: d4 */
    private static final long f27591d4 = Key_androidKt.m19217a(242);

    /* JADX INFO: renamed from: e4 */
    private static final long f27597e4 = Key_androidKt.m19217a(243);

    /* JADX INFO: renamed from: f4 */
    private static final long f27603f4 = Key_androidKt.m19217a(244);

    /* JADX INFO: renamed from: g4 */
    private static final long f27609g4 = Key_androidKt.m19217a(245);

    /* JADX INFO: renamed from: h4 */
    private static final long f27615h4 = Key_androidKt.m19217a(246);

    /* JADX INFO: renamed from: i4 */
    private static final long f27621i4 = Key_androidKt.m19217a(247);

    /* JADX INFO: renamed from: j4 */
    private static final long f27627j4 = Key_androidKt.m19217a(248);

    /* JADX INFO: renamed from: k4 */
    private static final long f27633k4 = Key_androidKt.m19217a(249);

    /* JADX INFO: renamed from: l4 */
    private static final long f27639l4 = Key_androidKt.m19217a(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);

    /* JADX INFO: renamed from: m4 */
    private static final long f27645m4 = Key_androidKt.m19217a(251);

    /* JADX INFO: renamed from: n4 */
    private static final long f27651n4 = Key_androidKt.m19217a(252);

    /* JADX INFO: renamed from: o4 */
    private static final long f27657o4 = Key_androidKt.m19217a(253);

    /* JADX INFO: renamed from: p4 */
    private static final long f27663p4 = Key_androidKt.m19217a(254);

    /* JADX INFO: renamed from: q4 */
    private static final long f27669q4 = Key_androidKt.m19217a(255);

    /* JADX INFO: renamed from: r4 */
    private static final long f27675r4 = Key_androidKt.m19217a(256);

    /* JADX INFO: renamed from: s4 */
    private static final long f27681s4 = Key_androidKt.m19217a(257);

    /* JADX INFO: renamed from: t4 */
    private static final long f27687t4 = Key_androidKt.m19217a(258);

    /* JADX INFO: renamed from: u4 */
    private static final long f27693u4 = Key_androidKt.m19217a(264);

    /* JADX INFO: renamed from: v4 */
    private static final long f27699v4 = Key_androidKt.m19217a(265);

    /* JADX INFO: renamed from: w4 */
    private static final long f27705w4 = Key_androidKt.m19217a(266);

    /* JADX INFO: renamed from: x4 */
    private static final long f27711x4 = Key_androidKt.m19217a(267);

    /* JADX INFO: renamed from: y4 */
    private static final long f27717y4 = Key_androidKt.m19217a(284);

    /* JADX INFO: renamed from: z4 */
    private static final long f27723z4 = Key_androidKt.m19217a(285);

    /* JADX INFO: renamed from: A4 */
    private static final long f27441A4 = Key_androidKt.m19217a(286);

    /* JADX INFO: renamed from: B4 */
    private static final long f27447B4 = Key_androidKt.m19217a(287);

    /* JADX INFO: renamed from: C4 */
    private static final long f27453C4 = Key_androidKt.m19217a(288);

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u0019\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001d\u0010\u001b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001d\u0010\u001d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/ui/input/key/Key$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/Key;", "Back", "J", "a", "()J", "DirectionUp", "f", "DirectionDown", "c", "DirectionLeft", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "DirectionRight", "e", "DirectionCenter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Tab", "l", "Enter", "g", "Escape", "h", "PageUp", CampaignEx.JSON_KEY_AD_K, "PageDown", "j", "NumPadEnter", "i", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m19175a() {
            return Key.f27604g;
        }

        /* JADX INFO: renamed from: b */
        public final long m19176b() {
            return Key.f27700w;
        }

        /* JADX INFO: renamed from: c */
        public final long m19177c() {
            return Key.f27682t;
        }

        /* JADX INFO: renamed from: d */
        public final long m19178d() {
            return Key.f27688u;
        }

        /* JADX INFO: renamed from: e */
        public final long m19179e() {
            return Key.f27694v;
        }

        /* JADX INFO: renamed from: f */
        public final long m19180f() {
            return Key.f27676s;
        }

        /* JADX INFO: renamed from: g */
        public final long m19181g() {
            return Key.f27470G0;
        }

        /* JADX INFO: renamed from: h */
        public final long m19182h() {
            return Key.f27485J0;
        }

        /* JADX INFO: renamed from: i */
        public final long m19183i() {
            return Key.f27439A2;
        }

        /* JADX INFO: renamed from: j */
        public final long m19184j() {
            return Key.f27654o1;
        }

        /* JADX INFO: renamed from: k */
        public final long m19185k() {
            return Key.f27648n1;
        }

        /* JADX INFO: renamed from: l */
        public final long m19186l() {
            return Key.f27443B0;
        }
    }

    private /* synthetic */ Key(long j3) {
        this.keyCode = j3;
    }

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ Key m19168m(long j3) {
        return new Key(j3);
    }

    /* JADX INFO: renamed from: n */
    public static long m19169n(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m19170o(long j3, Object obj) {
        return (obj instanceof Key) && j3 == ((Key) obj).getKeyCode();
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m19171p(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: q */
    public static int m19172q(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: r */
    public static String m19173r(long j3) {
        return "Key code: " + j3;
    }

    public boolean equals(Object obj) {
        return m19170o(this.keyCode, obj);
    }

    public int hashCode() {
        return m19172q(this.keyCode);
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final /* synthetic */ long getKeyCode() {
        return this.keyCode;
    }

    public String toString() {
        return m19173r(this.keyCode);
    }
}
