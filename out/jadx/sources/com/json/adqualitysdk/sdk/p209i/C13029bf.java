package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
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
import com.amazon.aps.ads.Aps;
import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.ApsAdController;
import com.amazon.aps.ads.ApsAdRequest;
import com.amazon.aps.ads.ApsAdView;
import com.amazon.aps.ads.activity.ApsAdActivity;
import com.amazon.aps.ads.activity.ApsInterstitialActivity;
import com.amazon.aps.ads.listeners.ApsAdListener;
import com.amazon.aps.ads.listeners.ApsAdRequestListener;
import com.amazon.aps.ads.model.ApsAdFormat;
import com.amazon.aps.ads.model.ApsAdType;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.AdType;
import com.amazon.device.ads.DTBActivity;
import com.amazon.device.ads.DTBAdActivity;
import com.amazon.device.ads.DTBAdBannerListener;
import com.amazon.device.ads.DTBAdBaseBannerListener;
import com.amazon.device.ads.DTBAdBaseInterstitialListener;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdExpandedListener;
import com.amazon.device.ads.DTBAdInterstitial;
import com.amazon.device.ads.DTBAdInterstitialListener;
import com.amazon.device.ads.DTBAdListener;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DTBAdViewSupportClient;
import com.amazon.device.ads.DTBFetchFactory;
import com.amazon.device.ads.DTBFetchManager;
import com.amazon.device.ads.DTBInterstitialActivity;
import com.amazon.device.ads.DTBRenderer;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Settings;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bf */
/* JADX INFO: loaded from: classes8.dex */
public final class C13029bf extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96916 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f96917 = null;

    /* JADX INFO: renamed from: ﾇ */
    private static int f96918 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static long f96919;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bf$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a extends ThreadPoolExecutor implements InterfaceC13183gy<ThreadPoolExecutor> {

        /* JADX INFO: renamed from: ﻐ */
        private static int f96943 = 1;

        /* JADX INFO: renamed from: ﾇ */
        private static int f96944 = 0;

        /* JADX INFO: renamed from: ﾒ */
        private static long f96945 = 7644594930290288871L;

        /* JADX INFO: renamed from: ﻛ */
        private InterfaceC13058ch f96946;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(ThreadPoolExecutor threadPoolExecutor, InterfaceC13058ch interfaceC13058ch) {
            int corePoolSize = threadPoolExecutor.getCorePoolSize();
            int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            super(corePoolSize, maximumPoolSize, threadPoolExecutor.getKeepAliveTime(timeUnit), timeUnit, threadPoolExecutor.getQueue());
            this.f96946 = interfaceC13058ch;
        }

        /* JADX INFO: renamed from: ﻐ */
        private static String m91337(String str, int i3) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13212i.f98522) {
                try {
                    char[] cArrM92874 = C13212i.m92874(f96945, cArr, i3);
                    C13212i.f98521 = 4;
                    while (true) {
                        int i4 = C13212i.f98521;
                        if (i4 < cArrM92874.length) {
                            C13212i.f98520 = i4 - 4;
                            int i5 = C13212i.f98521;
                            cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f96945));
                            C13212i.f98521++;
                        } else {
                            str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾇ */
        private ThreadPoolExecutor m91338() {
            int i3 = f96943 + 13;
            f96944 = i3 % 128;
            if (i3 % 2 == 0) {
                return this;
            }
            throw null;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f96943 = (f96944 + 69) % 128;
            C13029bf.this.m91214(this, this.f96946, m91337("ꐖเ佪ꑂ曥輦黡썕߯ʠ㩵➽\ue341븭嘿砐亰嶍\uf3a1\udc72⨃魯⼱ヅ陿铐䳅锭燛", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), runnable);
            super.execute(runnable);
            f96944 = (f96943 + 47) % 128;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13183gy
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ ThreadPoolExecutor mo91281() {
            int i3 = f96943 + 17;
            f96944 = i3 % 128;
            if (i3 % 2 == 0) {
                return m91338();
            }
            m91338();
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bf$d */
    /* JADX INFO: loaded from: classes2.dex */
    class d extends HashMap<String, DTBFetchManager> implements InterfaceC13183gy<HashMap<String, DTBFetchManager>> {

        /* JADX INFO: renamed from: ﮐ */
        private static int f96948 = 0;

        /* JADX INFO: renamed from: ﺙ */
        private static int f96949 = 1;

        /* JADX INFO: renamed from: ﻛ */
        private static long f96950 = 0;

        /* JADX INFO: renamed from: ｋ */
        private static char f96951 = 60350;

        /* JADX INFO: renamed from: ﾒ */
        private static int f96952;

        /* JADX INFO: renamed from: ﻐ */
        private InterfaceC13058ch f96953;

        public d(HashMap<String, DTBFetchManager> map, InterfaceC13058ch interfaceC13058ch) {
            super(map);
            this.f96953 = interfaceC13058ch;
        }

        /* JADX INFO: renamed from: ﻛ */
        private HashMap<String, DTBFetchManager> m91339() {
            f96948 = (f96949 + 47) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        private DTBFetchManager m91340(String str, DTBFetchManager dTBFetchManager) {
            f96948 = (f96949 + 31) % 128;
            C13029bf.this.m91214(this, this.f96953, m91341("\u0000\u0000\u0000\u0000", "蔽ジ甹캲\u1c4c\uefd2\udc75ҷ갊卋퍋嫊ⴙ娰疸䘮骣味\udf64ໃ괆戃砻ੌ⇷\uecba獗", "땈⇂삅씄", (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1216), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 2061385034).intern(), str, dTBFetchManager);
            DTBFetchManager dTBFetchManager2 = (DTBFetchManager) super.put(str, dTBFetchManager);
            f96948 = (f96949 + 33) % 128;
            return dTBFetchManager2;
        }

        /* JADX INFO: renamed from: ﾒ */
        private static String m91341(String str, String str2, String str3, char c3, int i3) {
            String str4;
            Object charArray = str3;
            if (str3 != null) {
                charArray = str3.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            Object charArray2 = str2;
            if (str2 != null) {
                charArray2 = str2.toCharArray();
            }
            char[] cArr2 = (char[]) charArray2;
            Object charArray3 = str;
            if (str != null) {
                charArray3 = str.toCharArray();
            }
            char[] cArr3 = (char[]) charArray3;
            synchronized (C13239j.f98781) {
                try {
                    char[] cArr4 = (char[]) cArr.clone();
                    char[] cArr5 = (char[]) cArr3.clone();
                    cArr4[0] = (char) (c3 ^ cArr4[0]);
                    cArr5[2] = (char) (cArr5[2] + ((char) i3));
                    int length = cArr2.length;
                    char[] cArr6 = new char[length];
                    C13239j.f98779 = 0;
                    while (true) {
                        int i4 = C13239j.f98779;
                        if (i4 < length) {
                            int i5 = (i4 + 2) % 4;
                            int i6 = (i4 + 3) % 4;
                            int i7 = cArr4[i4 % 4] * 32718;
                            char c4 = cArr5[i5];
                            char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                            C13239j.f98780 = c5;
                            cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                            cArr4[i6] = c5;
                            int i8 = C13239j.f98779;
                            cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96950) ^ ((long) f96952)) ^ ((long) f96951));
                            C13239j.f98779 = i8 + 1;
                        } else {
                            str4 = new String(cArr6);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str4;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public /* synthetic */ Object put(Object obj, Object obj2) {
            f96948 = (f96949 + 35) % 128;
            DTBFetchManager dTBFetchManagerM91340 = m91340((String) obj, (DTBFetchManager) obj2);
            int i3 = f96949 + 29;
            f96948 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 84 / 0;
            }
            return dTBFetchManagerM91340;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13183gy
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ HashMap<String, DTBFetchManager> mo91281() {
            int i3 = f96948 + 3;
            f96949 = i3 % 128;
            if (i3 % 2 != 0) {
                return m91339();
            }
            m91339();
            throw null;
        }
    }

    static {
        char[] cArr = new char[1191];
        ByteBuffer.wrap("»rZlyE\u0018:?oÞ\u0082ý¤\u009cÄ³ÑR\u009dpq\u0017l6N\u0012æóÙÐÁ±\u008c\u0096¨wLTH5e\u001a\u0005û,Ù×¾Ð\u009fð|\u009bÙÊ8À\u001bøz\u0081]\u0085¼x\u009f{þNÑ70\u0010\u0012ó*ÉËßèó\u0089Ê®£OElW\rf\"\u0015Ã.á\u0080\u0086Ð§÷D\u008ee¯\u001aO;oØ>ù\u001f\u009e ¼Ñ]¦rÒ\u0013¨0\u0098Ñaöm\u0097`´\u001bU.KÏhø\t\u0093§ÕFßeç\u0004\u0096#\u0097Âgáh\u0080U¯2N\u000flü\u000bû*ÀÉ¢è\u0091\u0097V¶RU_t,\u0013\t1ðÐÇÿÔ\u0088¦i°J\u009c+¥\fÌí*Î8¯\t\u0080zaACï$¿\u0005\u0098æáÇÀ¸ \u0099\u0000zQ[p<O\u001e¾ÿÉÐ½±Ç\u0092÷s\u0006T\u000f5\u000f\u0016x÷EéºÊ\u0097«ì\u008cëmØN*/\u0001\u0000FázÂG¤¼\u0085\u0099fèGï8Ä\u0000DáNÂv£\u000f\u0084\feÃFÿ'Â\b¹é\u009cËm¬j\u008dA`\u0082\u0081\u0094¢¸Ã\u0081äè\u0005\u000e&\u001cG-h^\u0089e«ËÌ\u009bí¼\u000eÅ/äP\u0004q$\u0092u³TÔkö\u009a\u0017í8\u0099YãzÓ\u009b*¼!Ý\u001eþZ\u001fg\u0001\u0084\"±CÈdÏ\u0085ìc»\u0082±¡\u0089Àðçó\u00064%\rD=kJ\u008ag¨\u0088Ï\u0095î®\rÙ,úS\u0018r3W\u0082¶\u0088\u0095°ôÉÓÊ2\b\u00115p\u0011_r¾I\u009c°\u0000DáNÂv£\u000f\u0084\feÐFù'Ç\b¥é\u008fËw¬j\u0000DáNÂv£\u000f\u0084\feÐFù'Å\b é\u0085Ëj¬m\u008d]\u0000DáNÂv£\u000f\u0084\feÔFõ'Ó\b§\u0000cáuÂY£`\u0084\teïFý'Ì\b¿é\u0084Ë*¬z\u008d]n$O\u00050å\u0011Åò\u0094Óµ´\u008a\u0096{w\fXx9\u0002\u001a2ûËÜÀ½è\u009e±\u007f\u0097a{\u008cémãNÛ/¢\b¡é|ÊX«a\u0084\u0018\u0000DáNÂv£\u000f\u0084\feÔFõ'Ó\b§é¹Ëq¬n\u008dHn=O\u001e0ò\u0011ãòÖÓ½´\u008b\u0096fwV\u0000DáNÂv£\b\u0084\reöFÿ'Þ\b\u0096é\u008bËg¬j\u008dWn O\u0015\u0000DáNÂv£\b\u0084\reöFÿ'Þ\b\u009dé\u008bËj¬\u007f\u008d_n7O\u001e\u0081~`tCL\"&\u00057äÖÇÂ¦é\u0089\u0098hµJL\u0000DáNÂv£\u000f\u0084\feÀFý'Ø\b¾é\u008fËv¬R\u008dQn!O\u00180ã\u0011ÎòßÓ¦\u0000DáNÂv£\u000f\u0084\feÀFý'Å\bµé¨Ëe¬p\u008dVn7O\u001e0Ê\u0011ÉòÉÓ ´\u008b\u0096fwGXNö¯\u0017¥4\u009dUärç\u0093+°\u0016Ñ.þ^\u001fH=\u0081Z\u0081{¶\u0098Ë¹ôÆ\u0019ç\"\u0004%%VBd`\u008f\u0081\u0085®¾ÏÎìï\r\u0004*!K0hA\u0000DáNÂv£\u000f\u0084\feÁFý'Ú\b¼é\u0088Ëe¬}\u008dS\u00ad:L0o\b\u000eq)rÈ¹ë\u009a\u008a¸¥ÏDúf\u001e\u0001\u0005 \"Ã`â{\u009d\u008b¼ª_¡~Ä\u0019õ;\u0004\u0000DáNÂv£\u000f\u0084\feËFò'Â\bµé\u0098Ëw¬j\u008dQn&O\u00050ç\u0011ÌòöÓ½´\u009d\u0096|wGXR93\u001a\u0002\u008d¦l¬O\u0094.í\tîè,Ë\u0017ª'\u0085FdmF\u0088!\u0099\u0000¨þ\u009b\u001f\u0097<¶]àzÉ\u009b,¸4Ù\u001cöm\u0017m5ªR¢s\u009f\u0090Ð±ÂÎ9\u0000TáXÂq£6\u0084\reáFé'Â\b¿é\u0098ËW¬{\u008dJn$O\u00050å\u0011Å[Eºn\u0099Cø\u0003ß\u0002>ò\u001dý|ÀS§²\u009a\u0090i÷nÖU57\u0014\u0004kÃJÇ©Ê\u0088¹ï\u009cÍe,R\u0003A\u0000cáuÂY£`\u0084\teïFý'Ì\b¿é\u0084Ë*¬\u007f\u008dHn!OB0ç\u0011ÄòÉÓú´\u008f\u0096kwVXU9 \u001a\u0019ûþÜÝ½\u0090\u009e\u0099\u007f\u0082a\u007fBo#.\u0004.å\u0011Æü§Û\u0088¶iµJ\u0082,y\rKî(Ï\u001f°\u001b\u0091ærÅS°4\u0089\u0015\u008e÷m\u0000AájÂG£\u000f\u0084\feÃFÿ'Â\b¹é\u009cËm¬j\u008dA\u0000cáuÂY£`\u0084\teïFý'Ì\b¿é\u0084Ë*¬\u007f\u008dHn!OB0ç\u0011ÄòÉÓú´\u008f\u0096kwVXU9 \u001a\u0019ûþÜÝ½\u0090\u009e\u0099\u007f\u0082a\u007fBg#$\u0004\u001bå\u0017Æú§Á\u0088´iµJ\u0082,i\u0000AájÂG£\u000f\u0084\feÔFõ'Ó\b§\u009c~}U^xÍÊ,á\u000fÌn\u0084I\u0087¸,Y\u0007z*\u001bb<aÝ¬þ\u009e\u009fµ°ÉQõs\u0006\u0014\u001f59ÖZ÷s2íÓÆðë\u0091£¶ WbtY\u0015i:\bÛ#ùÆ\u009e×¿æ¬SMxnU\u000f\u001d(\u001eÉÂêë\u008bÕ¤·E\u009dge\u0000x!fÂ)ã\r\u009cà½×^Æ\u007f£\u0018\u008e\u0000AájÂG£\u000f\u0084\feÄFó'Ä\b½é\u008bËp2üÓ×ðú\u0091²¶±WktX\u0015{:\b\u0000AájÂG£\u000f\u0084\feÐFù'Ç\b¥é\u008fËw¬j\u0000gá\u007fÂ@£\u000f\u0084\u0018eòF×'Ó\b©F\u0098§\u0080\u0084¿å÷Âò#\t\u0000\u0000a!Ni¯t\u008d\u0098ê\u0095Ë¨(ß\têv0W1´6\u0095_òpÐ\u00991¾\u001e¦i!\u00889«\u0006ÊIíJ\f\u0096/¿N\u0083aæ\u0080Ã¢,Å+ä\u001b\u0007V&CY¤x¯\u009b\u0098\u0000gá\u007fÂ@£\u000f\u0084\feÐFù'Å\b é\u0085Ëj¬m\u008d]n\u0011O\u001e0ã\u0011ÁòÎÓ½´\u0098\u0096mwkXX´©U±v\u008e\u0017Á0ÂÑ\u001eò7\u0093\u000b¼n]K\u007f¤\u0018£9\u0093ÚÕûÏ\u00848¥\u001cF\u0011gi\u0000S\"¯Ã\u0083ì\u009c\u008dÍ®ÌO(¸°Y¨z\u0097\u001bØ<ÛÝ\u0007þ.\u009f\u0012°wQRs½\u0014º5\u008aÖ×÷Þ\u0088?©\u0013J\bkq\fP.±Ï\u0092à¦\u0081à¢×\u0000gá\u007fÂ@£\u000f\u0084\feÐFù'Å\b é\u0085Ëj¬m\u008d]n\u0000O\t0è\u0011ÄòßÓ¦´\u0087\u0096fwEX~9#\u001a\u001eûîÜÈ½Û¡ö@îcÑ\u0002\u009b%\u009cÄuçl\u0086R©-H\u000fjÃ\ræ,ÍÏ¦î\u0092\u0091V°USXr\u0017\u0015\u001a7èÖÆùÈ\u0098´»\u0095ZX}@\u001c\\?=Þ\fÀðãç\u0082°¥¹D\u0084gr\u0006J\u0000gá\u007fÂ@£\u000f\u0084\feÐFù'Å\b é\u0085Ëj¬m\u008d]n\u0013O\b0õ\u0006ÍçÕÄê¥¥\u0082¦cz@S!o\u000e\nï/ÍÀªÇ\u008b÷h¨I´6E\u0017iôuÕ.²+\u0090Ëqæ^â\u000eÔïÌÌó\u00ad¼\u008a¿kbHF)\u007f\u0006\u0006ç\nÅÛ¢Â\u0083ÿ`´A\u008a>|\u001fW\u0000gá\u007fÂ@£\u000f\u0084\feÑFõ'Ì\bµé«Ë`¬J\u008dAn\"O\t\u0004þåæÆÙ§\u0096\u0080\u0095aHBl#U\f,í#Ïè¨å\u0089òj®K\u00814k\u0015PöM×*°\u0004\u009e\u0017\u007f\u0017\\\u000b=T\u001aEû\u0095Ø\u0098¹\u00ad\u0096çwúU\u000e2\u0005\u00134ð_Ñf®\u0091\u008fªl\u00adMË*ü\b7é8Z\u0012»\u0019\u0098 ù^Þm?\u0096\u001c¹}\u0085Rç³þ\u0091\u0001ö\f×!4e\u0015|j\u0094K¥¨¤\u0089×îæÌ4-2\u0002#cF@f¡\u009e\u0086§ç\u0082ÄÈ%ó\u0000cáhÂQ£/\u0084\u001ceçFÈ'ô\b\u0095é\u0092Ëa¬}\u008dMn&O\u00030ô\u0011óòßÓ¦´\u0098\u0096awAXY\u0015\u0088ô\u0090×¯¶à\u0091÷p\u001eS22=\u001dmü`Þ\u009a¹\u0084\u0098²{ÎZ÷\u0000gá\u007fÂ@£\f\u0084\u0001eæFÕ'Ø\b¶é\u0085Na¯y\u008cFí\u0018Ê\u001c+í\bùiÕF\u0086§\u0083\u0085kâvÃJb \u0083¸ \u0087ÁÚæÃ\u0007*$/E$jb\u008bD©§\u0000gá\u007fÂ@£\u000f\u0084\u0018eñFÝ'Ò\b\u0096é\u0085Ëv¬s\u008dYn&¨[ICj|\u000b3,0ÍòîÏ\u008fë \u0088A³cJ\u0098\u0017y\u000fZ0;\u007f\u001c|ý¤Þ\u0085¿£\u0090×".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1191);
        f96917 = cArr;
        f96919 = 6668024158698725658L;
    }

    public C13029bf(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ */
    private static String m91290() {
        String appKey;
        int i3 = f96916 + 61;
        f96918 = i3 % 128;
        if (i3 % 2 == 0) {
            appKey = AdRegistration.getAppKey();
            int i4 = 27 / 0;
        } else {
            appKey = AdRegistration.getAppKey();
        }
        int i5 = f96918 + 41;
        f96916 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return appKey;
    }

    /* JADX INFO: renamed from: ﭖ */
    private static String m91291(ApsAd apsAd) {
        int i3 = f96918 + 107;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            apsAd.getSlotUuid();
            throw null;
        }
        String slotUuid = apsAd.getSlotUuid();
        f96918 = (f96916 + 81) % 128;
        return slotUuid;
    }

    /* JADX INFO: renamed from: ﭖ */
    private static HashMap<String, Object> m91292(DTBAdResponse dTBAdResponse) {
        f96918 = (f96916 + 105) % 128;
        HashMap<String, Object> renderingMap = dTBAdResponse.getRenderingMap();
        f96918 = (f96916 + 61) % 128;
        return renderingMap;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static ApsAdRequest m91293(ApsAd apsAd) {
        f96918 = (f96916 + 93) % 128;
        ApsAdRequest adLoader = apsAd.getAdLoader();
        int i3 = f96916 + 25;
        f96918 = i3 % 128;
        if (i3 % 2 != 0) {
            return adLoader;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static DTBFetchFactory m91294() {
        int i3 = f96918 + 123;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return DTBFetchFactory.getInstance();
        }
        DTBFetchFactory.getInstance();
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static List<DTBAdSize> m91295(DTBAdResponse dTBAdResponse) {
        int i3 = f96918 + InterfaceC13347c3.d.b.f99513d;
        f96916 = i3 % 128;
        int i4 = i3 % 2;
        List<DTBAdSize> dTBAds = dTBAdResponse.getDTBAds();
        if (i4 != 0) {
            int i5 = 75 / 0;
        }
        f96918 = (f96916 + InterfaceC13347c3.d.b.f99516g) % 128;
        return dTBAds;
    }

    /* JADX INFO: renamed from: ﭸ */
    private static DTBAdView m91296(ApsAd apsAd) {
        int i3 = f96916 + 43;
        f96918 = i3 % 128;
        if (i3 % 2 == 0) {
            apsAd.getAdView();
            throw null;
        }
        DTBAdView adView = apsAd.getAdView();
        f96916 = (f96918 + 85) % 128;
        return adView;
    }

    /* JADX INFO: renamed from: ﭸ */
    private static Map<String, String> m91297(DTBAdResponse dTBAdResponse) {
        int i3 = f96918 + 85;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
            throw null;
        }
        Map<String, String> defaultVideoAdsRequestCustomParams = dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
        int i4 = f96918 + 117;
        f96916 = i4 % 128;
        if (i4 % 2 == 0) {
            return defaultVideoAdsRequestCustomParams;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ */
    private static ApsAdFormat m91298(ApsAd apsAd) {
        f96916 = (f96918 + 29) % 128;
        ApsAdFormat apsAdFormat = apsAd.getApsAdFormat();
        f96918 = (f96916 + 63) % 128;
        return apsAdFormat;
    }

    /* JADX INFO: renamed from: ﮌ */
    private static Bundle m91299(DTBAdResponse dTBAdResponse) {
        f96918 = (f96916 + 65) % 128;
        Bundle renderingBundle = dTBAdResponse.getRenderingBundle();
        int i3 = f96916 + 43;
        f96918 = i3 % 128;
        if (i3 % 2 != 0) {
            return renderingBundle;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    private static ApsAdRequest m91300(ApsAd apsAd) {
        int i3 = f96916 + 37;
        f96918 = i3 % 128;
        int i4 = i3 % 2;
        ApsAdRequest apsAdRequest = apsAd.getApsAdRequest();
        if (i4 == 0) {
            int i5 = 60 / 0;
        }
        int i6 = f96916 + 73;
        f96918 = i6 % 128;
        if (i6 % 2 != 0) {
            return apsAdRequest;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    private static AdType m91301(DTBAdSize dTBAdSize) {
        int i3 = f96916 + 71;
        f96918 = i3 % 128;
        int i4 = i3 % 2;
        AdType dTBAdType = dTBAdSize.getDTBAdType();
        if (i4 == 0) {
            int i5 = 66 / 0;
        }
        f96916 = (f96918 + 77) % 128;
        return dTBAdType;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ DTBFetchFactory m91302() {
        f96916 = (f96918 + 113) % 128;
        DTBFetchFactory dTBFetchFactoryM91294 = m91294();
        int i3 = f96916 + 85;
        f96918 = i3 % 128;
        if (i3 % 2 != 0) {
            return dTBFetchFactoryM91294;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ List m91303(DTBAdResponse dTBAdResponse) {
        int i3 = f96918 + 73;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            m91295(dTBAdResponse);
            throw null;
        }
        List<DTBAdSize> listM91295 = m91295(dTBAdResponse);
        f96918 = (f96916 + 35) % 128;
        return listM91295;
    }

    /* JADX INFO: renamed from: ﱟ */
    static /* synthetic */ DTBAdView m91304(ApsAd apsAd) {
        f96916 = (f96918 + 67) % 128;
        DTBAdView dTBAdViewM91296 = m91296(apsAd);
        int i3 = f96916 + 59;
        f96918 = i3 % 128;
        if (i3 % 2 != 0) {
            return dTBAdViewM91296;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    private static String m91305(DTBAdResponse dTBAdResponse) {
        int i3 = f96918 + 107;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            dTBAdResponse.getImpressionUrl();
            throw null;
        }
        String impressionUrl = dTBAdResponse.getImpressionUrl();
        f96918 = (f96916 + 89) % 128;
        return impressionUrl;
    }

    /* JADX INFO: renamed from: ﱟ */
    private static boolean m91306(DTBAdSize dTBAdSize) {
        f96918 = (f96916 + 107) % 128;
        boolean zIsInterstitialAd = dTBAdSize.isInterstitialAd();
        f96916 = (f96918 + 73) % 128;
        return zIsInterstitialAd;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ String m91307() {
        int i3 = f96916 + 17;
        f96918 = i3 % 128;
        if (i3 % 2 == 0) {
            m91290();
            throw null;
        }
        String strM91290 = m91290();
        f96918 = (f96916 + 59) % 128;
        return strM91290;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static String m91308(ApsAd apsAd) {
        int i3 = f96918 + 105;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return apsAd.getPricePoint();
        }
        apsAd.getPricePoint();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static String m91309(DTBAdResponse dTBAdResponse) {
        int i3 = f96918 + 29;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            dTBAdResponse.getBidId();
            throw null;
        }
        String bidId = dTBAdResponse.getBidId();
        f96916 = (f96918 + 27) % 128;
        return bidId;
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ ApsAdRequest m91310(ApsAd apsAd) {
        int i3 = f96916 + 89;
        f96918 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91293(apsAd);
        }
        m91293(apsAd);
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ Map m91311(DTBAdResponse dTBAdResponse) {
        f96918 = (f96916 + 55) % 128;
        Map<String, String> mapM91297 = m91297(dTBAdResponse);
        int i3 = f96918 + 117;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return mapM91297;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static String m91312(ApsAd apsAd) {
        f96918 = (f96916 + 3) % 128;
        String bidInfo = apsAd.getBidInfo();
        f96918 = (f96916 + 89) % 128;
        return bidInfo;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static String m91313(DTBAdResponse dTBAdResponse) {
        f96918 = (f96916 + 123) % 128;
        String crid = dTBAdResponse.getCrid();
        f96918 = (f96916 + 69) % 128;
        return crid;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static JSONObject m91314(DTBAdSize dTBAdSize) {
        f96918 = (f96916 + 89) % 128;
        JSONObject pubSettings = dTBAdSize.getPubSettings();
        int i3 = f96918 + 9;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return pubSettings;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ ApsAdFormat m91315(ApsAd apsAd) {
        f96916 = (f96918 + InterfaceC13347c3.d.b.f99513d) % 128;
        ApsAdFormat apsAdFormatM91298 = m91298(apsAd);
        f96918 = (f96916 + 93) % 128;
        return apsAdFormatM91298;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ AdType m91316(DTBAdSize dTBAdSize) {
        int i3 = f96916 + 105;
        f96918 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91301(dTBAdSize);
        }
        m91301(dTBAdSize);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private a m91317(ThreadPoolExecutor threadPoolExecutor, InterfaceC13058ch interfaceC13058ch) {
        a aVar = new a(threadPoolExecutor, interfaceC13058ch);
        int i3 = f96916 + 71;
        f96918 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 9 / 0;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: ﻐ */
    private d m91318(HashMap<String, DTBFetchManager> map, InterfaceC13058ch interfaceC13058ch) {
        d dVar = new d(map, interfaceC13058ch);
        f96916 = (f96918 + 105) % 128;
        return dVar;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91319(DTBAdResponse dTBAdResponse) {
        f96916 = (f96918 + 15) % 128;
        String strM91309 = m91309(dTBAdResponse);
        f96916 = (f96918 + 67) % 128;
        return strM91309;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ Bundle m91320(DTBAdResponse dTBAdResponse) {
        f96916 = (f96918 + 77) % 128;
        Bundle bundleM91299 = m91299(dTBAdResponse);
        f96916 = (f96918 + 7) % 128;
        return bundleM91299;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ a m91321(C13029bf c13029bf, ThreadPoolExecutor threadPoolExecutor, InterfaceC13058ch interfaceC13058ch) {
        f96918 = (f96916 + 41) % 128;
        a aVarM91317 = c13029bf.m91317(threadPoolExecutor, interfaceC13058ch);
        int i3 = f96918 + 29;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return aVarM91317;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ d m91322(C13029bf c13029bf, HashMap map, InterfaceC13058ch interfaceC13058ch) {
        int i3 = f96916 + 1;
        f96918 = i3 % 128;
        if (i3 % 2 == 0) {
            c13029bf.m91318((HashMap<String, DTBFetchManager>) map, interfaceC13058ch);
            throw null;
        }
        d dVarM91318 = c13029bf.m91318((HashMap<String, DTBFetchManager>) map, interfaceC13058ch);
        f96916 = (f96918 + 19) % 128;
        return dVarM91318;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91323(ApsAd apsAd) {
        f96918 = (f96916 + BuildConfig.API_LEVEL) % 128;
        String strM91312 = m91312(apsAd);
        f96916 = (f96918 + 117) % 128;
        return strM91312;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91324(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        f96918 = (f96916 + 113) % 128;
        String pricePoints = dTBAdResponse.getPricePoints(dTBAdSize);
        f96918 = (f96916 + 73) % 128;
        return pricePoints;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ JSONObject m91325(DTBAdSize dTBAdSize) {
        f96916 = (f96918 + 89) % 128;
        JSONObject jSONObjectM91314 = m91314(dTBAdSize);
        int i3 = f96918 + 73;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 13 / 0;
        }
        return jSONObjectM91314;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ ApsAdRequest m91326(ApsAd apsAd) {
        int i3 = f96918 + 17;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91300(apsAd);
        }
        m91300(apsAd);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91327(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        int i3 = f96916 + 119;
        f96918 = i3 % 128;
        int i4 = i3 % 2;
        String strM91324 = m91324(dTBAdResponse, dTBAdSize);
        if (i4 == 0) {
            int i5 = 8 / 0;
        }
        f96916 = (f96918 + 113) % 128;
        return strM91324;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91328(DTBAdSize dTBAdSize) {
        int i3 = f96918 + 3;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            dTBAdSize.getSlotUUID();
            throw null;
        }
        String slotUUID = dTBAdSize.getSlotUUID();
        int i4 = f96916 + 107;
        f96918 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return slotUUID;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ HashMap m91329(DTBAdResponse dTBAdResponse) {
        int i3 = f96918 + 105;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            m91292(dTBAdResponse);
            throw null;
        }
        HashMap<String, Object> mapM91292 = m91292(dTBAdResponse);
        f96918 = (f96916 + 15) % 128;
        return mapM91292;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91330(ApsAd apsAd) {
        int i3 = f96918 + 13;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            m91308(apsAd);
            throw null;
        }
        String strM91308 = m91308(apsAd);
        int i4 = f96918 + 5;
        f96916 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return strM91308;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91331(DTBAdResponse dTBAdResponse) {
        f96918 = (f96916 + 123) % 128;
        String strM91313 = m91313(dTBAdResponse);
        f96918 = (f96916 + 45) % 128;
        return strM91313;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91332(DTBAdSize dTBAdSize) {
        f96918 = (f96916 + 5) % 128;
        String strM91328 = m91328(dTBAdSize);
        f96918 = (f96916 + 81) % 128;
        return strM91328;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91333(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96917[i4 + i5]) ^ (((long) i5) * f96919)) ^ ((long) c3));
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
    static /* synthetic */ String m91334(ApsAd apsAd) {
        f96916 = (f96918 + 47) % 128;
        String strM91291 = m91291(apsAd);
        int i3 = f96918 + 1;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM91291;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91335(DTBAdResponse dTBAdResponse) {
        int i3 = f96916 + 45;
        f96918 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91305(dTBAdResponse);
        }
        m91305(dTBAdResponse);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ boolean m91336(DTBAdSize dTBAdSize) {
        f96916 = (f96918 + 81) % 128;
        boolean zM91306 = m91306(dTBAdSize);
        int i3 = f96918 + 67;
        f96916 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 39 / 0;
        }
        return zM91306;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91333((char) ((-1) - Process.getGidForName("")), 9 - TextUtils.getCapsMode("", 0, 0), KeyEvent.normalizeMetaState(0) + 753).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91307();
            }
        });
        map.put(m91333((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 18175), 23 - (ViewConfiguration.getJumpTapTimeout() >> 16), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 762).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.15
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91302();
            }
        });
        map.put(m91333((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 26950), TextUtils.lastIndexOf("", '0') + 19, 785 - View.resolveSize(0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.17
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91319((DTBAdResponse) list.get(0));
            }
        });
        map.put(m91333((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), View.MeasureSpec.getSize(0) + 23, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 803).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.19
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91331((DTBAdResponse) list.get(0));
            }
        });
        map.put(m91333((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 46286), ExpandableListView.getPackedPositionChild(0L) + 27, 826 - TextUtils.indexOf("", "", 0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.20
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91335((DTBAdResponse) list.get(0));
            }
        });
        map.put(m91333((char) (47319 - TextUtils.indexOf("", "", 0, 0)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 25, TextUtils.lastIndexOf("", '0') + 853).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.16
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91329((DTBAdResponse) list.get(0));
            }
        });
        map.put(m91333((char) (ImageFormat.getBitsPerPixel(0) + 1), 27 - ImageFormat.getBitsPerPixel(0), 925 - AndroidCharacter.getMirror('0')).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.22
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91320((DTBAdResponse) list.get(0));
            }
        });
        map.put(m91333((char) (41361 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), 37 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 904 - ImageFormat.getBitsPerPixel(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.21
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91311((DTBAdResponse) list.get(0));
            }
        });
        map.put(m91333((char) (ViewConfiguration.getEdgeSlop() >> 16), ExpandableListView.getPackedPositionChild(0L) + 17, Color.argb(0, 0, 0, 0) + 942).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.25
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91303((DTBAdResponse) list.get(0));
            }
        });
        map.put(m91333((char) (1707 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 22 - ((byte) KeyEvent.getModifierMetaStateMask()), Gravity.getAbsoluteGravity(0, 0) + 958).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91327((DTBAdResponse) list.get(0), (DTBAdSize) list.get(1));
            }
        });
        map.put(m91333((char) (3762 - ExpandableListView.getPackedPositionChild(0L)), (ViewConfiguration.getPressedStateDuration() >> 16) + 17, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 981).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91332((DTBAdSize) list.get(0));
            }
        });
        map.put(m91333((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), Gravity.getAbsoluteGravity(0, 0) + 15, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 998).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91316((DTBAdSize) list.get(0));
            }
        });
        map.put(m91333((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 1177), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20, 1013 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91325((DTBAdSize) list.get(0));
            }
        });
        map.put(m91333((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 40573), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 22, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13029bf.m91336((DTBAdSize) list.get(0)));
            }
        });
        map.put(m91333((char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 23153), (Process.myTid() >> 22) + 30, 1055 - TextUtils.indexOf("", "")).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91322(C13029bf.this, (HashMap) list.get(0), interfaceC13058ch);
            }
        });
        map.put(m91333((char) View.MeasureSpec.makeMeasureSpec(0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 23, ((Process.getThreadPriority(0) + 20) >> 6) + 1085).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91321(C13029bf.this, (ThreadPoolExecutor) list.get(0), interfaceC13058ch);
            }
        });
        map.put(m91333((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 5614), 15 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getScrollBarSize() >> 8) + 1108).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91326((ApsAd) list.get(0));
            }
        });
        map.put(m91333((char) TextUtils.getOffsetAfter("", 0), 10 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1123 - TextUtils.indexOf("", "")).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91323((ApsAd) list.get(0));
            }
        });
        map.put(m91333((char) (TextUtils.lastIndexOf("", '0', 0) + 19975), Gravity.getAbsoluteGravity(0, 0) + 13, 1132 - TextUtils.lastIndexOf("", '0', 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.12
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91330((ApsAd) list.get(0));
            }
        });
        map.put(m91333((char) (25287 - TextUtils.indexOf("", "")), 11 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 1146).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.11
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91334((ApsAd) list.get(0));
            }
        });
        map.put(m91333((char) (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.indexOf("", "", 0, 0) + 14, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1157).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.14
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91315((ApsAd) list.get(0));
            }
        });
        map.put(m91333((char) (View.resolveSize(0, 0) + 43068), AndroidCharacter.getMirror('0') - '%', (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1171).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.13
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91310((ApsAd) list.get(0));
            }
        });
        map.put(m91333((char) (View.resolveSize(0, 0) + 39024), TextUtils.indexOf("", "") + 9, KeyEvent.normalizeMetaState(0) + 1182).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bf.18
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13029bf.m91304((ApsAd) list.get(0));
            }
        });
        int i3 = f96918 + 79;
        f96916 = i3 % 128;
        if (i3 % 2 == 0) {
            return map;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ｋ */
    public final String mo91213() {
        f96916 = (f96918 + 57) % 128;
        String version = AdRegistration.getVersion();
        int i3 = f96916 + BuildConfig.API_LEVEL;
        f96918 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 63 / 0;
        }
        return version;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x069c  */
    /* JADX WARN: Code duplicated, block: B:25:0x013c  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3;
        switch (str.hashCode()) {
            case -2137858584:
                if (!str.equals(m91333((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 22471), ExpandableListView.getPackedPositionChild(0L) + 12, AndroidCharacter.getMirror('0') + 156).intern())) {
                    b3 = -1;
                } else {
                    f96918 = (f96916 + 31) % 128;
                    b3 = 8;
                }
                break;
            case -2133119933:
                if (!str.equals(m91333((char) (47212 - MotionEvent.axisFromString("")), TextUtils.indexOf((CharSequence) "", '0') + 16, ExpandableListView.getPackedPositionType(0L) + 673).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f96918 + 101;
                    f96916 = i3 % 128;
                    if (i3 % 2 == 0) {
                        b3 = 34;
                    } else {
                        b3 = 38;
                    }
                }
                break;
            case -1987686071:
                if (!str.equals(m91333((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 36322), 13 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 482).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case -1885106463:
                if (!str.equals(m91333((char) (55694 - ExpandableListView.getPackedPositionGroup(0L)), 11 - (Process.myTid() >> 22), ExpandableListView.getPackedPositionChild(0L) + 28).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1879113962:
                if (!str.equals(m91333((char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 36013), 9 - KeyEvent.normalizeMetaState(0), 280 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1879025222:
                if (!str.equals(m91333((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 8, 240 - ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -1554728876:
                if (!str.equals(m91333((char) (Color.green(0) + 35013), Color.argb(0, 0, 0, 0) + 45, 94 - (Process.myPid() >> 22)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1464660218:
                if (!str.equals(m91333((char) (63211 - Drawable.resolveOpacity(0, 0)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 29, 394 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case -1358954558:
                if (!str.equals(m91333((char) (MotionEvent.axisFromString("") + 1), KeyEvent.normalizeMetaState(0) + 15, 311 - Color.blue(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -1293925587:
                if (!str.equals(m91333((char) (KeyEvent.keyCodeFromString("") + 42897), 23 - TextUtils.indexOf("", "", 0, 0), Color.argb(0, 0, 0, 0) + 71).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1291566264:
                if (!str.equals(m91333((char) ExpandableListView.getPackedPositionGroup(0L), View.MeasureSpec.makeMeasureSpec(0, 0) + 12, 741 - KeyEvent.keyCodeFromString("")).intern())) {
                    b3 = -1;
                } else {
                    f96918 = (f96916 + 99) % 128;
                    b3 = 39;
                }
                break;
            case -1092884085:
                if (!str.equals(m91333((char) (24801 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), AndroidCharacter.getMirror('0') - '\r', 152 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1090060454:
                if (!str.equals(m91333((char) KeyEvent.normalizeMetaState(0), Color.rgb(0, 0, 0) + 16777228, 214 - TextUtils.lastIndexOf("", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    f96916 = (f96918 + 105) % 128;
                    b3 = 9;
                }
                break;
            case -832298225:
                if (!str.equals(m91333((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 65230), 15 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 495 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -791598050:
                if (!str.equals(m91333((char) Color.blue(0), 10 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), TextUtils.getTrimmedLength("") + 721).intern())) {
                    b3 = -1;
                } else {
                    b3 = 37;
                }
                break;
            case -723985259:
                if (!str.equals(m91333((char) (33082 - KeyEvent.normalizeMetaState(0)), 11 - View.resolveSize(0, 0), (ViewConfiguration.getScrollBarSize() >> 8) + 341).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case -696695160:
                if (!str.equals(m91333((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 10921), 33 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), Color.blue(0) + 38).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -694845532:
                if (!str.equals(m91333((char) (TextUtils.lastIndexOf("", '0') + 1), KeyEvent.normalizeMetaState(0) + 13, 139 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -466918522:
                if (!str.equals(m91333((char) ((-1) - TextUtils.lastIndexOf("", '0')), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 23, 371 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b3 = -1;
                } else {
                    f96918 = (f96916 + 93) % 128;
                    b3 = 19;
                }
                break;
            case -341719851:
                if (!str.equals(m91333((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), (Process.myTid() >> 22) + 19, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 352).intern())) {
                    b3 = -1;
                } else {
                    f96918 = (f96916 + 117) % 128;
                    b3 = Ascii.DC2;
                }
                break;
            case -300800492:
                if (!str.equals(m91333((char) (ViewConfiguration.getPressedStateDuration() >> 16), 17 - TextUtils.getTrimmedLength(""), KeyEvent.keyCodeFromString("") + 511).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case -197992833:
                if (!str.equals(m91333((char) (23300 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), 23 - (ViewConfiguration.getJumpTapTimeout() >> 16), 528 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case -27446238:
                if (!str.equals(m91333((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 44413), 'E' - AndroidCharacter.getMirror('0'), KeyEvent.getDeadChar(0, 0) + 436).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 66052:
                if (!str.equals(m91333((char) (39999 - TextUtils.getTrimmedLength("")), 3 - (ViewConfiguration.getLongPressTimeout() >> 16), 664 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 63478087:
                if (!str.equals(m91333((char) (KeyEvent.getDeadChar(0, 0) + 52619), 5 - Gravity.getAbsoluteGravity(0, 0), 667 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 355568411:
                if (!str.equals(m91333((char) (12972 - (ViewConfiguration.getLongPressTimeout() >> 16)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 13, (KeyEvent.getMaxKeyCode() >> 16) + 688).intern())) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case 568188517:
                if (!str.equals(m91333((char) Color.blue(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 15, 327 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 620798166:
                if (!str.equals(m91333((char) View.MeasureSpec.makeMeasureSpec(0, 0), 13 - ExpandableListView.getPackedPositionGroup(0L), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 228).intern())) {
                    b3 = -1;
                } else {
                    f96916 = (f96918 + 105) % 128;
                    b3 = 10;
                }
                break;
            case 788901082:
                if (!str.equals(m91333((char) View.MeasureSpec.getMode(0), ImageFormat.getBitsPerPixel(0) + 14, ExpandableListView.getPackedPositionType(0L) + 423).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 1036908700:
                if (!str.equals(m91333((char) (4776 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), Process.getGidForName("") + 15, 14 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f96916 = (f96918 + 49) % 128;
                    b3 = 0;
                }
                break;
            case 1251356764:
                if (!str.equals(m91333((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 40 - TextUtils.lastIndexOf("", '0', 0), 615 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 1306698049:
                if (!str.equals(m91333((char) (25600 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), ExpandableListView.getPackedPositionType(0L) + 17, View.resolveSize(0, 0) + 187).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1328085269:
                if (!str.equals(m91333((char) View.getDefaultSize(0, 0), Color.alpha(0) + 25, 457 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 1340383521:
                if (!str.equals(m91333((char) (12989 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), TextUtils.lastIndexOf("", '0') + 10, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 732).intern())) {
                    b3 = -1;
                } else {
                    b3 = 38;
                }
                break;
            case 1340427404:
                if (!str.equals(m91333((char) KeyEvent.keyCodeFromString(""), 9 - View.resolveSize(0, 0), 656 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 1600627740:
                if (!str.equals(m91333((char) (Drawable.resolveOpacity(0, 0) + 44050), (ViewConfiguration.getWindowTouchSlop() >> 8) + 20, (ViewConfiguration.getDoubleTapTimeout() >> 16) + IronSourceError.ERROR_NT_LOAD_AFTER_LONG_INITIATION).intern())) {
                    b3 = -1;
                } else {
                    b3 = 36;
                }
                break;
            case 1648408950:
                if (!str.equals(m91333((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 13, 601 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                    b3 = -1;
                } else {
                    f96918 = (f96916 + 57) % 128;
                    b3 = Ascii.f52484GS;
                }
                break;
            case 1713728997:
                if (!str.equals(m91333((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 52 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 550).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 2019413793:
                if (!str.equals(m91333((char) Color.alpha(0), 31 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 249 - View.MeasureSpec.getMode(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 2144664800:
                if (!str.equals(m91333((char) TextUtils.getOffsetAfter("", 0), 22 - (ViewConfiguration.getLongPressTimeout() >> 16), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 288).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return AdRegistration.class;
            case 1:
            case 2:
                return DTBActivity.class;
            case 3:
            case 4:
                return DTBInterstitialActivity.class;
            case 5:
            case 6:
                return DTBAdActivity.class;
            case 7:
                return DTBAdInterstitial.class;
            case 8:
                return DTBAdLoader.class;
            case 9:
                return DTBAdRequest.class;
            case 10:
                return DTBAdResponse.class;
            case 11:
            case 12:
                return DTBAdView.class;
            case 13:
                return DTBAdSize.class;
            case 14:
                return DTBAdViewSupportClient.class;
            case 15:
                return DTBFetchFactory.class;
            case 16:
                return DTBFetchManager.class;
            case 17:
                return DTBRenderer.class;
            case 18:
                return DTBAdBannerListener.class;
            case 19:
                f96918 = (f96916 + 55) % 128;
                return DTBAdBaseBannerListener.class;
            case 20:
                return DTBAdBaseInterstitialListener.class;
            case 21:
                return DTBAdCallback.class;
            case 22:
                return DTBAdExpandedListener.class;
            case 23:
                return DTBAdInterstitialListener.class;
            case 24:
                return DTBAdListener.class;
            case 25:
                return d.class;
            case 26:
                return a.class;
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return ApsInterstitialActivity.class;
            case 29:
            case 30:
                return ApsAdActivity.class;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return ApsAdView.class;
            case 32:
                return Aps.class;
            case 33:
                return ApsAd.class;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return ApsAdController.class;
            case C24020c9.f164483J /* 35 */:
                return ApsAdListener.class;
            case 36:
                return ApsAdRequestListener.class;
            case 37:
                return ApsAdFormat.class;
            case C24020c9.f164484K /* 38 */:
                return ApsAdType.class;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                return ApsAdRequest.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f96916 = (f96918 + 9) % 128;
        Matcher matcher = Pattern.compile(m91333((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 47964), 14 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), ViewConfiguration.getFadingEdgeLength() >> 16).intern()).matcher(mo91213());
        if (!matcher.matches()) {
            return null;
        }
        int i3 = f96916 + BuildConfig.API_LEVEL;
        f96918 = i3 % 128;
        int i4 = i3 % 2;
        return matcher.group(1);
    }
}
