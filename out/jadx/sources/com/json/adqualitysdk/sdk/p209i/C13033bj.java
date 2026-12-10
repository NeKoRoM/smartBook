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
import com.explorestack.iab.mraid.MraidActivity;
import com.explorestack.iab.mraid.MraidDialogActivity;
import com.explorestack.iab.mraid.MraidInterstitial;
import com.explorestack.iab.mraid.MraidInterstitialListener;
import com.explorestack.iab.mraid.MraidView;
import com.explorestack.iab.mraid.MraidViewListener;
import com.explorestack.iab.vast.VastViewListener;
import com.explorestack.iab.vast.activity.VastActivity;
import com.explorestack.iab.vast.activity.VastView;
import com.explorestack.protobuf.adcom.Ad;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import io.bidmachine.AdContentType;
import io.bidmachine.AdFullScreenListener;
import io.bidmachine.AdListener;
import io.bidmachine.AdRequest;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.AdView;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachine;
import io.bidmachine.BidMachineAd;
import io.bidmachine.CreativeFormat;
import io.bidmachine.FullScreenAd;
import io.bidmachine.ImageData;
import io.bidmachine.MediaAssetType;
import io.bidmachine.banner.BannerListener;
import io.bidmachine.banner.BannerView;
import io.bidmachine.interstitial.InterstitialAd;
import io.bidmachine.interstitial.InterstitialListener;
import io.bidmachine.nativead.NativeAd;
import io.bidmachine.nativead.NativeListener;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.NativeMediaView;
import io.bidmachine.nativead.view.VideoPlayerActivity;
import io.bidmachine.protobuf.RequestExtension;
import io.bidmachine.rewarded.RewardedAd;
import io.bidmachine.rewarded.RewardedListener;
import io.bidmachine.richmedia.RichMediaListener;
import io.bidmachine.richmedia.RichMediaView;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bj */
/* JADX INFO: loaded from: classes13.dex */
public final class C13033bj extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96996 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f96997 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static long f96998;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f96999;

    static {
        char[] cArr = new char[1047];
        ByteBuffer.wrap("\u001b\u0082\u0010Ò\r\u001c:q6È#\"X\u001eT¿Ag~bj\u008cg~ê\u0082áõü$ËZÇåÒ-©J¥\u0093°'\u008fu\u009b\u008e\u00965m~\u0015B\u001e5\u0003ã4\u009c88-éV\u0083Z\\Oê\u0092\u000e\u0099y\u0084½³Ð¿cª°ÑÌ\u0000A\u000b6\u0016â!\u0083-$8öC¿O]Zâe\u0087qQ|è\u0087\u0094\u0093C\u009e\u000f©ºµEÀ\u001cË¡×dá\u001dêj÷´ÀÃÌgÙ²¢Õ®\f»©\u0084Ì\u0000A\u000b6\u0016ö!\u0093-98ïC\u0089OMZä\u0000A\u000b6\u0016ö!\u0093-98ïC\u0089OMZäe²qU|ô\u0087¹\u0093G\u009e\u0019©ºµEÀ\u0000Ë·\u0000A\u000b6\u0016×!¢-18êC\u0089\u0000A\u000b6\u0016ò!\u009f--8í;K0:-Ã\u001a\u0091\u0016$\u0003áx©t^aê^\u009fJXGá¼´¨Q\u0017\"\u001cS\u0001ª6ø:M/\u0088TÚX7M\u0095rõ\u0000i\u000b=\u0016\u008a!\u0094-!8þC\u0081O_Zóe\u008aq]|è\u0087½\u0093\u0004\u009e\u001e©¯µNÀ\u001cË¡×dâFíøùm\u00040\u000fÞ\u001bg&&1ð<\u0091H/Së\u0000B\u000b;\u0016À!»-)8ùC\u0084OWZþe\u0087Ä\u0010ÏiÒ\u0092åéé{ü«\u0087Ö\u008b\u0005\u009e¬¡Õµ'¸°Õ ÞCÃ¢ôôø_í\u0090\u0096ù\u009a8\u008fµ°î¤%©\u0088RÚF=Ó-Ø[Å¡òõþIëº\u0090é\u009c.\u0089\u0095\u0013\u009a\u0018ï\u0005\u00032@>é+:PK\\\u0084I7vXb\u0086o9\u0094J\u0080\u009d\u0000I\u000b<\u0016Ð!\u0093-:8éC\u0098OWZäe\u008bqU|ê\u0087\u0094\u0093C\u009e\u000f©ºµEÀ\u001cË¡×d}Cv\"kÍ\\\u009fP\u001eEü>\u009b2^'ð\u0018\u0089\fp\u0001çÓJØ0ÅÇò\u0098þ.ëÜ\u0090\u0098\u009cJ\u0089ò¶\u0091¢g¯øT¯@H\u0000M\u000b7\u0016À!\u009f-)8ÌC\u0085O[ZçÊ¹ÁíÜZëDçñò.\u0089Q\u0085\u008f\u0090#¯Z»\u008d¶8MmYÔTÂc\u007f\u007f\u0084\nË\u0001b\u001d£(Ù'\u000e3òÎøÅ\tÑ·ìóûXöe\u0082ÿ\u0099(\u0094W ñ¿\u0014J]F\u0083]/ãÒè¯õLÂ\u0003Î¢Ûc 1¬Æ\u0000N\u000b3\u0016Ð!\u009f->8ÿC OWZãe\u0096qQ|è\u0087½\u0093X\u0000N\u000b3\u0016Ð!\u009f->8ÿC¡O[Zôe\u008bqU|Ð\u0087±\u0093O\u009e\u000bÌÞÇ»Ú_í\u001bá¶ôr\u008f\u0005\u0083Ö\u0096]©\n%Ë.®3J\u0004\u000e\b£\u001dgf\u0010jÃ\u007fE@\u0012TÞYk¢$¶Ý»\u0080\u008c%ÓÆØ¯ÅSò\nþ\u0091ëk\u0090\u001c\u009cÃ\u0089e¶:¢É¯aT8@ÛM\u0086z?fÆ\u0000R\u000b;\u0016Ç!\u009e-\u00058ÿC\u0088OWZñe´q]|ã\u0087¯\u0019l\u00128\u000f\u008f8\u00914$!ûZ\u0084VZCö|\u008fhXeí\u009e¸\u008a\u0001\u0087\u000b°¢¬FÙ\u001fÒ¬Îvû\tôÖàh\u001du\u0016ç\u0002n?2(Ë%°Q*JýG\u0082s$lÁ\u0099\u0088\u0095V\u008eú\u0000V\u000b;\u0016À!\u0093-'8ÊC\u0080O_Zée\u0087qF|Ç\u0087»\u0093^\u009e\u0015©¸µIÀ\u0006Ë½¿\u009d´É©~\u009e`\u0092Õ\u0087\nüuð«å\u0007Ú~Î©Ã\u001c8I,ð!æ\u0016[\n \u007fïtFh\u0087]ýR*FÖ»Ü°-¤\u0093\u0099×\u008e|\u0083Z÷×ì\fá\u007fÕÛÊ6?|3£(\u0005\u001dK\u0011ª\u0006Ë{Go¢déYDM\u0085Bê·1\u0000A\u000b6½É¶¤«A\u009c\u001b\u0090¨\u0085_þ\u000bòÎç}Ø\u0010ÌÙÁv:%Ä\u008cÏÒÒ&å7éÂü\r\u0087s\u008b½\u009e\u0010¡\u007fµ¾¸\u001aCCW¤ZðmJqá\u0004ô\u000fJ\u0013\u009b&©)8=\u0091ÀÐË6ß\u0089â\u0095õ\u0004øe\u008cÄ\u0097\u001a\u009ae®î±\u001eD\u007fH°S\u0011f\\j·}è®Ë¥¦¸C\u008f\u0019\u0083ª\u0096Xí\u0003áÙôzË\u000bßÕÒA)==Ø0\u0093\u0007>\u001bÏn\u0080e;\u0000c\u000b=\u0016É!Ø--8âC\u009cORZÿe\u0090qQ|õ\u0087¬\u0093K\u009e\u001f©¥µ\u000eÀ\u001bË¥×tâFí×ù~\u0004?\u000fÙ\u001bf&z1ë<\u008aH+Sõ^\u008aj\u0004uû\u0080\u0085\u008cZ\u0097ç¢½®m¹\u001dÄ¤ÐKÛ\u0002æ¯òlý\u0013ÀmË\u0000Öåá¿í\føó\u0083¢\u008fj\u009aÕ¥°±g¼ÒG\u0091S~^5i\u008ful\u0000M\u000b \u0016Å!\u009f-,8ÓC\u0082OJZõe\u0090qG|ò\u0087±\u0093^\u009e\u0015©¯µLÀ>Ë\u00ad×eâ\u001cíßùb\u0004;\u000fÂóÔø¹å\\Ò\u0006ÞµËU°\u001c¼Â©~~\u0099uÇh3_\"S×F\u0018=f1¨$\u0005\u001bj\u000f«\u0002\u000fùVí±àå×_Ëô¾áµ_©\u008e\u009c¼\u0093-\u0087\u0084zÅq#e\u009cX\u0080O\u0011Bp6Ñ-\u000f p\u0014ì\u000b\u0001þ{ò»u1~\\c¹TãXPM°6ù:'/\u009b\u0010Ò\u0004!\t\u0089òÐæ3ënÜ×À.\u0000V\u000b3\u0016×!\u0082-\t8ùC\u0098OWZæe\u008bq@|ÿ\u0000c\u000b=\u0016É!Ø--8âC\u009cORZÿe\u0090qQ|õ\u0087¬\u0093K\u009e\u001f©¥µ\u000eÀ\u001bË¥×tâFíÌùm\u0004-\u000fÄ\u001b,&51Å<\u008cH#Sê^\u0087j4uë\u0080Ê\u008c`\u0097é¢©®X¹?Ä³ÐVÛ\u001dæ°òqý\u001e\bÅ`±kÔv0AeMùX\u0014#n/®GûL¥QQf@jµ\u007fz\u0004\u0004\bÊ\u001dg\"\b6É;mÀ4ÔÓÙ\u0087î=ò\u0096\u0087\u0083\u008c=\u0090ì¥ÞªT¾õCµH\\\\´a\u00adv]{\u0014\u000f»\u0014r\u0019\u001f-¬2sÇRËøÐqå1éÀþ°\u0083!\u0097ß\u009c\u009b\u00ad\u0015¦p»\u0094\u008cÁ\u0080]\u0095°îÊâ\n÷\u009fÈÈÜ\u0004Ñ±*þ>\u00073Z\u0004ÿ\u0000R\u000b7\u0016Õ!\u0083--8éC\u0098O{Zèe\u0096qQ|è\u0087«\u0093C\u009e\u0013© ñºúêç\rÐoÜüÉ4²A¾\u008f«,\u0094F\u0080¨\u008d?vh\u0000g\u000b7\u0016Ð! -!8þC\u0089OQZÑe\u0086qY÷\u0095üÅá\"ÖFÚÏÏ\u0006´z¸ \u00ad\u0007$\u001e/N2©\u0005Ë\tX\u001c\u0090gåk+~\u0088Aâ\u0000g\u000b7\u0016Ð! -!8þC\u0089OQë×à\u0087ý`Ê\u0007Æ\u009cÓE¨1¤ï±I\u008e<\u0095~\u009e.\u0083É´¬¸#\u00adæÖ\u0094ÚSÏàð\u008däHéÖ\u0012¥\u0000g\u000b7\u0016Ð!¦-$8ûC\u008fO[Zýe\u0087qZ|ò\u0087\u0091\u0093Nh%cu~\u0092IõEnP\u008c+×'\f2·\u0014u\u001f%\u0002Â5·9?,äW\u0092[INðq¹eB>\u008a5Î()\u001fF\u0013ß\u0006\u0017}pqµd\u001a[oO¤B\u000b¹H\u00ad² é\u0097{\u008b°þøõIé\u008aÜÿÓ&Ç\u0087\u0000s\u000b7\u0016Ð!¤--8íC\u008dOLZôe\u0087qP|Ê\u0087±\u0093Y\u009e\b©«µNÀ\u0017Ë¶8x3<.Û\u0019¿\u0015\"\u0000ÿ{\u0089wPbé]¥IVDþ¿§«D¦\u0019\u0091 \u008dY".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1047);
        f96999 = cArr;
        f96998 = 4368720227159837522L;
    }

    public C13033bj(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﺙ */
    private static String m91403(Ad ad) {
        int i3 = f96997 + 87;
        f96996 = i3 % 128;
        int i4 = i3 % 2;
        String id = ad.getId();
        if (i4 != 0) {
            int i5 = 5 / 0;
        }
        int i6 = f96997 + BuildConfig.API_LEVEL;
        f96996 = i6 % 128;
        if (i6 % 2 == 0) {
            return id;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ Ad.Video m91404(Ad ad) {
        int i3 = f96997 + 73;
        f96996 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91406(ad);
        }
        m91406(ad);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91405(Ad ad, int i3) {
        f96996 = (f96997 + 13) % 128;
        String strM91426 = m91426(ad, i3);
        int i4 = f96996 + 95;
        f96997 = i4 % 128;
        if (i4 % 2 != 0) {
            return strM91426;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static Ad.Video m91406(Ad ad) {
        f96997 = (f96996 + 55) % 128;
        Ad.Video video = ad.getVideo();
        int i3 = f96997 + 85;
        f96996 = i3 % 128;
        if (i3 % 2 == 0) {
            return video;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91407(Ad.Video video) {
        f96997 = (f96996 + InterfaceC13347c3.d.b.f99513d) % 128;
        String adm = video.getAdm();
        f96997 = (f96996 + 121) % 128;
        return adm;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91408(Ad ad, int i3) {
        f96996 = (f96997 + 41) % 128;
        String adomain = ad.getAdomain(i3);
        f96997 = (f96996 + 3) % 128;
        return adomain;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91409(AdRequestParameters adRequestParameters) {
        f96996 = (f96997 + 85) % 128;
        String name = adRequestParameters.getAdsType().getName();
        int i3 = f96996 + 77;
        f96997 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 77 / 0;
        }
        return name;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91410(InterstitialAd interstitialAd, InterstitialListener interstitialListener) {
        f96997 = (f96996 + InterfaceC13347c3.d.b.f99516g) % 128;
        m91423(interstitialAd, interstitialListener);
        f96997 = (f96996 + 53) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91411(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96999[i4 + i5]) ^ (((long) i5) * f96998)) ^ ((long) c3));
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

    /* JADX INFO: renamed from: ｋ */
    private static String m91412(Ad.Display display) {
        f96997 = (f96996 + InterfaceC13347c3.d.b.f99513d) % 128;
        String adm = display.getAdm();
        f96996 = (f96997 + 3) % 128;
        return adm;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91413(Ad ad) {
        int i3 = f96997 + 113;
        f96996 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91403(ad);
        }
        m91403(ad);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91414(Ad ad, int i3) {
        f96996 = (f96997 + 75) % 128;
        String strM91408 = m91408(ad, i3);
        int i4 = f96996 + 87;
        f96997 = i4 % 128;
        if (i4 % 2 != 0) {
            return strM91408;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91415(AdRequestParameters adRequestParameters) {
        f96997 = (f96996 + 43) % 128;
        String strM91409 = m91409(adRequestParameters);
        f96996 = (f96997 + 69) % 128;
        return strM91409;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91416(RequestExtension requestExtension) {
        int i3 = f96996 + 1;
        f96997 = i3 % 128;
        int i4 = i3 % 2;
        String sellerId = requestExtension.getSellerId();
        if (i4 == 0) {
            int i5 = 83 / 0;
        }
        int i6 = f96997 + 1;
        f96996 = i6 % 128;
        if (i6 % 2 == 0) {
            return sellerId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91417(BannerView bannerView, BannerListener bannerListener) {
        int i3 = f96996 + 75;
        f96997 = i3 % 128;
        int i4 = i3 % 2;
        m91428(bannerView, bannerListener);
        if (i4 == 0) {
            int i5 = 13 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ Ad.Display m91418(Ad ad) {
        int i3 = f96996 + 33;
        f96997 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91425(ad);
        }
        m91425(ad);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91419(Ad.Display display) {
        f96997 = (f96996 + 79) % 128;
        String strM91412 = m91412(display);
        f96997 = (f96996 + 15) % 128;
        return strM91412;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91420(Ad.Video video) {
        int i3 = f96996 + 7;
        f96997 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91407(video);
        }
        m91407(video);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91421(AdRequestParameters adRequestParameters) {
        int i3 = f96996 + 101;
        f96997 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91427(adRequestParameters);
        }
        m91427(adRequestParameters);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91422(RequestExtension requestExtension) {
        int i3 = f96996 + InterfaceC13347c3.d.b.f99513d;
        f96997 = i3 % 128;
        if (i3 % 2 == 0) {
            m91416(requestExtension);
            throw null;
        }
        String strM91416 = m91416(requestExtension);
        f96996 = (f96997 + 55) % 128;
        return strM91416;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m91423(InterstitialAd interstitialAd, InterstitialListener interstitialListener) {
        f96997 = (f96996 + 47) % 128;
        interstitialAd.setListener(interstitialListener);
        f96996 = (f96997 + 45) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m91424(RewardedAd rewardedAd, RewardedListener rewardedListener) {
        f96996 = (f96997 + BuildConfig.API_LEVEL) % 128;
        m91429(rewardedAd, rewardedListener);
        f96997 = (f96996 + 83) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Ad.Display m91425(Ad ad) {
        int i3 = f96997 + 25;
        f96996 = i3 % 128;
        int i4 = i3 % 2;
        Ad.Display display = ad.getDisplay();
        if (i4 != 0) {
            int i5 = 19 / 0;
        }
        return display;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91426(Ad ad, int i3) {
        int i4 = f96997 + 19;
        f96996 = i4 % 128;
        if (i4 % 2 == 0) {
            return ad.getBundle(i3);
        }
        ad.getBundle(i3);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91427(AdRequestParameters adRequestParameters) {
        f96996 = (f96997 + 9) % 128;
        String placementId = adRequestParameters.getPlacementId();
        int i3 = f96997 + 47;
        f96996 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 60 / 0;
        }
        return placementId;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m91428(BannerView bannerView, BannerListener bannerListener) {
        f96997 = (f96996 + 125) % 128;
        bannerView.setListener(bannerListener);
        f96997 = (f96996 + 39) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m91429(RewardedAd rewardedAd, RewardedListener rewardedListener) {
        int i3 = f96997 + 19;
        f96996 = i3 % 128;
        int i4 = i3 % 2;
        rewardedAd.setListener(rewardedListener);
        if (i4 != 0) {
            throw null;
        }
        f96997 = (f96996 + 55) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91411((char) (61918 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 14 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (Process.myPid() >> 22) + 880).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91419((Ad.Display) list.get(0));
            }
        });
        map.put(m91411((char) View.MeasureSpec.makeMeasureSpec(0, 0), (Process.myPid() >> 22) + 11, 892 - TextUtils.indexOf((CharSequence) "", '0')).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91420((Ad.Video) list.get(0));
            }
        });
        map.put(m91411((char) (63475 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 9 - (ViewConfiguration.getEdgeSlop() >> 16), Color.argb(0, 0, 0, 0) + 904).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91405((Ad) list.get(0), ((Integer) list.get(1)).intValue());
            }
        });
        map.put(m91411((char) (9337 - (ViewConfiguration.getLongPressTimeout() >> 16)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 10, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 913).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91418((Ad) list.get(0));
            }
        });
        map.put(m91411((char) (ViewConfiguration.getWindowTouchSlop() >> 8), 7 - TextUtils.indexOf((CharSequence) "", '0', 0), ExpandableListView.getPackedPositionGroup(0L) + 923).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91404((Ad) list.get(0));
            }
        });
        map.put(m91411((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 60336), 10 - Color.red(0), 931 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91414((Ad) list.get(0), ((Integer) list.get(1)).intValue());
            }
        });
        map.put(m91411((char) (38169 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), View.getDefaultSize(0, 0) + 13, 940 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.13
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91413((Ad) list.get(0));
            }
        });
        map.put(m91411((char) Drawable.resolveOpacity(0, 0), TextUtils.getCapsMode("", 0, 0) + 14, TextUtils.lastIndexOf("", '0', 0, 0) + 955).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.14
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91421((AdRequestParameters) list.get(0));
            }
        });
        map.put(m91411((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 26690), 9 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.lastIndexOf("", '0', 0, 0) + 969).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.15
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91415((AdRequestParameters) list.get(0));
            }
        });
        map.put(m91411((char) (5138 - View.resolveSize(0, 0)), TextUtils.indexOf((CharSequence) "", '0', 0) + 12, 977 - TextUtils.getTrimmedLength("")).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13033bj.m91422((RequestExtension) list.get(0));
            }
        });
        map.put(m91411((char) (16121 - (Process.myPid() >> 22)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 23, 988 - Color.red(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13033bj.m91410((InterstitialAd) list.get(0), (InterstitialListener) list.get(1));
                return null;
            }
        });
        map.put(m91411((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 19 - (ViewConfiguration.getEdgeSlop() >> 16), 1011 - Color.argb(0, 0, 0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13033bj.m91424((RewardedAd) list.get(0), (RewardedListener) list.get(1));
                return null;
            }
        });
        map.put(m91411((char) (14347 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 17 - View.combineMeasuredStates(0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13033bj.m91417((BannerView) list.get(0), (BannerListener) list.get(1));
                return null;
            }
        });
        int i3 = f96997 + 47;
        f96996 = i3 % 128;
        if (i3 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x006f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0814  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3 = 19;
        switch (str.hashCode()) {
            case -2127904484:
                if (!str.equals(m91411((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 54163), TextUtils.getOffsetBefore("", 0) + 17, 381 - View.MeasureSpec.getSize(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case -2032115546:
                if (!str.equals(m91411((char) (54627 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 14 - KeyEvent.keyCodeFromString(""), 188 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -1921270373:
                if (!str.equals(m91411((char) View.getDefaultSize(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 12, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 738).intern())) {
                    b3 = -1;
                } else {
                    b3 = 42;
                }
                break;
            case -1798479256:
                if (!str.equals(m91411((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), TextUtils.lastIndexOf("", '0') + 48, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 750).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f96996 + 43;
                    f96997 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = 43;
                    } else {
                        b3 = 38;
                    }
                }
                break;
            case -1683121555:
                if (!str.equals(m91411((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 50258), Color.green(0) + 12, 177 - KeyEvent.normalizeMetaState(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1628534628:
                if (!str.equals(m91411((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 62362), 9 - (Process.myPid() >> 22), 675 - MotionEvent.axisFromString("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 39;
                }
                break;
            case -1627944928:
                if (!str.equals(m91411((char) (KeyEvent.keyCodeFromString("") + 15113), 15 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 112 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1518365947:
                if (!str.equals(m91411((char) (Color.argb(0, 0, 0, 0) + 44355), 16 - (ViewConfiguration.getScrollBarSize() >> 8), Gravity.getAbsoluteGravity(0, 0) + 848).intern())) {
                    b3 = -1;
                } else {
                    b3 = 46;
                }
                break;
            case -1507727624:
                if (!str.equals(m91411((char) (51921 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 37, 281 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case -1371195010:
                if (!str.equals(m91411((char) (32004 - TextUtils.lastIndexOf("", '0', 0)), ExpandableListView.getPackedPositionType(0L) + 12, 246 - (Process.myTid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case -1246480821:
                if (!str.equals(m91411((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 19 - View.combineMeasuredStates(0, 0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 447).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case -1146475727:
                if (!str.equals(m91411((char) (24807 - View.MeasureSpec.getSize(0)), 8 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 797).intern())) {
                    b3 = -1;
                } else {
                    b3 = 44;
                }
                break;
            case -1087582685:
                if (!str.equals(m91411((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 49183), 16 - Process.getGidForName(""), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 634).intern())) {
                    b3 = -1;
                } else {
                    f96997 = (f96996 + 73) % 128;
                    b3 = 37;
                }
                break;
            case -1011229113:
                if (!str.equals(m91411((char) TextUtils.indexOf("", "", 0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 46, 588 - Color.argb(0, 0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 36;
                }
                break;
            case -838844802:
                if (!str.equals(m91411((char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18328), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 42, 806 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f96997 = (f96996 + 75) % 128;
                    b3 = 45;
                }
                break;
            case -642689680:
                if (!str.equals(m91411((char) (View.getDefaultSize(0, 0) + 30076), (ViewConfiguration.getLongPressTimeout() >> 16) + 17, 721 - TextUtils.indexOf("", "", 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 41;
                }
                break;
            case -609786639:
                if (!str.equals(m91411((char) (52364 - TextUtils.getOffsetBefore("", 0)), 9 - ImageFormat.getBitsPerPixel(0), 355 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -589219056:
                if (!str.equals(m91411((char) (60098 - ImageFormat.getBitsPerPixel(0)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 14, 11 - TextUtils.lastIndexOf("", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -572702516:
                if (!str.equals(m91411((char) (ViewConfiguration.getLongPressTimeout() >> 16), 10 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0) + 72).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -475472046:
                if (!str.equals(m91411((char) (ViewConfiguration.getTouchSlop() >> 8), 20 - (ViewConfiguration.getEdgeSlop() >> 16), 41 - Color.argb(0, 0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -211807062:
                if (!str.equals(m91411((char) (Process.myPid() >> 22), 9 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 167).intern())) {
                    b3 = -1;
                } else {
                    f96997 = (f96996 + 41) % 128;
                    b3 = Ascii.f52482FF;
                }
                break;
            case -150492023:
                if (!str.equals(m91411((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), View.resolveSize(0, 0) + 9, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 272).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_INFO_CHANGED /* 2115 */:
                if (!str.equals(m91411((char) ((-1) - ImageFormat.getBitsPerPixel(0)), View.MeasureSpec.getSize(0) + 2, 514 - TextUtils.getTrimmedLength("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 1282165:
                if (!str.equals(m91411((char) ((-16744710) - Color.rgb(0, 0, 0)), 36 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 685 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 40;
                }
                break;
            case 3368703:
                if (!str.equals(m91411((char) (5380 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 8 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getScrollBarSize() >> 8) + 25).intern())) {
                    b3 = -1;
                } else {
                    f96997 = (f96996 + InterfaceC13347c3.d.b.f99516g) % 128;
                    b3 = 1;
                }
                break;
            case 141091039:
                if (str.equals(m91411((char) (50463 - AndroidCharacter.getMirror('0')), Color.argb(0, 0, 0, 0) + 40, 529 - (ViewConfiguration.getScrollBarSize() >> 8)).intern())) {
                    int i4 = f96996 + 87;
                    f96997 = i4 % 128;
                    b3 = i4 % 2 != 0 ? (byte) 34 : (byte) 71;
                } else {
                    b3 = -1;
                }
                break;
            case 320151695:
                if (!str.equals(m91411((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 5075), (KeyEvent.getMaxKeyCode() >> 16) + 14, 212 - Color.blue(0)).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f96997 + 7;
                    f96996 = i5 % 128;
                    b3 = i5 % 2 == 0 ? Ascii.DLE : (byte) 65;
                }
                break;
            case 503762424:
                if (!str.equals(m91411((char) (Color.red(0) + 37455), 7 - TextUtils.indexOf("", ""), 34 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 529939434:
                if (!str.equals(m91411((char) ExpandableListView.getPackedPositionType(0L), 7 - (ViewConfiguration.getTouchSlop() >> 8), 99 - KeyEvent.getDeadChar(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 713768498:
                if (!str.equals(m91411((char) View.MeasureSpec.getSize(0), 15 - TextUtils.getOffsetAfter("", 0), 341 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case 737636858:
                if (!str.equals(m91411((char) (View.getDefaultSize(0, 0) + 49140), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 47, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 467).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 742497451:
                if (!str.equals(m91411((char) (6405 - KeyEvent.normalizeMetaState(0)), TextUtils.indexOf("", "") + 37, 411 - (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 745946635:
                if (!str.equals(m91411((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), ((Process.getThreadPriority(0) + 20) >> 6) + 14, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 326).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 961844241:
                if (str.equals(m91411((char) (5984 - Color.red(0)), 10 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetAfter("", 0) + WebSocketProtocol.PAYLOAD_SHORT).intern())) {
                    b3 = 10;
                } else {
                    b3 = -1;
                }
                break;
            case 1125320581:
                if (!str.equals(m91411((char) ((Process.myTid() >> 22) + 54116), AndroidCharacter.getMirror('0') - '\'', 203 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b3 = -1;
                } else {
                    int i6 = f96996 + 79;
                    f96997 = i6 % 128;
                    b3 = i6 % 2 != 0 ? Ascii.f52489SI : (byte) 78;
                }
                break;
            case 1165508119:
                if (!str.equals(m91411((char) (57692 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 10, 62 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1212533506:
                if (!str.equals(m91411((char) (9625 - (ViewConfiguration.getWindowTouchSlop() >> 8)), TextUtils.indexOf("", "") + 16, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 366).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 1297340448:
                if (!str.equals(m91411((char) ExpandableListView.getPackedPositionGroup(0L), TextUtils.indexOf((CharSequence) "", '0', 0) + 21, Gravity.getAbsoluteGravity(0, 0) + 226).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 1387614166:
                if (!str.equals(m91411((char) Color.red(0), 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 80 - TextUtils.indexOf("", "")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1395486086:
                if (!str.equals(m91411((char) ((KeyEvent.getMaxKeyCode() >> 16) + 48516), (ViewConfiguration.getJumpTapTimeout() >> 16) + 13, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + IronSourceConstants.SDK_INIT_SUCCESS).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 1444286894:
                if (!str.equals(m91411((char) (44726 - AndroidCharacter.getMirror('0')), 19 - ExpandableListView.getPackedPositionType(0L), 569 - (Process.myTid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case 1461955341:
                if (!str.equals(m91411((char) KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 13, 397 - TextUtils.lastIndexOf("", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    f96997 = (f96996 + 73) % 128;
                    b3 = Ascii.f52483FS;
                }
                break;
            case 1494941328:
                if (!str.equals(m91411((char) (ViewConfiguration.getScrollBarSize() >> 8), (Process.myPid() >> 22) + 16, 864 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    f96997 = (f96996 + 71) % 128;
                    b3 = 47;
                }
                break;
            case 1917129446:
                if (!str.equals(m91411((char) (View.MeasureSpec.getSize(0) + 54023), MotionEvent.axisFromString("") + 15, 258 - (Process.myTid() >> 22)).intern())) {
                    b3 = -1;
                }
                break;
            case 1955913096:
                if (!str.equals(m91411((char) ((Process.getThreadPriority(0) + 20) >> 6), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 5, (ViewConfiguration.getTapTimeout() >> 16) + 106).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 2110329530:
                if (!str.equals(m91411((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 58267), 8 - Drawable.resolveOpacity(0, 0), 318 - ((Process.getThreadPriority(0) + 20) >> 6)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 2112955383:
                if (!str.equals(m91411((char) TextUtils.getOffsetAfter("", 0), 24 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 651).intern())) {
                    b3 = -1;
                } else {
                    b3 = 38;
                }
                break;
            case 2136410007:
                if (!str.equals(m91411((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), 31 - (ViewConfiguration.getWindowTouchSlop() >> 8), 137 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return AdContentType.class;
            case 1:
                return Ad.Display.class;
            case 2:
                return Ad.Video.class;
            case 3:
                return AdFullScreenListener.class;
            case 4:
                return AdListener.class;
            case 5:
                return AdRequest.class;
            case 6:
                return AdRequestParameters.class;
            case 7:
                return AdsType.class;
            case 8:
                return AdView.class;
            case 9:
                return BannerListener.class;
            case 10:
            case 11:
                return BannerView.class;
            case 12:
                return BidMachine.class;
            case 13:
                return BidMachineAd.class;
            case 14:
                return CreativeFormat.class;
            case 15:
                return ImageData.class;
            case 16:
                return InterstitialAd.class;
            case 17:
                return InterstitialListener.class;
            case 18:
                return FullScreenAd.class;
            case 19:
                return MediaAssetType.class;
            case 20:
            case 21:
                return MediaView.class;
            case 22:
                return NativeAd.class;
            case 23:
                return NativeListener.class;
            case 24:
                return NativeMediaView.class;
            case 25:
                return RewardedAd.class;
            case 26:
                return RewardedListener.class;
            case 27:
                return RichMediaListener.class;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
                return RichMediaView.class;
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return VideoPlayerActivity.class;
            case 32:
                return Ad.class;
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return MraidActivity.class;
            case C24020c9.f164483J /* 35 */:
            case 36:
                return MraidDialogActivity.class;
            case 37:
                return MraidInterstitial.class;
            case C24020c9.f164484K /* 38 */:
                return MraidInterstitialListener.class;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
                return MraidView.class;
            case 41:
                return MraidViewListener.class;
            case 42:
            case 43:
                return VastActivity.class;
            case 44:
            case 45:
                return VastView.class;
            case 46:
                return VastViewListener.class;
            case 47:
                return RequestExtension.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        C13209hx c13209hxM92757;
        Class<BidMachine> cls;
        String strM91411;
        int i3 = f96997 + 9;
        f96996 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                c13209hxM92757 = C13203hr.m92755().m92757();
                cls = BidMachine.class;
                strM91411 = m91411((char) (21626 - (ViewConfiguration.getTouchSlop() * 73)), 105 >> TextUtils.indexOf("", ""), ViewConfiguration.getTapTimeout() >>> 71);
            } else {
                c13209hxM92757 = C13203hr.m92755().m92757();
                cls = BidMachine.class;
                strM91411 = m91411((char) (7132 - (ViewConfiguration.getTouchSlop() >> 8)), TextUtils.indexOf("", "") + 12, ViewConfiguration.getTapTimeout() >> 16);
            }
            String strM92851 = c13209hxM92757.m92851(cls, strM91411.intern());
            f96996 = (f96997 + 47) % 128;
            return strM92851;
        } catch (Exception unused) {
            return null;
        }
    }
}
