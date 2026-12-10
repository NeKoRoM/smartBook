package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.chartboost.sdk.CBImpressionActivity;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostActivity;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.InPlay.CBInPlay;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.Networking.requests.models.MediationModel;
import com.chartboost.sdk.ads.Ad;
import com.chartboost.sdk.ads.Interstitial;
import com.chartboost.sdk.ads.Rewarded;
import com.chartboost.sdk.callbacks.AdCallback;
import com.chartboost.sdk.callbacks.DismissibleAdCallback;
import com.chartboost.sdk.callbacks.InterstitialCallback;
import com.chartboost.sdk.callbacks.RewardedCallback;
import com.chartboost.sdk.callbacks.StartCallback;
import com.chartboost.sdk.g;
import com.chartboost.sdk.impl.a;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bm */
/* JADX INFO: loaded from: classes4.dex */
public final class C13036bm extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﮐ */
    private static int f97064 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static int f97066 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static int f97068 = 26;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97069 = 506106785;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97071 = 907336791;

    /* JADX INFO: renamed from: ﾒ */
    private static short[] f97072;

    /* JADX INFO: renamed from: ｋ */
    private static byte[] f97070 = {-8, 95, 97, 9, 103, Ascii.f52489SI, 107, 56, 39, 91, 94, 90, 103, 4, 88, 107, 19, Utf8.REPLACEMENT_BYTE, -18, 81, 52, 77, 71, -124, 98, 42, 1, 118, -44, 125, -59, 126, -56, -90, -105, -58, -53, -57, -46, 113, -59, -42, 126, -86, -97, -49, -59, -128, -126, -59, -59, 112, -31, 0, -73, -75, -83, -81, -89, -53, -34, 116, -54, -66, -90, -66, -61, -126, -95, -70, -86, -68, -78, -83, -66, -67, -40, -71, -95, -18, -23, Ascii.f52492US, -18, Ascii.f52489SI, -10, Ascii.f52490SO, Ascii.f52480CR, -10, 49, 43, -24, -33, 41, 52, 71, 8, -24, 42, -37, 58, -45, 59, 60, 0, -123, 35, -118, Ascii.DC2, -115, Ascii.f52489SI, 53, 100, Ascii.NAK, Ascii.DLE, Ascii.DC4, Ascii.f52481EM, 118, Ascii.DC2, 37, -115, 49, Ascii.NAK, 118, 119, -123, 35, -120, -125, Ascii.ETB, -5, 93, 59, 100, 44, 101, 47, Ascii.f52480CR, 126, 45, 50, 46, 57, 88, 44, 61, 101, 17, 119, 55, 92, -10, -108, -114, -33, -26, -104, -66, -93, -9, -111, -8, -103, -110, -29, -119, -33, -15, -91, Ascii.f52483FS, -85, 17, -92, -86, 1, -58, Ascii.NAK, -92, -14, -22, -52, -29, -37, -30, -40, -70, -5, -49, -6, -45};

    /* JADX INFO: renamed from: ﱟ */
    private static char[] f97065 = {12253, 25967, 47793, 53226, 1314, 23187, 61385, 9480, 31349, 36796, 50447, 6721, 44987, 58602, 14880, 20362, 34008, 55828, 28540, 42158, 'C', 19163, 38151, 57451, 10936, 29981, 49245, 2698, 21995, 41023, 48676, 62614, 11084, 24091, 38095, 52081, 32308, 46326, 60310, 7747, 21751, 'M', 19158, 38146, 57456, 10925, 29963, 49243, 2698, 22006, 40966, 60049, 13781, 32769, 52091, 54885, 40154, 17165, 13873, 64681, 41745, 5717, 56465, 33770, 30255, 15511, 58328, 22033, 7525, 50146, 46600, 32082, 9102, 38590, 23843, 927, 63182, 48389, 24688, 54967, 40275, 16491, 13989, 64987, 41004, 5772, 56793, 32771, 30566, 15795, 57366, 22341, 7607, 49365, 46880, 32138, 8388, 38702, 23166, 182, 63240, 'A', 19159, 'I', 19165, 38162, 57468, 10942, 29964, 49222, 2700, 21996, 40994, 60063, 13789, 'A', 19159, 38181, 57464, 10912, 29971, 49232, 2692, 22011, 40992, 'D', 19162, 38165, 57460, 10917, 29964, 49217, 2700, 22010, 40999, 60059, 13808, 32768, 52052, 5547, 24593, 43868, 62849, 16631, 35626, 54679, 'I', 19165, 38162, 57468, 10942, 29964, 49222, 2700, 21996, 40994, 60063, 13789, 32807, 52086, 5542, 24593, 43858, 62850, 16629, 35618, 30226, 15494, 58182, 38442, 23801, 893, 46610, 31944, 9141, 54888, 40158, 17299, 63054, 34695, 52533, 4843, 26544, 44408, 62153, 18323, 36178, 53807, 10214, 27989, 45595, 2038, 19642, 37483, 59342, 11445, 29252, 50982, 3300, 21070, 42754, 60626, 12712, 1332, 20363, 36956, 58720, 12280, 28736, 50436, 4032, 20667, 42366, 61382, 12425, 34112, 52788, 4275, 25945, 44547, 61663, 17903, 36456, 53442, 9629, 28226, 45932, 1500, 20078, 37680, 58843, 11955, 29538, 50632, 3721, 21316, 42029, 61182, 13120, 33850, 52971, 5041, 25723, 44761, 62357, 17533, 35135, 16399, 2724, 54638, 40974, 27333, 5680, 23701, 33617, 62990, 15597, 25464, 54804, 7370, 17342, 46703, 64732, 9094, 38466, 'g', 19158, 38162, 57434, 10916, 29982, 49216, 2705, 22010, 40996, 60049, 13762, 32784, 52051, 5551, 24593, 43861, 62852, 16631, 35645, 54681, 'g', 19158, 38162, 57434, 10916, 29982, 49216, 2705, 22010, 40996, 60049, 13762, 32784, 52033, 5618, 24610, 43780, 62908, 16550, 35597, 54681, 8387, 27399, 46706, 169, 19215, 38475, 'g', 19158, 38162, 57432, 10940, 29967, 49276, 2692, 22005, 41006};

    /* JADX INFO: renamed from: ﻏ */
    private static long f97067 = -4748706261742302541L;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bm$d */
    /* JADX INFO: loaded from: classes14.dex */
    class d extends ChartboostDelegate implements InterfaceC13183gy<ChartboostDelegate> {

        /* JADX INFO: renamed from: ﮐ */
        private static int f97082 = 0;

        /* JADX INFO: renamed from: ﻏ */
        private static int f97083 = 1;

        /* JADX INFO: renamed from: ﻛ */
        private static long f97084;

        /* JADX INFO: renamed from: ﾇ */
        private static char[] f97085;

        /* JADX INFO: renamed from: ﻐ */
        private InterfaceC13058ch f97086;

        /* JADX INFO: renamed from: ﾒ */
        private ChartboostDelegate f97088;

        static {
            char[] cArr = new char[1261];
            ByteBuffer.wrap("\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþµ\u0019À4åO\u0019j\"\u0085T @º\u0091Õ§ðÍ\u000bÿ&\u000fA*\\\twL\u0092p¬\u0083ÇºâÙýø\u0018\u00073$N[iu\u0083\u009a\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþµ\u0019À4åO\u0019j\"\u0085T Vº\u009dÕ¥ðÈ\u000bö&\u001dA'\\\twL\u0092p¬\u0083ÇºâÙýø\u0018\u00073$N[iu\u0083\u009a\u000bb\u0011«>\u0084[õ`Ý\u008d)ª\u0002·`ÜBú§\u0007±,òIÕV>s\u001a\u0098~¥uÂFèëõ\u0083\u0012à?ÏD\u000ea\u000e\u008er«[±°Þ¾û÷\u0000Ï-8J\rW\u0012|w\u0099L§³Ì\u0080éêöÁâ>ø÷×Ø²©\u0089\u0081duC^^<5\u001e\u0013ûîíÅ® \u0089¿b\u009aFq\"L)+\u001a\u0001·\u001cßû¼Ö\u0093\u00adW\u0088Rg$B\u0003XÝ7Ä\u0012\u0089é\u0088Ä`£G¾t\u00951p\rNþ%Ç\u0000¤\u001f\u0085úzÑY¬&\u008b\baç\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO(j'\u0085C \u007fº\u009dÕ¥ðË\u000bÓ&\u0012A*\\%wP\u0092w¬\u0092Ç¡âÞýå\u0018\u000f3<\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO/j\"\u0085_ aº\u0091Õ\u009fðÖ\u000bî&\u0019A,\\3wV\u0092m¬\u0092Ç¡âËýàüfæ¯É\u0080¬ñ\u0097Ùz-]\u0006@d+F\r£ðµÛö¾Ñ¡:\u0084\u001eozRq5B\u001fï\u0002\u0087åäÈË³\n\u0096\u0007y|\\TFº)º\fó÷ËÚ<½\t \u0016\u008bsnHP·;\u0084\u001eî\u0001Å\u0097-\u008dä¢ËÇºü\u0092\u0011f6M+/@\rfè\u009bþ°½Õ\u009aÊqïU\u000419:^\tt¤iÌ\u008e¯£\u0080ØFýI\u0012-7\f-öBÙg¯\u009c½±|ÖDËKà>\u0005\u0019;üPÏu°j\u008b\u008fa¤Rë´ñ}ÞR»#\u0080\u000bmÿJÔW¶<\u0094\u001aqçgÌ$©\u0003¶è\u0093Ìx¨E£\"\u0090\b=\u0015Uò6ß\u0019¤Ø\u0081ÖnªK\u0095Qo>D\u001b;à\bÍÂªÇ·Ã\u009c°y\u0081Gb,K\t4\u0016\u000fóðØÆ¥©l\u0096v_Yp<\u0001\u0007)êÝÍöÐ\u0094»¶\u009dS`EK\u0006.!1Ê\u0014îÿ\u008aÂ\u0081¥²\u008f\u001f\u0092`u\u0015X0#Ì\u0006÷é\u0081Ì\u0095ÖD¹r\u009c\u0018g*JÚ-ÿ0Ø\u001b\u0098þ£ÀV«\\\u008e\u000f\u0091)tÈ\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO/j/\u0085S zº\u0091Õ\u009bð×\u000bè&\u0019A\u001f\\0wR\u0092wàUú\u009cÕ³°Â\u008bêf\u001eA5\\W7u\u0011\u0090ì\u0086ÇÅ¢â½\t\u0098-sINB)q\u0003Ü\u001e£ùÖÔó¯\u000f\u008a4eB@@Z\u008b5³\u0010ÞëàÆ\u000b¡1¼\u001b\u0097[r`L\u0095'\u009f\u0002Ì\u001dêø\u000b:\u001e ×\u000føj\u0089Q¡¼U\u009b~\u0086\u001cí>ËÛ6Í\u001d\u008ex©gBBf©\u0002\u0094\tó:Ù\u0097Äÿ#\u009c\u000e³uwPr¿\u0004\u009a#\u0080ýïäÊ©1¨\u001c@{gfPM\u0010¨+\u0096ÞýÔØ\u0087Ç¡\"@§«½b\u0092M÷<Ì\u0014!à\u0006Ë\u001b©p\u008bVn«x\u0080;å\u001cú÷ßÓ4·\t¼n\u008fD\"YJ¾)\u0093\u0006èÀÍÏ\"«\u0007\u0097\u001durMW#¬?\u0081ûæÄûÍÐ\u008b5\u009c\u000b~`S\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO/j\"\u0085_ aº\u0091Õ\u009bð×\u000bè&\u0019A\u001f\\0wR\u0092w\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO/j\"\u0085Y qº\u009fÕ\u009bð×\u000bè&\u0019A\u001f\\0wR\u0092w£\u0013¹Ú\u0096õó\u0084È¬%X\u0002s\u001f\u0011t3RÖ¯À\u0084\u0083á¤þOÛk0\u000f\r\u0004j7@\u009a]òº\u0091\u0097¾ìxÉw&\u0013\u00032\u0019ÈvçS\u0091¨\u0087\u0085Câ|ÿuÔ31$\u000fÆdëdd~\u00adQ\u00824ó\u000fÛâ/Å\u0004Øf³D\u0095¡h·Cô&Ó98\u001c\u001c÷xÊs\u00ad@\u0087í\u009a\u0085}æPÉ+\r\u000e\bá~ÄYÞ\u0087±\u009e\u0094ÍoØB8%\u00168\u0015\u0013aö`È\u00ad£\u0086\u0086î\u0099À\u0084V\u009e\u009f±°ÔÁïé\u0002\u001d%68TSvu\u0093\u0088\u0085£ÆÆáÙ\nü.\u0017J*AMrgßz·\u009dÔ°ûË)î:\u0001P$t>\u0084Q\u0080tÁ\u008fæ¢\nÅ Ø\u0013óX\u0016c(°C²fÑyÿ\u009c\u0012·7ÊJí`\u0007\u0097\u001a¤=ÀPç\u0000d\u001a\u008b5 Pöké\u0086\u001f¡?¼K×Sñ\u009e\f½'ÕBó]<x3\u0093L®cÉmã\u008aþ \u0019Á4øO\u0001j/\u0085D {º\u009bÕ¸¿\u0086¥O\u008a`ï\u0011Ô99Í\u001eæ\u0003\u0084h¦NC³U\u0098\u0016ý1âÚÇþ,\u009a\u0011\u0091v¢\\\u000fAp¦\u0005\u008b ðÜÕç:\u0091\u001f\u0093\u0005Xj`O\r´3\u0099Øþâã×È\u0082-¶\u0013Bx\u007f]\u000bB,§Ï\u008cÃñ\u009eÖµ<V!r\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO/j/\u0085S zº\u0091Õ\u0084ðÝ\u000bí&\u001dA,\\$wG\u0092`¬°Ç¡âÎýé\u0018\u0001\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO*j/\u0085Y ~º Õ¹ðô\u000bõ&\u001dA:\\\u0012wG\u0092s¬\u0087ÇºâÎýé\u0018\n3\u0006N[ip\u0083\u0093\u009e·\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO(j'\u0085C \u007fº\u009dÕ¥ðË\u000bÈ&\u0019A)\\!wP\u0092`¬\u0083Ç¬âüýå\u0018\n35N]\u0019°\u0003y,VI'r\u000f\u009fû¸Ð¥²Î\u0090èu\u0015c> [\u0007DìaÈ\u008a¬·§Ð\u0094ú9çQ\u00002-\u001dVÜsÑ\u009c¬¹\u0092£bÌwé.\u0012\u001e?îXßE×n´\u008b\u0093µCÞRû=ä\u001a\u0001ò\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO/j\"\u0085Y qº\u009fÕ\u0084ðÝ\u000bí&\u001dA,\\$wG\u0092`¬°Ç¡âÎýé\u0018\u0001t^n\u0097A¸$É\u001fáò\u0015Õ>È\\£~\u0085\u009bx\u008dSÎ6é)\u0002\f&çBÚI½z\u0097×\u008a¿mÜ@ó;2\u001e<ñ@Ô\u007fÎ\u0085¡®\u0084Ñ\u007fâR35&(*\u0003^ækØ\u009f³°\u0096Ó\u0089Çl\u001aG):J\u001df\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO(j'\u0085C bº\u0098Õ·ðÁ\u000bÈ&\u0019A)\\!wP\u0092`¬\u0083Ç¬âüýå\u0018\n35N]\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ±\u0019Á4æO\u0000j\n\u0085Y aº\u0084ÕºðÙ\u000bã&*A7\\$wG\u0092k\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO/j/\u0085S zº\u0091Õ\u009fðÖ\u000bÊ&\u0010A?\\9ay{°T\u009f1î\nÆç2À\u0019Ý{¶Y\u0090¼mªFé#Î<%\u0019\u0001òeÏn¨]\u0082ð\u009f\u0098xûUÔ.\u0010\u000b\u0015äcÁDÛ\u009a´\u0083\u0091ÎjÏG' \u0000=3\u0016vónÍ°¦\u0093\u0083é\u0000C\u001a\u008a5¥PÔkü\u0086\b¡#¼A×cñ\u0086\f\u0090'ÓBô]\u001fx;\u0093_®TÉgãÊþ¢\u0019Á4îO%j \u0085Y fº\u009dÕ·ðÔ\u000bó&\u0006A;".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1261);
            f97085 = cArr;
            f97084 = 6962696002044369634L;
        }

        d(ChartboostDelegate chartboostDelegate, InterfaceC13058ch interfaceC13058ch) {
            this.f97088 = chartboostDelegate;
            this.f97086 = interfaceC13058ch;
        }

        /* JADX INFO: renamed from: ﻐ */
        private ChartboostDelegate m91517() {
            ChartboostDelegate chartboostDelegate;
            int i3 = f97082;
            int i4 = i3 + 75;
            f97083 = i4 % 128;
            if (i4 % 2 == 0) {
                chartboostDelegate = this.f97088;
                int i5 = 30 / 0;
            } else {
                chartboostDelegate = this.f97088;
            }
            f97083 = (i3 + 51) % 128;
            return chartboostDelegate;
        }

        /* JADX INFO: renamed from: ﾇ */
        private static String m91518(char c3, int i3, int i4) {
            String str;
            synchronized (C13077d.f97765) {
                try {
                    char[] cArr = new char[i3];
                    C13077d.f97764 = 0;
                    while (true) {
                        int i5 = C13077d.f97764;
                        if (i5 < i3) {
                            cArr[i5] = (char) ((((long) f97085[i4 + i5]) ^ (((long) i5) * f97084)) ^ ((long) c3));
                            C13077d.f97764 = i5 + 1;
                        } else {
                            str = new String(cArr);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }

        public void didCacheInPlay(String str) {
            f97082 = (f97083 + 101) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) TextUtils.indexOf("", "", 0), 32 - ((byte) KeyEvent.getModifierMetaStateMask()), 1158 - KeyEvent.normalizeMetaState(0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97083 = (f97082 + 7) % 128;
                chartboostDelegate.didCacheInPlay(str);
                f97082 = (f97083 + 87) % 128;
            }
        }

        public void didCacheInterstitial(String str) {
            f97082 = (f97083 + 99) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (ExpandableListView.getPackedPositionGroup(0L) + 2849), 39 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 89 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCacheInterstitial(str);
            }
            int i3 = f97082 + 59;
            f97083 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        public void didCacheMoreApps(String str) {
            f97083 = (f97082 + InterfaceC13347c3.d.b.f99518i) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) View.MeasureSpec.makeMeasureSpec(0, 0), Drawable.resolveOpacity(0, 0) + 35, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + TTAdConstant.VIDEO_INFO_CODE).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + InterfaceC13347c3.d.b.f99516g) % 128;
                chartboostDelegate.didCacheMoreApps(str);
                f97082 = (f97083 + 19) % 128;
            }
        }

        public void didCacheRewardedVideo(String str) {
            f97082 = (f97083 + 99) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 40, ((byte) KeyEvent.getModifierMetaStateMask()) + 832).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                int i3 = f97083 + 17;
                f97082 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didCacheRewardedVideo(str);
                if (i4 != 0) {
                    throw null;
                }
            }
        }

        public void didClickInterstitial(String str) {
            f97083 = (f97082 + 87) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (64549 - Color.green(0)), 39 - (ViewConfiguration.getTapTimeout() >> 16), TextUtils.indexOf("", "", 0) + 251).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + 105) % 128;
                chartboostDelegate.didClickInterstitial(str);
                f97083 = (f97082 + InterfaceC13347c3.d.b.f99516g) % 128;
            }
            f97082 = (f97083 + 63) % 128;
        }

        public void didClickMoreApps(String str) {
            f97082 = (f97083 + 69) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) TextUtils.indexOf("", "", 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 34, 599 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                int i3 = f97082 + 63;
                f97083 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didClickMoreApps(str);
                if (i4 == 0) {
                    throw null;
                }
            }
        }

        public void didClickRewardedVideo(String str) {
            f97083 = (f97082 + 105) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 40, View.resolveSize(0, 0) + 998).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97083 = (f97082 + InterfaceC13347c3.d.b.f99518i) % 128;
                chartboostDelegate.didClickRewardedVideo(str);
            }
            int i3 = f97082 + 83;
            f97083 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 68 / 0;
            }
        }

        public void didCloseInterstitial(String str) {
            C13036bm.this.m91214(this, this.f97086, m91518((char) Drawable.resolveOpacity(0, 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 39, 212 - TextUtils.indexOf("", "", 0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseInterstitial(str);
                f97083 = (f97082 + 61) % 128;
            }
            int i3 = f97082 + 1;
            f97083 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        public void didCloseMoreApps(String str) {
            f97083 = (f97082 + 107) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) Gravity.getAbsoluteGravity(0, 0), 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 564 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseMoreApps(str);
                f97082 = (f97083 + 9) % 128;
            }
        }

        public void didCloseRewardedVideo(String str) {
            f97082 = (f97083 + InterfaceC13347c3.d.b.f99518i) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (6642 - TextUtils.indexOf((CharSequence) "", '0', 0)), (ViewConfiguration.getTapTimeout() >> 16) + 40, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 958).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseRewardedVideo(str);
                f97082 = (f97083 + 49) % 128;
            }
            int i3 = f97083 + 77;
            f97082 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 13 / 0;
            }
        }

        public void didCompleteInterstitial(String str) {
            f97082 = (f97083 + 83) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (60408 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 42 - (ViewConfiguration.getWindowTouchSlop() >> 8), ExpandableListView.getPackedPositionType(0L) + 331).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + 81) % 128;
                chartboostDelegate.didCompleteInterstitial(str);
            }
        }

        public void didCompleteRewardedVideo(String str, int i3) {
            f97083 = (f97082 + 89) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (29725 - View.resolveSizeAndState(0, 0, 0)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 44, TextUtils.indexOf("", "", 0) + IronSourceError.ERROR_RV_SHOW_EXCEPTION).intern(), str, Integer.valueOf(i3));
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCompleteRewardedVideo(str, i3);
                f97082 = (f97083 + 61) % 128;
            }
        }

        public void didDismissInterstitial(String str) {
            f97082 = (f97083 + 117) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) TextUtils.getTrimmedLength(""), 41 - KeyEvent.normalizeMetaState(0), 171 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + 101) % 128;
                chartboostDelegate.didDismissInterstitial(str);
            }
        }

        public void didDismissMoreApps(String str) {
            C13036bm.this.m91214(this, this.f97086, m91518((char) (42984 - TextUtils.getOffsetAfter("", 0)), ImageFormat.getBitsPerPixel(0) + 38, View.combineMeasuredStates(0, 0) + 528).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97083 = (f97082 + 73) % 128;
                chartboostDelegate.didDismissMoreApps(str);
            }
            int i3 = f97083 + InterfaceC13347c3.d.b.f99518i;
            f97082 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        public void didDismissRewardedVideo(String str) {
            f97082 = (f97083 + 113) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 42 - (ViewConfiguration.getFadingEdgeLength() >> 16), KeyEvent.keyCodeFromString("") + 916).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                int i3 = f97082 + 77;
                f97083 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didDismissRewardedVideo(str);
                if (i4 == 0) {
                    throw null;
                }
            }
            int i5 = f97083 + 37;
            f97082 = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 7 / 0;
            }
        }

        public void didDisplayInterstitial(String str) {
            f97083 = (f97082 + 91) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 38765), 41 - Color.green(0), 290 - TextUtils.getOffsetAfter("", 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                chartboostDelegate.didDisplayInterstitial(str);
            }
            int i3 = f97083 + 47;
            f97082 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        public void didDisplayMoreApps(String str) {
            f97083 = (f97082 + 15) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (41808 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 37, 635 - Color.argb(0, 0, 0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + 75) % 128;
                chartboostDelegate.didDisplayMoreApps(str);
            }
        }

        public void didDisplayRewardedVideo(String str) {
            C13036bm.this.m91214(this, this.f97086, m91518((char) (ViewConfiguration.getScrollBarSize() >> 8), (ViewConfiguration.getTapTimeout() >> 16) + 42, View.getDefaultSize(0, 0) + 1081).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + 95) % 128;
                chartboostDelegate.didDisplayRewardedVideo(str);
            }
            f97083 = (f97082 + 65) % 128;
        }

        public void didFailToLoadInPlay(String str, CBError.CBImpressionError cBImpressionError) {
            f97082 = (f97083 + 11) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (24890 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), AndroidCharacter.getMirror('0') - '\n', 1191 - TextUtils.getOffsetAfter("", 0)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                int i3 = f97082 + 27;
                f97083 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didFailToLoadInPlay(str, cBImpressionError);
                if (i4 == 0) {
                    throw null;
                }
            }
        }

        public void didFailToLoadInterstitial(String str, CBError.CBImpressionError cBImpressionError) {
            f97082 = (f97083 + 3) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 57981), (Process.myPid() >> 22) + 44, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 127).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                chartboostDelegate.didFailToLoadInterstitial(str, cBImpressionError);
            }
            int i3 = f97083 + 91;
            f97082 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        public void didFailToLoadMoreApps(String str, CBError.CBImpressionError cBImpressionError) {
            f97082 = (f97083 + 17) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (14942 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ViewConfiguration.getPressedStateDuration() >> 16) + 40, View.resolveSizeAndState(0, 0, 0) + 488).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + 51) % 128;
                chartboostDelegate.didFailToLoadMoreApps(str, cBImpressionError);
                f97082 = (f97083 + 25) % 128;
            }
        }

        public void didFailToLoadRewardedVideo(String str, CBError.CBImpressionError cBImpressionError) {
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((Process.getThreadPriority(0) + 20) >> 6), TextUtils.getTrimmedLength("") + 45, ((Process.getThreadPriority(0) + 20) >> 6) + 871).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                int i3 = f97083 + 99;
                f97082 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didFailToLoadRewardedVideo(str, cBImpressionError);
                if (i4 != 0) {
                    int i5 = 15 / 0;
                }
                f97083 = (f97082 + 49) % 128;
            }
        }

        public void didFailToRecordClick(String str, CBError.CBClickError cBClickError) {
            f97083 = (f97082 + 51) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 25639), 39 - Gravity.getAbsoluteGravity(0, 0), Color.rgb(0, 0, 0) + 16777888).intern(), str, cBClickError);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + 33) % 128;
                chartboostDelegate.didFailToRecordClick(str, cBClickError);
            }
        }

        public void didInitialize() {
            f97083 = (f97082 + 7) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((-1) - TextUtils.lastIndexOf("", '0')), View.MeasureSpec.getMode(0) + 32, ((byte) KeyEvent.getModifierMetaStateMask()) + 1230).intern(), new Object[0]);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97083 = (f97082 + 73) % 128;
                chartboostDelegate.didInitialize();
            }
        }

        public void didPauseClickForConfirmation(Activity activity) {
            f97082 = (f97083 + 21) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33813), Color.red(0) + 47, 712 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), activity);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97083 = (f97082 + 101) % 128;
                try {
                    chartboostDelegate.getClass().getDeclaredMethod(m91518((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), TextUtils.indexOf("", "", 0, 0) + 28, 758 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), Activity.class).invoke(this.f97088, activity);
                } catch (Throwable unused) {
                }
            }
        }

        public boolean shouldDisplayInterstitial(String str) {
            f97082 = (f97083 + 3) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), 43 - TextUtils.lastIndexOf("", '0', 0, 0), 44 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate == null) {
                return false;
            }
            boolean zShouldDisplayInterstitial = chartboostDelegate.shouldDisplayInterstitial(str);
            int i3 = f97082 + 25;
            f97083 = i3 % 128;
            if (i3 % 2 != 0) {
                return zShouldDisplayInterstitial;
            }
            throw null;
        }

        public boolean shouldDisplayMoreApps(String str) {
            f97083 = (f97082 + 81) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((ViewConfiguration.getTapTimeout() >> 16) + 57366), 40 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 448).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                f97082 = (f97083 + BuildConfig.API_LEVEL) % 128;
                return chartboostDelegate.shouldDisplayMoreApps(str);
            }
            f97082 = (f97083 + 1) % 128;
            return false;
        }

        public boolean shouldDisplayRewardedVideo(String str) {
            f97082 = (f97083 + 47) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (49093 - TextUtils.indexOf("", "", 0, 0)), 45 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 785).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate == null) {
                return false;
            }
            f97083 = (f97082 + 57) % 128;
            return chartboostDelegate.shouldDisplayRewardedVideo(str);
        }

        public boolean shouldRequestInterstitial(String str) {
            f97082 = (f97083 + 91) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) ((-1) - Process.getGidForName("")), 44 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-1) - MotionEvent.axisFromString("")).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate == null) {
                return false;
            }
            boolean zShouldRequestInterstitial = chartboostDelegate.shouldRequestInterstitial(str);
            f97083 = (f97082 + 43) % 128;
            return zShouldRequestInterstitial;
        }

        public boolean shouldRequestMoreApps(String str) {
            f97082 = (f97083 + 9) % 128;
            C13036bm.this.m91214(this, this.f97086, m91518((char) (27861 - (Process.myPid() >> 22)), 41 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), View.MeasureSpec.getSize(0) + 373).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate == null) {
                return false;
            }
            int i3 = f97082 + 119;
            f97083 = i3 % 128;
            if (i3 % 2 == 0) {
                chartboostDelegate.shouldRequestMoreApps(str);
                throw null;
            }
            boolean zShouldRequestMoreApps = chartboostDelegate.shouldRequestMoreApps(str);
            int i4 = f97082 + BuildConfig.API_LEVEL;
            f97083 = i4 % 128;
            if (i4 % 2 != 0) {
                return zShouldRequestMoreApps;
            }
            throw null;
        }

        public void willDisplayVideo(String str) {
            C13036bm.this.m91214(this, this.f97086, m91518((char) TextUtils.getOffsetBefore("", 0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34, ((byte) KeyEvent.getModifierMetaStateMask()) + 1124).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f97088;
            if (chartboostDelegate != null) {
                int i3 = f97082 + 113;
                f97083 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.willDisplayVideo(str);
                if (i4 == 0) {
                    throw null;
                }
            }
            f97083 = (f97082 + BuildConfig.API_LEVEL) % 128;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13183gy
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ ChartboostDelegate mo91281() {
            int i3 = f97083 + 83;
            f97082 = i3 % 128;
            if (i3 % 2 != 0) {
                m91517();
                throw null;
            }
            ChartboostDelegate chartboostDelegateM91517 = m91517();
            int i4 = f97083 + 79;
            f97082 = i4 % 128;
            if (i4 % 2 == 0) {
                return chartboostDelegateM91517;
            }
            throw null;
        }
    }

    public C13036bm(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ */
    private static Object m91497() {
        f97066 = (f97064 + InterfaceC13347c3.d.b.f99513d) % 128;
        a aVar = g.d;
        int i3 = f97064 + 89;
        f97066 = i3 % 128;
        if (i3 % 2 == 0) {
            return aVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static Object m91498() {
        int i3 = f97064 + 79;
        f97066 = i3 % 128;
        if (i3 % 2 == 0) {
            return Chartboost.getDelegate();
        }
        int i4 = 1 / 0;
        return Chartboost.getDelegate();
    }

    /* JADX INFO: renamed from: ﭸ */
    private static boolean m91499() {
        f97064 = (f97066 + 9) % 128;
        boolean zIsWebViewEnabled = Chartboost.isWebViewEnabled();
        int i3 = f97064 + 123;
        f97066 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 29 / 0;
        }
        return zIsWebViewEnabled;
    }

    /* JADX INFO: renamed from: ﮉ */
    private static boolean m91500() {
        f97066 = (f97064 + 125) % 128;
        boolean z2 = m91498() instanceof d;
        int i3 = f97064 + 81;
        f97066 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 91 / 0;
        }
        return z2;
    }

    /* JADX INFO: renamed from: ﮌ */
    static /* synthetic */ boolean m91501() {
        f97064 = (f97066 + 87) % 128;
        boolean zM91499 = m91499();
        int i3 = f97064 + 55;
        f97066 = i3 % 128;
        if (i3 % 2 == 0) {
            return zM91499;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ Object m91502() {
        f97066 = (f97064 + 17) % 128;
        Object objM91498 = m91498();
        f97064 = (f97066 + 71) % 128;
        return objM91498;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ Object m91503() {
        int i3 = f97064 + 81;
        f97066 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91497();
        }
        int i4 = 31 / 0;
        return m91497();
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91504(CBInPlay cBInPlay) {
        f97066 = (f97064 + 43) % 128;
        String location = cBInPlay.getLocation();
        int i3 = f97066 + 35;
        f97064 = i3 % 128;
        if (i3 % 2 != 0) {
            return location;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ d m91505(C13036bm c13036bm, ChartboostDelegate chartboostDelegate, InterfaceC13058ch interfaceC13058ch) {
        f97064 = (f97066 + 121) % 128;
        d dVarM91509 = c13036bm.m91509(chartboostDelegate, interfaceC13058ch);
        f97066 = (f97064 + 47) % 128;
        return dVarM91509;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91506(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f97068;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f97070;
                    i7 = bArr != null ? (byte) (bArr[f97069 + i4] + i6) : (short) (f97072[f97069 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f97069 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f97071);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f97070;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f97072;
                            int i10 = C13271m.f99036;
                            C13271m.f99036 = i10 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                        }
                        sb.append(C13271m.f99033);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034++;
                    }
                }
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91507(CBInPlay cBInPlay) {
        int i3 = f97064 + 21;
        f97066 = i3 % 128;
        if (i3 % 2 == 0) {
            return cBInPlay.getAppName();
        }
        cBInPlay.getAppName();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m91508(ChartboostDelegate chartboostDelegate) {
        f97064 = (f97066 + InterfaceC13347c3.d.b.f99513d) % 128;
        Chartboost.setDelegate(chartboostDelegate);
        f97066 = (f97064 + 3) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private d m91509(ChartboostDelegate chartboostDelegate, InterfaceC13058ch interfaceC13058ch) {
        d dVar = new d(chartboostDelegate, interfaceC13058ch);
        f97066 = (f97064 + 65) % 128;
        return dVar;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91510(CBInPlay cBInPlay) {
        f97064 = (f97066 + 71) % 128;
        String strM91507 = m91507(cBInPlay);
        int i3 = f97066 + 123;
        f97064 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 41 / 0;
        }
        return strM91507;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91511(InterfaceC13058ch interfaceC13058ch) {
        f97066 = (f97064 + 7) % 128;
        m91508(m91509((ChartboostDelegate) m91498(), interfaceC13058ch));
        f97064 = (f97066 + 41) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91512(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97065[i4 + i5]) ^ (((long) i5) * f97067)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m91513(ChartboostDelegate chartboostDelegate) {
        f97066 = (f97064 + 123) % 128;
        m91508(chartboostDelegate);
        f97064 = (f97066 + 117) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ boolean m91514(C13036bm c13036bm) {
        f97066 = (f97064 + 35) % 128;
        boolean zM91500 = m91500();
        f97064 = (f97066 + 75) % 128;
        return zM91500;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91515(CBInPlay cBInPlay) {
        f97064 = (f97066 + 49) % 128;
        String strM91504 = m91504(cBInPlay);
        f97066 = (f97064 + 107) % 128;
        return strM91504;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91516(C13036bm c13036bm, InterfaceC13058ch interfaceC13058ch) {
        f97066 = (f97064 + 89) % 128;
        c13036bm.m91511(interfaceC13058ch);
        f97066 = (f97064 + 25) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91512((char) (5699 - (Process.myPid() >> 22)), (ViewConfiguration.getTapTimeout() >> 16) + 13, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 252).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13036bm.m91516(C13036bm.this, interfaceC13058ch);
                return null;
            }
        });
        map.put(m91512((char) Color.blue(0), (ViewConfiguration.getTouchSlop() >> 8) + 21, 265 - TextUtils.indexOf("", "")).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13036bm.m91502();
            }
        });
        map.put(m91512((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 27, TextUtils.indexOf((CharSequence) "", '0') + 287).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13036bm.m91503();
            }
        });
        map.put(m91506(((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52480CR, (-506106682) - Color.red(0), (-27) - View.getDefaultSize(0, 0), (short) (50 - Color.red(0)), (byte) ((Process.myPid() >> 22) + 70)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13036bm.m91505(C13036bm.this, (ChartboostDelegate) list.get(0), interfaceC13058ch);
            }
        });
        map.put(m91506((-907336677) - ((byte) KeyEvent.getModifierMetaStateMask()), TextUtils.getTrimmedLength("") - 506106656, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 28, (short) ((-75) - (ViewConfiguration.getDoubleTapTimeout() >> 16)), (byte) (View.MeasureSpec.getSize(0) - 29)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13036bm.m91513((ChartboostDelegate) list.get(0));
                return null;
            }
        });
        map.put(m91506((-907336686) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (-506106635) - TextUtils.getOffsetAfter("", 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 27, (short) (67 - KeyEvent.normalizeMetaState(0)), (byte) (40 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13036bm.m91501());
            }
        });
        map.put(m91506((-907336688) - (Process.myPid() >> 22), (-506106618) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), View.resolveSizeAndState(0, 0, 0) - 27, (short) ((-98) - View.resolveSize(0, 0)), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) - 67)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13036bm.m91515((CBInPlay) list.get(0));
            }
        });
        map.put(m91512((char) KeyEvent.normalizeMetaState(0), 10 - ExpandableListView.getPackedPositionType(0L), 313 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13036bm.m91510((CBInPlay) list.get(0));
            }
        });
        map.put(m91506((ViewConfiguration.getPressedStateDuration() >> 16) - 907336686, (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 506106608, TextUtils.getTrimmedLength("") - 27, (short) ((-93) - TextUtils.indexOf("", "", 0)), (byte) (124 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13036bm.m91514(C13036bm.this));
            }
        });
        f97066 = (f97064 + BuildConfig.API_LEVEL) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:65:0x03aa  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int iHashCode = str.hashCode();
        byte b3 = Ascii.f52482FF;
        switch (iHashCode) {
            case -1602236458:
                if (!str.equals(m91506((-907336707) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), Color.green(0) - 506106759, (-28) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (short) (92 - (ViewConfiguration.getPressedStateDuration() >> 16)), (byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 35)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1251618628:
                if (!str.equals(m91512((char) (KeyEvent.getDeadChar(0, 0) + 34756), Color.alpha(0) + 24, TextUtils.indexOf("", "") + 179).intern())) {
                    b3 = -1;
                } else {
                    f97066 = (f97064 + 31) % 128;
                    b3 = 17;
                }
                break;
            case -921117961:
                if (!str.equals(m91512((char) (12190 - KeyEvent.keyCodeFromString("")), 20 - TextUtils.getTrimmedLength(""), ViewConfiguration.getMaximumFlingVelocity() >> 16).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97066 + 43;
                    f97064 = i3 % 128;
                    int i4 = i3 % 2;
                    b3 = 1;
                }
                break;
            case -869710636:
                if (!str.equals(m91506((-907336724) - ((Process.getThreadPriority(0) + 20) >> 6), ExpandableListView.getPackedPositionType(0L) - 506106785, (-27) - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (short) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 55), (byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 33)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -513187163:
                if (!str.equals(m91512((char) (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getFadingEdgeLength() >> 16) + 10, (ViewConfiguration.getScrollBarSize() >> 8) + 20).intern())) {
                    b3 = -1;
                } else {
                    f97066 = (f97064 + 81) % 128;
                    b3 = 2;
                }
                break;
            case -416101408:
                if (!str.equals(m91506(TextUtils.lastIndexOf("", '0') - 907336723, (-506106732) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (-27) - (ViewConfiguration.getScrollBarSize() >> 8), (short) (81 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (byte) (View.MeasureSpec.getSize(0) + 13)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -371244199:
                if (!str.equals(m91512((char) (48742 - TextUtils.lastIndexOf("", '0')), 11 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.getTrimmedLength("") + 30).intern())) {
                    b3 = -1;
                } else {
                    f97066 = (f97064 + 89) % 128;
                    b3 = 4;
                }
                break;
            case -352872024:
                if (!str.equals(m91512((char) (Process.myTid() >> 22), 10 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 115 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b3 = -1;
                }
                break;
            case -305846637:
                if (!str.equals(m91506(((Process.getThreadPriority(0) + 20) >> 6) - 907336709, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 506106699, (-27) - (ViewConfiguration.getPressedStateDuration() >> 16), (short) ((-9) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), (byte) (TextUtils.lastIndexOf("", '0', 0) + 33)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -221039695:
                if (!str.equals(m91512((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20, AndroidCharacter.getMirror('0') + 'b').intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -174936018:
                if (!str.equals(m91506((-907336709) - TextUtils.getOffsetBefore("", 0), (-506106706) - (ViewConfiguration.getTapTimeout() >> 16), (Process.myTid() >> 22) - 27, (short) (122 - Process.getGidForName("")), (byte) ((-101) - Color.blue(0))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_INFO_CHANGED /* 2115 */:
                if (!str.equals(m91512((char) Color.blue(0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2, Color.rgb(0, 0, 0) + 16777317).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 296803428:
                if (!str.equals(m91512((char) (Process.myPid() >> 22), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 20, ExpandableListView.getPackedPositionChild(0L) + WebSocketProtocol.PAYLOAD_SHORT).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97066 + 53;
                    f97064 = i5 % 128;
                    b3 = i5 % 2 != 0 ? Ascii.f52480CR : (byte) 51;
                }
                break;
            case 544981520:
                if (!str.equals(m91512((char) (1367 - (Process.myPid() >> 22)), 44 - TextUtils.indexOf("", "", 0), View.MeasureSpec.getMode(0) + InterfaceC13347c3.c.b.f99505d).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 604162924:
                if (!str.equals(m91512((char) (54790 - View.resolveSize(0, 0)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 46, 55 - KeyEvent.keyCodeFromString("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 650412337:
                if (!str.equals(m91512((char) (Color.rgb(0, 0, 0) + 16777216), View.resolveSize(0, 0) + 14, View.MeasureSpec.getMode(0) + 41).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 753858215:
                if (!str.equals(m91512((char) (30273 - View.MeasureSpec.makeMeasureSpec(0, 0)), 14 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 166 - TextUtils.getOffsetBefore("", 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 769047372:
                if (!str.equals(m91512((char) KeyEvent.normalizeMetaState(0), (ViewConfiguration.getPressedStateDuration() >> 16) + 12, 104 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97064 = (f97066 + 55) % 128;
                    b3 = 10;
                }
                break;
            case 1443881784:
                if (!str.equals(m91506(View.resolveSizeAndState(0, 0, 0) - 907336724, (-506106767) - (ViewConfiguration.getTouchSlop() >> 8), KeyEvent.getDeadChar(0, 0) - 27, (short) (ExpandableListView.getPackedPositionGroup(0L) - 74), (byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 30)).intern())) {
                    b3 = -1;
                } else {
                    f97064 = (f97066 + 13) % 128;
                    b3 = 3;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return ChartboostActivity.class;
            case 1:
                return CBImpressionActivity.class;
            case 2:
                return Chartboost.class;
            case 3:
                return CBInPlay.class;
            case 4:
                return Chartboost.CBMediation.class;
            case 5:
                return MediationModel.class;
            case 6:
                return d.class;
            case 7:
            case 8:
                return com.chartboost.sdk.legacy.CBImpressionActivity.class;
            case 9:
                return Ad.class;
            case 10:
                return Interstitial.class;
            case 11:
                return Rewarded.class;
            case 12:
                return AdCallback.class;
            case 13:
                return DismissibleAdCallback.class;
            case 14:
                return InterstitialCallback.class;
            case 15:
                return RewardedCallback.class;
            case 16:
                return StartCallback.class;
            case 17:
            case 18:
                return com.chartboost.sdk.view.CBImpressionActivity.class;
            default:
                f97064 = (f97066 + 3) % 128;
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97066 = (f97064 + 47) % 128;
        try {
            String sDKVersion = Chartboost.getSDKVersion();
            f97064 = (f97066 + 63) % 128;
            return sDKVersion;
        } catch (Error unused) {
            return m91512((char) (16441 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 5 - TextUtils.getCapsMode("", 0, 0), 247 - TextUtils.getOffsetAfter("", 0)).intern();
        }
    }
}
