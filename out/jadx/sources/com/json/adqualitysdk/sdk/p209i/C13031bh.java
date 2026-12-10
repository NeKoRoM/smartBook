package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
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
import com.applovin.adview.AdViewController;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenThemedActivity;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.adview.AppLovinInterstitialActivity;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorEntity;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorMessagingService;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.impl.adview.AdViewControllerImpl;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.nativeAd.AppLovinMediaView;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.AppLovinMediationAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.adapters.MediationAdapterRouter;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlayAdError;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bh */
/* JADX INFO: loaded from: classes10.dex */
public final class C13031bh extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96958 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f96959;

    /* JADX INFO: renamed from: ﾇ */
    private static long f96960;

    /* JADX INFO: renamed from: ﾒ */
    private static int f96961;

    static {
        char[] cArr = new char[2053];
        ByteBuffer.wrap("Ônkeª+éÍ(¨h{¯\u001aî×-¬mA¬\u0000\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹n\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00127\u0017öÝµ\u0085¢ö\u001dÀÜ\u008c\u009f\u0015^\u001c\u001eÇÙ¹\u0098o[*\u001béÚ¸\u0095\u0085T\u0003\u0017\u0006×Ý\u0096\u0085Q\\\u0010*Ðö\u0093õR\\\r'Ì\u0019\u008cïO\u008a\u000eIÉ\u0018\u0089åH\u008c\u000bcÊ\u000f\u008aúE°\u0004\u0098\u00807?(þT½±|û<#ûiº\u008fyÈ9\bø@·gv¢5èõ?´b\u0080§?¬þâ½\u0004|a<²ûÓº\u001ey\u007f9\u0082øÖ·ýv,5gõ¾´és22Uò\u0093±Äp//Gîn®¹mà,%ëv«\u0081Ó\u0013l\u0018\u00adVî°/Õo\u0006¨géª*Ëj6«bäI%\u0098fÓ¦\nç] \u0086aá¡'âp#\u009b|ô½êý\r>C\u007f\u0094¸Ùø+\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00077\u0012öÑµ\u0091uG4*óÉ²©r`1+ðæ¯§n\u008e\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00007\u0017öËµ\u0082u@4\u0007óÙ²\u0096r}1=ðü¯§n\u0092.Sí\u0002\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00167\u001böÏµ\u0093u^4\u0002óì²³rg1:ðí¯¬n\u0099.D\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00127\u0017öÜµ\u0097uC46óÌ²»rm1,ðé¯¡n\u0097.zí\u0019¬Ùk\u0090+{ê6©÷h¾\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00177\u0017öÂµ\u0097\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00107\u0007öÈµ\u0097joÕd\u0014*WÌ\u0096©Öz\u0011\u001bPÖ\u0093·ÓJ\u0012\t]5\u009cøß¨\u001fk^>\u0099çØ\u008e\u0018_[\u0004\u009aïÅ\u0082\u0004¦D}\u0087,Æ÷\u0001¾AY\u0080\u0002ÃÕ\u0002\u0083BD\u0014\u0007«\fjB)¤èÁ¨\u0012os.¾íß\u00ad\"lv#]â\u008c¡Ça\u001e Iç\u0092¦õf3%dä\u008f»àÒÆmÍ¬\u0083ïe.\u0000nÓ©²è\u007f+\u0000kèª¡å¯$Vg\u0010§Üæ !D`) úã¿\"f}1¼\u0002\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00177\u001böÊµ\u0084uE4\u0005óÅ²\u0093ry1>ðä\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00127\u0017öÝµ\u0085ui4\u0010óÅ²´r`1\u0002ðá¯±n\u0088.Sí\u001e¬Ïk\u0096\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0086¹cx 7\u001bö×µ¤uE4\u0003ó×\u0000A¿^~\"=Çü\u008d¼U{\u001f:ùù¾¹~x67\u0011öÔµ\u009euI4\u0014óé²·rd1\"\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0091¹nx\u00067\u001föËµ\u0097\u0000M¿[~\f=ïü\u008c¼t{5:óù§(î\u0097øV¯\u0015DÔ%\u0094õS\u009a\u0012GÑ\u0000\u0091ÝP\u008e\u001f©Þr\u009d0]ã\u001c\u0084ÛgO'ð11fr\u0096³çó?4Wu\u008e¶Þö\u00057JxU¹¶\fe³sr$1Çð¤°\\w\u001d6Ûõ\u008fµkt\u0001;&úü\u0000M¿[~\f=èü\u009d¼N{0:åù³¹xx!7\u001böÖµ³uH4/óÍ²ªrxÏüpê±½ò^3=sò´\u009dõS6\u0004vÉ·¥ø®9{z\"ºðû²<e}\u000e½×þ\u008c?p`\u001e¡=áë½=\u0002/Ã`\u0080·Aù\u0001&ÆE\u0087\u0089DÎ\u0004)ÅQ\u008a|K¾\bëÈ?\u0089sN\u0099\u000fÇÏ\u0014\u008cR9Ï\u0086ÙG\u008e\u0004mÅ\u000e\u0085ÁB®\u0003`À7\u0080ú\u0000M¿[~\f=ïü\u008c\u0000M¿[~\f=ïü\u008c¼d{3:äù½¹kx0Nùñï0¸s[²8òÚ5\u0081tQ·\u0010÷Û6\u009ey¯¸~\u001cI£_b\b!ëà\u0088 pg1&÷å£¥Od$+6êÕ©\u0085i\\(\u0007ïÊ®»nb\u0000M¿[~\f=üü\u008d¼U{=:äù´ÍÄrÒ³\u0085ðu1\u0004qÜ¶´÷m4=tæµ©ú¶;Ux7¸Ìù\u009c>]\u007f6¿óü¢=s&\u008c\u0099\u009eXÑ\u001b\u0006ÚH\u009a\u0097]ô\u001c8ß\u007f\u009f\u008a^á\u0011ÞÐ\t\u0093GS\u0088\u0012ÕÕ#\u0094zT¦\u0017ê\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u009d¹ox 7\u0017öÙµ\u0086uE4\tóÎ²\u009brp1/ðø¯¶n\u0099.D\u008cz3hò'±ðp¾0a÷\u0002¶Îu\u00895|ô\u0017»(zÿ9±ù~¸#\u007fÅ>\u0082þV½\r|Ú#\u0087\u0000M¿[~\f=ïü\u008c¼t{5:óù§¹Kx 7\u001föÈµ\u0086uI4\u0014\u0000M¿[~\f=çü\u0086¼V{9:äù£¹~x-7\nöÑµ\u0093u@4'óÄ²»rd1:ðí¯°)\u009c\u0096\u008aWÝ\u0014-Õ\\\u0095\u0084Rì\u00135Ðe\u0090¾Qñ\u001eîß\r\u009cB\\\u008d\u001dÃÚ\u0014\u009byå\bZ\u001e\u009bIØ¸\u0019ÄY\u0000\u009ewß²\u001cù\\\u001f\u009dsÒT\u0013\u008bPÞ\u0090\rÑF\u0016\u0097\u0000M¿[~\f=ïü\u008c¼C{,:âùµ¹xx\u00147\u001föÊµ\u0093uA4\u0003óÔ²¿rf1=\u0000M¿[~\f=ïü\u008c¼C{,:âùµ¹xx\u00167\u001böËµ\u0082uC4\bóÓ²¿rD1/ðú¯£n\u0091.Sí\u0004¬Ïk\u0096+m\u0000M¿[~\f=ïü\u008c¼C{,:âùµ¹xx\u00177\u0017ößµ\u009cuM4\nóã²µrx1\"ðí¯¡n\u0088._í\u001f¬Äk´+\u007fê*©óh¡(cç4¦\u001feÆ$\u009dæÊYÜ\u0098\u008bÛh\u001a\u000bZÄ\u009d«Üe\u001f2_ÿ\u009e\u008aÑ\u0097\u0010VS\u0001\u0093ÂÒ\u0080\u0015KT4\u0094é×¨\u0016{I,\u0088\u0014Èß\u000b§JL\u008d\u0011Íø\f²Op\u008e?Îä\u0001µ@\u008e\u0000M¿[~\f=ïü\u008c¼C{,:âùµ¹xx\b7\u0017öËµ\u0086uI4\bóÅ²¨\u001c4£\"bu!\u0096àõ \rgL&\u008aåÞ¥2dY+fê±©ÿi0(mï\u0095®Ên\u001e-Cì\u0094³Õrà2=ö{Im\u0088:ËÑ\n°J`\u008d\u000fÌÒ\u000f\u0095OH\u008e\u001bÁ<\u0000çC¥\u0083vÂ\u0011\u0005òD\u008d\u0084RÇ\f\u0006ÛY\u0086\u0098\u0086Øi\u001b5Zè\u009d·ÝF\u001c\u000b_Ö\u0010\u009f¯\u0089nÞ-.ì_¬\u0087kï*6éf©½hò'íæ\u000e¥Ae\u008e$Àã\u0017¢zb\u008a!õà)¿d~K>\u008aýÇ¼\n\u0000M¿[~\f=ýü\u0081¼E{2:÷ù¼¹Ix+7\u0012öÔµ\u0097uO4\u0012óÉ²µrz1\u0002ðá¯±n\u0088.Sí\u001e¬Ïk\u0096\u0000M¿[~\f=ëü\u009a¼P{3:äÂª}¡¼ïÿ\t>l~¿¹Þø\u0013;y{\u0093ºÀõô47wz·¦öþ1?p|°\u009eóË2\u0002mN¬rì¯\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0092¹xx+7\u001föÜµ\u0091uM4\u0015óÔ²\u0097ru1 ðé¯¥n\u0099.Dí\"¬Ïk\u0087+{ê1©äh©(tOìðç1©rO³*óù4\u0098uU¶>öÈ7\u0084x¾¹`ú1:è{¨¼lý\u0003=Ö~\u0091¿hà\n!\"aè¢¼ã`$,\u0006Õ¹Ãx\u008f;Uú\u000bºÚ}£<cÿ'¿è~½1\u009aðc³\u0001sÉ2\u0083õW´+tç7\u0091ös©$h\u0006Æ£y¨¸æû\u0000:ez¶½×ü\u001a?q\u007f\u0087¾Ëññ0/s~³§òç5#tL´\u0099÷Þ\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0093¹ex)7\u0013öÍµ\u009cuE4\u0005óÁ²®r{1<ðÛ¯·n\u009e.Eí\u0013¬Øk\u008d+|ê=©à\u008a\u000e5\u0005ôK·\u00advÈ6\u001bñz°·sÜ3*òf½\\|\u0082?Óÿ\n¾Jy\u008e8áø4»sz\u0097%øäÑ¤\u0015gV&\u0096áÃ¡4`em\u0090Ò\u009b\u0013ÕP3\u0091VÑ\u0085\u0016äW)\u0094BÔ´\u0015øZÂ\u009b\u001cØM\u0018\u0094YÔ\u009e\u0010ß\u007f\u001fª\\í\u009d\u0014Âv\u0003^C\u0094\u0080ÀÁ\u001c\u0006\\F¡\u0087îÄ\u0010\u0005xE¥\u008açËÂ\b\u0006IZ\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u0093¹ex)7\u0013öÍµ\u009cuE4\u0005óÁ²®r{1<ðÍ¯¬n\u0088._í\u0004¬Ó±¾\u000eµÏû\u008c\u001dMx\r«ÊÊ\u008b\u0007Hi\b\u0080É×\u0086íG4\u0004nÄ¡\u0085üB:\u0003KÃ¿\u0080ÙA\u0012\u001ePßf\u009f\u00ad\\Î\u001d6Úo\u009a\u0088[Ñ\u0018\u0004ÙG\u0099\u0080\u0000c¿U~\u0019=\u0080ü\u0089¼R{,:úù¿¹|x-7\u0010ö\u0096µ\u0093uH4\u0010óÉ²¿rc1`ðÉ¯²n\u008c.zí\u001f¬Ük\u008d+pê\u001e©çh (jç3¦\u0019eÆ$\u008bäM£\fbÈ!¾áu '_á\u001eÚÝ¹\u009dQ\\\u0018\u001bÏÚ\u0096\u009asY \u0018÷Y\u0084æ\u0092'Åd)¥@å\u009f\"üc) |à\u0082!é\u0000M¿[~\f=àü\u0089¼V{5:àùµ¹Kx 72öÑµ\u0081uX4\u0003óÎ²¿rf¤&\u001b0Úg\u0099\u008bXâ\u0018=ß^\u009e\u008b]Þ\u001d ÜK\u0093YR¼\u0011øÑ#\u0090hW¹ô\u001cK\n\u008a]É±\bØH\u0007\u008fdÎ±\räM\u001a\u008cqÃf\u0002\u0084AÓ\u0081\u0011®z\u0011lÐ;\u0093×R¾\u0012aÕ\u0002\u0094×W\u0082\u0017|Ö\u0017\u0099\u001fXæ\u001b Ûl\u0000c¿U~\u0019=\u0080ü\u0089¼R{,:úù¿¹|x-7\u0010ö\u0096µ\u009fuI4\u0002óÉ²»r`1'ðç¯¬nÒ.Xí\u0011¬Þk\u008d+hê=©Óh¨(uçn¦7eÕ$\u0096äf£\u0003bè!¿áf /_Å\u001eÚÝ®\u009d[\\\t\u001bÑ\u0095æ*ðë§¨Ki\")ýî\u009e¯Kl\u001e,àí\u008b¢\u0083cz <àð¡\u008ffb'\u001fçÛ¤\u0080eQ\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u009e¹kx07\u0017öÎµ\u0097um4\u0002\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u009e¹kx07\u0017öÎµ\u0097um4\u0002óå²¬rq1 ðü¯\u008en\u0095.Eí\u0004¬Ïk\u008a+{ê*\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u009e¹kx07\u0017öÎµ\u0097um4\u0002óó²¿rf18ðá¯¡n\u0099\u0000A¿J~\u0004=âü\u0087¼T{5:øù\u009d¹ox 7\u0017öÙµ¤uE4\u0003ó×®û\u0011ðÐ¾\u0093XR=\u0012îÕ\u008f\u0094BW<\u0017ÑÖ\u008d\u0099°XO\u001b-Ûò\u009aµ]{\u001c6ÜÇ\u009f\u0091^EPîïå.«mM¬(ìû+\u009ajW©1éÄ(\u009fg¸¦aå8%Âd\u00ad£Fâ\u0018\"Ëa\u008dE\bú!;xx£¹ÿù3>L\u0000^¿f~\u0010=õü´¼F{r:Ëùû¹Vx 7Z#ï\u009cÃ]\u009c\u001esß\u0010\u009fýX¬\u0019cÚ/\u009aý[\u0094\u0014\u008bÕW\u0096\u001aVÕ\u0017\u0094ÐY\u00914Ö/i\u0003¨\\ë³*Ðj(\u00adiì®/éo9®HáN \u0085c×£\u0012â[%\u009fdí¤\u0004ç{&§yê¸Åø\u0004;Iz\u0084Âá}Í¼\u0092ÿ}>\u001e~ô¹§øw;2{ôº·õ\u00954fw\t·Íö\u00801Wp&°ãó®\u0000g¿_~\u0000=ïü\u008c¼t{5:óù§¹Ix+7\u0010öÌµ\u0080uC4\nóÌ²¿rf^páH \u0017cø¢\u009bâ|%/dÏ§²çp&1i\f¨Ý\u0000g¿_~\u0000=ýü\u0081¼X{9\u0000g¿_~\u0000=úü\u0091¼R{9ä\u0019[!\u009a~Ù\u008a\u0018ùX2\u009fGÞ¡\u001dÊÔ\u008ek¶ªéé\u0004(sh®¯Ôî\u000b-Pm\u0095¬ÈãÞ\"5«/\u0014\u000fÕd\u0096\u0081WÊ\u0017\u0001Ðu\u0091\u0091Rò\u0000i¿I~6=Ïü\u0086¼L{9:äÛDdd¥\u0010æí'¦gj \u001fáÏ\"\u0094bQ£\u0000ì)-ðn»®@ï/\u0013Å¬ým¢.Mï:¯ðh²)[ê\u0004ªÁk\u0088$\u009eåh¦?fï' àa¡\u0019aÅ\"\u0098ãg¼\u0001}0=õþµ¿mx4UyêT+\u0018hÌ©\u0090é].2oï¬\u009aìq-?b9£Üà\u008f Na\u0003¦éç£'pd$¥çúª;\u0096{N¸\u000fùó>\u008a~v¿6üð=±}h²9.r\u0091SP\u0001\u0013ÌÒ\u0088\u0092LU(\u0014å×²\u0097\u007fV\u0002\u0019\tØÏ\u009b¹[D\u001a\u0017ÝÎ\u009c³\\Q\u001f;Þà\u0081¤@\u009f\u0000RÃ\u0016\u0082ÞE\u0097\u0005KÄ:\u0087öF®\u0006hÉ1\u0088\u0018KÁ\u0000g¿_~\u0000=ïü\u0098¼R{\u0010:ùù¦¹cx*7=ö×µ\u009fuA4\u0013óÎ²³rw1/ðü¯\u00adn\u008e.{í\u0015¬Ùk\u0097+\u007fê?©÷h\u0088(gç4¦\u001b d\u001fXÞ\u0001\u009dÊ\\\u009c\u001cGÛ\"\u009aãY¢\u0019IØ<\u0097(Vß\u0015\u0095Õw\u0094\u001eSÁ\u0012¤Òm\u0091\u001aPð\u000f¸Î\u0086\u008eTM\t\fÔË\u0090\u008bhJ;\têÈ©\u0015$ª\u001ckC(£éÊ©\u0015nv/£ìö¬\bmc\"pã\u009a Ø`\u0001!læ\u008e§øg0$hå\u009eºó{Ö\u0000s¿_~\u0000=àü\u0089¼V{5:àùµ¹Kx 7;öÎµ\u0097uB4\u0012óì²³rg1:ðí¯¬n\u0099.DV\u008eé¶(ék\tª`ê¿-Ül\t¯\\ï¢.ÉaÞ 2ãt#«bÚ¥;äZ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2053);
        f96959 = cArr;
        f96960 = -3004697847084040390L;
    }

    public C13031bh(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ */
    private static boolean m91343(AppLovinAd appLovinAd) {
        if (appLovinAd == null) {
            return false;
        }
        f96961 = (f96958 + 55) % 128;
        if (m91348(appLovinAd) != AppLovinAdSize.BANNER && m91348(appLovinAd) != AppLovinAdSize.LEADER) {
            f96961 = (f96958 + 113) % 128;
            if (m91348(appLovinAd) != AppLovinAdSize.MREC) {
                return false;
            }
        }
        f96961 = (f96958 + 29) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static boolean m91344(AppLovinAd appLovinAd) {
        int i3 = f96958 + 19;
        f96961 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (appLovinAd == null || !appLovinAd.getType().equals(AppLovinAdType.INCENTIVIZED)) {
            return false;
        }
        int i4 = f96961 + 87;
        f96958 = i4 % 128;
        return i4 % 2 != 0;
    }

    /* JADX INFO: renamed from: ﭸ */
    private static boolean m91345(AppLovinAd appLovinAd) {
        int i3 = f96958 + 47;
        f96961 = i3 % 128;
        if (i3 % 2 != 0) {
            appLovinAd.isVideoAd();
            throw null;
        }
        boolean zIsVideoAd = appLovinAd.isVideoAd();
        f96961 = (f96958 + 91) % 128;
        return zIsVideoAd;
    }

    /* JADX INFO: renamed from: ﮐ */
    private static String m91346(AppLovinAd appLovinAd) {
        f96961 = (f96958 + 53) % 128;
        String zoneId = appLovinAd.getZoneId();
        f96958 = (f96961 + 3) % 128;
        return zoneId;
    }

    /* JADX INFO: renamed from: ﱟ */
    private static long m91347(AppLovinAd appLovinAd) {
        f96958 = (f96961 + 29) % 128;
        long adIdNumber = appLovinAd.getAdIdNumber();
        int i3 = f96958 + 69;
        f96961 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 6 / 0;
        }
        return adIdNumber;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static AppLovinAdSize m91348(AppLovinAd appLovinAd) {
        int i3 = f96958 + 85;
        f96961 = i3 % 128;
        int i4 = i3 % 2;
        AppLovinAdSize size = appLovinAd.getSize();
        if (i4 != 0) {
            int i5 = 80 / 0;
        }
        int i6 = f96958 + 27;
        f96961 = i6 % 128;
        if (i6 % 2 == 0) {
            return size;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    private static AppLovinAdType m91349(AppLovinAd appLovinAd) {
        int i3 = f96961 + 1;
        f96958 = i3 % 128;
        int i4 = i3 % 2;
        AppLovinAdType type = appLovinAd.getType();
        if (i4 == 0) {
            int i5 = 67 / 0;
        }
        f96961 = (f96958 + 85) % 128;
        return type;
    }

    /* JADX INFO: renamed from: ﻏ */
    static /* synthetic */ boolean m91350(AppLovinAd appLovinAd) {
        int i3 = f96961 + 11;
        f96958 = i3 % 128;
        int i4 = i3 % 2;
        boolean zM91344 = m91344(appLovinAd);
        if (i4 == 0) {
            int i5 = 66 / 0;
        }
        return zM91344;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static AppLovinBroadcastManager m91351(Context context) {
        int i3 = f96961 + 11;
        f96958 = i3 % 128;
        if (i3 % 2 != 0) {
            return AppLovinBroadcastManager.getInstance(context);
        }
        AppLovinBroadcastManager.getInstance(context);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ AppLovinAdType m91352(AppLovinAd appLovinAd) {
        f96961 = (f96958 + 89) % 128;
        AppLovinAdType appLovinAdTypeM91349 = m91349(appLovinAd);
        f96958 = (f96961 + 119) % 128;
        return appLovinAdTypeM91349;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m91353(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver) {
        int i3 = f96958 + 85;
        f96961 = i3 % 128;
        int i4 = i3 % 2;
        AbstractC12996a0.m90743a();
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91354(C13031bh c13031bh, Context context, String str, String str2) {
        int i3 = f96958 + 93;
        f96961 = i3 % 128;
        int i4 = i3 % 2;
        c13031bh.m91365(context, str, str2);
        if (i4 != 0) {
            throw null;
        }
        f96961 = (f96958 + 13) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ long m91355(AppLovinAd appLovinAd) {
        f96961 = (f96958 + 67) % 128;
        long jM91347 = m91347(appLovinAd);
        int i3 = f96958 + 47;
        f96961 = i3 % 128;
        if (i3 % 2 == 0) {
            return jM91347;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ Uri m91356(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i3 = f96958 + 35;
        f96961 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91378(appLovinNativeAdImpl);
        }
        m91378(appLovinNativeAdImpl);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ AdViewController m91357(AppLovinAdView appLovinAdView) {
        f96961 = (f96958 + 9) % 128;
        AdViewController adViewControllerM91373 = m91373(appLovinAdView);
        int i3 = f96961 + 3;
        f96958 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 59 / 0;
        }
        return adViewControllerM91373;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ AppLovinBroadcastManager m91358(Context context) {
        int i3 = f96958 + 3;
        f96961 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91351(context);
        }
        m91351(context);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91359(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver, IntentFilter intentFilter) {
        int i3 = f96961 + 119;
        f96958 = i3 % 128;
        int i4 = i3 % 2;
        m91377(appLovinBroadcastManager, receiver, intentFilter);
        if (i4 == 0) {
            throw null;
        }
        int i5 = f96958 + 7;
        f96961 = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91360(AppLovinNativeAdImpl appLovinNativeAdImpl, AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        f96961 = (f96958 + 57) % 128;
        m91369(appLovinNativeAdImpl, appLovinNativeAdEventListener);
        f96958 = (f96961 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m91361(C13031bh c13031bh, AppLovinAd appLovinAd) {
        f96961 = (f96958 + 51) % 128;
        boolean zM91343 = m91343(appLovinAd);
        int i3 = f96961 + 75;
        f96958 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 19 / 0;
        }
        return zM91343;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Uri m91362(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i3 = f96961 + 105;
        f96958 = i3 % 128;
        int i4 = i3 % 2;
        Uri uriM91371 = m91371(appLovinNativeAdImpl);
        if (i4 == 0) {
            int i5 = 58 / 0;
        }
        return uriM91371;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91363(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96959[i4 + i5]) ^ (((long) i5) * f96960)) ^ ((long) c3));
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
    private static String m91364(MaxAd maxAd) {
        int i3 = f96961 + 79;
        f96958 = i3 % 128;
        if (i3 % 2 == 0) {
            maxAd.getCreativeId();
            throw null;
        }
        String creativeId = maxAd.getCreativeId();
        int i4 = f96961 + 41;
        f96958 = i4 % 128;
        if (i4 % 2 != 0) {
            return creativeId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91365(Context context, final String str, String str2) {
        AppLovinCommunicator.getInstance(context).subscribe(new AppLovinCommunicatorSubscriber() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.14
            @Override // com.applovin.communicator.AppLovinCommunicatorEntity
            public final String getCommunicatorId() {
                return str;
            }

            @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
            public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
            }
        }, str2);
        f96958 = (f96961 + 81) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91366(AdViewController adViewController, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        f96958 = (f96961 + 33) % 128;
        adViewController.setAdDisplayListener(appLovinAdDisplayListener);
        int i3 = f96961 + 87;
        f96958 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91367(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        f96958 = (f96961 + 47) % 128;
        m91376(appLovinInterstitialAdDialog, appLovinAdVideoPlaybackListener);
        f96958 = (f96961 + 119) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91368(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver) {
        int i3 = f96961 + 7;
        f96958 = i3 % 128;
        int i4 = i3 % 2;
        m91353(appLovinBroadcastManager, receiver);
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91369(AppLovinNativeAdImpl appLovinNativeAdImpl, AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        int i3 = f96961 + 23;
        f96958 = i3 % 128;
        int i4 = i3 % 2;
        appLovinNativeAdImpl.setEventListener(appLovinNativeAdEventListener);
        if (i4 == 0) {
            int i5 = 91 / 0;
        }
        f96961 = (f96958 + 27) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ boolean m91370(AppLovinAd appLovinAd) {
        f96958 = (f96961 + 119) % 128;
        boolean zM91345 = m91345(appLovinAd);
        f96958 = (f96961 + 37) % 128;
        return zM91345;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static Uri m91371(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i3 = f96961 + 95;
        f96958 = i3 % 128;
        if (i3 % 2 == 0) {
            appLovinNativeAdImpl.getMainImageUri();
            throw null;
        }
        Uri mainImageUri = appLovinNativeAdImpl.getMainImageUri();
        f96958 = (f96961 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        return mainImageUri;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static Bundle m91372(CommunicatorMessageImpl communicatorMessageImpl) {
        f96961 = (f96958 + 53) % 128;
        Bundle messageData = communicatorMessageImpl.getMessageData();
        f96958 = (f96961 + 47) % 128;
        return messageData;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static AdViewController m91373(AppLovinAdView appLovinAdView) {
        int i3 = f96958 + 29;
        f96961 = i3 % 128;
        if (i3 % 2 == 0) {
            return appLovinAdView.getAdViewController();
        }
        appLovinAdView.getAdViewController();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91374(AppLovinAd appLovinAd) {
        int i3 = f96958 + 85;
        f96961 = i3 % 128;
        if (i3 % 2 != 0) {
            m91346(appLovinAd);
            throw null;
        }
        String strM91346 = m91346(appLovinAd);
        f96961 = (f96958 + 79) % 128;
        return strM91346;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m91375(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdClickListener appLovinAdClickListener) {
        f96961 = (f96958 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        m91383(appLovinInterstitialAdDialog, appLovinAdClickListener);
        int i3 = f96958 + 1;
        f96961 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 30 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m91376(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        int i3 = f96958 + 25;
        f96961 = i3 % 128;
        int i4 = i3 % 2;
        appLovinInterstitialAdDialog.setAdVideoPlaybackListener(appLovinAdVideoPlaybackListener);
        if (i4 != 0) {
            throw null;
        }
        int i5 = f96958 + 119;
        f96961 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m91377(AppLovinBroadcastManager appLovinBroadcastManager, AppLovinBroadcastManager.Receiver receiver, IntentFilter intentFilter) {
        int i3 = f96961 + 57;
        f96958 = i3 % 128;
        int i4 = i3 % 2;
        AbstractC12996a0.m90743a();
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Uri m91378(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        int i3 = f96958 + 27;
        f96961 = i3 % 128;
        if (i3 % 2 != 0) {
            appLovinNativeAdImpl.getIconUri();
            throw null;
        }
        Uri iconUri = appLovinNativeAdImpl.getIconUri();
        f96958 = (f96961 + 119) % 128;
        return iconUri;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ Bundle m91379(CommunicatorMessageImpl communicatorMessageImpl) {
        f96958 = (f96961 + 1) % 128;
        Bundle bundleM91372 = m91372(communicatorMessageImpl);
        f96958 = (f96961 + 49) % 128;
        return bundleM91372;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ AppLovinAdSize m91380(AppLovinAd appLovinAd) {
        int i3 = f96961 + 99;
        f96958 = i3 % 128;
        if (i3 % 2 == 0) {
            m91348(appLovinAd);
            throw null;
        }
        AppLovinAdSize appLovinAdSizeM91348 = m91348(appLovinAd);
        f96961 = (f96958 + 113) % 128;
        return appLovinAdSizeM91348;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91381(MaxAd maxAd) {
        f96958 = (f96961 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        String strM91364 = m91364(maxAd);
        f96958 = (f96961 + 3) % 128;
        return strM91364;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91382(AdViewController adViewController, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        f96961 = (f96958 + 81) % 128;
        m91366(adViewController, appLovinAdDisplayListener);
        f96958 = (f96961 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m91383(AppLovinInterstitialAdDialog appLovinInterstitialAdDialog, AppLovinAdClickListener appLovinAdClickListener) {
        f96961 = (f96958 + 45) % 128;
        appLovinInterstitialAdDialog.setAdClickListener(appLovinAdClickListener);
        int i3 = f96961 + 83;
        f96958 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 45 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91363((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 9115), 17 - TextUtils.indexOf((CharSequence) "", '0'), 1662 - TextUtils.indexOf((CharSequence) "", '0')).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13031bh.m91375((AppLovinInterstitialAdDialog) list.get(0), (AppLovinAdClickListener) list.get(1));
                return null;
            }
        });
        map.put(m91363((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 54876), View.resolveSizeAndState(0, 0, 0) + 26, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1681).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.12
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13031bh.m91367((AppLovinInterstitialAdDialog) list.get(0), (AppLovinAdVideoPlaybackListener) list.get(1));
                return null;
            }
        });
        map.put(m91363((char) (KeyEvent.getDeadChar(0, 0) + 49810), 21 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), View.MeasureSpec.getMode(0) + 1707).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.11
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13031bh.m91382((AdViewController) list.get(0), (AppLovinAdDisplayListener) list.get(1));
                return null;
            }
        });
        map.put(m91363((char) (TextUtils.lastIndexOf("", '0') + 1), 19 - (Process.myTid() >> 22), Color.rgb(0, 0, 0) + 16778943).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.19
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91357((AppLovinAdView) list.get(0));
            }
        });
        map.put(m91363((char) (24088 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 13 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1746).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.16
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Long.valueOf(C13031bh.m91355((AppLovinAd) list.get(0)));
            }
        });
        map.put(m91363((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 7 - View.MeasureSpec.getSize(0), (KeyEvent.getMaxKeyCode() >> 16) + 1759).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.18
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91380((AppLovinAd) list.get(0));
            }
        });
        map.put(m91363((char) (ViewConfiguration.getPressedStateDuration() >> 16), 6 - TextUtils.lastIndexOf("", '0'), 1766 - (Process.myPid() >> 22)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.17
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91352((AppLovinAd) list.get(0));
            }
        });
        map.put(m91363((char) ((ViewConfiguration.getTapTimeout() >> 16) + 58494), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 8, Process.getGidForName("") + 1774).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.20
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91374((AppLovinAd) list.get(0));
            }
        });
        map.put(m91363((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 54504), Color.alpha(0) + 13, 1782 - View.MeasureSpec.getSize(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.24
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91381((MaxAd) list.get(0));
            }
        });
        map.put(m91363((char) (43846 - KeyEvent.getDeadChar(0, 0)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 9, (ViewConfiguration.getTouchSlop() >> 8) + 1795).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13031bh.m91370((AppLovinAd) list.get(0)));
            }
        });
        map.put(m91363((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 8 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1804).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13031bh.m91361(C13031bh.this, (AppLovinAd) list.get(0)));
            }
        });
        map.put(m91363((char) (View.MeasureSpec.getSize(0) + 56109), (ViewConfiguration.getFadingEdgeLength() >> 16) + 16, 1811 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13031bh.m91350((AppLovinAd) list.get(0)));
            }
        });
        map.put(m91363((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 5026), 28 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 1828 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91358((Context) list.get(0));
            }
        });
        map.put(m91363((char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 21771), 33 - (ViewConfiguration.getPressedStateDuration() >> 16), 1855 - (ViewConfiguration.getEdgeSlop() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13031bh.m91359((AppLovinBroadcastManager) list.get(0), (AppLovinBroadcastManager.Receiver) list.get(1), (IntentFilter) list.get(2));
                return null;
            }
        });
        map.put(m91363((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 11783), ExpandableListView.getPackedPositionType(0L) + 35, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1887).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13031bh.m91368((AppLovinBroadcastManager) list.get(0), (AppLovinBroadcastManager.Receiver) list.get(1));
                return null;
            }
        });
        map.put(m91363((char) KeyEvent.getDeadChar(0, 0), 34 - TextUtils.indexOf("", ""), 1924 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91379((AppLovinCommunicatorMessage) list.get(0));
            }
        });
        map.put(m91363((char) (TextUtils.getCapsMode("", 0, 0) + 40983), 32 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), TextUtils.lastIndexOf("", '0') + 1958).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13031bh.m91354(C13031bh.this, (Context) list.get(0), (String) list.get(1), (String) list.get(2));
                return null;
            }
        });
        map.put(m91363((char) (ImageFormat.getBitsPerPixel(0) + 5444), 23 - Color.green(0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1987).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91362((AppLovinNativeAdImpl) list.get(0));
            }
        });
        map.put(m91363((char) (Process.myTid() >> 22), 24 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 2012 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.13
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13031bh.m91360((AppLovinNativeAdImpl) list.get(0), (AppLovinNativeAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m91363((char) (22249 - TextUtils.getOffsetBefore("", 0)), 18 - ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2035).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bh.15
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13031bh.m91356((AppLovinNativeAdImpl) list.get(0));
            }
        });
        int i3 = f96958 + 87;
        f96961 = i3 % 128;
        if (i3 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:136:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:249:0x0c4d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0171  */
    /* JADX WARN: Code duplicated, block: B:39:0x01c7  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final Class mo91187(String str) {
        byte b3 = 48;
        switch (str.hashCode()) {
            case -2080431557:
                if (!str.equals(m91363((char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20397), 27 - (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1098).intern())) {
                    b3 = -1;
                } else {
                    b3 = 54;
                }
                break;
            case -2043340463:
                if (!str.equals(m91363((char) (4306 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 26 - Color.alpha(0), (KeyEvent.getMaxKeyCode() >> 16) + 980).intern())) {
                    b3 = -1;
                } else {
                    b3 = 49;
                }
                break;
            case -2004957298:
                if (!str.equals(m91363((char) TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24, MotionEvent.axisFromString("") + 672).intern())) {
                    b3 = -1;
                } else {
                    b3 = 36;
                }
                break;
            case -1881559119:
                if (!str.equals(m91363((char) (ExpandableListView.getPackedPositionType(0L) + 20655), TextUtils.lastIndexOf("", '0', 0, 0) + 21, 1623 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 75;
                }
                break;
            case -1833485839:
                if (str.equals(m91363((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Color.rgb(0, 0, 0) + 16777232, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1517).intern())) {
                    b3 = 70;
                } else {
                    b3 = -1;
                }
                break;
            case -1467734148:
                if (!str.equals(m91363((char) Color.red(0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 24, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 164).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1450375470:
                if (!str.equals(m91363((char) ('0' - AndroidCharacter.getMirror('0')), (ViewConfiguration.getJumpTapTimeout() >> 16) + 19, 1383 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 64;
                }
                break;
            case -1375681914:
                if (!str.equals(m91363((char) (5190 - TextUtils.getTrimmedLength("")), 22 - TextUtils.indexOf("", "", 0, 0), 304 - Color.red(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -1352001524:
                if (!str.equals(m91363((char) (3112 - View.MeasureSpec.getMode(0)), (ViewConfiguration.getLongPressTimeout() >> 16) + 13, 487 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case -1287385676:
                if (!str.equals(m91363((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (Process.myPid() >> 22) + 30, View.combineMeasuredStates(0, 0) + 1167).intern())) {
                    b3 = -1;
                } else {
                    b3 = 57;
                }
                break;
            case -1229948432:
                if (!str.equals(m91363((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 31 - (ViewConfiguration.getEdgeSlop() >> 16), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 212).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -1201363365:
                if (!str.equals(m91363((char) (20148 - View.MeasureSpec.makeMeasureSpec(0, 0)), TextUtils.indexOf((CharSequence) "", '0') + 14, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 589).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case -1179967667:
                if (!str.equals(m91363((char) (38314 - TextUtils.lastIndexOf("", '0', 0, 0)), View.combineMeasuredStates(0, 0) + 21, TextUtils.indexOf("", "", 0) + 1497).intern())) {
                    b3 = -1;
                } else {
                    b3 = 69;
                }
                break;
            case -1153520596:
                if (!str.equals(m91363((char) (50914 - TextUtils.getTrimmedLength("")), 20 - View.getDefaultSize(0, 0), TextUtils.indexOf((CharSequence) "", '0') + 1148).intern())) {
                    b3 = -1;
                } else {
                    b3 = 56;
                }
                break;
            case -1109694355:
                if (!str.equals(m91363((char) (27181 - TextUtils.lastIndexOf("", '0')), 32 - Gravity.getAbsoluteGravity(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 272).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1073613085:
                if (!str.equals(m91363((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 7173), Gravity.getAbsoluteGravity(0, 0) + 19, 602 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case -1046364472:
                if (!str.equals(m91363((char) (9921 - (ViewConfiguration.getScrollBarSize() >> 8)), 19 - ExpandableListView.getPackedPositionChild(0L), AndroidCharacter.getMirror('0') + 603).intern())) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case -998829219:
                if (!str.equals(m91363((char) (28113 - View.combineMeasuredStates(0, 0)), 36 - TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1226).intern())) {
                    b3 = -1;
                } else {
                    b3 = 59;
                }
                break;
            case -922738309:
                if (!str.equals(m91363((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 41622), ((byte) KeyEvent.getModifierMetaStateMask()) + 35, 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -859912744:
                if (!str.equals(m91363((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 52 - (ViewConfiguration.getJumpTapTimeout() >> 16), 1320 - Color.red(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 62;
                }
                break;
            case -812800838:
                if (!str.equals(m91363((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 10 - TextUtils.getOffsetAfter("", 0), ';' - AndroidCharacter.getMirror('0')).intern())) {
                    b3 = -1;
                } else {
                    f96958 = (f96961 + 61) % 128;
                    b3 = 1;
                }
                break;
            case -781635730:
                if (!str.equals(m91363((char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 54098), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 28, 113 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -702340466:
                if (!str.equals(m91363((char) (ViewConfiguration.getJumpTapTimeout() >> 16), Drawable.resolveOpacity(0, 0) + 48, 1448 - TextUtils.lastIndexOf("", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 68;
                }
                break;
            case -558305015:
                if (!str.equals(m91363((char) (52617 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 21, (ViewConfiguration.getScrollBarSize() >> 8) + LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f96961 + 25;
                    f96958 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = 34;
                    } else {
                        b3 = Utf8.REPLACEMENT_BYTE;
                    }
                }
                break;
            case -529676547:
                if (!str.equals(m91363((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 29 - TextUtils.getOffsetBefore("", 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1534).intern())) {
                    b3 = -1;
                } else {
                    f96961 = (f96958 + 105) % 128;
                    b3 = 71;
                }
                break;
            case -515103971:
                if (!str.equals(m91363((char) (58741 - AndroidCharacter.getMirror('0')), TextUtils.indexOf("", "", 0) + 17, KeyEvent.normalizeMetaState(0) + 773).intern())) {
                    b3 = -1;
                } else {
                    b3 = 41;
                }
                break;
            case -499617006:
                if (!str.equals(m91363((char) Color.red(0), 32 - (Process.myPid() >> 22), Color.argb(0, 0, 0, 0) + 1065).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f96961 + BuildConfig.API_LEVEL;
                    f96958 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b3 = 53;
                    } else {
                        b3 = 37;
                    }
                }
                break;
            case -490511554:
                if (!str.equals(m91363((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 62545), '?' - AndroidCharacter.getMirror('0'), 1419 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 66;
                }
                break;
            case -490128445:
                if (!str.equals(m91363((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 44599), 15 - ExpandableListView.getPackedPositionType(0L), Color.blue(0) + 1434).intern())) {
                    b3 = -1;
                } else {
                    b3 = 67;
                }
                break;
            case -388222861:
                if (!str.equals(m91363((char) (View.resolveSizeAndState(0, 0, 0) + 63030), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 30, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 950).intern())) {
                    b3 = -1;
                }
                break;
            case -313801005:
                if (!str.equals(m91363((char) (10403 - ExpandableListView.getPackedPositionGroup(0L)), ExpandableListView.getPackedPositionType(0L) + 17, ExpandableListView.getPackedPositionGroup(0L) + 457).intern())) {
                    b3 = -1;
                } else {
                    f96958 = (f96961 + 47) % 128;
                    b3 = Ascii.SYN;
                }
                break;
            case -294317262:
                if (!str.equals(m91363((char) (32999 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 'L' - AndroidCharacter.getMirror('0'), 86 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -292897006:
                if (!str.equals(m91363((char) (1687 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 23 - View.getDefaultSize(0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1124).intern())) {
                    b3 = -1;
                } else {
                    b3 = 55;
                }
                break;
            case -265039036:
                if (!str.equals(m91363((char) (32886 - KeyEvent.keyCodeFromString("")), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16, 69 - (Process.myPid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -155576673:
                if (!str.equals(m91363((char) ExpandableListView.getPackedPositionType(0L), Color.red(0) + 22, 733 - Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 39;
                }
                break;
            case -62837376:
                if (!str.equals(m91363((char) ((KeyEvent.getMaxKeyCode() >> 16) + 35895), (Process.myPid() >> 22) + 22, 695 - Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 37;
                }
                break;
            case 9498927:
                if (!str.equals(m91363((char) KeyEvent.keyCodeFromString(""), KeyEvent.keyCodeFromString("") + 27, 370 - KeyEvent.normalizeMetaState(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 74118279:
                if (!str.equals(m91363((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 5 - TextUtils.getOffsetAfter("", 0), 572 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 113294717:
                if (!str.equals(m91363((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 10705), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, 754 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 40;
                }
                break;
            case 113748919:
                if (!str.equals(m91363((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 7289), 24 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 926 - TextUtils.indexOf("", "", 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 47;
                }
                break;
            case 148784004:
                if (!str.equals(m91363((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), 22 - TextUtils.indexOf((CharSequence) "", '0'), 1562 - Process.getGidForName("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 72;
                }
                break;
            case 404925231:
                if (!str.equals(m91363((char) Color.alpha(0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 26, TextUtils.indexOf("", "") + 1262).intern())) {
                    b3 = -1;
                } else {
                    b3 = 60;
                }
                break;
            case 448683812:
                if (!str.equals(m91363((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 8, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT).intern())) {
                    b3 = -1;
                } else {
                    b3 = 51;
                }
                break;
            case 572995203:
                if (!str.equals(m91363((char) (TextUtils.indexOf("", "") + 54319), 11 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), View.combineMeasuredStates(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 605983675:
                if (!str.equals(m91363((char) (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 37, (ViewConfiguration.getTouchSlop() >> 8) + 838).intern())) {
                    b3 = -1;
                } else {
                    b3 = 44;
                }
                break;
            case 729244021:
                if (!str.equals(m91363((char) (53169 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 23, TextUtils.indexOf("", "") + 519).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 735058557:
                if (!str.equals(m91363((char) (48496 - TextUtils.getOffsetAfter("", 0)), 20 - (ViewConfiguration.getScrollBarSize() >> 8), Color.rgb(0, 0, 0) + 16777759).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 752486192:
                if (!str.equals(m91363((char) (35406 - MotionEvent.axisFromString("")), 29 - Gravity.getAbsoluteGravity(0, 0), 1198 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 58;
                }
                break;
            case 794586549:
                if (!str.equals(m91363((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 20, TextUtils.getCapsMode("", 0, 0) + 790).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f96958 + 63;
                    f96961 = i5 % 128;
                    b3 = i5 % 2 == 0 ? (byte) 42 : (byte) 121;
                }
                break;
            case 896010188:
                if (!str.equals(m91363((char) ExpandableListView.getPackedPositionType(0L), 9 - View.resolveSizeAndState(0, 0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 448).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 983006005:
                if (!str.equals(m91363((char) (Color.green(0) + 59015), 34 - TextUtils.indexOf("", "", 0, 0), Color.red(0) + 874).intern())) {
                    b3 = -1;
                } else {
                    b3 = 45;
                }
                break;
            case 1003087195:
                if (!str.equals(m91363((char) ExpandableListView.getPackedPositionGroup(0L), 21 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 349).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 1072916356:
                if (!str.equals(m91363((char) (ViewConfiguration.getTapTimeout() >> 16), (Process.myTid() >> 22) + 20, 414 - (Process.myPid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 1152082353:
                if (!str.equals(m91363((char) (42091 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 17 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1402).intern())) {
                    b3 = -1;
                } else {
                    b3 = 65;
                }
                break;
            case 1234617814:
                if (!str.equals(m91363((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 28 - KeyEvent.getDeadChar(0, 0), 811 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 43;
                }
                break;
            case 1265496546:
                if (!str.equals(m91363((char) (Process.myTid() >> 22), KeyEvent.keyCodeFromString("") + 19, 500 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 1278030609:
                if (!str.equals(m91363((char) (53895 - KeyEvent.getDeadChar(0, 0)), Gravity.getAbsoluteGravity(0, 0) + 23, 326 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1318309173:
                if (!str.equals(m91363((char) (20330 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), TextUtils.getCapsMode("", 0, 0) + 13, View.resolveSize(0, 0) + 474).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 1337781577:
                if (!str.equals(m91363((char) ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getEdgeSlop() >> 16) + 17, TextUtils.indexOf((CharSequence) "", '0', 0) + 398).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 1342402498:
                if (!str.equals(m91363((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getTapTimeout() >> 16) + 23, 141 - View.MeasureSpec.getSize(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1342953158:
                if (!str.equals(m91363((char) (44730 - (Process.myPid() >> 22)), Process.getGidForName("") + 22, 1603 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 74;
                }
                break;
            case 1383609003:
                if (!str.equals(m91363((char) Drawable.resolveOpacity(0, 0), 15 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 433 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    f96958 = (f96961 + 45) % 128;
                    b3 = Ascii.DC4;
                }
                break;
            case 1384123355:
                if (!str.equals(m91363((char) Color.blue(0), 14 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 244 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1384168212:
                if (!str.equals(m91363((char) (TextUtils.lastIndexOf("", '0', 0) + 1), Color.green(0) + 14, 258 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 1384212095:
                if (!str.equals(m91363((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 14, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 21).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1384605075:
                if (!str.equals(m91363((char) ((-1) - ImageFormat.getBitsPerPixel(0)), 8 - ExpandableListView.getPackedPositionChild(0L), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 621).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 1450884094:
                if (!str.equals(m91363((char) (22984 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), Drawable.resolveOpacity(0, 0) + 11, 1373 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Utf8.REPLACEMENT_BYTE;
                }
                break;
            case 1620186974:
                if (str.equals(m91363((char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), 11 - View.MeasureSpec.getMode(0), 577 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = Ascii.f52488RS;
                } else {
                    b3 = -1;
                }
                break;
            case 1724415069:
                if (!str.equals(m91363((char) ((Process.getThreadPriority(0) + 20) >> 6), 24 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 189 - Color.green(0)).intern())) {
                    b3 = -1;
                } else {
                    int i6 = f96961 + 47;
                    f96958 = i6 % 128;
                    if (i6 % 2 != 0) {
                        b3 = 9;
                    } else {
                        b3 = 36;
                    }
                }
                break;
            case 1753212735:
                if (!str.equals(m91363((char) (ViewConfiguration.getEdgeSlop() >> 16), 17 - ExpandableListView.getPackedPositionChild(0L), 908 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 46;
                }
                break;
            case 1880938499:
                if (str.equals(m91363((char) (Color.green(0) + 49899), 24 - TextUtils.indexOf("", "", 0), TextUtils.indexOf("", "") + IronSourceError.ERROR_IS_INSTANCE_INIT_EXCEPTION).intern())) {
                    b3 = 52;
                } else {
                    b3 = -1;
                }
                break;
            case 1944524259:
                if (!str.equals(m91363((char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 16, Color.argb(0, 0, 0, 0) + 717).intern())) {
                    b3 = -1;
                } else {
                    b3 = 38;
                }
                break;
            case 1991372702:
                if (!str.equals(m91363((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 27 - (Process.myTid() >> 22), AndroidCharacter.getMirror('0') + 958).intern())) {
                    b3 = -1;
                } else {
                    f96961 = (f96958 + 21) % 128;
                    b3 = 50;
                }
                break;
            case 2016893291:
                if (!str.equals(m91363((char) ((-16762494) - Color.rgb(0, 0, 0)), (ViewConfiguration.getScrollBarSize() >> 8) + 10, TextUtils.lastIndexOf("", '0', 0, 0) + 564).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 2063749596:
                if (!str.equals(m91363((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 45567), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 32, 1288 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 61;
                }
                break;
            case 2145283122:
                if (!str.equals(m91363((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 17 - TextUtils.indexOf("", "", 0), 1586 - Color.red(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 73;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return AppLovinSdk.class;
            case 1:
                return AppLovinAd.class;
            case 2:
            case 3:
                return AppLovinAdView.class;
            case 4:
                return AdViewController.class;
            case 5:
                return AppLovinInterstitialActivity.class;
            case 6:
                return AppLovinInterstitialAdDialog.class;
            case 7:
                return AppLovinAdClickListener.class;
            case 8:
                return AppLovinAdDisplayListener.class;
            case 9:
                return AppLovinAdRewardListener.class;
            case 10:
                return AppLovinAdVideoPlaybackListener.class;
            case 11:
                return AppLovinAdSize.class;
            case 12:
                return AppLovinAdType.class;
            case 13:
                return AppLovinIncentivizedInterstitial.class;
            case 14:
                return AppLovinInterstitialAd.class;
            case 15:
                return AppLovinWebViewActivity.class;
            case 16:
                return AppLovinAdServiceImpl.class;
            case 17:
                return AppLovinAdViewEventListener.class;
            case 18:
                return AppLovinVideoView.class;
            case 19:
                return AdViewControllerImpl.class;
            case 20:
                return AppLovinAdBase.class;
            case 21:
                return MaxAdView.class;
            case 22:
                return MaxInterstitialAd.class;
            case 23:
                return MaxRewardedAd.class;
            case 24:
                return MaxAdViewImpl.class;
            case 25:
                return MaxFullscreenAdImpl.class;
            case 26:
                return MaxAdapterParametersImpl.class;
            case 27:
                return MediationServiceImpl.class;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return MaxAdapter.class;
            case 29:
                return MaxAd.class;
            case 30:
                return MaxAdFormat.class;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return MaxAdListener.class;
            case 32:
                return MaxAdViewAdListener.class;
            case 33:
                return MaxReward.class;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return MaxRewardedAdListener.class;
            case C24020c9.f164483J /* 35 */:
                return MediationAdapterBase.class;
            case 36:
                return AppLovinMediationAdapter.class;
            case 37:
                return MediationAdapterRouter.class;
            case C24020c9.f164484K /* 38 */:
                return MaxAdViewAdapter.class;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                return MaxInterstitialAdapter.class;
            case 40:
                return MaxRewardedAdapter.class;
            case 41:
                return MaxSignalProvider.class;
            case 42:
                return MaxAdapterParameters.class;
            case 43:
                return MaxAdapterResponseParameters.class;
            case 44:
                return MaxAdapterSignalCollectionParameters.class;
            case 45:
                return MaxAdapterInitializationParameters.class;
            case 46:
                return MaxAdapterListener.class;
            case 47:
                return MaxAdViewAdapterListener.class;
            case 48:
                f96958 = (f96961 + 107) % 128;
                return MaxInterstitialAdapterListener.class;
            case 49:
                return MaxRewardedAdapterListener.class;
            case 50:
                return MaxSignalCollectionListener.class;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                return MaxError.class;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                return AppLovinBroadcastManager.class;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                return AppLovinBroadcastManager.Receiver.class;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                return AppLovinCommunicatorMessage.class;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                return CommunicatorMessageImpl.class;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                return AppLovinCommunicator.class;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                return AppLovinCommunicatorSubscriber.class;
            case 58:
                return AppLovinCommunicatorPublisher.class;
            case 59:
                return AppLovinCommunicatorMessagingService.class;
            case C13864o6.f102389f /* 60 */:
                return AppLovinCommunicatorEntity.class;
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                return AppLovinFullscreenThemedActivity.class;
            case 63:
                return MaxNativeAd.class;
            case 64:
                return MaxNativeAdListener.class;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                return MaxNativeAdLoader.class;
            case 66:
                return MaxNativeAdImpl.class;
            case 67:
            case 68:
                return MaxNativeAdView.class;
            case 69:
                return MaxNativeAdViewBinder.class;
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                return AppLovinNativeAd.class;
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                return AppLovinNativeAdEventListener.class;
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                return AppLovinNativeAdService.class;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                return AppLovinMediaView.class;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                return AppLovinVastMediaView.class;
            case 75:
                return AppLovinNativeAdImpl.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f96961 = (f96958 + 39) % 128;
        try {
            try {
                String str = (String) AppLovinSdk.class.getDeclaredField(m91363((char) (View.MeasureSpec.getSize(0) + 17758), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 8, 1644 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern()).get(null);
                f96961 = (f96958 + 9) % 128;
                return str;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return C13203hr.m92755().m92757().m92851(AppLovinSdk.class, m91363((char) ((Process.getThreadPriority(0) + 20) >> 6), 12 - (ViewConfiguration.getWindowTouchSlop() >> 8), ((byte) KeyEvent.getModifierMetaStateMask()) + 1652).intern());
        }
    }
}
