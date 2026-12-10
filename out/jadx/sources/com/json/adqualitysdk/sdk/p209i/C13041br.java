package com.json.adqualitysdk.sdk.p209i;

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
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.activity.HyprMXMraidViewController;
import com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity;
import com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity;
import com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController;
import com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity;
import com.hyprmx.android.sdk.activity.HyprMXVastViewController;
import com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController;
import com.hyprmx.android.sdk.activity.HyprMXWebView;
import com.hyprmx.android.sdk.activity.HyprMXWebViewClient;
import com.hyprmx.android.sdk.activity.OfferViewerHandler;
import com.hyprmx.android.sdk.api.data.Ad;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.WebTrafficObject;
import com.hyprmx.android.sdk.core.DependencyHolder;
import com.hyprmx.android.sdk.core.HyprMX;
import com.hyprmx.android.sdk.core.HyprMXController;
import com.hyprmx.android.sdk.graphics.HyprMXLearnMoreController;
import com.hyprmx.android.sdk.graphics.HyprMXSkipController;
import com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar;
import com.hyprmx.android.sdk.model.PreloadedVastData;
import com.hyprmx.android.sdk.overlay.HyprMXBrowserActivity;
import com.hyprmx.android.sdk.placement.PlacementController;
import com.hyprmx.android.sdk.placement.PlacementType;
import com.hyprmx.android.sdk.utility.HyprMXProperties;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.br */
/* JADX INFO: loaded from: classes13.dex */
public final class C13041br extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f97147 = null;

    /* JADX INFO: renamed from: ｋ */
    private static int f97148 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97149;

    /* JADX INFO: renamed from: ﾒ */
    private static long f97150;

    static {
        char[] cArr = new char[1080];
        ByteBuffer.wrap("¯\u009dç\u0090?¥wÂ\u008fúÇ\u0012\u001f1WFïu&\u0084~ª¶Ä`y(eð\u007f¸&@\u0003\bÕÐ½\u0098¨ üéu±oyIÕ'\u009d\bE#\rGõZ½¡¦\u0097î¸6\u0093~÷\u0086êÎ\u0011\u0016(^bæA/¥w\u0081¿úÇÛ\u000f5W\u001e\u009fo\u0000PHr\u0090]Ø9 \u001dhû°Ñø¼@\u0084\u0089ZÑU\u0019:a\r»®ó\u0095\u0000DH{\u0090LØ? \u0016hò°Ñø¼@\u0093\u0089wÑd\u0019%a\u0004©âñÁ9°\u0000PHl\u0090YØ6 \u0017h÷°Ðø·@\u0094\u0089XÑM\u00199a\u001c©ÂñÅ9¶\u0081\u0081©Eáj9Aq%\u00898ÁÃ\u0019éQ\u00adé\u0092 sxD°5È\u0011\u0000âXÌ\u0090¼Ì\u0001\u0084.\\\u0005\u0014aì|¤\u0087|ª4þ\u008cÛE\u0011\u001d\fÕf\u00adVe\u0098=\u0084õÿMÁ\u0005ôÞ9\u0096\u001cnb&^þ¿¶\u0097\u000eüÆé\u009f$W\u0015/CçN¿¿\u0000cHq\u0090QØt \u0010hï°Äø @\u009d\u0089vÑ\u0002\u0019+a\u0006©âñÖ9\u00ad\u0081\u0089É\u009a\u00122ZI¢<ê\u001d2ºzÕÂ¢\n\u008fS|\u009bBã!+\u0005s÷»\u008c\u0003\u0088K§\u0093\u008cÜh$ul\u000e´#ü÷DÒ\u008c\u0098Ô\u0085\u001doe_\u00ad\u0011õ\r=ö\u0085ÈÍý\u0015°]\u0095¦kîW66~\u001eÆõ\u000eàV\u00ad\u009e\u009cçJ/Gw6\u0000HHg\u0090LØ( 5hÎ°úø½@¿\u0089hÑJ\u0019/a\u001a©õñå9¡\u0081\u0094É\u0097\u0012jZS¢,ê\u000fð×¸Å`å(ÀÐ¤\u0098[@p\b\u0014°)yÂ!¶é\u009f\u0091²YV\u0001bÉ\u0019q=9.â\u0086ªýR\u0088\u001a©Â\u000e\u008ag2\u0007ú.£Ñkè\u0013\u0095Û¦\u0083IK8ó<»\u0013c8,ÜÔÁ\u009cºD\u008e\fI´K|\u001c$>íÛ\u0095î]\u0081\u0005\u0091ÍUu`=cå\u001e\u00ad'VØ\u001eû\u0000HHg\u0090LØ( 5hÎ°ûø´@\u0096\u0089kÑ^\u0019\u001ca\u0001©ãñÓ9§\u0081\u0092É¿\u0012\u007fZN¢1ê\u00002ýzÆÂ©\u0000cHq\u0090QØt \u0010hï°Äø @\u009d\u0089vÑ\u0002\u0019+a\u0006©âñÖ9\u00ad\u0081\u0089É\u009a\u00122ZI¢<ê\u001d2ºzÓÂ³\n\u009aSe\u009b\\ã!+\u0012sý»\u008c\u0003\u0088K§\u0093\u008cÜh$ul\u000e´;üôDÖ\u008c«Ô\u009e\u001d\\eA\u00ad#õ\u0013=ç\u0085ÒÍÿ\u0015¿]\u008e¦qî@6=~\u0006Æé\u0000HHg\u0090LØ( 5hÎ°æø·@\u0081\u0089{ÑE\u00198a\r©âñí9¬\u0081\u0086É\u0091\u0012nZW¢9ê\u00022ýzÝÂ¾\n¯So\u009b^ã!+\u0010sí»Ö\u0003¹*÷båºÅòà\n\u0084B{\u009aPÒ4j\t£âû\u00963¿K\u0092\u0083vÛB\u00139«\u001dã\u000e8¦pÝ\u0088¨À\u0089\u0018.PGè' \u000eyñ±ÈÉµ\u0001\u0086Yi\u0091\u0018)\u001ca3¹\u0018öü\u000eáF\u009a\u009e²ÖcnU¦/þ\u00117ìOÙ\u0087¶ß¹\u0017x¯RçE?:w\u0003\u008cíÄÖ\u001c©T\u0089ìj${|;´\nÍõ\u0005Ä]¹\u0095\u0082-m\u0000HHg\u0090LØ( 5hÎ°öø³@\u0083\u0089kÑz\u0019#a\r©ññç9\u00ad\u0081\u008eÉ\u008a\u0012nZU¢4ê\u001a2ñzÀr\u009a:µâ\u009eªúRç\u001a\u001cÂ0\u008aa2Qû¨£¨kñ\u0013ßÛ#\u00835K\u007fó\\»X`¼(\u0087Ðæ\u0098È@#\b\u0012Öí\u009eÂFé\u000e\u008dö\u0090¾kfF.\u0012\u00967_ÿ\u0007ûÏ\u008e·«\u007fE'hï\u0004W\u0013\u001f2ÄÜ\u008cèt¾<¼ä_¬c\u0014\u0007Ü$\u0085ÅMã5\u0088ý±\u0000OHx\u0090ZØ? \nhÕ°Õø±@\u0098\u0089kÑi\u0019$a\u001c©ïñÐ9»\u0000WH{\u0090^Ø\u000e \nh÷°Òø´@\u0099\u0089mÑc\u0019(a\u0002©ãñÇ9¶\u0000WH{\u0090^Ø\u000e \nh÷°Òø´@\u0099\u0089mÑy\u0019\u0018a$\u0010üXÓ\u0080øÈ\u009c0\u0081xz Lè\u0003P%\u0099ÈÁö\t³q³¹@áu)5\u0091;Ù$\u0002ÜJü²\u0083ú®\"LjcÒ\u0016½~õQ-ze\u001e\u009d\u0003Õø\rÏE\u0096ý§4Ql~¤*Ü7\u0014ÕLå\u0084·<¹t¦¯^ç~\u001f\u0001W,\u008fÎÇá\u007f\u0094\u0000HHg\u0090LØ( 5hÎ°ûø´@\u0096\u0089kÑ^\u0019\u001da\r©äñò9«\u0081\u0085É\u0089\u0012_ZU¢6ê\u00022æzÝÂ¼\n\u0082Si\u009bX\u0000HHg\u0090LØ( 5hÎ°ãø·@\u0092\u0089XÑE\u0019/a\u001f\u0000HHg\u0090LØ( 5hÎ°ãø·@\u0092\u0089XÑE\u0019/a\u001f©ÅñÈ9«\u0081\u0085É\u0090\u0012hL×\u0004øÜÓ\u0094·lª$Qüd´+\f\tÅô\u009dÁU\u0083-\u009eå|½Lu8Í\r\u0085)^â\u0016Ëî£¦\u0085~n6_R»\u001a\u008cÂ®\u008aËrþ:4â)ªC\u0012sÛ\u009f\u0083ªKö3ýû\u001c£4kZÓq\u009bx@¤\b§ðß¸ö`\u0005((\u0090AXh·\u0085ÿª'\u0081oå\u0097øß\u0003\u0007*Ot÷T>³f¢®èÖË\u001e?F\u001b\u008e`6A~_¥´í\u0085\u0000HHg\u0090LØ( 5hÎ°çø¹@\u0099\u0089~Ño\u0019%a\u0006©òñÖ9\u00ad\u0081\u008cÉ\u0092\u0012yZH¢\u0014ê\u001f2çzÆÂµ\n\u0080Si\u009bX?cwL¯gç\u0003\u001f\u001eWå\u008fÝÇ\u008b\u007f´¶Rît&\u0004^1\u0096ìÎì\u0006\u009d¾¢ö£-^ee\u009d\n\u0010bXp\u0080PÈu0\u0011xî Åè¡P\u009c\u0099wÁ\u0003\t*q\u0007¹ãá×)¬\u0091\u0088Ù\u009b\u00023JH²=ú\u001c\"»jÜÒ§\u001a\u008aC\u007f\u008bGó(;\u001ec««ë\u0013¸[¯\u0083\u008fÌV4a|\u0015¤\u0007ìüTÆ\u009c¼Ä\u0088\ryuh½$å\u0011-ê\u0095×ÝÖ\u0005©M\u0082¸ZðF(u`0\u0098 ÐÉ\bÝ@\u009dø¬1Uiw¡\u001eÙ6\u0011ôIû\u0081\u00959¸q ªUâR\u001a\u0017R'\u008aÚ\u0000gH{\u0090HØ\u0015 \u001ehð°Ñø @³\u0089oÑO\u0019\"a\r©ÅñÈ9«\u0081\u0083É\u0095\u0012HZR¢*ê\u00192ázÕÂ¸\n»S~\u009bFYð\u0011ìÉß\u0081\u008cy\u008b1UéZ¡5\u0019\u0002\u0000gH{\u0090HØ\n \u0014h÷°×ø·@\u009d\u0089kÑB\u0019>a<©ÿñÔ9§\u0081¥É\u0090\u0012iZW\u0000gH{\u0090HØ\u001e \u001dhæ°Ñø¼@\u0094\u0089kÑB\u0019)a\u0011©ÎñË9®\u0081\u0084É\u009b\u0012nZs¢6ê\u00052àzÓÂ¾\n\u008dSi\u0000gH{\u0090HØ\u001e \u0011hå°Àø @\u0099\u0089lÑY\u0019>a\u0007©ôñí9¦Vf\u001ezÆI\u008e\u000bv\u0015>öæÖ®¶\u0016\u009cßj\u0087CO?7*ÿè§Ëo·×\u0093\u009f\u0090Dq\fWô<¼\u0005ßù\u0097åOÖ\u0007\u0094ÿ\u0094·moF'#\u009f\u000fVô\u000e×Æ°¾²vy.Næ=8ÞpÂ¨ñà³\u0018 P]\u0088lÀ\u0006x,±Ãéð!\u0081Y¢\u0005\u0096M\u009f\u0095¯Ýß%îm\u0016µ5ýRåd\u00ad}uE=2Å\u0007\u008dèUÍ\u001d¶¥\u0089lj4@ü+<ÌtÕ¬ïä\u009e\u001c±TZ\u008cu\u0018\u0092P\u008d\u0088´ÀÙ8íp\u0004¨!àZXe\u0091\u0093É¼\u0001ßyî±\u001fé<".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1080);
        f97147 = cArr;
        f97150 = -6657437675062409186L;
    }

    public C13041br(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ DependencyHolder m91599() {
        f97148 = (f97149 + 99) % 128;
        DependencyHolder dependencyHolderM91600 = m91600();
        f97148 = (f97149 + 11) % 128;
        return dependencyHolderM91600;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static DependencyHolder m91600() {
        f97149 = (f97148 + 25) % 128;
        DependencyHolder dependencyHolder = DependencyHolder.INSTANCE;
        f97148 = (f97149 + 77) % 128;
        return dependencyHolder;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
    /* JADX INFO: renamed from: ﱡ */
    private static Object m91601(String str) {
        byte b3 = 0;
        switch (str.hashCode()) {
            case -1617199657:
                if (!str.equals(m91611((char) (15493 - (ViewConfiguration.getFadingEdgeLength() >> 16)), TextUtils.lastIndexOf("", '0') + 8, TextUtils.getOffsetAfter("", 0) + 1058).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97149 + 125;
                    f97148 = i3 % 128;
                    b3 = i3 % 2 != 0 ? (byte) 2 : (byte) 5;
                }
                break;
            case -1372958932:
                if (!str.equals(m91611((char) (58668 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), Gravity.getAbsoluteGravity(0, 0) + 12, TextUtils.getOffsetBefore("", 0) + 1046).intern())) {
                    b3 = -1;
                } else {
                    f97149 = (f97148 + 57) % 128;
                    b3 = 1;
                }
                break;
            case -65580248:
                if (!str.equals(m91611((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 6364), Gravity.getAbsoluteGravity(0, 0) + 15, 1065 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 543046670:
                if (!str.equals(m91611((char) (ExpandableListView.getPackedPositionGroup(0L) + 1476), (ViewConfiguration.getScrollBarSize() >> 8) + 8, TextUtils.lastIndexOf("", '0') + IronSourceError.ERROR_IS_SHOW_EXCEPTION).intern())) {
                    b3 = -1;
                } else {
                    f97149 = (f97148 + 67) % 128;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            return PlacementType.REWARDED;
        }
        if (b3 == 1) {
            return PlacementType.INTERSTITIAL;
        }
        if (b3 == 2) {
            return PlacementType.INVALID;
        }
        if (b3 == 3) {
            return PlacementType.NOT_INITIALIZED;
        }
        int i4 = f97148 + 57;
        f97149 = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91602(Ad ad) {
        int i3 = f97149 + 59;
        f97148 = i3 % 128;
        int i4 = i3 % 2;
        String str = ad.type;
        if (i4 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91603(DependencyHolder dependencyHolder) {
        f97149 = (f97148 + 35) % 128;
        String distributorId = dependencyHolder.getDistributorId();
        int i3 = f97148 + 29;
        f97149 = i3 % 128;
        if (i3 % 2 == 0) {
            return distributorId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91604(OfferCacheEntity offerCacheEntity) {
        int i3 = f97148 + 69;
        f97149 = i3 % 128;
        int i4 = i3 % 2;
        String strM91616 = m91616(offerCacheEntity);
        if (i4 != 0) {
            int i5 = 39 / 0;
        }
        f97148 = (f97149 + 27) % 128;
        return strM91616;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ List m91605(WebTrafficObject webTrafficObject) {
        int i3 = f97148 + 99;
        f97149 = i3 % 128;
        int i4 = i3 % 2;
        List<WebTrafficObject.WebTrafficURL> listM91617 = m91617(webTrafficObject);
        if (i4 != 0) {
            int i5 = 74 / 0;
        }
        f97149 = (f97148 + 15) % 128;
        return listM91617;
    }

    /* JADX INFO: renamed from: ｋ */
    private static PreloadedVastData m91606(DependencyHolder dependencyHolder) {
        f97148 = (f97149 + BuildConfig.API_LEVEL) % 128;
        PreloadedVastData preloadedData = dependencyHolder.getPreloadedData();
        int i3 = f97148 + 123;
        f97149 = i3 % 128;
        if (i3 % 2 == 0) {
            return preloadedData;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ PlacementController m91607(HyprMXController hyprMXController) {
        int i3 = f97148 + 73;
        f97149 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91615(hyprMXController);
        }
        m91615(hyprMXController);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Object m91608(String str) {
        f97149 = (f97148 + 97) % 128;
        Object objM91601 = m91601(str);
        f97149 = (f97148 + 67) % 128;
        return objM91601;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91609(Ad ad) {
        f97149 = (f97148 + BuildConfig.API_LEVEL) % 128;
        String strM91602 = m91602(ad);
        f97149 = (f97148 + 125) % 128;
        return strM91602;
    }

    /* JADX INFO: renamed from: ｋ */
    private static JSONObject m91610(PreloadedVastData preloadedVastData) {
        int i3 = f97149 + 15;
        f97148 = i3 % 128;
        int i4 = i3 % 2;
        JSONObject parameters = preloadedVastData.getParameters();
        if (i4 == 0) {
            int i5 = 25 / 0;
        }
        int i6 = f97148 + 59;
        f97149 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 26 / 0;
        }
        return parameters;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91611(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97147[i4 + i5]) ^ (((long) i5) * f97150)) ^ ((long) c3));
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
    static /* synthetic */ String m91612(DependencyHolder dependencyHolder) {
        int i3 = f97149 + 83;
        f97148 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91603(dependencyHolder);
        }
        m91603(dependencyHolder);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ JSONObject m91613(PreloadedVastData preloadedVastData) {
        int i3 = f97148 + 1;
        f97149 = i3 % 128;
        int i4 = i3 % 2;
        JSONObject jSONObjectM91610 = m91610(preloadedVastData);
        if (i4 != 0) {
            int i5 = 31 / 0;
        }
        f97149 = (f97148 + 71) % 128;
        return jSONObjectM91610;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ PreloadedVastData m91614(DependencyHolder dependencyHolder) {
        f97149 = (f97148 + 41) % 128;
        PreloadedVastData preloadedVastDataM91606 = m91606(dependencyHolder);
        int i3 = f97148 + 13;
        f97149 = i3 % 128;
        if (i3 % 2 == 0) {
            return preloadedVastDataM91606;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static PlacementController m91615(HyprMXController hyprMXController) {
        int i3 = f97149 + 119;
        f97148 = i3 % 128;
        if (i3 % 2 != 0) {
            return hyprMXController.getPlacementController();
        }
        hyprMXController.getPlacementController();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91616(OfferCacheEntity offerCacheEntity) {
        int i3 = f97149 + 65;
        f97148 = i3 % 128;
        int i4 = i3 % 2;
        String str = offerCacheEntity.clickThroughUrl;
        if (i4 == 0) {
            throw null;
        }
        int i5 = f97149 + 71;
        f97148 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static List<WebTrafficObject.WebTrafficURL> m91617(WebTrafficObject webTrafficObject) {
        int i3 = f97149 + 39;
        f97148 = i3 % 128;
        int i4 = i3 % 2;
        List<WebTrafficObject.WebTrafficURL> list = webTrafficObject.urls;
        if (i4 == 0) {
            throw null;
        }
        int i5 = f97149 + 67;
        f97148 = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91611((char) (TextUtils.indexOf("", "") + 47165), 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 864 - TextUtils.indexOf("", "")).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91605((WebTrafficObject) list.get(0));
            }
        });
        map.put(m91611((char) (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getScrollBarSize() >> 8) + 28, 887 - TextUtils.indexOf("", "")).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91604((OfferCacheEntity) list.get(0));
            }
        });
        map.put(m91611((char) (TextUtils.lastIndexOf("", '0') + 22936), View.combineMeasuredStates(0, 0) + 9, 916 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91609((Ad) list.get(0));
            }
        });
        map.put(m91611((char) (Color.rgb(0, 0, 0) + 16777216), 19 - TextUtils.lastIndexOf("", '0', 0, 0), 924 - View.combineMeasuredStates(0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91608((String) list.get(0));
            }
        });
        map.put(m91611((char) (ViewConfiguration.getTapTimeout() >> 16), 27 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 944 - View.resolveSize(0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91599();
            }
        });
        map.put(m91611((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 16 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 971).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91612((DependencyHolder) list.get(0));
            }
        });
        map.put(m91611((char) (22017 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 22, TextUtils.getTrimmedLength("") + 987).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91607((HyprMXController) list.get(0));
            }
        });
        map.put(m91611((char) (57246 - TextUtils.getTrimmedLength("")), 16 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1009 - View.MeasureSpec.getMode(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91614((DependencyHolder) list.get(0));
            }
        });
        map.put(m91611((char) (14521 - (ViewConfiguration.getPressedStateDuration() >> 16)), 14 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + IronSourceError.ERROR_RV_LOAD_DURING_LOAD).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.br.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13041br.m91613((PreloadedVastData) list.get(0));
            }
        });
        f97148 = (f97149 + 125) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x0544  */
    /* JADX WARN: Code duplicated, block: B:49:0x024f  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int iHashCode = str.hashCode();
        byte b3 = Ascii.f52490SO;
        switch (iHashCode) {
            case -2118473762:
                if (!str.equals(m91611((char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 54639), ExpandableListView.getPackedPositionGroup(0L) + 6, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -2115661176:
                if (!str.equals(m91611((char) (54997 - AndroidCharacter.getMirror('0')), 30 - (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getKeyRepeatDelay() >> 16) + IronSourceError.ERROR_CODE_INIT_FAILED).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case -2082076211:
                if (!str.equals(m91611((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 28 - (Process.myTid() >> 22), 763 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    f97148 = (f97149 + 79) % 128;
                    b3 = Ascii.f52484GS;
                }
                break;
            case -2060981001:
                if (!str.equals(m91611((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), View.resolveSize(0, 0) + 16, 61 - TextUtils.indexOf("", "", 0)).intern())) {
                    b3 = -1;
                } else {
                    f97148 = (f97149 + 91) % 128;
                    b3 = 4;
                }
                break;
            case -1783324338:
                if (!str.equals(m91611((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 61621), 54 - View.MeasureSpec.makeMeasureSpec(0, 0), 226 - View.resolveSizeAndState(0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -1711062568:
                if (!str.equals(m91611((char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 52297), ExpandableListView.getPackedPositionGroup(0L) + 31, 110 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1632261541:
                if (!str.equals(m91611((char) View.getDefaultSize(0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 13, (Process.myPid() >> 22) + 661).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case -1625751435:
                if (!str.equals(m91611((char) (10901 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 65, 396 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                }
                break;
            case -1429076201:
                if (!str.equals(m91611((char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), (-16777188) - Color.rgb(0, 0, 0), 633 - ((Process.getThreadPriority(0) + 20) >> 6)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case -1345825871:
                if (!str.equals(m91611((char) (43277 - ExpandableListView.getPackedPositionGroup(0L)), 16 - View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 94).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1289932600:
                if (!str.equals(m91611((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 16 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), TextUtils.indexOf("", "", 0) + 554).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case -1102538544:
                if (!str.equals(m91611((char) (View.resolveSizeAndState(0, 0, 0) + 21236), 25 - ((byte) KeyEvent.getModifierMetaStateMask()), 718 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case -1056910325:
                if (!str.equals(m91611((char) Color.red(0), 62 - Process.getGidForName(""), ExpandableListView.getPackedPositionType(0L) + 141).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -793729563:
                if (!str.equals(m91611((char) (ExpandableListView.getPackedPositionChild(0L) + 1), 22 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0') + InterfaceC13347c3.c.b.f99507f).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97149 + 59;
                    f97148 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = 9;
                    } else {
                        b3 = Ascii.f52492US;
                    }
                }
                break;
            case -684201479:
                if (!str.equals(m91611((char) (47053 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), TextUtils.getCapsMode("", 0, 0) + 20, (ViewConfiguration.getEdgeSlop() >> 16) + 743).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case -411143178:
                if (!str.equals(m91611((char) TextUtils.getOffsetBefore("", 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 56, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 304).intern())) {
                    b3 = -1;
                } else {
                    f97148 = (f97149 + 91) % 128;
                    b3 = Ascii.f52482FF;
                }
                break;
            case -352824194:
                if (!str.equals(m91611((char) View.combineMeasuredStates(0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 17, KeyEvent.keyCodeFromString("") + 77).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -58290677:
                if (!str.equals(m91611((char) (29393 - TextUtils.indexOf((CharSequence) "", '0')), ((Process.getThreadPriority(0) + 20) >> 6) + 24, 483 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -52302939:
                if (!str.equals(m91611((char) (4097 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 51 - MotionEvent.axisFromString(""), 812 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case -48720897:
                if (!str.equals(m91611((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 24, 280 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_INFO_CHANGED /* 2115 */:
                if (!str.equals(m91611((char) (TextUtils.getTrimmedLength("") + 48111), 2 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 59).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 5206681:
                if (!str.equals(m91611((char) (16171 - TextUtils.indexOf("", "")), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 21, 790 - ExpandableListView.getPackedPositionChild(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 99044255:
                if (!str.equals(m91611((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), TextUtils.indexOf((CharSequence) "", '0', 0) + 14, TextUtils.getTrimmedLength("") + 46).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 217655834:
                if (!str.equals(m91611((char) (42719 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 16 - View.MeasureSpec.getMode(0), KeyEvent.normalizeMetaState(0) + 30).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 748493318:
                if (!str.equals(m91611((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), TextUtils.lastIndexOf("", '0') + 20, TextUtils.indexOf((CharSequence) "", '0', 0) + 675).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 902272186:
                if (!str.equals(m91611((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 48439), 25 - Color.green(0), 608 - Color.green(0)).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97149 + 61;
                    f97148 = i4 % 128;
                    b3 = i4 % 2 != 0 ? Ascii.SYN : (byte) 68;
                }
                break;
            case 1056638846:
                if (!str.equals(m91611((char) ((-1) - ImageFormat.getBitsPerPixel(0)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 34, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 362).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1527993897:
                if (!str.equals(m91611((char) KeyEvent.keyCodeFromString(""), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 16, 537 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    f97148 = (f97149 + 69) % 128;
                    b3 = Ascii.DC2;
                }
                break;
            case 1564846544:
                if (!str.equals(m91611((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 24 - TextUtils.indexOf("", "", 0), TextUtils.indexOf((CharSequence) "", '0', 0) + 461).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1575934042:
                if (!str.equals(m91611((char) (Color.red(0) + 19615), View.MeasureSpec.getMode(0) + 24, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 693).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 1775126662:
                if (!str.equals(m91611((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 13 - (ViewConfiguration.getDoubleTapTimeout() >> 16), TextUtils.lastIndexOf("", '0', 0, 0) + 571).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 1872662391:
                if (!str.equals(m91611((char) ((Process.myTid() >> 22) + 4276), 25 - TextUtils.getCapsMode("", 0, 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 584).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                int i5 = f97148 + 31;
                f97149 = i5 % 128;
                if (i5 % 2 == 0) {
                    return HyprMX.class;
                }
                throw null;
            case 1:
                return HyprMXController.class;
            case 2:
                return PlacementType.class;
            case 3:
                return Ad.class;
            case 4:
                return DependencyHolder.class;
            case 5:
                return PreloadedVastData.class;
            case 6:
                return HyprMXProperties.class;
            case 7:
            case 8:
                return HyprMXWebViewWithClosableNavBar.class;
            case 9:
            case 10:
                return HyprMXNoOffersActivity.class;
            case 11:
            case 12:
                return HyprMXOfferViewerActivity.class;
            case 13:
            case 14:
                return HyprMXRequiredInformationActivity.class;
            case 15:
                return HyprMXBaseViewController.class;
            case 16:
                return HyprMXVastViewController.class;
            case 17:
                return HyprMXWebTrafficViewController.class;
            case 18:
                return OfferCacheEntity.class;
            case 19:
                return WebTrafficObject.class;
            case 20:
                return WebTrafficObject.WebTrafficURL.class;
            case 21:
                return HyprMXLearnMoreController.class;
            case 22:
                return HyprMXMraidViewController.class;
            case 23:
                return HyprMXOfferWebViewController.class;
            case 24:
                return HyprMXWebView.class;
            case 25:
                return HyprMXWebViewClient.class;
            case 26:
                return OfferViewerHandler.class;
            case 27:
                return OfferViewerHandler.OfferViewerHandlerListener.class;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return HyprMXSkipController.class;
            case 29:
                return HyprMXSkipController.Listener.class;
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return HyprMXBrowserActivity.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97149 = (f97148 + 97) % 128;
        try {
            try {
                String str = (String) com.hyprmx.android.BuildConfig.class.getDeclaredField(m91611((char) ((KeyEvent.getMaxKeyCode() >> 16) + 45003), 12 - (Process.myTid() >> 22), Process.myTid() >> 22).intern()).get(null);
                int i3 = f97148 + 51;
                f97149 = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 31 / 0;
                }
                return str;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return C13203hr.m92755().m92757().m92851(com.hyprmx.android.BuildConfig.class, m91611((char) (24616 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (Process.myTid() >> 22) + 12, 12 - KeyEvent.keyCodeFromString("")).intern());
        }
    }
}
