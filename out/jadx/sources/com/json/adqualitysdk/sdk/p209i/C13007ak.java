package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.json.adqualitysdk.sdk.ISAdQualityAdType;
import com.json.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.json.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ak */
/* JADX INFO: loaded from: classes10.dex */
public final class C13007ak {

    /* JADX INFO: renamed from: ﮐ */
    private static char[] f96438 = {41847, 53083, 31558, 59193, 4984, 48978, 11027, 22323, 49962, 28462, 39832, 1997, 46057, 57329, 19332, 63369, 25529, 36858, 15269, 42587, 53832, 32379, 60001, 5634, 33293, 11781, 23094, 50798, 29390, 40647, 2790, 46819, 8858, 20111, 64141, 26340, 37612, 15680, 43333, 54624, 16737, 60772, 6413, 34059, 12668, 23857, 51672, 30153, 57825, 3574, 47596, 9694, 20878, 64951, 27104, 37976, 'K', 44100, 55349, 17504, 61465, 7173, 34865, 13362, 41181, 52428, 30925, 5537, 31117, 52624, 20975, 42414, 2436, 40389, 57829, 30204, 55800, 11598, 45339, 1343, 26919, 64850, 16735, 54639, 14636, 36211, 4237, 25758, 51373, 23735, 41172, 13531, 39123, 60640, 28856, 50200, 10257, 48176, '5', 37964, 63577, 19547, 53298, 9274, 35721, 8095, 25523, 63393, 23477, 44992, 13279, 34730, 60409, 32515, 49940, 22315, 47917, 3882, 37697, 59221, 19306, 57142, 8846, 46743, 6792, 28345, 62135, 18136, 43743, 'C', 27759, 55410, 17421, 45132, 7270, 34855, 62471, 24606, 52250, 14508, 42233, 4317, 31941, 59568, 21693, 49293, 11470, 39057, 1391, 29052, 56655, 18773, 46390, 8505, 36145, 63746, 25946, 53754, 15859, 43474, 5591, 33198, 60859, 22969, 50640, 12760, 40565, 2657, 30290, 57920, 20049, 47678, 9774, 37389, 65042, 27300, 55027, 17092, 44686, 6856, 34483, 62120, 24195, 51847, 14114, 41841, 3948, 31561, 59162, 21281, 48952, 11024, 38679, 1010, 28669, 56296, 18371, 46028, 8111, 35765, 63374, 25564, 53214, 15482, 43123, 5196, 32851, 60459, 22654, 50240, 12316, 39961, 2301, 29945, 57556, 19664, 47271, 9396, 37118, 64666, 26771, 54636, 16755, 44363, 6418, 34081, 61728, 23864, 51530, 13578, 41443, 3555, 31171, 58818, 20954, 48553, 10686, 10556, 17719, 61740, 27928, 39175, 63205, 39660, 12022, 45787, 18137, 60076, 32435, 57773, 36277, 14766, 42386, 20875, 65021, 27118, 5589, 33231, 11732, 55607, 17696, 24137, 12892, 34386, 6761, 61036};

    /* JADX INFO: renamed from: ﱟ */
    private static long f96439 = 2192755109408697358L;

    /* JADX INFO: renamed from: ﱡ */
    private static char f96440 = 22863;

    /* JADX INFO: renamed from: ﺙ */
    private static int f96441 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f96442 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static char f96443 = 26982;

    /* JADX INFO: renamed from: ﻛ */
    private static char f96444 = 60138;

    /* JADX INFO: renamed from: ﾇ */
    private static char f96445 = 36729;

    /* JADX INFO: renamed from: ｋ */
    private boolean f96446;

    /* JADX INFO: renamed from: ﾒ */
    private final C13016at f96447;

