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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.c.f;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Tap;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.external.VideoContentListenerAdapter;
import com.fyber.inneractive.sdk.mraid.IAMraidKit;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IArichMediaVideoView;
import com.fyber.inneractive.sdk.video.IAVideoKit;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bn */
/* JADX INFO: loaded from: classes2.dex */
public final class C13037bn extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static long f97089 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97090 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f97091 = null;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97092 = 1;

    static {
        char[] cArr = new char[1352];
        ByteBuffer.wrap("\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ&ärá½ß\u0013ÝQÚ¾Ø\u001cÖFÓ\u0095ÑöÏ^Ì©ÊøÈ]Å\u0097ÃÓÁ\\¾\u0098¼ðº0·\u009aµÔ³4\u0000cýÂû7ù)öÒô\u0018òlïÞí\u001aë;è«æ\u0001ärá¬ß\u0004ÝBÚ³Ø\tÖCÓ¡ÑáÏ\u001fÌ\u00adÊïÈSÅËÃóÁ\\¾\u0098¼ðº0·\u009aµÔ³$°\u009f®Ô¬zªH§À¥5£m Ç\u009e\u0003\u009cl\u0099È\u0097\u0000\u0095`\u0092¦\u00909\u008es\u008b¾\u0089\u0012\u0087V\u0084¿\u0082\u001f\u0080G}\u009a{÷y]v¨tÿr\\o\u0094mÒk#h\u0099fód1a\u009d_Õ]7ôæ\tl\u000f\u009b\rÍ\u0002i\u0000¯\u0006Â\u001b`\u0019®\u001fÌ\u001c\b\u0012\u0086\u0010Æ\u0015\n+µ)ÿ.\u001c, \"à'\u001d%E;ß8\u0015>e<ô1>7T5æJ*HBN\u0090h¡\u0095\u0000\u0093õ\u0091ë\u009e\u0010\u009cÚ\u009a®\u0087\u001c\u0085Ø\u0083ù\u0080i\u008eÃ\u008c°\u0089n·Æµ\u0080²q°Ë¾\u0081»c¹#§Ý¤o¢- \u0091\u00ad\t«1©\u009eÖZÔ2ÒòßXÝ\u0016ÛæØ]Æ\u0016Ä¸Â\u008aÏ\u0002Í÷Ë¯È\u0005öÁô®ñ\nÿÂý¢údøôæªãdáÙï\u0095ìpêÎè\u008c\u0015\u007f\u0013)\u0011±\u001ey\u001c\u000f\u001a\u0098\u0007P\u00058\u0003ô\u0000F\u000e,\fü\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ=äuáªß\u001eÝnÚµØ\u0019ÖCÓ¶ÑÒÏXÌºÊîÈWÅµÃþÁ^¾\u0095¼üº4·²µÃ³9°\u0093®Ñ¬=ªu§×¥\u0018£g Ç\u009e\u0007\u0000cýÂû7ù)öÒô\u0018òlïÞí\u001aë;è«æ\u0001ärá¬ß\u0004ÝBÚ³Ø\tÖCÓ¡ÑáÏ\u001fÌ\u00adÊïÈSÅËÃóÁ\\¾\u0098¼ðº0·\u009aµÔ³$°\u009f®Ô¬zªH§À¥5£m Ç\u009e\u0003\u009cl\u0099È\u0097\u0000\u0095`\u0092¦\u0090\"\u008et\u008b©\u0089\u001f\u0087i\u0084´\u0082\u001a\u0080B}¹{Óy[v»térVo¶mÿk!h\u0094fÿd5aµ_Â]:Z\u0092XÞV<TvQÖO\u001fMfJÄH\u0006\u0086Ô{^}©\u007fÿp[r\u009dtðiRk\u009cmþn:`³båg\u0007Y\u009b[Ñ\\9Úø'r!\u0085#Ó,w.±(Ü5~7°1Ò2\u0016<\u009f>É;*\u0005¢\u0007ã\u0000\u0014\u0002©\fè\t\u0012\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ.äxá\u009bß\u0013ÝMÚ´Ø\u0018ÖXÓ²Ñö'aÚëÜ\u001cÞJÑîÓ(ÕEÈçÊ)ÌKÏ\u008fÁ\nÃQÆ\u0085ø7újý\u008cÿ<ñmô\u0091öâèxë\u009bíÆ\u0000Iýìû\u0019ùhöÚô\u0007ògïÜí%ëtè¬æ\u000eä{á¬ß\u0004\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ,äsá§ß\u0002ÝFÚ¾Ø\tÖiÓ¸ÑêÏEÌ¬ÊäÈTÅ\u0089Ã÷ÁM²lOæI\u0011KGDãF%@H]ê_$YFZ\u0082T\u001fVWS\u0085m'oEh\u009aj6d{a\u0080cÎ}x~\u0097xËzo\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ.äxá\u009fß\u001fÝFÚ§Ø(ÖDÓ¾ÑðÏrÌ±ÊåÈLÅ\u0097ÃýÁS¾\u0080¼üº4\u0099ïdyb\u0089`ÉoJm²kÇvqt¾rÎq\u0001\u007f\u0081}ßx\u0003F©\u0000EýÛû?ùiöÀô\u0012òBïÒí\u001bëaè§æ\u0001äyá»÷\\ÄC9É?>=h2Ì0\n6g+Å)\u000b/i,\u00ad\"# c%¯\u001b\u0010\u0019Z\u001e¹\u001c\u0005\u0012E\u0017¸\u0015à\u000bm\b½\u000eå\fW\u0001\u0080\u0007Û\u0005Zz\u0088xç~)s\u0097qÞw\u0004t\u009fjÃh*nycËa=gndÚZ\u001a\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ)äiá¥ß\u001aÝPÚ³Ø\u000fÖOÓ²ÑêÏpÌºÊÎÈNÅ\u0080ÃüÁK¾\u009f¼Õº/·\u0080µÔ³(°\u0094®Â¬&\u0000VýÄû>ùböÛô\"òaïÕí\u001cëpè¬æ\u001bäPá ß\u0005ÝWÚµØ\u0013ÖOÓ¥\u0000IýÃû.ùböÆô\u000fòoï×í*ëgè\u00adæ\u0018äoá¬ß\u0004ÝoÚ¹Ø\u000eÖ^Ó²ÑêÏTÌ¬\u0000TýÌû*\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ)äiá¥ß\u001aÝPÚ³Ø\u000fÖOÓ²ÑêÏpÌºÊÎÈNÅ\u0080ÃüÁK¾\u009f¼Õº/·\u0080µÔ³(°\u0094®Â¬&ª@§Ê¥:£x Á\u009e\u0007\u009c}#]Þ×Ø ÚvÕÒ×\u0014ÑyÌÛÎ\u0015ÈwË³Å=Ç}Â±ü\u000eþDù§û\u001bõ[ð¦òþìpï¤éöëXæ²àéâE\u009d\u008c\u009fÿ\u0099=\u0094\u008b\u0096Ø\u0090<\u0093\u009c\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ.äxá\u009fß\u001fÝFÚ§Ø+ÖCÓ³ÑáÏ^Ì\u009dÊäÈVÅ\u0091Ã÷ÁQ¾\u0098¼Úº)·\u009dµÔ³?°\u0095®Ë¬8ªd§Ü\u0000EýÛû?ùiöÀô\u0012òBïÒí\u001bëaè§æ\u0001äyá»ß7ÝGÚ±Ø\rÖ^Ó²Ñö\u0000VýÄû>ùböÛô\"òaïÕí\u001cëpè¬æ\u001bäPá ß\u0005ÝWÚµØ\u0013ÖOÓ¥ÑÅÏUÌ¿ÊûÈLÅ\u0080Ãàé\u009e\u0014;\u0012À\u0010¢\u001f\u0002\u001dß\u001b½\u0006'\u0004Ö\u0002¶§\\Zù\\\"^`QÀS\u001dU\u007fHùJ\u0018LbO\u0081A\u0013ClF«x zY}«\u007f\u001cqMt\u00advýhHk®mì\u0000Iýìû\fùnöÐô\u0004òaïðí\u0001ëa\u0002ÍÿDù®ûñôUö\u0096ðùíVï\u0083éÿê\u0002ä\u008aæìã,\u0000Iýìû(ùnö×ô\tòCïÞí\fë|è£æ9äuá\u00adß\u0013ÝLÚ\u0086Ø\u0014ÖOÓ \u0000BýÌû)ùböâô\bòjïÞí\u0007ëCè«æ\näká\u0085ß\u001fÝPÚ¤Ø\u0018ÖDÓ²Ñöö½\u000b7\rÀ\u000f\u0096\u00002\u0002ô\u0004\u0099\u0019;\u001bõ\u001d\u0097\u001eS\u0010Ý\u0012\u009d\u0017Q)î+¤,G.û »%F'\u001e9\u0084:N<:>º3t5\b7¿HkJ!LÛAtC EÜF`X6ZÒ\\¢Q3SÛU\u0094V\bhûj\u008bo:aøc\u0091dDfíx\u0086}P\u007fÇq±rQtë\u0000IýÃû4ùböÆô\u0000òmïÏí\u0001ëcè§æ.äxá\u009fß\u001fÝFÚ§Ø8Ö\\Ó²ÑêÏEÌ\u00adÊÇÈQÅ\u0096ÃæÁZ¾\u0082¼üº4·¤µÉ³9°\u0092®î¬9ªq§Ü¥>£{ Æ\u009e\u000b\u009c`\u0099Ò\u0097-\u0095w\u0092·\u0090\u0011\u0000gýÈû.ùDöÁô\u0013ò|ïÞí\u0006ëaè\u0092æ\u001däsáªß\u0013ÝPÚ£Ø\u0018ÖNÓ\u0085ÑáÏ@Ì«ÊîÈKÅ\u0091\\ö¡Y§¿¥ÅªU¨\u009f®ë³c±\u009ds\u0088\u008e'\u0088Á\u008a©\u0085?\u0087Í\u0081\u008e\u009c:\u009eó\u0098\u009f\u009bC\u0095ô\u0000iýÞû\u001cùröØô\rò}ïØí\u001aëpè§æ\u0001ä]á\u00ad\u0000iýÞû\fùnöÐô\u0004òaïúí\f¯\bR§TAV+Y·[g]\u0002@¿BSD\u0012GßIoK\u0006NÁpqr\u0019uÍw~\u0000gýÈû.ùKöÕô\u0018òaïÎí\u001c\u0090$m\u008bkmi\u0017f\u0092dNb(\u007f\u009b}_{3xåvyt1qãOAM#JüHPF\u001dCæA¨_\u001e\\ñZ\u00adX\t\u0000gýÈû.ùTöÑô\ròkïØí\u001cëpè¦æ,äsá§ß\u0002ÝFÚ¾Ø\tÖiÓ¸ÑêÏEÌ¬ÊäÈTÅ\u0089Ã÷ÁM\u0000gýÈû.ùBöÂô\u0004ò`ïÏí\u001bëYè«æ\u001cähá¬ß\u0018ÝFÚ¢\u0000sýÈû.ùBöÂô\u0004ò`ïÏí\u001bëYè«æ\u001cähá¬ß\u0018ÝFÚ¢åÍ\u0018b\u001e\u0084\u001cì\u0013z\u0011\u0098\u0017Ô\n~\b¶\u0000gýÈû.ùRöÚô\bòzïÿí\u0001ëfè²æ\u0003ä}á°ß\"ÝZÚ Ø\u0018ÖoÓ¹ÑñÏ\\\u0000gýÈû.ùJöÆô\u0000ògïßí*ëtè¬æ\u0001äyá»ß ÝJÚµØ\nÖcÓ³\u0000gýÈû.ùNöÙô\u0011ò|ïÞí\u001bëfè«æ\u0000ärá\u008dß\u0017ÝWÚ±Ø9ÖEÓºÑåÏXÌ°Ñå,O*¢(î'J%\u009e#ö>^<\u0090:ð9/7\u008fèO\u0015ï\u0013\u0017\u0011@\u001eä\u001c!\u001aL\u0007è\u0005.CÚ¾h¸\u0088ºÓµw\u0000Býìû\u0014ùIöñô3\u0000Rýèû\rùFöæô%òKïÿ\u0000Sýüû\u000fùFöæô$\u0000Výèû\bùSöýô\"òOï÷ñ\u000e\f¢\nV\b\f\u0007«\u0005g\u0003\u0010".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1352);
        f97091 = cArr;
        f97089 = -3359989437392880211L;
    }

    public C13037bn(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭴ */
    private static String m91519(InneractiveAdSpot inneractiveAdSpot) {
        int i3 = f97090 + 101;
        f97092 = i3 % 128;
        int i4 = i3 % 2;
        f adContent = inneractiveAdSpot.getAdContent();
        if (i4 == 0) {
            adContent.getClickThroughUrl();
            throw null;
        }
        String clickThroughUrl = adContent.getClickThroughUrl();
        f97090 = (f97092 + 25) % 128;
        return clickThroughUrl;
    }

    /* JADX INFO: renamed from: ﮉ */
    private static InneractiveUnitController m91520(InneractiveAdSpot inneractiveAdSpot) {
        int i3 = f97090 + 41;
        f97092 = i3 % 128;
        if (i3 % 2 == 0) {
            inneractiveAdSpot.getSelectedUnitController();
            throw null;
        }
        InneractiveUnitController selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
        f97090 = (f97092 + 27) % 128;
        return selectedUnitController;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ int m91521() {
        f97090 = (f97092 + 105) % 128;
        int iM91524 = m91524();
        int i3 = f97092 + 59;
        f97090 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 90 / 0;
        }
        return iM91524;
    }

    /* JADX INFO: renamed from: ﮐ */
    private static boolean m91522(InneractiveAdSpot inneractiveAdSpot) {
        int i3 = f97090 + 85;
        f97092 = i3 % 128;
        int i4 = i3 % 2;
        f adContent = inneractiveAdSpot.getAdContent();
        if (i4 != 0) {
            return adContent.isVideoAd();
        }
        adContent.isVideoAd();
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    private static boolean m91523(InneractiveAdSpot inneractiveAdSpot) {
        int i3 = f97092 + 89;
        f97090 = i3 % 128;
        int i4 = i3 % 2;
        boolean zIsFullscreenAd = inneractiveAdSpot.getAdContent().isFullscreenAd();
        if (i4 != 0) {
            int i5 = 26 / 0;
        }
        return zIsFullscreenAd;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static int m91524() {
        int i3 = f97090 + 93;
        f97092 = i3 % 128;
        if (i3 % 2 != 0) {
            return R.id.inneractive_webview_mraid;
        }
        int i4 = 80 / 0;
        return R.id.inneractive_webview_mraid;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ InneractiveUnitController m91525(InneractiveAdSpot inneractiveAdSpot) {
        f97092 = (f97090 + BuildConfig.API_LEVEL) % 128;
        InneractiveUnitController inneractiveUnitControllerM91520 = m91520(inneractiveAdSpot);
        f97092 = (f97090 + 11) % 128;
        return inneractiveUnitControllerM91520;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    /* JADX INFO: renamed from: ﱡ */
    private static Enum m91526(String str) {
        int i3 = f97090 + 113;
        f97092 = i3 % 128;
        byte b3 = 2;
        if (i3 % 2 == 0) {
            str.hashCode();
            throw null;
        }
        switch (str.hashCode()) {
            case -2032180703:
                if (!str.equals(m91547((char) (61770 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), TextUtils.getCapsMode("", 0, 0) + 7, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1344).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1841345251:
                if (!str.equals(m91547((char) (KeyEvent.getMaxKeyCode() >> 16), '6' - AndroidCharacter.getMirror('0'), 1331 - View.resolveSize(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1372958932:
                if (!str.equals(m91547((char) (TextUtils.indexOf("", "", 0) + 53676), 12 - TextUtils.getOffsetBefore("", 0), 1291 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97090 + 55;
                    f97092 = i4 % 128;
                    b3 = i4 % 2 != 0 ? (byte) 0 : (byte) 1;
                }
                break;
            case -1201514634:
                if (!str.equals(m91547((char) TextUtils.indexOf("", "", 0, 0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 7, 1337 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97092 + 33;
                    f97090 = i5 % 128;
                    b3 = i5 % 2 == 0 ? (byte) 6 : Ascii.DEL;
                }
                break;
            case -77725029:
                if (!str.equals(m91547((char) (59395 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), ExpandableListView.getPackedPositionChild(0L) + 10, Color.blue(0) + IronSourceConstants.RV_AD_UNIT_CAPPED).intern())) {
                    b3 = -1;
                } else {
                    f97092 = (f97090 + 89) % 128;
                }
                break;
            case 73622449:
                if (!str.equals(m91547((char) (17302 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 4 - MotionEvent.axisFromString(""), 1312 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                }
                break;
            case 543046670:
                if (!str.equals(m91547((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), 8 - View.MeasureSpec.getMode(0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1323).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1951953708:
                if (!str.equals(m91547((char) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 6, 1316 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return UnitDisplayType.INTERSTITIAL;
            case 1:
                return UnitDisplayType.LANDSCAPE;
            case 2:
                return UnitDisplayType.MRECT;
            case 3:
                return UnitDisplayType.BANNER;
            case 4:
                return UnitDisplayType.REWARDED;
            case 5:
                return UnitDisplayType.SQUARE;
            case 6:
                return UnitDisplayType.VERTICAL;
            case 7:
                return UnitDisplayType.DEFAULT;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﺙ */
    private static InneractiveAdRequest m91527(InneractiveAdSpot inneractiveAdSpot) {
        f97090 = (f97092 + 23) % 128;
        InneractiveAdRequest currentProcessedRequest = inneractiveAdSpot.getCurrentProcessedRequest();
        int i3 = f97090 + 75;
        f97092 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
        }
        return currentProcessedRequest;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static Object m91528(InneractiveAdSpot inneractiveAdSpot) {
        int i3 = f97090 + 1;
        f97092 = i3 % 128;
        if (i3 % 2 != 0) {
            return inneractiveAdSpot.getAdContent();
        }
        inneractiveAdSpot.getAdContent();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static InneractiveAdSpot m91529(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        f97090 = (f97092 + 57) % 128;
        InneractiveAdSpot adSpot = inneractiveAdViewUnitController.getAdSpot();
        f97090 = (f97092 + 51) % 128;
        return adSpot;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91530(InneractiveAdRequest inneractiveAdRequest) {
        f97092 = (f97090 + InterfaceC13347c3.d.b.f99516g) % 128;
        String spotId = inneractiveAdRequest.getSpotId();
        int i3 = f97090 + 13;
        f97092 = i3 % 128;
        if (i3 % 2 != 0) {
            return spotId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91531(InneractiveAdSpot inneractiveAdSpot) {
        int i3 = f97092 + 55;
        f97090 = i3 % 128;
        if (i3 % 2 != 0) {
            m91519(inneractiveAdSpot);
            throw null;
        }
        String strM91519 = m91519(inneractiveAdSpot);
        int i4 = f97090 + 9;
        f97092 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return strM91519;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ InneractiveContentController.EventsListener m91532(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        int i3 = f97090 + 81;
        f97092 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91542(inneractiveFullscreenVideoContentController);
        }
        m91542(inneractiveFullscreenVideoContentController);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ Object m91533(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        int i3 = f97090 + 81;
        f97092 = i3 % 128;
        if (i3 % 2 == 0) {
            m91539(inneractiveFullscreenAdActivity);
            throw null;
        }
        Object objM91539 = m91539(inneractiveFullscreenAdActivity);
        int i4 = f97092 + 25;
        f97090 = i4 % 128;
        if (i4 % 2 == 0) {
            return objM91539;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ Object m91534(InneractiveAdSpot inneractiveAdSpot) {
        f97092 = (f97090 + 93) % 128;
        Object objM91528 = m91528(inneractiveAdSpot);
        f97092 = (f97090 + 45) % 128;
        return objM91528;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ Object m91535(InneractiveUnitController inneractiveUnitController) {
        int i3 = f97090 + InterfaceC13347c3.d.b.f99513d;
        f97092 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91543(inneractiveUnitController);
        }
        m91543(inneractiveUnitController);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91536(ImpressionData impressionData) {
        f97090 = (f97092 + 85) % 128;
        String strM91548 = m91548(impressionData);
        f97090 = (f97092 + 51) % 128;
        return strM91548;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m91537(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        int i3 = f97090 + 99;
        f97092 = i3 % 128;
        int i4 = i3 % 2;
        inneractiveContentController.setEventsListener(eventsListener);
        if (i4 == 0) {
            int i5 = 19 / 0;
        }
        int i6 = f97090 + 11;
        f97092 = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Enum m91538(String str) {
        int i3 = f97092 + 41;
        f97090 = i3 % 128;
        if (i3 % 2 != 0) {
            m91526(str);
            throw null;
        }
        Enum enumM91526 = m91526(str);
        int i4 = f97092 + 19;
        f97090 = i4 % 128;
        if (i4 % 2 == 0) {
            return enumM91526;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static Object m91539(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        f97092 = (f97090 + 47) % 128;
        ViewGroup layout = inneractiveFullscreenAdActivity.getLayout();
        int i3 = f97090 + 85;
        f97092 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 60 / 0;
        }
        return layout;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ boolean m91540(InneractiveAdSpot inneractiveAdSpot) {
        f97092 = (f97090 + 5) % 128;
        boolean zM91523 = m91523(inneractiveAdSpot);
        int i3 = f97092 + 73;
        f97090 = i3 % 128;
        if (i3 % 2 == 0) {
            return zM91523;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ InneractiveAdSpot m91541(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        int i3 = f97092 + 1;
        f97090 = i3 % 128;
        int i4 = i3 % 2;
        InneractiveAdSpot inneractiveAdSpotM91529 = m91529(inneractiveAdViewUnitController);
        if (i4 != 0) {
            int i5 = 34 / 0;
        }
        f97090 = (f97092 + 95) % 128;
        return inneractiveAdSpotM91529;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static InneractiveContentController.EventsListener m91542(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        int i3 = f97092 + 87;
        f97090 = i3 % 128;
        int i4 = i3 % 2;
        InneractiveContentController.EventsListener eventsListener = inneractiveFullscreenVideoContentController.getEventsListener();
        if (i4 != 0) {
            int i5 = 76 / 0;
        }
        return eventsListener;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static Object m91543(InneractiveUnitController inneractiveUnitController) {
        f97092 = (f97090 + 105) % 128;
        InneractiveContentController selectedContentController = inneractiveUnitController.getSelectedContentController();
        f97092 = (f97090 + 41) % 128;
        return selectedContentController;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91544(InneractiveAdRequest inneractiveAdRequest) {
        f97090 = (f97092 + 69) % 128;
        String strM91530 = m91530(inneractiveAdRequest);
        f97092 = (f97090 + 15) % 128;
        return strM91530;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ boolean m91545(InneractiveAdSpot inneractiveAdSpot) {
        int i3 = f97092 + 59;
        f97090 = i3 % 128;
        int i4 = i3 % 2;
        boolean zM91522 = m91522(inneractiveAdSpot);
        if (i4 != 0) {
            int i5 = 38 / 0;
        }
        return zM91522;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ InneractiveAdRequest m91546(InneractiveAdSpot inneractiveAdSpot) {
        f97092 = (f97090 + InterfaceC13347c3.d.b.f99516g) % 128;
        InneractiveAdRequest inneractiveAdRequestM91527 = m91527(inneractiveAdSpot);
        f97090 = (f97092 + InterfaceC13347c3.d.b.f99516g) % 128;
        return inneractiveAdRequestM91527;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91547(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97091[i4 + i5]) ^ (((long) i5) * f97089)) ^ ((long) c3));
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

    /* JADX INFO: renamed from: ﾒ */
    private static String m91548(ImpressionData impressionData) {
        f97090 = (f97092 + 89) % 128;
        String advertiserDomain = impressionData.getAdvertiserDomain();
        f97090 = (f97092 + 119) % 128;
        return advertiserDomain;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91549(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        int i3 = f97092 + 121;
        f97090 = i3 % 128;
        int i4 = i3 % 2;
        m91537(inneractiveContentController, eventsListener);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91547((char) KeyEvent.getDeadChar(0, 0), Color.green(0) + 26, 1033 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91546((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m91547((char) ((KeyEvent.getMaxKeyCode() >> 16) + 23697), 8 - ImageFormat.getBitsPerPixel(0), AndroidCharacter.getMirror('0') + 1011).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91544((InneractiveAdRequest) list.get(0));
            }
        });
        map.put(m91547((char) (29679 - Drawable.resolveOpacity(0, 0)), 12 - ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getScrollBarSize() >> 8) + 1068).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91534((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m91547((char) Color.green(0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 13, TextUtils.indexOf("", "") + 1080).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13037bn.m91540((InneractiveAdSpot) list.get(0)));
            }
        });
        map.put(m91547((char) TextUtils.indexOf("", ""), '9' - AndroidCharacter.getMirror('0'), 1095 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.15
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13037bn.m91545((InneractiveAdSpot) list.get(0)));
            }
        });
        map.put(m91547((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 44911), 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0) + 1104).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.13
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91531((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m91547((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 8, 1121 - (Process.myTid() >> 22)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.11
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91533((InneractiveFullscreenAdActivity) list.get(0));
            }
        });
        map.put(m91547((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 36932), ExpandableListView.getPackedPositionType(0L) + 25, (ViewConfiguration.getTouchSlop() >> 8) + 1130).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.14
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91525((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m91547((char) Color.argb(0, 0, 0, 0), View.MeasureSpec.getSize(0) + 28, 1156 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.12
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91535((InneractiveUnitController) list.get(0));
            }
        });
        map.put(m91547((char) TextUtils.getCapsMode("", 0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 16, 1183 - Color.red(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91532((InneractiveFullscreenVideoContentController) list.get(0));
            }
        });
        map.put(m91547((char) View.resolveSize(0, 0), TextUtils.indexOf("", "", 0) + 17, TextUtils.indexOf("", "", 0, 0) + 1200).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13037bn.m91549((InneractiveContentController) list.get(0), (InneractiveContentController.EventsListener) list.get(1));
                return null;
            }
        });
        map.put(m91547((char) (58794 - TextUtils.indexOf("", "")), (KeyEvent.getMaxKeyCode() >> 16) + 9, View.resolveSizeAndState(0, 0, 0) + 1217).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91541((InneractiveAdViewUnitController) list.get(0));
            }
        });
        map.put(m91547((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 21, 1225 - TextUtils.lastIndexOf("", '0', 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91538((String) list.get(0));
            }
        });
        map.put(m91547((char) TextUtils.getTrimmedLength(""), Drawable.resolveOpacity(0, 0) + 20, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1247).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Integer.valueOf(C13037bn.m91521());
            }
        });
        map.put(m91547((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 23, 1268 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13037bn.m91536((ImpressionData) list.get(0));
            }
        });
        f97092 = (f97090 + 37) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x002f  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int i3 = f97090 + 49;
        f97092 = i3 % 128;
        byte b3 = 2;
        if (i3 % 2 == 0) {
            str.hashCode();
            throw null;
        }
        switch (str.hashCode()) {
            case -1764994669:
                if (!str.equals(m91547((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), 10 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 864).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case -1757761411:
                char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                int i4 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                b3 = Ascii.SUB;
                if (!str.equals(m91547(cResolveOpacity, i4 + 26, 803 - View.combineMeasuredStates(0, 0)).intern())) {
                    b3 = -1;
                }
                break;
            case -1751837367:
                if (!str.equals(m91547((char) (62639 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 31 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 104 - MotionEvent.axisFromString("")).intern())) {
                    b3 = -1;
                }
                break;
            case -1661930846:
                if (!str.equals(m91547((char) (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 80, TextUtils.indexOf("", "", 0, 0) + 247).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1611796569:
                if (!str.equals(m91547((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), TextUtils.getOffsetBefore("", 0) + 37, 580 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case -1452673136:
                if (!str.equals(m91547((char) (55986 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 20 - (ViewConfiguration.getEdgeSlop() >> 16), 344 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1264220508:
                if (!str.equals(m91547((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), TextUtils.getCapsMode("", 0, 0) + 31, 476 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1205203919:
                if (!str.equals(m91547((char) (50185 - MotionEvent.axisFromString("")), 44 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), View.resolveSize(0, 0) + 538).intern())) {
                    b3 = -1;
                } else {
                    f97092 = (f97090 + 25) % 128;
                    b3 = 17;
                }
                break;
            case -1190251081:
                if (!str.equals(m91547((char) (Color.argb(0, 0, 0, 0) + 8980), TextUtils.indexOf("", "", 0, 0) + 35, 708 - TextUtils.indexOf("", "")).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case -1115843213:
                if (!str.equals(m91547((char) (645 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), TextUtils.getOffsetAfter("", 0) + 14, (Process.myTid() >> 22) + 874).intern())) {
                    b3 = -1;
                } else {
                    f97090 = (f97092 + 123) % 128;
                    b3 = Ascii.f52488RS;
                }
                break;
            case -955341033:
                if (!str.equals(m91547((char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 59863), Color.green(0) + 10, (ViewConfiguration.getTapTimeout() >> 16) + 830).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case -758374370:
                if (!str.equals(m91547((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), Color.rgb(0, 0, 0) + 16777255, 743 - View.combineMeasuredStates(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97092 = (f97090 + InterfaceC13347c3.d.b.f99513d) % 128;
                    b3 = Ascii.CAN;
                }
                break;
            case -587023626:
                if (!str.equals(m91547((char) (ExpandableListView.getPackedPositionChild(0L) + 42774), 23 - ImageFormat.getBitsPerPixel(0), 840 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case -312786562:
                if (!str.equals(m91547((char) TextUtils.getTrimmedLength(""), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 33, ViewConfiguration.getMinimumFlingVelocity() >> 16).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -233888832:
                if (!str.equals(m91547((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 63220), 55 - TextUtils.indexOf("", "", 0, 0), (-16776287) - Color.rgb(0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case -50587944:
                if (!str.equals(m91547((char) (TextUtils.lastIndexOf("", '0', 0) + 39355), 14 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 508 - (Process.myPid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                if (str.equals(m91547((char) (63245 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), ExpandableListView.getPackedPositionChild(0L) + 538).intern())) {
                    b3 = Ascii.DLE;
                } else {
                    b3 = -1;
                }
                break;
            case 83843:
                if (!str.equals(m91547((char) View.combineMeasuredStates(0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2, 660 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97092 + 51;
                    f97090 = i5 % 128;
                    b3 = i5 % 2 == 0 ? Ascii.NAK : (byte) 37;
                }
                break;
            case 114221977:
                if (!str.equals(m91547((char) View.combineMeasuredStates(0, 0), (Process.myTid() >> 22) + 28, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 424).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 218220615:
                if (!str.equals(m91547((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 10023), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 24, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 385).intern())) {
                    b3 = -1;
                } else {
                    int i6 = f97090 + 93;
                    f97092 = i6 % 128;
                    b3 = i6 % 2 != 0 ? (byte) 9 : (byte) 91;
                }
                break;
            case 294386593:
                if (!str.equals(m91547((char) (AndroidCharacter.getMirror('0') + 34413), TextUtils.lastIndexOf("", '0') + 18, 326 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i7 = f97090 + InterfaceC13347c3.d.b.f99513d;
                    f97092 = i7 % 128;
                    b3 = i7 % 2 != 0 ? (byte) 6 : (byte) 48;
                }
                break;
            case 305774826:
                if (!str.equals(m91547((char) View.MeasureSpec.getSize(0), Color.rgb(0, 0, 0) + 16777265, TextUtils.indexOf((CharSequence) "", '0') + 985).intern())) {
                    b3 = -1;
                } else {
                    b3 = 34;
                }
                break;
            case 334157136:
                if (!str.equals(m91547((char) (ViewConfiguration.getTapTimeout() >> 16), Color.red(0) + 20, (ViewConfiguration.getScrollBarSize() >> 8) + 888).intern())) {
                    b3 = -1;
                } else {
                    f97090 = (f97092 + 11) % 128;
                    b3 = Ascii.f52492US;
                }
                break;
            case 598324252:
                if (!str.equals(m91547((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 45605), 26 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 452 - (Process.myTid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 652259752:
                if (!str.equals(m91547((char) Color.argb(0, 0, 0, 0), View.MeasureSpec.getSize(0) + 44, 664 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97092 = (f97090 + 19) % 128;
                    b3 = Ascii.SYN;
                }
                break;
            case 778319234:
                if (!str.equals(m91547((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), 22 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 830 - AndroidCharacter.getMirror('0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 809010015:
                if (!str.equals(m91547((char) ExpandableListView.getPackedPositionGroup(0L), TextUtils.indexOf("", "", 0) + 23, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 637).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 986039922:
                if (!str.equals(m91547((char) (Process.myPid() >> 22), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 618).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 996606931:
                if (!str.equals(m91547((char) (ViewConfiguration.getTouchSlop() >> 8), 15 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 409 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 1840053850:
                if (!str.equals(m91547((char) Color.blue(0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 71, Drawable.resolveOpacity(0, 0) + 34).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 1945237502:
                if (!str.equals(m91547((char) TextUtils.indexOf("", "", 0), View.resolveSize(0, 0) + 43, TextUtils.indexOf("", "") + 204).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1956883725:
                if (!str.equals(m91547((char) (ViewConfiguration.getEdgeSlop() >> 16), 14 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 522 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    int i8 = f97090 + 35;
                    f97092 = i8 % 128;
                    b3 = i8 % 2 != 0 ? Ascii.f52489SI : (byte) 104;
                }
                break;
            case 2019288557:
                if (!str.equals(m91547((char) (((Process.getThreadPriority(0) + 20) >> 6) + 26818), TextUtils.getTrimmedLength("") + 68, 135 - TextUtils.lastIndexOf("", '0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 2082429859:
                if (!str.equals(m91547((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), 20 - TextUtils.indexOf((CharSequence) "", '0'), TextUtils.indexOf("", "") + 908).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 2110184418:
                if (!str.equals(m91547((char) View.resolveSizeAndState(0, 0, 0), Color.rgb(0, 0, 0) + 16777237, 364 - View.resolveSizeAndState(0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                return InneractiveInternalBrowserActivity.class;
            case 2:
            case 3:
                return InneractiveFullscreenAdActivity.class;
            case 4:
            case 5:
                return InneractiveRichMediaVideoPlayerActivityCore.class;
            case 6:
                return InneractiveAdSpot.class;
            case 7:
                return InneractiveAdRequest.class;
            case 8:
                return InneractiveAdRenderer.class;
            case 9:
                return InneractiveMediationName.class;
            case 10:
                return IAConfigManager.class;
            case 11:
                return InneractiveContentController.class;
            case 12:
                return InneractiveUnitController.class;
            case 13:
                return InneractiveAdViewUnitController.class;
            case 14:
                return UnitDisplayType.class;
            case 15:
                return InneractiveUnitController.EventsListener.class;
            case 16:
                return R.class;
            case 17:
                return InneractiveFullscreenVideoContentController.class;
            case 18:
                return InneractiveFullscreenAdEventsListener.class;
            case 19:
                return VideoContentListener.class;
            case 20:
                return InneractiveInternalBrowserActivity.InternalBrowserListener.class;
            case 21:
                return Tap.class;
            case 22:
                return InneractiveFullscreenAdEventsListenerAdapter.class;
            case 23:
                return InneractiveFullscreenUnitController.class;
            case 24:
                return InneractiveAdViewVideoContentController.class;
            case 25:
                return InneractiveUnitController.EventsListenerAdapter.class;
            case 26:
                return VideoContentListenerAdapter.class;
            case 27:
                return IAMraidKit.class;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return IAmraidWebViewController.class;
            case 29:
                return IAVideoKit.class;
            case 30:
                return ImpressionData.class;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return IArichMediaVideoView.class;
            case 32:
                return IArichMediaVideoView.BaseVideoViewListener.class;
            case 33:
                return InneractiveFullscreenAdEventsListenerWithImpressionData.class;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return InneractiveAdViewEventsListenerWithImpressionData.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97092 = (f97090 + 47) % 128;
        String version = InneractiveAdManager.getVersion();
        int i3 = f97092 + 3;
        f97090 = i3 % 128;
        if (i3 % 2 == 0) {
            return version;
        }
        throw null;
    }
}
