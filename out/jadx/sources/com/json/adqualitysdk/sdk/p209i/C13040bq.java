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
import com.amazon.device.ads.DTBAdView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoAutomaticListener;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.json.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.json.mediationsdk.ads.nativead.LevelPlayNativeAdListener;
import com.json.mediationsdk.ads.nativead.NativeAdLayout;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdInteractionListener;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdInterface;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdLoadListener;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface;
import com.json.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.json.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.demandOnly.InterfaceC13754e;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.BannerSmashListener;
import com.json.mediationsdk.sdk.LevelPlayBannerListener;
import com.json.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.json.sdk.controller.ControllerActivity;
import com.json.sdk.controller.InterstitialActivity;
import com.json.sdk.controller.OpenUrlActivity;
import com.unity3d.ironsourceads.IronSourceAds;
import com.unity3d.ironsourceads.banner.BannerAdInfo;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import com.unity3d.ironsourceads.banner.BannerAdViewListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdInfo;
import com.unity3d.ironsourceads.interstitial.InterstitialAdListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import com.unity3d.ironsourceads.rewarded.RewardedAd;
import com.unity3d.ironsourceads.rewarded.RewardedAdInfo;
import com.unity3d.ironsourceads.rewarded.RewardedAdListener;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bq */
/* JADX INFO: loaded from: classes9.dex */
public final class C13040bq extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f97136 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97137;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f97138;

    /* JADX INFO: renamed from: ﾒ */
    private static long f97139;

    static {
        char[] cArr = new char[1446];
        ByteBuffer.wrap("\u0000A¿¦\u007fû?8ÿb¾µ~û>(þa½\u0080}É=\u001cýD¼\u0091|Ê\u0000P¿¨\u007fé?/ÿu¾¹~ý>2þT\u0000C¿«\u007fæ?8ÿb¾»~ô>0þE½\u0096}é=\u000fýD¼\u009d|Î<\u0015ü4¼}\u0000c¿«\u007få?bÿy¾¦~÷>2þS½\u008b}Ý=\u001eýS¼\u0091|\u0096<\u000fü$¼o{æ;ïû?»zz¬:îú\u000fºHy\u00849Éù\u0002¹\u001ax»8Óøî¸0xz7£÷ü·8w}6®öá¶\u0007v\\5\u0085õÆµ\u001duL4\u0085\u0000I¿ª\u007fü?)ÿb¾§~ì>5þT½\u008d}É=\u0000ýq¼\u0097|Ì<\u0015ü6¼m{¼;õÖ\fiÄ©\u008aé\r)\u0016hÉ¨\u0098è](<kä«²ëq+<jþªùê`*Kj\u0000\u00ad\u0089í\u0080-Pm\u0015¬Ãì\u0081,`l'¯ëï¦/mou®Þî½.\u009bnN®\u0015áÐ!\u008baR¡\u0003àÚ ®`g \u0006ãà#«cr£!âú\"Ûb\u0092\u0019Ð¦+fr&½æÚ§9gk'\u0082çÜ¤\u000fd^$\u0085äÆ¥\u001fe^j<Õô\u0015ºU=\u0095&Ôù\u0014¨Tm\u0094\f×Ô\u0017\u0082WA\u0097\fÖÎ\u0016ÉVP\u0096{Ö0\u0011¹Q°\u0091`Ñ%\u0010óP±\u0090PÐ\u0017\u0013ÛS\u0096\u0093]ÓE\u0012èR\u0093\u0092ºÒu\u0012\u0002]á\u009d£ÝJ\u001d$\\÷\u009c\u0096ÜM\u001c\u001e_Ç\u009f\u0096S£ì\\,\rlÈ¬©íQ-\u0007mÄ\u00ad©îk.\u0000nç®´ïp/7oä¯æï\u008f([h\t¨Ïè\u008a£Ï\u001c\u0007ÜI\u009cÎ\\Õ\u001d\nÝ[\u009d\u009e]ÿ\u001e'Þq\u009e²^ÿ\u001f=ß:\u009f½_\u0089\u001fÌØ\r\u0098AX\u0088\u0018ÑÙ\u001b\u0099^Y¿\u0019ìÚ/\u009a.Z\u0095\u001aêÛ;\u009b~[\u007f\u001b\u0087ÛÑ\u0094\u0012T_\u0014\u009dÔö\u0095\u0011Ub\u0015¦Õá\u00962VP\u0016¹Öí\u0097?W\u0019\u0017\\ÐFo\u0098¯Åï\"/qnµ®òî!.|m\u0082\u00adÝí\u0006÷CH¤\u0088çÈ#\btI§\u0089ÊÉ0\t@J\u0096\u008aÁÊ!\nXK\u0086\u008bÍË\u0018\u000b/K`\u008c»¤ã\u001b\u001cÛM\u009b\u0088[é\u001a\u0011ÚG\u009a\u0084Zé\u0019+\u0000I¿©\u007fø?>ÿu¾§~ë>5þO½\u008a}ì=\rýD¼\u0095\u0000I¿©\u007fø?>ÿu¾§~ë>5þO½\u008a}ì=\rýD¼\u0095|ô<\u0015ü3¼p{\u00ad;âû5»f\u0000D¿\u0090\u007fÊ?\rÿt¾\u0082~ñ>9þWvEÉ\u008d\tÃID\u0089WÈ\u009f\bßH\u0000\u0088iË¬\u000b K.\u008bsÊ¤\n÷J9\u008a\u0003Ê\f\r\u008fMÎ\u008d\u0005Í\u001c\fºLî\u008c\u0004ÌC\u000fªOÜ\u008f?Ïw\u000e©\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½¦}É=\u0002ý^¼\u0091|Ê<0ü)¼w{¼;éû>»qzª\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½\u00ad}Æ=\u0018ýU¼\u0086|Ë<\bü)¼p{¡;íû<»Xz±:ïú\u0014ºAy\u00869Éù\u0002\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½¶}Í=\u001býQ¼\u0086|Ü<\u0019ü$¼R{¡;èû5»{z\u0099:éú\u0014ºKy\u00859Íù\u0004¹]x\u009b8ðøé¸7x|7©÷þ·1wj\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½¶}Í=\u001býQ¼\u0086|Ü<\u0019ü$¼R{¡;èû5»{z\u0094:õú\u0013ºPy\u008d9Âù\u0015¹FÆ\u009byv¹)ùþ9«xS¸#øê8\u008e{a»\u001aûÌ;\u0086zQº\u000búÎ:óz\u0085½vý?=â}¬¼Bü*<Ù|\u0086¿^ÿ\u0017?ë\u007f\u008a¾\\þ\u001f>2~ý¾ºñi\u0000A¿ \u007fÁ?\"ÿv¾»\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½ª}É=\u0018ýY¼\u0082|Ý<=ü$\u0000N¿¥\u007fü?%ÿf¾±~Ù>8þl½\u0085}Ñ=\u0003ýE¼\u00800²\u008f_O\u0000\u000f×Ï\u0082\u008ezN\n\u000eÃÎ§\u008dTM7\ræÍ§\u008c|L#\fÃÌÚ\u008c¶K_\u000b\u0001ËÚ\u008b\u008fJH\n\u0007ÊìZ9åÔ%\u008be\\¥\täñ$\u0081dH¤,çÜ'¸g}§,æà&\u009bf`¦Pæ\u0006\u0000A¿ \u007fé?<ÿd¾±~ê>\u0012þA½\u0090}Á=\u001aýU¼µ|Ü<8ü!¼p{©\u0000N¿¥\u007fü?%ÿf¾±~Ù>8þv½\u008d}Í=\u001býx¼\u009b|Ô<\u0018ü%¼v\u0000I¿ª\u007fü?)ÿb¾º~ù>0þn½\u0085}Ü=\u0005ýF¼\u0091|ù<\u0018ü\f¼m{»;øû5»zz½:îòkM\u0080\u008dÙÍ\u0000\rCL\u0094\u008cüÌ\u001d\fDO¥\u008fìÏ9\u000faN´\u008eïÎ\u0010\u000e\u000bNU\u0089\u0088ÉÛ\t\u0013IP\u0088\u009eÈÜ\u0000N¿¥\u007fü?%ÿf¾±~Ù>8þd½\u0085}Ü=\rýy¼\u009a|Ì<\u0019ü2¼b{©;ïû5¬\u001b\u0013ðÓ©\u0093pS3\u0012äÒ\u008c\u0092mR<\u0011ßÑ\u0089\u0091\\Q\u0017\u0010ÀÐ\u008e\u0090]P|\u0010>×ó\u0097\u0095Wl\u00172Öù\u0096¬V[\u0016\u0014ÕÏ\u0000N¿¥\u007fü?%ÿf¾±~Ù>8þi½\u008a}Ü=\týB¼\u0092|Ù<\u001fü%\u0085ó:\u0018úAº\u0098zÛ;\fûd»\u0085{Ñ86øt¸µxÁ9 ùv¹µy\u00989×þ\u0010¾C\u0000N¿¥\u007fü?%ÿf¾±~Ù>8þs½\u0089}É=\u001fýX¼¸|Ñ<\u000fü4¼a{¦;éû\"\u0000N¿¥\u007fü?%ÿf¾±~Ù>8þv½\u008d}Í=\u001býr¼\u009d|Ö<\u0018ü%¼v{\u0081;âû$»qzª:úú\u0001ºGy\u008d\f\"³Ãs¯3Nó\u0007²Ö\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½¥}Ì=%ý^¼\u0092|×\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½¦}É=\u0002ý^¼\u0091|Ê<=ü$¼R{¡;éû'\u0000c¿«\u007få?bÿe¾º~ñ>(þY½×}Ì=Bý]¼\u0091|Ü<\u0015ü!¼p{¡;ãû>»:zº:ýú\u000eºJy\u008d9Þù^¹xx\u009d8Êøå¸(xX7 ÷ñ·-wZ6½öÎ¶\nvM5\u009eõñµ\u0010un4\u0095ô¥´ó¡*\u001eÇÞ\u0098\u009eO^\u001a\u001fâß\u0092\u009f[_?\u001cÀÜ¯\u009cd\\8\u001d÷Ý¬\u009d[]B\u001d4ÚÇ\u009a\u008fZA\u001a>Û×\u009b\u0089[r\u001b'Øà\u0098¯Xd¶þ\t\u0001ÉP\u0089\u0095Iô\b\fÈZ\u0088\u0099Hô\u000b6Ë^\u008b¿Kô\n\u0005Ê`\u008a¹J\u009a\nÒÍ\u000b\u0013\u0095¬rl1,õì¢\u00adqm\u000e-ïí¾®]n\u0019.Ô4À\u008b'Kd\u000b Ë÷\u008a$J[\nºÊð\u0089\u0003I[\t\u009bÉ×\u0088\u0005HN¬\u008f\u0013hÓ+\u0093ïS¸\u0012kÒ\u0014\u0092õR»\u0011@Ñ\u0000\u0091Ö\u0003ñ¼9|w<ðü÷½(}c=ºýË¾E~^>ÐþË¿\u0014\u007fE?\u0080ÿ¡¿ùx/8lø¡¸ãy+9jù\u0081¹\u0098z\u0018:_ú\u008cºÈ{\u000f;\\û<»\u0094{û40ôl´£tø5\u000fõVµ uÓ6\u001böU\u0000B¿¥\u007fæ?\"ÿu¾¦~Ù>8þv½\u008d}Í=\u001bý|¼\u009d|Ë<\bü%¼j{\u00ad;þ\u0000I¿ª\u007fü?)ÿb¾§~ì>5þT½\u008d}É=\u0000ýq¼\u0090xWÇ´\u0007âG7\u0087|Æ¹\u0006òF+\u0086JÅ\u0093\u0005×E\u001e\u0085oÄ\u008e\u0004ïD\f\u00848Äux\u008dÇn\u00078Gí\u0087¦Æc\u0006(Fñ\u0086\u0090ÅI\u0005\rEÄ\u0085µÄT\u00040DÑ\u0084÷Ä´\u0003iC&\u0083ñÃ¢\u0000I¿ª\u007fü?)ÿb¾§~ì>5þT½\u008d}É=\u0000ýq¼\u0090|ê<\u0019ü1¼q{\u00ad;ÿû$T\u009aëi+7kå«ªêx*5jðª©éH\u0000R¿¡\u007fÿ?-ÿb¾°~ý>8þa½\u0080}á=\u0002ýV¼\u009b|èÃ\u001b\u0003EC\u0097\u0083ØÂ\n\u0002GB\u0082\u0082ÛÁ:\u0001^A¿\u0081ùÀ:\u0000g@¨\u0080\u009fÀÌ\u0000R¿¡\u007fÿ?-ÿb¾°~ý>8þa½\u0080}ú=\týA¼\u0081|Ý<\u000fü4%Y\u009a´Zë\u001a<Úi\u009b\u0091[á\u001b(ÛL\u0098¸XÓ\u0018\rØ@\u0099\u0093YÞ\u0019\u001dÙ<\u0099e^´\u001eøÞ)\u009e@_©\u0000L¿¡\u007fþ?)ÿ|¾\u0084~ô>=þY½\u00ad}Æ=\u0018ýU¼\u0086|Ë<\bü)¼p{¡;íû<»Uz¼:Ðú\tºWy\u009c9Éù\u001e¹Qx\u008a\u0000g¿¡\u007fü?\u001cÿ|¾µ~û>9þM½\u0081}Æ=\u0018ý~¼\u0095|Õ<\u0019\u0000g¿¡\u007fü?\u000eÿq¾º~ö>9þR½¨}É=\u0015ý_¼\u0081|Ì<,ü,¼e{«;éû=»qz¶:èú.ºEy\u00859ÉWáè'(zh\u0083¨ûé\")li¿©Õê\u0011*Gj\u0085ªØë6+_k\u008e«§ëÈ,=le¬¸C`ü¡<í|\u0004¼|ý¥=ë}8½Rþ\u0096>À~\u0002¾_ÿ±?Ø\u007f\t¿ ÿI8 xþ¸%øp9·yø¹\u0013¡i\u001eºÞþ\u009e8^}\u001fªßÊ\u009f*_K\u001c\u008dÜÖ\u009c\u0004\\X\u001d\u0086ÝÌ\u009d\t]\u001f\u001d~Ú§\u009aöZ\u0007\u001afÛ°\u009bó[\u001e\u001bQØ\u0096\u0098Å\u0000s¿¡\u007fü?\u0002ÿq¾ ~ñ>*þE½¥}Ì= ýY¼\u0087|Ì<\u0019ü.¼a{ºP«ïm/0oÓ¯¹îj.\"nõ®\u009eíl-\u0005mÔ\u00ad\u009d".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1446);
        f97138 = cArr;
        f97139 = -3218972434087559228L;
    }

    public C13040bq(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91584(Placement placement) {
        if (placement != null) {
            f97137 = (f97136 + 13) % 128;
            return placement.getPlacementName();
        }
        f97137 = (f97136 + 113) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static JSONObject m91585(ImpressionData impressionData) {
        int i3 = f97136 + 121;
        f97137 = i3 % 128;
        if (i3 % 2 != 0) {
            impressionData.getAllData();
            throw null;
        }
        JSONObject allData = impressionData.getAllData();
        int i4 = f97137 + 11;
        f97136 = i4 % 128;
        if (i4 % 2 != 0) {
            return allData;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m91586(LevelPlayNativeAd levelPlayNativeAd, LevelPlayNativeAdListener levelPlayNativeAdListener) {
        int i3 = f97136 + 73;
        f97137 = i3 % 128;
        int i4 = i3 % 2;
        levelPlayNativeAd.setListener(levelPlayNativeAdListener);
        if (i4 != 0) {
            int i5 = 88 / 0;
        }
        int i6 = f97136 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f97137 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 91 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91587(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97138[i4 + i5]) ^ (((long) i5) * f97139)) ^ ((long) c3));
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

    /* JADX INFO: renamed from: ﻛ */
    private static String m91588(IronSourceBannerLayout ironSourceBannerLayout) {
        int i3 = f97136 + 21;
        f97137 = i3 % 128;
        int i4 = i3 % 2;
        String placementName = ironSourceBannerLayout.getPlacementName();
        if (i4 != 0) {
            int i5 = 22 / 0;
        }
        return placementName;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91589(AdData adData) {
        f97136 = (f97137 + 77) % 128;
        String strM91597 = m91597(adData);
        int i3 = f97136 + 87;
        f97137 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM91597;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ JSONObject m91590(ImpressionData impressionData) {
        int i3 = f97136 + 97;
        f97137 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91585(impressionData);
        }
        m91585(impressionData);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91591(ImpressionDataListener impressionDataListener) {
        f97137 = (f97136 + 123) % 128;
        m91598(impressionDataListener);
        f97137 = (f97136 + 113) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91592(Placement placement) {
        f97136 = (f97137 + 13) % 128;
        String strM91584 = m91584(placement);
        f97137 = (f97136 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        return strM91584;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91593(LevelPlayNativeAd levelPlayNativeAd, LevelPlayNativeAdListener levelPlayNativeAdListener) {
        f97137 = (f97136 + 41) % 128;
        m91586(levelPlayNativeAd, levelPlayNativeAdListener);
        f97137 = (f97136 + 13) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91594(ImpressionDataListener impressionDataListener) {
        int i3 = f97136 + 3;
        f97137 = i3 % 128;
        int i4 = i3 % 2;
        m91596(impressionDataListener);
        if (i4 != 0) {
            throw null;
        }
        int i5 = f97136 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
        f97137 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91595(IronSourceBannerLayout ironSourceBannerLayout) {
        int i3 = f97137 + 63;
        f97136 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91588(ironSourceBannerLayout);
        }
        m91588(ironSourceBannerLayout);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m91596(ImpressionDataListener impressionDataListener) {
        int i3 = f97136 + 45;
        f97137 = i3 % 128;
        int i4 = i3 % 2;
        IronSource.removeImpressionDataListener(impressionDataListener);
        if (i4 != 0) {
            throw null;
        }
        f97136 = (f97137 + 31) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91597(AdData adData) {
        f97137 = (f97136 + 97) % 128;
        String serverData = adData.getServerData();
        f97136 = (f97137 + 95) % 128;
        return serverData;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m91598(ImpressionDataListener impressionDataListener) {
        f97136 = (f97137 + 93) % 128;
        IronSource.addImpressionDataListener(impressionDataListener);
        f97137 = (f97136 + 9) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91587((char) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getFadingEdgeLength() >> 16) + 16, KeyEvent.keyCodeFromString("") + 1296).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13040bq.m91592((Placement) list.get(0));
            }
        });
        map.put(m91587((char) View.getDefaultSize(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 28, 1312 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13040bq.m91595((IronSourceBannerLayout) list.get(0));
            }
        });
        map.put(m91587((char) (ExpandableListView.getPackedPositionChild(0L) + 22407), 20 - MotionEvent.axisFromString(""), 1339 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13040bq.m91590((ImpressionData) list.get(0));
            }
        });
        map.put(m91587((char) (17153 - (Process.myTid() >> 22)), KeyEvent.keyCodeFromString("") + 25, View.getDefaultSize(0, 0) + 1361).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13040bq.m91591((ImpressionDataListener) list.get(0));
                return null;
            }
        });
        map.put(m91587((char) (41243 - Color.red(0)), KeyEvent.normalizeMetaState(0) + 28, TextUtils.lastIndexOf("", '0') + 1387).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13040bq.m91594((ImpressionDataListener) list.get(0));
                return null;
            }
        });
        map.put(m91587((char) (ViewConfiguration.getTapTimeout() >> 16), AndroidCharacter.getMirror('0') - 29, 1414 - ExpandableListView.getPackedPositionType(0L)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13040bq.m91593((LevelPlayNativeAd) list.get(0), (LevelPlayNativeAdListener) list.get(1));
                return null;
            }
        });
        map.put(m91587((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 20684), 13 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1432 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13040bq.m91589((AdData) list.get(0));
            }
        });
        f97137 = (f97136 + 47) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x0524  */
    /* JADX WARN: Code duplicated, block: B:108:0x0528  */
    /* JADX WARN: Code duplicated, block: B:6:0x0031  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final Class mo91187(String str) {
        int i3 = f97137 + 71;
        f97136 = i3 % 128;
        byte b3 = 2;
        if (i3 % 2 == 0) {
            str.hashCode();
            throw null;
        }
        switch (str.hashCode()) {
            case -2063883567:
                if (!str.equals(m91587((char) (23157 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 18 - (Process.myTid() >> 22), 628 - (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    f97136 = (f97137 + 21) % 128;
                    b3 = Ascii.SUB;
                }
                break;
            case -2054763962:
                if (!str.equals(m91587((char) (12541 - Process.getGidForName("")), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 26, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -2044561387:
                if (!str.equals(m91587((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), Color.alpha(0) + 21, View.MeasureSpec.makeMeasureSpec(0, 0) + 731).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case -2012752057:
                if (!str.equals(m91587((char) (View.resolveSizeAndState(0, 0, 0) + 9493), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 23, 1242 - Color.alpha(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 56;
                }
                break;
            case -1879025222:
                if (!str.equals(m91587((char) ('0' - AndroidCharacter.getMirror('0')), 9 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 369 - (Process.myTid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    f97137 = (f97136 + 23) % 128;
                    b3 = Ascii.f52489SI;
                }
                break;
            case -1810844504:
                if (!str.equals(m91587((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 20 - Color.blue(0), 1087 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                    b3 = -1;
                } else {
                    b3 = 47;
                }
                break;
            case -1704786309:
                if (!str.equals(m91587((char) (ViewConfiguration.getTouchSlop() >> 8), 20 - ((Process.getThreadPriority(0) + 20) >> 6), 90 - Color.green(0)).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97136 + 79;
                    f97137 = i4 % 128;
                    if (i4 % 2 == 0) {
                        b3 = 4;
                    }
                }
                break;
            case -1678289205:
                if (!str.equals(m91587((char) Color.green(0), (Process.myPid() >> 22) + 48, 42 - (ViewConfiguration.getScrollBarSize() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1406023077:
                if (!str.equals(m91587((char) (54895 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 50 - (ViewConfiguration.getPressedStateDuration() >> 16), Color.green(0) + InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1323215337:
                if (str.equals(m91587((char) (53263 - KeyEvent.getDeadChar(0, 0)), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 11, Process.getGidForName("") + 293).intern())) {
                    b3 = 10;
                } else {
                    b3 = -1;
                }
                break;
            case -1282106699:
                if (!str.equals(m91587((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 50 - View.resolveSize(0, 0), 906 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97137 + BuildConfig.API_LEVEL;
                    f97136 = i5 % 128;
                    if (i5 % 2 != 0) {
                        b3 = 40;
                    } else {
                        b3 = Ascii.f52482FF;
                    }
                }
                break;
            case -1276273849:
                if (str.equals(m91587((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getFadingEdgeLength() >> 16) + 22, (Process.myPid() >> 22) + 347).intern())) {
                    b3 = Ascii.f52490SO;
                } else {
                    b3 = -1;
                }
                break;
            case -1115843213:
                if (!str.equals(m91587((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 13 - ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 333).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1088585376:
                if (!str.equals(m91587((char) (41317 - MotionEvent.axisFromString("")), TextUtils.indexOf("", "") + 29, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 956).intern())) {
                    b3 = -1;
                } else {
                    b3 = 41;
                }
                break;
            case -989825485:
                if (!str.equals(m91587((char) (ViewConfiguration.getPressedStateDuration() >> 16), ImageFormat.getBitsPerPixel(0) + 20, Gravity.getAbsoluteGravity(0, 0) + 646).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case -838208757:
                if (!str.equals(m91587((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), Process.getGidForName("") + 19, 665 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case -643050252:
                if (!str.equals(m91587((char) (TextUtils.indexOf("", "", 0) + 27231), 45 - (Process.myTid() >> 22), 175 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -609786639:
                if (!str.equals(m91587((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 21704), TextUtils.indexOf("", "", 0) + 10, 1183 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 52;
                }
                break;
            case -559540471:
                if (!str.equals(m91587((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), KeyEvent.getDeadChar(0, 0) + 30, 499 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case -498709917:
                if (!str.equals(m91587((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 30917), 22 - Color.blue(0), ExpandableListView.getPackedPositionType(0L) + 1140).intern())) {
                    b3 = -1;
                } else {
                    b3 = 50;
                }
                break;
            case -498060603:
                if (!str.equals(m91587((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), ExpandableListView.getPackedPositionType(0L) + 9, View.combineMeasuredStates(0, 0) + 15).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -393802555:
                if (!str.equals(m91587((char) (TextUtils.lastIndexOf("", '0', 0) + 31931), 19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 1206 - Process.getGidForName("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 54;
                }
                break;
            case -284636416:
                if (!str.equals(m91587((char) (Gravity.getAbsoluteGravity(0, 0) + 13442), 15 - View.MeasureSpec.makeMeasureSpec(0, 0), 1016 - Color.argb(0, 0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 44;
                }
                break;
            case -154075626:
                if (!str.equals(m91587((char) (ViewConfiguration.getEdgeSlop() >> 16), 21 - TextUtils.indexOf("", ""), Color.alpha(0) + 816).intern())) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case -153002112:
                if (!str.equals(m91587((char) (914 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 44 - TextUtils.indexOf((CharSequence) "", '0', 0), 1043 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 46;
                }
                break;
            case 30304559:
                if (!str.equals(m91587((char) (50902 - Process.getGidForName("")), 36 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.blue(0) + IronSourceError.ERROR_AD_UNIT_CAPPED).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 85893348:
                if (!str.equals(m91587((char) (46775 - TextUtils.getCapsMode("", 0, 0)), (-16777197) - Color.rgb(0, 0, 0), 985 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 42;
                }
                break;
            case 149942051:
                if (!str.equals(m91587((char) (View.combineMeasuredStates(0, 0) + 42154), TextUtils.lastIndexOf("", '0') + 11, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 323).intern())) {
                    b3 = -1;
                } else {
                    int i6 = f97136 + 37;
                    f97137 = i6 % 128;
                    if (i6 % 2 == 0) {
                        b3 = Ascii.f52482FF;
                    } else {
                        b3 = 40;
                    }
                }
                break;
            case 204897024:
                if (!str.equals(m91587((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), 20 - ((byte) KeyEvent.getModifierMetaStateMask()), ((Process.getThreadPriority(0) + 20) >> 6) + InterfaceC13754e.a.ERROR_INSTANCE_LOAD_EMPTY_SERVER_DATA).intern())) {
                    b3 = -1;
                } else {
                    b3 = 51;
                }
                break;
            case 307677661:
                if (!str.equals(m91587((char) (5078 - TextUtils.indexOf((CharSequence) "", '0', 0)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 11, TextUtils.getOffsetAfter("", 0) + 1004).intern())) {
                    b3 = -1;
                } else {
                    b3 = 43;
                }
                break;
            case 308060116:
                if (!str.equals(m91587((char) (ImageFormat.getBitsPerPixel(0) + 44238), 12 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1032 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 45;
                }
                break;
            case 320151695:
                if (!str.equals(m91587((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 14 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), Color.blue(0) + 1108).intern())) {
                    b3 = -1;
                } else {
                    int i7 = f97136 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
                    f97137 = i7 % 128;
                    b3 = i7 % 2 == 0 ? (byte) 48 : (byte) 100;
                }
                break;
            case 334118616:
                if (!str.equals(m91587((char) Color.green(0), Color.rgb(0, 0, 0) + 16777239, 409 - KeyEvent.keyCodeFromString("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 663296747:
                if (!str.equals(m91587((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 18 - KeyEvent.getDeadChar(0, 0), (-16777192) - Color.rgb(0, 0, 0)).intern())) {
                    b3 = -1;
                }
                break;
            case 766880816:
                if (!str.equals(m91587((char) TextUtils.getOffsetAfter("", 0), ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52483FS, 837 - Color.blue(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 36;
                }
                break;
            case 779287609:
                if (!str.equals(m91587((char) (21482 - ExpandableListView.getPackedPositionGroup(0L)), 23 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 220 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 823061407:
                if (!str.equals(m91587((char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getPressedStateDuration() >> 16) + 17, 778 - TextUtils.indexOf((CharSequence) "", '0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 894546539:
                if (!str.equals(m91587((char) ExpandableListView.getPackedPositionType(0L), 24 - Color.argb(0, 0, 0, 0), TextUtils.indexOf("", "") + 683).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 1052532031:
                if (!str.equals(m91587((char) TextUtils.getOffsetBefore("", 0), TextUtils.getOffsetAfter("", 0) + 14, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1192).intern())) {
                    b3 = -1;
                } else {
                    b3 = 53;
                }
                break;
            case 1069602180:
                if (!str.equals(m91587((char) (61989 - KeyEvent.normalizeMetaState(0)), (ViewConfiguration.getPressedStateDuration() >> 16) + 24, 707 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 1081984916:
                if (!str.equals(m91587((char) (34236 - ((byte) KeyEvent.getModifierMetaStateMask())), (ViewConfiguration.getPressedStateDuration() >> 16) + 20, 796 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 34;
                }
                break;
            case 1180349927:
                if (!str.equals(m91587((char) (41900 - View.MeasureSpec.makeMeasureSpec(0, 0)), 50 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), ExpandableListView.getPackedPositionGroup(0L) + 242).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 1226831433:
                if (!str.equals(m91587((char) Drawable.resolveOpacity(0, 0), 15 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 870).intern())) {
                    b3 = -1;
                } else {
                    b3 = 38;
                }
                break;
            case 1266525324:
                if (!str.equals(m91587((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), 21 - View.MeasureSpec.getSize(0), 886 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 39;
                }
                break;
            case 1267145181:
                if (!str.equals(m91587((char) (30750 - Gravity.getAbsoluteGravity(0, 0)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17, 1122 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 49;
                }
                break;
            case 1304950957:
                if (!str.equals(m91587((char) (ImageFormat.getBitsPerPixel(0) + 1), View.resolveSize(0, 0) + 15, (-1) - ExpandableListView.getPackedPositionChild(0L)).intern())) {
                    b3 = -1;
                } else {
                    f97136 = (f97137 + 25) % 128;
                    b3 = 0;
                }
                break;
            case 1432059210:
                if (!str.equals(m91587((char) (ViewConfiguration.getTouchSlop() >> 8), 39 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), Gravity.getAbsoluteGravity(0, 0) + 461).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 1517126868:
                if (!str.equals(m91587((char) (TextUtils.getTrimmedLength("") + 6559), View.MeasureSpec.makeMeasureSpec(0, 0) + 15, (ViewConfiguration.getWindowTouchSlop() >> 8) + 160).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1628896204:
                if (!str.equals(m91587((char) (44117 - (ViewConfiguration.getEdgeSlop() >> 16)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 27, 752 - (Process.myTid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 1773831812:
                if (!str.equals(m91587((char) Gravity.getAbsoluteGravity(0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 14, 589 - Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case 1870849118:
                if (!str.equals(m91587((char) (ViewConfiguration.getWindowTouchSlop() >> 8), ExpandableListView.getPackedPositionGroup(0L) + 17, 1225 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 55;
                }
                break;
            case 1910059890:
                if (!str.equals(m91587((char) TextUtils.getCapsMode("", 0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 17, 571 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 1910219460:
                if (!str.equals(m91587((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 63233), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18, 305 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1955369613:
                if (!str.equals(m91587((char) (3171 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), TextUtils.getCapsMode("", 0, 0) + 6, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 863).intern())) {
                    b3 = -1;
                } else {
                    b3 = 37;
                }
                break;
            case 1955530641:
                if (!str.equals(m91587((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), Color.blue(0) + 6, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 565).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 2019413793:
                if (!str.equals(m91587((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 30245), 31 - (ViewConfiguration.getScrollBarSize() >> 8), TextUtils.indexOf((CharSequence) "", '0') + 379).intern())) {
                    b3 = -1;
                } else {
                    int i8 = f97137 + 59;
                    f97136 = i8 % 128;
                    b3 = i8 % 2 != 0 ? Ascii.DLE : (byte) 92;
                }
                break;
            case 2019599576:
                if (!str.equals(m91587((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), Color.alpha(0) + 29, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 431).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 2102577435:
                if (!str.equals(m91587((char) TextUtils.getOffsetBefore("", 0), 31 - (ViewConfiguration.getFadingEdgeLength() >> 16), TextUtils.indexOf("", "", 0, 0) + 1265).intern())) {
                    b3 = -1;
                } else {
                    f97136 = (f97137 + 121) % 128;
                    b3 = 57;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return AbstractAdapter.class;
            case 1:
                return Placement.class;
            case 2:
            case 3:
                return ControllerActivity.class;
            case 4:
            case 5:
                return InterstitialActivity.class;
            case 6:
            case 7:
                return OpenUrlActivity.class;
            case 8:
            case 9:
                return IronSourceBannerLayout.class;
            case 10:
                return ISBannerSize.class;
            case 11:
                return BannerSmashListener.class;
            case 12:
                return IronSource.class;
            case 13:
                return ImpressionData.class;
            case 14:
                return ImpressionDataListener.class;
            case 15:
            case 16:
                return DTBAdView.class;
            case 17:
                return LevelPlayBannerListener.class;
            case 18:
                return LevelPlayInterstitialListener.class;
            case 19:
                return LevelPlayRewardedVideoAutomaticListener.class;
            case 20:
                return LevelPlayRewardedVideoListener.class;
            case 21:
                return LevelPlayRewardedVideoManualListener.class;
            case 22:
                return AdInfo.class;
            case 23:
                return LevelPlayNativeAd.class;
            case 24:
                return NativeAdLayout.class;
            case 25:
                return LevelPlayNativeAdListener.class;
            case 26:
                return LevelPlayMediaView.class;
            case 27:
                return AdapterNativeAdData.class;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return NativeAdViewHolder.class;
            case 29:
                return InternalNativeAdListener.class;
            case 30:
                return NativeAdAdapterInterface.class;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return NativeAdDataInterface.class;
            case 32:
                return NativeAdInteractionListener.class;
            case 33:
                return NativeAdInterface.class;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return NativeAdLoadListener.class;
            case C24020c9.f164483J /* 35 */:
                return NativeAdSmashListener.class;
            case 36:
                return NativeAdViewBinderInterface.class;
            case 37:
                return AdData.class;
            case C24020c9.f164484K /* 38 */:
                return LevelPlayAdInfo.class;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
                return LevelPlayBannerAdView.class;
            case 41:
                return LevelPlayBannerAdViewListener.class;
            case 42:
                return IronSourceAds.AdFormat.class;
            case 43:
                return BannerAdInfo.class;
            case 44:
                return BannerAdRequest.class;
            case 45:
            case 46:
                return BannerAdView.class;
            case 47:
                return BannerAdViewListener.class;
            case 48:
                return InterstitialAd.class;
            case 49:
                return InterstitialAdInfo.class;
            case 50:
                return InterstitialAdListener.class;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                return InterstitialAdRequest.class;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                return RewardedAd.class;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                return RewardedAdInfo.class;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                return RewardedAdListener.class;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                return RewardedAdRequest.class;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                return LevelPlayInterstitialAd.class;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                return LevelPlayInterstitialAdListener.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97137 = (f97136 + 89) % 128;
        String sDKVersion = IronSourceUtils.getSDKVersion();
        f97137 = (f97136 + 117) % 128;
        return sDKVersion;
    }
}