    public C13007ak(C13016at c13016at) {
        this.f96447 = c13016at;
        AbstractC13240ja.m93009().m93014(new AbstractC13249jj() { // from class: com.ironsource.adqualitysdk.sdk.i.ak.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ak.4.1

                    /* JADX INFO: renamed from: ﱟ */
                    private static int f96455 = 0;

                    /* JADX INFO: renamed from: ﺙ */
                    private static int f96456 = 1;

                    /* JADX INFO: renamed from: ﻛ */
                    private static char[] f96457 = {234, 226, 225, 230, 222, 241, 236, 235, 171, 224, 233, 192, 242, 240, 207, 243};

                    /* JADX INFO: renamed from: ｋ */
                    private static boolean f96458 = true;

                    /* JADX INFO: renamed from: ﾇ */
                    private static boolean f96459 = true;

                    /* JADX INFO: renamed from: ﾒ */
                    private static int f96460 = 125;

                    /* JADX INFO: renamed from: ﻐ */
                    private static String m90933(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
                        Object bytes = str2;
                        if (str2 != null) {
                            bytes = str2.getBytes("ISO-8859-1");
                        }
                        byte[] bArr = (byte[]) bytes;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (C13273o.f99039) {
                            try {
                                char[] cArr2 = f96457;
                                int i4 = f96460;
                                if (f96458) {
                                    int length = bArr.length;
                                    C13273o.f99038 = length;
                                    char[] cArr3 = new char[length];
                                    C13273o.f99037 = 0;
                                    while (C13273o.f99037 < C13273o.f99038) {
                                        int i5 = C13273o.f99037;
                                        int i6 = C13273o.f99038 - 1;
                                        int i7 = C13273o.f99037;
                                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                                        C13273o.f99037 = i7 + 1;
                                    }
                                    return new String(cArr3);
                                }
                                if (f96459) {
                                    int length2 = cArr.length;
                                    C13273o.f99038 = length2;
                                    char[] cArr4 = new char[length2];
                                    C13273o.f99037 = 0;
                                    while (C13273o.f99037 < C13273o.f99038) {
                                        int i8 = C13273o.f99037;
                                        int i9 = C13273o.f99038 - 1;
                                        int i10 = C13273o.f99037;
                                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                                        C13273o.f99037 = i10 + 1;
                                    }
                                    return new String(cArr4);
                                }
                                int length3 = iArr.length;
                                C13273o.f99038 = length3;
                                char[] cArr5 = new char[length3];
                                C13273o.f99037 = 0;
                                while (C13273o.f99037 < C13273o.f99038) {
                                    int i11 = C13273o.f99037;
                                    int i12 = C13273o.f99038 - 1;
                                    int i13 = C13273o.f99037;
                                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                                    C13273o.f99037 = i13 + 1;
                                }
                                return new String(cArr5);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() throws Exception {
                        f96456 = (f96455 + 33) % 128;
                        if (C13007ak.m90928(C13007ak.this)) {
                            int i3 = f96456 + 83;
                            f96455 = i3 % 128;
                            if (i3 % 2 != 0) {
                                C13007ak.m90922(C13007ak.this).m91113(m90933(null, null, 121 >>> View.MeasureSpec.getMode(0), "\u0090\u0082\u008f\u0081\u0087\u0086\u008e\u008d\u008c\u0088\u0085\u0082\u008b\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0083\u0082\u0081").intern());
                                C13007ak.m90926(C13007ak.this, true);
                            } else {
                                C13007ak.m90922(C13007ak.this).m91113(m90933(null, null, 127 - View.MeasureSpec.getMode(0), "\u0090\u0082\u008f\u0081\u0087\u0086\u008e\u008d\u008c\u0088\u0085\u0082\u008b\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0083\u0082\u0081").intern());
                                C13007ak.m90926(C13007ak.this, false);
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m90920(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f96443)) ^ ((c4 >>> 5) + f96440)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f96445) ^ ((c5 + i5) ^ ((c5 << 4) + f96444))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private boolean m90921(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        if (iSAdQualityCustomMediationRevenue == null) {
            return false;
        }
        if (iSAdQualityCustomMediationRevenue.getRevenue() < 0.0d) {
            f96442 = (f96441 + BuildConfig.API_LEVEL) % 128;
            C13270l.m93307(m90920("\udb86栶诌墋ទ䦀\uf0b7雥萹ħ☣念ᧀ掄萍欄︬\ud887㸵瓉\uda21狿⟦\udde6췔\uf0ad䄺籆쳶⪁踊彐", 32 - TextUtils.getOffsetAfter("", 0)).intern(), m90923((char) (41781 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), TextUtils.lastIndexOf("", '0') + 68, (-1) - TextUtils.lastIndexOf("", '0', 0)).intern());
            return false;
        }
        if (!m90930(iSAdQualityCustomMediationRevenue.getMediationNetwork())) {
            f96442 = (f96441 + 57) % 128;
            C13270l.m93307(m90920("\udb86栶诌墋ទ䦀\uf0b7雥萹ħ☣念ᧀ掄萍欄︬\ud887㸵瓉\uda21狿⟦\udde6췔\uf0ad䄺籆쳶⪁踊彐", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 32).intern(), m90923((char) (5602 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 62, (ViewConfiguration.getTapTimeout() >> 16) + 67).intern());
            return false;
        }
        if (m90924(iSAdQualityCustomMediationRevenue.getAdType())) {
            return true;
        }
        C13270l.m93307(m90920("\udb86栶诌墋ទ䦀\uf0b7雥萹ħ☣念ᧀ掄萍欄︬\ud887㸵瓉\uda21狿⟦\udde6췔\uf0ad䄺籆쳶⪁踊彐", (ViewConfiguration.getFadingEdgeLength() >> 16) + 32).intern(), m90923((char) (ViewConfiguration.getTapTimeout() >> 16), KeyEvent.normalizeMetaState(0) + 108, 129 - ExpandableListView.getPackedPositionGroup(0L)).intern());
        return false;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ C13016at m90922(C13007ak c13007ak) {
        int i3 = (f96442 + 79) % 128;
        f96441 = i3;
        C13016at c13016at = c13007ak.f96447;
        int i4 = i3 + BuildConfig.API_LEVEL;
        f96442 = i4 % 128;
        if (i4 % 2 == 0) {
            return c13016at;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m90923(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96438[i4 + i5]) ^ (((long) i5) * f96439)) ^ ((long) c3));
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

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r3 == com.json.adqualitysdk.sdk.ISAdQualityAdType.REWARDED) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r3 == com.json.adqualitysdk.sdk.ISAdQualityAdType.REWARDED) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        return false;
     */
    /* JADX INFO: renamed from: ﻛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m90924(ISAdQualityAdType iSAdQualityAdType) {
        int i3;
        if (iSAdQualityAdType != ISAdQualityAdType.INTERSTITIAL) {
            f96441 = (f96442 + 113) % 128;
            if (iSAdQualityAdType != ISAdQualityAdType.VIDEO) {
                int i4 = f96442 + 39;
                f96441 = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 51 / 0;
                    if (iSAdQualityAdType != ISAdQualityAdType.REWARDED_VIDEO) {
                        i3 = f96442 + 17;
                        f96441 = i3 % 128;
                        if (i3 % 2 == 0) {
                            int i6 = 83 / 0;
                        }
                    }
                } else if (iSAdQualityAdType != ISAdQualityAdType.REWARDED_VIDEO) {
                    i3 = f96442 + 17;
                    f96441 = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i7 = 83 / 0;
                    }
                }
            }
        }
        int i8 = f96442 + 67;
        f96441 = i8 % 128;
        if (i8 % 2 != 0) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ JSONObject m90925(C13007ak c13007ak, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        JSONObject jSONObjectM90929;
        int i3 = f96442 + 57;
        f96441 = i3 % 128;
        if (i3 % 2 == 0) {
            jSONObjectM90929 = m90929(iSAdQualityCustomMediationRevenue);
            int i4 = 85 / 0;
        } else {
            jSONObjectM90929 = m90929(iSAdQualityCustomMediationRevenue);
        }
        f96441 = (f96442 + 105) % 128;
        return jSONObjectM90929;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ boolean m90926(C13007ak c13007ak, boolean z2) {
        int i3 = f96442;
        f96441 = (i3 + 81) % 128;
        c13007ak.f96446 = z2;
        f96441 = (i3 + 9) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m90927(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.ADMOB) {
            return m90923((char) (TextUtils.indexOf("", "") + 10589), ((byte) KeyEvent.getModifierMetaStateMask()) + 6, Color.green(0) + 237).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.DT_FAIR_BID) {
            String strIntern = m90923((char) (63107 - View.combineMeasuredStates(0, 0)), 6 - MotionEvent.axisFromString(""), TextUtils.indexOf("", "") + 242).intern();
            f96441 = (f96442 + 39) % 128;
            return strIntern;
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.HELIUM) {
            int i3 = f96442 + 3;
            f96441 = i3 % 128;
            return i3 % 2 == 0 ? m90920("烠쫽ࢸ憭쭒엥", TextUtils.getCapsMode("", 1, 0) * 100).intern() : m90920("烠쫽ࢸ憭쭒엥", TextUtils.getCapsMode("", 0, 0) + 6).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.LEVEL_PLAY) {
            int i4 = f96442 + 71;
            f96441 = i4 % 128;
            return m90920("淠ᡲ\udd5a믧鈹ꡇ诌墋郾ⱚ", i4 % 2 == 0 ? (AudioTrack.getMaxVolume() > 2.0f ? 1 : (AudioTrack.getMaxVolume() == 2.0f ? 0 : -1)) * 9 : 11 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.MAX) {
            return m90920("㒝ٺﾌ㵛姷Ა飂䞔", 8 - (ViewConfiguration.getTapTimeout() >> 16)).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.UNITY) {
            return m90920("팏쇷ท㜸᷷\ud867\ud7a9\uebc9", 8 - TextUtils.indexOf("", "", 0)).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.SELF_MEDIATED) {
            return m90923((char) (TextUtils.lastIndexOf("", '0', 0) + 57823), 12 - TextUtils.getOffsetAfter("", 0), 249 - (KeyEvent.getMaxKeyCode() >> 16)).intern();
        }
        if (iSAdQualityMediationNetwork != ISAdQualityMediationNetwork.OTHER) {
            return "";
        }
        f96441 = (f96442 + 79) % 128;
        return m90923((char) (24102 - (ViewConfiguration.getLongPressTimeout() >> 16)), 6 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 260).intern();
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ boolean m90928(C13007ak c13007ak) {
        int i3 = f96442;
        f96441 = (i3 + 35) % 128;
        boolean z2 = c13007ak.f96446;
        f96441 = (i3 + 7) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static JSONObject m90929(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        C13086di c13086di = new C13086di();
        c13086di.m92416(true);
        c13086di.m92414(Double.valueOf(iSAdQualityCustomMediationRevenue.getRevenue()));
        c13086di.m92415(m90927(iSAdQualityCustomMediationRevenue.getMediationNetwork()));
        c13086di.m92413(iSAdQualityCustomMediationRevenue.getPlacement());
        JSONObject jSONObjectM92412 = c13086di.m92412();
        int i3 = f96442 + 105;
        f96441 = i3 % 128;
        if (i3 % 2 != 0) {
            return jSONObjectM92412;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static boolean m90930(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == null) {
            return false;
        }
        f96442 = (f96441 + 63) % 128;
        if (TextUtils.isEmpty(m90927(iSAdQualityMediationNetwork))) {
            return false;
        }
        f96442 = (f96441 + 23) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m90931(@NonNull final ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        f96441 = (f96442 + 89) % 128;
        if (m90921(iSAdQualityCustomMediationRevenue)) {
            C13278t.m93390(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ak.1

                /* JADX INFO: renamed from: ﱡ */
                private static int f96448 = 1;

                /* JADX INFO: renamed from: ｋ */
                private static int f96450;

                /* JADX INFO: renamed from: ﻛ */
                private static char[] f96449 = {'m', 36286, 7122, 43512, 14093, 50483, 21323, 57490, 28342, 64669, 35553, 6151, 42503, 13418, 49545, 20385, 56799, 27622, 63796, 34596, 5482};

                /* JADX INFO: renamed from: ﾒ */
                private static long f96451 = -445161846054875685L;

                /* JADX INFO: renamed from: ﻐ */
                private static String m90932(char c3, int i3, int i4) {
                    String str;
                    synchronized (C13077d.f97765) {
                        try {
                            char[] cArr = new char[i3];
                            C13077d.f97764 = 0;
                            while (true) {
                                int i5 = C13077d.f97764;
                                if (i5 < i3) {
                                    cArr[i5] = (char) ((((long) f96449[i4 + i5]) ^ (((long) i5) * f96451)) ^ ((long) c3));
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

                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    f96450 = (f96448 + 17) % 128;
                    C13007ak.m90922(C13007ak.this).m91116(m90932((char) Drawable.resolveOpacity(0, 0), 21 - (KeyEvent.getMaxKeyCode() >> 16), ViewConfiguration.getMinimumFlingVelocity() >> 16).intern(), Collections.singletonList(C13007ak.m90925(C13007ak.this, iSAdQualityCustomMediationRevenue)));
                    C13007ak.m90926(C13007ak.this, true);
                    int i3 = f96448 + 105;
                    f96450 = i3 % 128;
                    if (i3 % 2 != 0) {
                        throw null;
                    }
                }
            }, AbstractC13011ao.m90959().mo90978());
        }
        f96442 = (f96441 + 15) % 128;
    }
}
