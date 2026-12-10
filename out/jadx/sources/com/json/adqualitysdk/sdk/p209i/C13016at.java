package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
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
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.ISAdQualityAdListener;
import com.json.adqualitysdk.sdk.ISAdQualityInitError;
import com.json.adqualitysdk.sdk.ISAdQualityInitListener;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import com.json.adqualitysdk.sdk.p209i.C13017au.AnonymousClass3;
import com.json.adqualitysdk.sdk.p209i.C13017au.AnonymousClass4;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http2.Settings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.at */
/* JADX INFO: loaded from: classes6.dex */
public final class C13016at {

    /* JADX INFO: renamed from: ヮ */
    private static int f96565 = 0;

    /* JADX INFO: renamed from: 丫 */
    private static int f96566 = 1;

    /* JADX INFO: renamed from: ﭖ */
    private C13236ix f96573;

    /* JADX INFO: renamed from: ﭸ */
    private C13021ay f96575;

    /* JADX INFO: renamed from: ﮌ */
    private ISAdQualityInitListener f96576;

    /* JADX INFO: renamed from: ﮐ */
    private C13017au f96577;

    /* JADX INFO: renamed from: ﺙ */
    private String f96580;

    /* JADX INFO: renamed from: ﮉ */
    private static char[] f96572 = {24005, 12905, 33479, 4970, 58305, 28741, 49371, 20815, 8629, 46598, 1690, 38700, 43551, 50618, 29984, 58537, 5149, 34706, 14110, 42636, 54886, 16832, 61799, 24785, 36945, 974, 45895, 9001, 41108, 53034, 32689, 60965, 7815, 36188, 15750, 44042, 56573, 19305, 64485, 27221, 39581, 2375, 47552, 10680, 22575, 51373, 30480, 59278, 5642, 34462, 13623, 42491, 54395, 17602, 62292, 25552, 37470, 43212, 51010, 30665, 'E', 28667, 57184, 20212, 48726, 11661, 40277, 3277, 31789, 60336, 23342, 51850, 14850, 43410, 6494, 35172, 63743, 26743, 55244, 18254, 46807, 9801, 38313, 1341, 29944, 58391, 21391, 49921, 12943, 41708, 4705, 33273, 61696, 24771, 53313, 16340, 44842, 15840, 21090, 58102, 29564, 33741, 4173, 41175, 63703, 38771, 10226, 46697, 18133, 54610, 26060, 62530, 33980, 4962, ' ', 28650, 57213, 20213, 48714, 11720, 40277, 3275, 31783, 60323, 56330, 46006, 889, 37564, 25098, 61831, 16654, 53376, 40995, 14325, 34687, 5837, 58887, 30161, 50515, 21868, 9391, 46138, 2956, 39744, 27292, 64025, 18915, 55658, 43254, 14409, 36821, 8023, 61125, 32445, 52837, 23979, 11530, 48273, 3161, 58270, 29536, 49906, 21053, 8696, 45388, 219, 36949, 24621, 63395, 18302, 54972, 42498, 13787, 34054, 5344, 58477, 31738};

    /* JADX INFO: renamed from: ﬤ */
    private static long f96568 = -457349574899568759L;

    /* JADX INFO: renamed from: 爫 */
    private static boolean f96567 = true;

    /* JADX INFO: renamed from: סּ */
    private static boolean f96570 = true;

    /* JADX INFO: renamed from: טּ */
    private static int f96569 = 79;

    /* JADX INFO: renamed from: ףּ */
    private static char[] f96571 = {'|', 'o', 184, 193, 190, 189, 162, 196, 178, 180, 144, 179, 160, 176, 187, 195, 200, 148, 182, 197, 194};

    /* JADX INFO: renamed from: ﾒ */
    private boolean f96586 = false;

    /* JADX INFO: renamed from: ﻛ */
    private List<C13062cl> f96583 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ */
    private List<InterfaceC13162gd> f96585 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ */
    private Map<String, JSONObject> f96582 = new HashMap();

    /* JADX INFO: renamed from: ｋ */
    private Map<String, String> f96584 = new HashMap();

    /* JADX INFO: renamed from: ﱡ */
    private C13075cy f96579 = new C13075cy();

    /* JADX INFO: renamed from: ﻏ */
    private C13094dq f96581 = C13094dq.m92503();

    /* JADX INFO: renamed from: ﱟ */
    private Map<String, C13018av> f96578 = new HashMap();

    /* JADX INFO: renamed from: ﭴ */
    private boolean f96574 = false;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.at$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes11.dex */
    final class AnonymousClass1 extends AbstractRunnableC13227io {

        /* JADX INFO: renamed from: ﮐ */
        private /* synthetic */ String f96587;

        /* JADX INFO: renamed from: ﱡ */
        private /* synthetic */ List f96588;

        /* JADX INFO: renamed from: ﻐ */
        final /* synthetic */ Map f96589;

        /* JADX INFO: renamed from: ﻛ */
        final /* synthetic */ Context f96590;

        /* JADX INFO: renamed from: ｋ */
        private /* synthetic */ String f96591;

        /* JADX INFO: renamed from: ﾇ */
        final /* synthetic */ Runnable f96592;

        AnonymousClass1(String str, Context context, String str2, List list, Map map, Runnable runnable) {
            this.f96591 = str;
            this.f96590 = context;
            this.f96587 = str2;
            this.f96588 = list;
            this.f96589 = map;
            this.f96592 = runnable;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
        /* JADX INFO: renamed from: ｋ */
        public final void mo90808() {
            if (AbstractC13011ao.m90959().mo90986(this.f96591, C13016at.m91061(C13016at.this))) {
                C13016at.m91091(C13016at.this, this.f96590, this.f96587, this.f96591, this.f96588, new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.1.3
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        if (C13016at.m91093(C13016at.this)) {
                            C13278t.m93382(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.1.3.5
                                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo90808() {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    C13016at.m91092(C13016at.this, anonymousClass1.f96590, anonymousClass1.f96589, anonymousClass1.f96592);
                                }
                            }, AbstractC13011ao.m90959().mo90960());
                        }
                    }
                });
                return;
            }
            JSONObject jSONObject = new JSONObject();
            C13016at.m91105(C13016at.this, this.f96591, jSONObject);
            C13016at.m91054(C13016at.this).put(this.f96591, jSONObject);
            C13278t.m93382(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.1.5
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    C13016at.m91092(C13016at.this, anonymousClass1.f96590, anonymousClass1.f96589, anonymousClass1.f96592);
                }
            }, AbstractC13011ao.m90959().mo90960());
        }
    }

    public C13016at(C13236ix c13236ix, C13002af c13002af, String str, C13017au c13017au, ISAdQualityInitListener iSAdQualityInitListener) {
        this.f96573 = c13236ix;
        C13021ay c13021ay = new C13021ay(C13278t.m93388(), c13002af);
        this.f96575 = c13021ay;
        C13262jw.m93192(c13021ay);
        this.f96575.m91174(new InterfaceC13221ii() { // from class: com.ironsource.adqualitysdk.sdk.i.at.2

            /* JADX INFO: renamed from: ﻐ */
            private static int f96631 = 1;

            /* JADX INFO: renamed from: ｋ */
            private static char[] f96632 = {'t', 'p', '_', 'e', 'r', 'o', 'u', 'v', 'w'};

            /* JADX INFO: renamed from: ﾇ */
            private static int f96633 = 0;

            /* JADX INFO: renamed from: ﾒ */
            private static char f96634 = 3;

            /* JADX INFO: renamed from: ﾇ */
            private static String m91119(int i3, byte b3, String str2) {
                String str3;
                Object charArray = str2;
                if (str2 != null) {
                    charArray = str2.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (C13185h.f98353) {
                    try {
                        char[] cArr2 = f96632;
                        char c3 = f96634;
                        char[] cArr3 = new char[i3];
                        if (i3 % 2 != 0) {
                            i3--;
                            cArr3[i3] = (char) (cArr[i3] - b3);
                        }
                        if (i3 > 1) {
                            C13185h.f98356 = 0;
                            while (true) {
                                int i4 = C13185h.f98356;
                                if (i4 >= i3) {
                                    break;
                                }
                                C13185h.f98355 = cArr[i4];
                                C13185h.f98358 = cArr[C13185h.f98356 + 1];
                                if (C13185h.f98355 == C13185h.f98358) {
                                    cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                                    cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                                } else {
                                    C13185h.f98359 = C13185h.f98355 / c3;
                                    C13185h.f98354 = C13185h.f98355 % c3;
                                    C13185h.f98357 = C13185h.f98358 / c3;
                                    C13185h.f98352 = C13185h.f98358 % c3;
                                    if (C13185h.f98354 == C13185h.f98352) {
                                        C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                        C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                        int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                        int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                        int i7 = C13185h.f98356;
                                        cArr3[i7] = cArr2[i5];
                                        cArr3[i7 + 1] = cArr2[i6];
                                    } else if (C13185h.f98359 == C13185h.f98357) {
                                        C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                        C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                        int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                        int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                        int i10 = C13185h.f98356;
                                        cArr3[i10] = cArr2[i8];
                                        cArr3[i10 + 1] = cArr2[i9];
                                    } else {
                                        int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                        int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                        int i13 = C13185h.f98356;
                                        cArr3[i13] = cArr2[i11];
                                        cArr3[i13 + 1] = cArr2[i12];
                                    }
                                }
                                C13185h.f98356 += 2;
                            }
                        }
                        str3 = new String(cArr3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13221ii
            /* JADX INFO: renamed from: ﾒ */
            public final JSONObject mo91120(String str2, JSONObject jSONObject) {
                if (str2.equals(m91119('8' - AndroidCharacter.getMirror('0'), (byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 63), "\u0001\u0002\u0000\u0005°°\u0003\u0005").intern())) {
                    f96633 = (f96631 + 77) % 128;
                    return C13016at.this.m91111();
                }
                f96631 = (f96633 + 125) % 128;
                return null;
            }
        });
        this.f96580 = str;
        this.f96577 = c13017au;
        this.f96576 = iSAdQualityInitListener;
    }

    /* JADX INFO: renamed from: ﭴ */
    private synchronized boolean m91048() {
        int i3 = f96566 + 95;
        f96565 = i3 % 128;
        if (i3 % 2 != 0) {
            AbstractC13011ao.m90959().mo90961();
            throw null;
        }
        return AbstractC13011ao.m90959().mo90961();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001d A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:3:0x0001, B:5:0x000e, B:15:0x001d, B:17:0x0025, B:20:0x005d, B:10:0x0016, B:13:0x0019, B:6:0x0010), top: B:27:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0025 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #1 {all -> 0x0017, blocks: (B:3:0x0001, B:5:0x000e, B:15:0x001d, B:17:0x0025, B:20:0x005d, B:10:0x0016, B:13:0x0019, B:6:0x0010), top: B:27:0x0001, inners: #0 }] */
    /* JADX INFO: renamed from: ﭸ */
    private synchronized void m91049() {
        try {
            int i3 = f96565 + 89;
            f96566 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 0 / 0;
                if (this.f96574) {
                    if (!this.f96577.m91133()) {
                        m91114().adQualitySdkInitFailed(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, m91096((char) (56395 - ((Process.getThreadPriority(0) + 20) >> 6)), View.MeasureSpec.getSize(0) + 53, 123 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
                        f96566 = (f96565 + 87) % 128;
                        return;
                    }
                }
            } else if (this.f96574) {
                if (!this.f96577.m91133()) {
                    m91114().adQualitySdkInitFailed(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, m91096((char) (56395 - ((Process.getThreadPriority(0) + 20) >> 6)), View.MeasureSpec.getSize(0) + 53, 123 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
                    f96566 = (f96565 + 87) % 128;
                    return;
                }
            }
            m91114().adQualitySdkInitSuccess();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﮉ */
    private List<C13062cl> m91050() {
        ArrayList arrayList = new ArrayList(m91059());
        int i3 = f96565 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
        f96566 = i3 % 128;
        if (i3 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ */
    static /* synthetic */ List m91051(C13016at c13016at) {
        f96566 = (f96565 + 47) % 128;
        List<InterfaceC13162gd> listM91057 = c13016at.m91057();
        f96565 = (f96566 + 113) % 128;
        return listM91057;
    }

    /* JADX INFO: renamed from: ﮌ */
    private synchronized boolean m91052() {
        f96565 = (f96566 + 25) % 128;
        if (AbstractC13011ao.m90959().mo90963()) {
            f96566 = (f96565 + 89) % 128;
            if (m91048()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﮐ */
    private static long m91053() {
        f96565 = (f96566 + 105) % 128;
        if (!AbstractC13011ao.m90959().mo90985()) {
            return 0L;
        }
        f96566 = (f96565 + 37) % 128;
        return 2000L;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ Map m91054(C13016at c13016at) {
        int i3 = f96566 + 81;
        f96565 = i3 % 128;
        int i4 = i3 % 2;
        Map<String, JSONObject> mapM91062 = c13016at.m91062();
        if (i4 != 0) {
            int i5 = 93 / 0;
        }
        return mapM91062;
    }

    /* JADX INFO: renamed from: ﱟ */
    private synchronized Map<String, String> m91055() {
        Map<String, String> map;
        int i3 = (f96565 + 73) % 128;
        f96566 = i3;
        map = this.f96584;
        f96565 = (i3 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﱟ */
    static /* synthetic */ boolean m91056(C13016at c13016at) {
        int i3 = f96566;
        int i4 = i3 + 45;
        f96565 = i4 % 128;
        boolean z2 = i4 % 2 == 0;
        c13016at.f96574 = z2;
        f96565 = (i3 + 85) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﱡ */
    private synchronized List<InterfaceC13162gd> m91057() {
        List<InterfaceC13162gd> list;
        try {
            int i3 = f96566 + 63;
            f96565 = i3 % 128;
            if (i3 % 2 != 0) {
                list = this.f96585;
                int i4 = 82 / 0;
            } else {
                list = this.f96585;
            }
        } catch (Throwable th) {
            throw th;
        }
        return list;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ void m91058(C13016at c13016at) {
        f96566 = (f96565 + 9) % 128;
        c13016at.m91049();
        f96565 = (f96566 + 95) % 128;
    }

    /* JADX INFO: renamed from: ﺙ */
    private synchronized List<C13062cl> m91059() {
        List<C13062cl> list;
        int i3 = f96566;
        list = this.f96583;
        int i4 = i3 + 45;
        f96565 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        return list;
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ void m91060(C13016at c13016at) {
        f96565 = (f96566 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        c13016at.m91067();
        f96566 = (f96565 + 93) % 128;
    }

    /* JADX INFO: renamed from: ﻏ */
    static /* synthetic */ String m91061(C13016at c13016at) {
        int i3 = f96566 + 81;
        f96565 = i3 % 128;
        int i4 = i3 % 2;
        String str = c13016at.f96580;
        if (i4 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    private synchronized Map<String, JSONObject> m91062() {
        Map<String, JSONObject> map;
        int i3 = (f96565 + 93) % 128;
        f96566 = i3;
        map = this.f96582;
        int i4 = i3 + 81;
        f96565 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ C13017au m91063(C13016at c13016at) {
        int i3 = f96566 + BuildConfig.API_LEVEL;
        f96565 = i3 % 128;
        int i4 = i3 % 2;
        C13017au c13017au = c13016at.f96577;
        if (i4 != 0) {
            int i5 = 25 / 0;
        }
        return c13017au;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ C13062cl m91064(C13016at c13016at, Context context, String str, AbstractC13025bb abstractC13025bb) {
        f96566 = (f96565 + 89) % 128;
        C13062cl c13062clM91079 = c13016at.m91079(context, str, abstractC13025bb);
        int i3 = f96566 + 73;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13062clM91079;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91065(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f96571;
                int i4 = f96569;
                if (f96570) {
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
                if (f96567) {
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

    /* JADX INFO: renamed from: ﻐ */
    private static JSONObject m91066(C13062cl c13062cl) {
        f96565 = (f96566 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        JSONObject jSONObjectM91081 = m91081(c13062cl.m92137());
        try {
            jSONObjectM91081.put(C13223ik.f98592, c13062cl.m92139());
            f96566 = (f96565 + 9) % 128;
        } catch (JSONException e3) {
            C13270l.m93303(m91096((char) (43612 - KeyEvent.getDeadChar(0, 0)), '@' - AndroidCharacter.getMirror('0'), 12 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m91096((char) TextUtils.getCapsMode("", 0, 0), View.MeasureSpec.getMode(0) + 37, (KeyEvent.getMaxKeyCode() >> 16) + 60).intern(), e3);
        }
        return jSONObjectM91081;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m91067() {
        ArrayList<C13062cl> arrayList = new ArrayList();
        Iterator<C13062cl> it = m91050().iterator();
        while (!(!it.hasNext())) {
            C13062cl next = it.next();
            if (m91108(next.m92143())) {
                f96565 = (f96566 + 55) % 128;
                arrayList.add(next);
            }
            f96566 = (f96565 + 37) % 128;
        }
        for (final C13062cl c13062cl : arrayList) {
            String strIntern = m91096((char) (43612 - View.combineMeasuredStates(0, 0)), 16 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 13 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m91096((char) (63635 - TextUtils.indexOf("", "")), MotionEvent.axisFromString("") + 11, 104 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
            sb.append(c13062cl.m92141());
            sb.append(m91096((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Process.getGidForName("") + 11, 113 - MotionEvent.axisFromString("")).intern());
            C13270l.m93297(strIntern, sb.toString());
            String strM92143 = c13062cl.m92143();
            m91078(strM92143, m91062().get(strM92143));
            C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.7
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    c13062cl.m92144();
                }
            });
            m91059().remove(c13062cl);
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m91068(final Context context, final String str, final String str2, final InterfaceC13162gd interfaceC13162gd, final AbstractRunnableC13227io abstractRunnableC13227io) {
        C13238iz.b bVarMo92609 = interfaceC13162gd.mo92609();
        final AbstractC13025bb abstractC13025bbMo92612 = interfaceC13162gd.mo92612();
        m91070(str2, abstractC13025bbMo92612);
        C13278t.m93389(this.f96577.new AnonymousClass4(str2, C13020ax.e.f96773));
        final String strM92978 = this.f96573.m92978(bVarMo92609, new InterfaceC13226in() { // from class: com.ironsource.adqualitysdk.sdk.i.at.3
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13226in
            /* JADX INFO: renamed from: ﻛ */
            public final void mo91033(String str3) {
                C13016at.m91104(C13016at.this, context, str, str2, interfaceC13162gd, C13016at.m91064(C13016at.this, context, str3, abstractC13025bbMo92612), false, abstractC13025bbMo92612, abstractRunnableC13227io);
            }
        });
        C13278t.m93390(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13016at.m91104(C13016at.this, context, str, str2, interfaceC13162gd, C13016at.m91064(C13016at.this, context, strM92978, abstractC13025bbMo92612), true, abstractC13025bbMo92612, abstractRunnableC13227io);
            }
        }, m91053());
        f96566 = (f96565 + 75) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91069(C13016at c13016at, Context context, String str, String str2, List list, AbstractRunnableC13227io abstractRunnableC13227io) {
        f96566 = (f96565 + 45) % 128;
        c13016at.m91102(context, str, str2, list, abstractRunnableC13227io);
        f96566 = (f96565 + 27) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m91070(String str, AbstractC13025bb abstractC13025bb) {
        f96565 = (f96566 + 99) % 128;
        if (abstractC13025bb != null) {
            m91062().put(str, m91081(abstractC13025bb.m91211()));
            f96565 = (f96566 + 77) % 128;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ boolean m91071(C13016at c13016at, String str) {
        int i3 = f96566 + 97;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13016at.m91108(str);
        }
        c13016at.m91108(str);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ C13094dq m91072(C13016at c13016at, C13094dq c13094dq) {
        int i3 = f96566 + 107;
        int i4 = i3 % 128;
        f96565 = i4;
        int i5 = i3 % 2;
        c13016at.f96581 = c13094dq;
        if (i5 != 0) {
            int i6 = 41 / 0;
        }
        int i7 = i4 + 19;
        f96566 = i7 % 128;
        if (i7 % 2 != 0) {
            return c13094dq;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ List m91073(C13016at c13016at) {
        int i3 = f96566 + 7;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13016at.m91059();
        }
        c13016at.m91059();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ List m91074(C13016at c13016at, List list) {
        int i3 = f96565;
        f96566 = (i3 + 121) % 128;
        c13016at.f96583 = list;
        int i4 = i3 + 89;
        f96566 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return list;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m91075(final Context context, final List<InterfaceC13162gd> list, final List<String> list2, final AbstractRunnableC13227io abstractRunnableC13227io) {
        int i3 = f96566 + 19;
        f96565 = i3 % 128;
        if (i3 % 2 != 0) {
            list.isEmpty();
            throw null;
        }
        if (list.isEmpty()) {
            return;
        }
        InterfaceC13162gd interfaceC13162gdRemove = list.remove(0);
        String strRemove = list2.remove(0);
        if (list.isEmpty()) {
            int i4 = f96566 + 125;
            f96565 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } else {
            abstractRunnableC13227io = new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.15
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    C13278t.m93390(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.15.5
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                            C13016at.m91077(C13016at.this, context, list, list2, abstractRunnableC13227io);
                        }
                    }, AbstractC13011ao.m90959().mo90960());
                }
            };
        }
        m91083(context, interfaceC13162gdRemove, strRemove, abstractRunnableC13227io);
        int i5 = f96565 + 87;
        f96566 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91076(C13016at c13016at, Context context, String str, String str2, InterfaceC13162gd interfaceC13162gd, AbstractRunnableC13227io abstractRunnableC13227io) {
        int i3 = f96565 + 3;
        f96566 = i3 % 128;
        int i4 = i3 % 2;
        c13016at.m91068(context, str, str2, interfaceC13162gd, abstractRunnableC13227io);
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91077(C13016at c13016at, Context context, List list, List list2, AbstractRunnableC13227io abstractRunnableC13227io) {
        f96566 = (f96565 + BuildConfig.API_LEVEL) % 128;
        c13016at.m91075(context, list, list2, abstractRunnableC13227io);
        f96565 = (f96566 + 61) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m91078(String str, JSONObject jSONObject) {
        C13278t.m93389(this.f96577.new AnonymousClass4(str, C13020ax.e.f96769));
        if (jSONObject != null) {
            f96566 = (f96565 + 69) % 128;
            try {
                jSONObject.put(m91096((char) (TextUtils.getTrimmedLength("") + 43176), KeyEvent.keyCodeFromString("") + 3, 57 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), true);
                f96565 = (f96566 + 5) % 128;
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private C13062cl m91079(Context context, String str, AbstractC13025bb abstractC13025bb) {
        f96565 = (f96566 + 63) % 128;
        if (str == null) {
            return null;
        }
        C13062cl c13062cl = new C13062cl(context, new C13087dj(str, this.f96581), this.f96575, this.f96579, abstractC13025bb);
        int i3 = f96566 + 51;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13062cl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ List m91080(C13016at c13016at) {
        int i3 = f96566 + 119;
        f96565 = i3 % 128;
        int i4 = i3 % 2;
        List<C13062cl> listM91050 = c13016at.m91050();
        if (i4 != 0) {
            int i5 = 98 / 0;
        }
        int i6 = f96565 + 83;
        f96566 = i6 % 128;
        if (i6 % 2 != 0) {
            return listM91050;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static JSONObject m91081(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C13223ik.f98589, str);
            f96565 = (f96566 + 19) % 128;
        } catch (JSONException e3) {
            C13270l.m93303(m91096((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 43611), 16 - TextUtils.getCapsMode("", 0, 0), ExpandableListView.getPackedPositionGroup(0L) + 12).intern(), m91096((char) TextUtils.indexOf("", "", 0, 0), 38 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), View.getDefaultSize(0, 0) + 60).intern(), e3);
        }
        int i3 = f96565 + 3;
        f96566 = i3 % 128;
        if (i3 % 2 != 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91082(final Context context) {
        C13278t.m93390(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.13
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.13.4
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        if (C13016at.m91093(C13016at.this)) {
                            C13016at.m91056(C13016at.this);
                        } else {
                            C13016at.m91058(C13016at.this);
                        }
                    }
                });
            }
        }, AbstractC13011ao.m90959().mo90968());
        final Map<String, List<InterfaceC13162gd>> mapM91198 = C13024ba.m91198();
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.18
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13016at.m91098(C13016at.this, AbstractC13011ao.m90959().mo90982());
                C13016at.m91092(C13016at.this, context, mapM91198, new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.18.4
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        if (C13016at.m91093(C13016at.this)) {
                            C13016at.m91058(C13016at.this);
                        }
                    }
                });
                AbstractC13011ao.m90959().mo90980(new InterfaceC13014ar() { // from class: com.ironsource.adqualitysdk.sdk.i.at.18.5

                    /* JADX INFO: renamed from: ﱟ */
                    private static short[] f96623 = null;

                    /* JADX INFO: renamed from: ﱡ */
                    private static int f96624 = 1;

                    /* JADX INFO: renamed from: ﻏ */
                    private static int f96625 = 0;

                    /* JADX INFO: renamed from: ﻐ */
                    private static int f96626 = -694916673;

                    /* JADX INFO: renamed from: ｋ */
                    private static int f96627 = 1376236128;

                    /* JADX INFO: renamed from: ﾇ */
                    private static int f96628 = 35;

                    /* JADX INFO: renamed from: ﾒ */
                    private static byte[] f96629 = {-124, -11, -115, 2, -124, -101, -38, -110, -6, -96, -11, -2, -113, -10, -93, 55, 57, -15, 71, -10, -19, 56, -11, 68, 121, -76, -11, -31, 71, -13, 65, -16, -21, 65, -15, 59, Ascii.DEL, -81, -17, 59, -13, 66, 55, -26, 66, Ascii.ESC, 0, 0};

                    /* JADX INFO: renamed from: ﾇ */
                    private static String m91118(int i3, int i4, int i5, short s2, byte b3) {
                        String string;
                        synchronized (C13271m.f99031) {
                            try {
                                StringBuilder sb = new StringBuilder();
                                int i6 = f96628;
                                int i7 = i5 + i6;
                                int i8 = i7 == -1 ? 1 : 0;
                                if (i8 != 0) {
                                    byte[] bArr = f96629;
                                    i7 = bArr != null ? (byte) (bArr[f96626 + i4] + i6) : (short) (f96623[f96626 + i4] + i6);
                                }
                                if (i7 > 0) {
                                    C13271m.f99036 = ((i4 + i7) - 2) + f96626 + i8;
                                    C13271m.f99032 = b3;
                                    char c3 = (char) (i3 + f96627);
                                    C13271m.f99033 = c3;
                                    sb.append(c3);
                                    C13271m.f99035 = C13271m.f99033;
                                    C13271m.f99034 = 1;
                                    while (C13271m.f99034 < i7) {
                                        byte[] bArr2 = f96629;
                                        if (bArr2 != null) {
                                            int i9 = C13271m.f99036;
                                            C13271m.f99036 = i9 - 1;
                                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                                        } else {
                                            short[] sArr = f96623;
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

                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13014ar
                    /* JADX INFO: renamed from: ﻛ */
                    public final void mo90864() {
                        f96625 = (f96624 + 125) % 128;
                        C13016at.m91098(C13016at.this, AbstractC13011ao.m90959().mo90982());
                        C13270l.m93295(m91118((ViewConfiguration.getMaximumFlingVelocity() >> 16) - 1376236061, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 694916673, (-19) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (short) (Color.blue(0) - 67), (byte) (76 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24))).intern(), m91118((-1376236060) - View.MeasureSpec.getSize(0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 694916687, (-3) - KeyEvent.keyCodeFromString(""), (short) ((-23) - Color.red(0)), (byte) (Color.red(0) + 33)).intern());
                        C13016at.m91060(C13016at.this);
                        f96624 = (f96625 + 121) % 128;
                    }
                });
            }
        });
        f96565 = (f96566 + 39) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91083(final Context context, final InterfaceC13162gd interfaceC13162gd, final String str, final AbstractRunnableC13227io abstractRunnableC13227io) {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.12
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                final String lowerCase = str.toLowerCase();
                C13016at.m91063(C13016at.this).m91132(lowerCase);
                C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.12.2

                    /* JADX INFO: renamed from: ﺙ */
                    private static int f96604 = 1;

                    /* JADX INFO: renamed from: ﻛ */
                    private static char[] f96605 = {2395, 25198, 57156, 18493, 42265, 7686, 35834, 58584, 20898, 51892, 10115, 37733, 3157, 31034, 53795, 20253, 'I', 27511, 54875, 16703, 44045, 5916, 33530, 60870, 22706, 50056, 11924, 39540, 1292, 28710, 56113, 17945, 45566, 7372, 34721, 62127, 23963, 51583, 13318, 37294, 64128, 18347, 53455, 15869, 34486, 4894, 31798, 51526, 21099, 48997, 2961, 38057, 57801, 19093, 55295, 8212, 36140, 5703, 25429, 52348, 22674, 42402, 3750, 39827};

                    /* JADX INFO: renamed from: ｋ */
                    private static long f96606 = 6148028587115440921L;

                    /* JADX INFO: renamed from: ﾒ */
                    private static int f96607;

                    /* JADX INFO: renamed from: ｋ */
                    private static String m91117(char c3, int i3, int i4) {
                        String str2;
                        synchronized (C13077d.f97765) {
                            try {
                                char[] cArr = new char[i3];
                                C13077d.f97764 = 0;
                                while (true) {
                                    int i5 = C13077d.f97764;
                                    if (i5 < i3) {
                                        cArr[i5] = (char) ((((long) f96605[i4 + i5]) ^ (((long) i5) * f96606)) ^ ((long) c3));
                                        C13077d.f97764 = i5 + 1;
                                    } else {
                                        str2 = new String(cArr);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str2;
                    }

                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        String strIntern = m91117((char) (TextUtils.indexOf("", "", 0) + 2328), 16 - (ViewConfiguration.getFadingEdgeLength() >> 16), ViewConfiguration.getFadingEdgeLength() >> 16).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m91117((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 23, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 15).intern());
                        sb.append(lowerCase);
                        C13270l.m93295(strIntern, sb.toString());
                        try {
                            AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                            C13016at.m91076(C13016at.this, context, str, lowerCase, interfaceC13162gd, abstractRunnableC13227io);
                            int i3 = f96607 + 57;
                            f96604 = i3 % 128;
                            if (i3 % 2 == 0) {
                                throw null;
                            }
                        } catch (Throwable th) {
                            C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass3(lowerCase, C13020ax.a.f96761));
                            C13016at.m91097(C13016at.this).put(str, C13262jw.m93185(th).toString());
                            String strIntern2 = m91117((char) (2327 - TextUtils.lastIndexOf("", '0', 0, 0)), 16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (Process.getThreadPriority(0) + 20) >> 6).intern();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m91117((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 37356), (-16777191) - Color.rgb(0, 0, 0), 40 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
                            sb2.append(lowerCase);
                            C13262jw.m93195(strIntern2, sb2.toString(), th, true, true, true);
                        }
                    }
                });
            }
        });
        int i3 = f96566 + 117;
        f96565 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91084(Context context, AbstractRunnableC13227io abstractRunnableC13227io) {
        m91075(context, new ArrayList(C13024ba.m91193()), new ArrayList(C13024ba.m91199()), abstractRunnableC13227io);
        f96565 = (f96566 + 95) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91085(final Context context, final String str, final String str2, final List<InterfaceC13162gd> list, final AbstractRunnableC13227io abstractRunnableC13227io) {
        C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.5

            /* JADX INFO: renamed from: ﮉ */
            private static int f96661 = 1;

            /* JADX INFO: renamed from: ﮐ */
            private static char f96662 = 29143;

            /* JADX INFO: renamed from: ﱟ */
            private static long f96663;

            /* JADX INFO: renamed from: ﱡ */
            private static int f96664;

            /* JADX INFO: renamed from: ﻏ */
            private static int f96665;

            /* JADX INFO: renamed from: ﾒ */
            private static String m91125(String str3, String str4, String str5, char c3, int i3) {
                String str6;
                Object charArray = str5;
                if (str5 != null) {
                    charArray = str5.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str4;
                if (str4 != null) {
                    charArray2 = str4.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str3;
                if (str3 != null) {
                    charArray3 = str3.toCharArray();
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
                                cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96663) ^ ((long) f96664)) ^ ((long) f96662));
                                C13239j.f98779 = i8 + 1;
                            } else {
                                str6 = new String(cArr6);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str6;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                String strIntern = m91125("\u0000\u0000\u0000\u0000", "錫\ue6ae㉶荑䚛ꔔ⋀蛙ⶉ\u0a4f攃⚴砏\udcb0餏\ud8ab", "橛陁\udc63䦨", (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 43228), ViewConfiguration.getEdgeSlop() >> 16).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m91125("\u0000\u0000\u0000\u0000", "ل疙牱愽⓯軻뫅猒嬛ꀭ誋勯諈\uf342怄ᤰ콇縣ﭤ欻쀛廉銬", "ﴗ竧䌟迻", (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), View.combineMeasuredStates(0, 0) + 528148477).intern());
                sb.append(str2);
                C13270l.m93295(strIntern, sb.toString());
                try {
                    C13016at.m91069(C13016at.this, context, str, str2, list, abstractRunnableC13227io);
                } catch (Throwable th) {
                    if (C13016at.m91063(C13016at.this) != null) {
                        C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass3(str2, C13020ax.a.f96761));
                        f96665 = (f96661 + 57) % 128;
                    }
                    C13016at.m91097(C13016at.this).put(str, C13262jw.m93185(th).toString());
                    String strIntern2 = m91125("\u0000\u0000\u0000\u0000", "錫\ue6ae㉶荑䚛ꔔ⋀蛙ⶉ\u0a4f攃⚴砏\udcb0餏\ud8ab", "橛陁\udc63䦨", (char) (ExpandableListView.getPackedPositionGroup(0L) + 43228), ViewConfiguration.getWindowTouchSlop() >> 8).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m91125("\u0000\u0000\u0000\u0000", "䕲痂뱀ꗼ线뮁蝖\u0ae5㖳㬑\ue1b8꒼㾖딮蓏\ud87fᐝ촽糱⍃邮탳ꗋ๋覧", "\uf60fᭈ퉜闫", (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1545292022 - Color.green(0)).intern());
                    sb2.append(str2);
                    C13262jw.m93195(strIntern2, sb2.toString(), th, true, true, true);
                    int i3 = f96665 + 7;
                    f96661 = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 60 / 0;
                    }
                }
            }
        });
        f96565 = (f96566 + 75) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91086(Context context, Map<String, List<InterfaceC13162gd>> map, Runnable runnable) {
        while (map != null) {
            f96566 = (f96565 + 47) % 128;
            if (map.size() <= 0) {
                break;
            }
            int i3 = f96565 + 101;
            f96566 = i3 % 128;
            if (i3 % 2 == 0) {
                m91089(map.remove(map.keySet().iterator().next()));
                throw null;
            }
            String next = map.keySet().iterator().next();
            List<InterfaceC13162gd> listRemove = map.remove(next);
            String strM91089 = m91089(listRemove);
            if (strM91089 != null) {
                this.f96577.m91132(strM91089);
                C13278t.m93386(new AnonymousClass1(strM91089, context, next, listRemove, map, runnable));
                if (m91048()) {
                    return;
                }
            }
        }
        runnable.run();
        f96565 = (f96566 + 125) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91087(C13016at c13016at, C13062cl c13062cl, String str) {
        f96565 = (f96566 + 75) % 128;
        c13016at.m91106(c13062cl, str);
        f96565 = (f96566 + 39) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        if (com.json.adqualitysdk.sdk.p209i.C13267kb.m93248(r5, r4.m92136()) <= 0) goto L16;
     */
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m91088(C13062cl c13062cl, String str) {
        if (!m91096((char) (15781 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), Color.rgb(0, 0, 0) + 16777223, (ViewConfiguration.getTapTimeout() >> 16) + 97).intern().equals(str)) {
            if (!TextUtils.isEmpty(str)) {
                int i3 = f96565 + BuildConfig.API_LEVEL;
                f96566 = i3 % 128;
                if (i3 % 2 == 0) {
                    C13267kb.m93248(str, c13062cl.m92138());
                    throw null;
                }
                if (C13267kb.m93248(str, c13062cl.m92138()) >= 0) {
                }
            }
            return false;
        }
        f96566 = (f96565 + 61) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91089(List<InterfaceC13162gd> list) {
        if (list != null) {
            int i3 = f96565 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
            f96566 = i3 % 128;
            if (i3 % 2 == 0) {
                list.isEmpty();
                throw null;
            }
            if (!list.isEmpty() && list.get(0) != null) {
                f96565 = (f96566 + 15) % 128;
                String strMo92611 = list.get(0).mo92611();
                f96565 = (f96566 + 73) % 128;
                return strMo92611;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m91090(final Context context, final String str, final String str2, final InterfaceC13162gd interfaceC13162gd, final C13062cl c13062cl, final boolean z2, final AbstractC13025bb abstractC13025bb, final AbstractRunnableC13227io abstractRunnableC13227io) {
        C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.9

            /* JADX INFO: renamed from: ﭖ */
            private static int f96685 = 0;

            /* JADX INFO: renamed from: ﭴ */
            private static int f96686 = 1;

            /* JADX INFO: renamed from: ﺙ */
            private static char[] f96688 = {'C', 23345, 46802, 4724, 27933, 51381, 9280, 32765, 55938, 13827, 37325, 60772, 18441, 41889, 65345, 23280, 12687, 27382, 34579, 9128, 23767, 63857, 5534, 20029, 60236, 2017, 40964, 56491, 31118, 2236, 21424, 48709, 6891, 25995, 49214, 11469, 30510, 53775, 16061, 39262, 58872, 16529, 43833, 63436, 21105, 48398, 6530, 58503, 49042, 21106, 63190, 35263, 11292, 49407, 39700, '(', 23352, 46809, 4718, 27931, 51390, 9297, 32758, 56025};

            /* JADX INFO: renamed from: ﭸ */
            private static long f96687 = 8167390405465824094L;

            /* JADX INFO: renamed from: ｋ */
            private static String m91126(char c3, int i3, int i4) {
                String str3;
                synchronized (C13077d.f97765) {
                    try {
                        char[] cArr = new char[i3];
                        C13077d.f97764 = 0;
                        while (true) {
                            int i5 = C13077d.f97764;
                            if (i5 < i3) {
                                cArr[i5] = (char) ((((long) f96688[i4 + i5]) ^ (((long) i5) * f96687)) ^ ((long) c3));
                                C13077d.f97764 = i5 + 1;
                            } else {
                                str3 = new String(cArr);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x015a, code lost:
            
                if (com.json.adqualitysdk.sdk.p209i.C13016at.m91071(r12.f96696, r2.m92143()) == false) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x0172, code lost:
            
                if (com.json.adqualitysdk.sdk.p209i.C13016at.m91071(r12.f96696, r2.m92143()) == false) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x0174, code lost:
            
                com.json.adqualitysdk.sdk.p209i.C13016at.m91051(r12.f96696).add(r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x017f, code lost:
            
                return;
             */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo90808() {
                AbstractRunnableC13227io abstractRunnableC13227io2;
                AbstractRunnableC13227io abstractRunnableC13227io3;
                int i3 = f96686 + 117;
                f96685 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                if (c13062cl != null && !C13016at.m91051(C13016at.this).contains(interfaceC13162gd)) {
                    C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.au.5

                        /* JADX INFO: renamed from: ﻛ */
                        private /* synthetic */ String f96710;

                        /* JADX INFO: renamed from: ｋ */
                        private /* synthetic */ boolean f96711;

                        /* JADX INFO: renamed from: ﾇ */
                        private /* synthetic */ C13062cl f96712;

                        AnonymousClass5() {
                            str = str;
                            c13062cl = c13062cl;
                            z = z;
                        }

                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            C13020ax c13020axM91130 = C13017au.m91130(C13017au.this, str);
                            if (c13020axM91130 != null) {
                                c13020axM91130.m91158(c13062cl);
                            }
                        }
                    });
                    if (!c13062cl.m92131() && (abstractRunnableC13227io3 = abstractRunnableC13227io) != null) {
                        C13278t.m93381(abstractRunnableC13227io3);
                    }
                    if (C13016at.m91107(c13062cl)) {
                        String strIntern = m91126((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 16 - (KeyEvent.getMaxKeyCode() >> 16), ViewConfiguration.getTapTimeout() >> 16).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m91126((char) ((ViewConfiguration.getTapTimeout() >> 16) + 12742), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 12, 16 - TextUtils.getCapsMode("", 0, 0)).intern());
                        sb.append(str);
                        sb.append(m91126((char) (2204 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), TextUtils.lastIndexOf("", '0', 0) + 19, 29 - Color.green(0)).intern());
                        sb.append((z2 ? m91126((char) (58543 - TextUtils.indexOf("", "")), 8 - Drawable.resolveOpacity(0, 0), TextUtils.indexOf("", "") + 47) : m91126((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 9, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 54)).intern());
                        C13066cp.m92183(strIntern, sb.toString());
                        abstractC13025bb.m91216();
                        if (c13062cl.m92131() && (abstractRunnableC13227io2 = abstractRunnableC13227io) != null) {
                            int i4 = f96685 + 113;
                            f96686 = i4 % 128;
                            if (i4 % 2 == 0) {
                                C13278t.m93381(abstractRunnableC13227io2);
                                throw null;
                            }
                            C13278t.m93381(abstractRunnableC13227io2);
                        }
                        if (!C13276r.m93362().m93372()) {
                            int i5 = f96685 + 11;
                            f96686 = i5 % 128;
                            if (i5 % 2 == 0) {
                                C13016at.m91087(C13016at.this, c13062cl, str);
                                int i6 = 36 / 0;
                            } else {
                                C13016at.m91087(C13016at.this, c13062cl, str);
                            }
                        }
                    } else {
                        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.9.5

                            /* JADX INFO: renamed from: ﻐ */
                            private static int f96698 = 1;

                            /* JADX INFO: renamed from: ｋ */
                            private static int f96699 = 0;

                            /* JADX INFO: renamed from: ﾇ */
                            private static int f96700 = 84;

                            /* JADX INFO: renamed from: ﻐ */
                            private static String m91127(boolean z3, String str3, int i7, int i8, int i9) {
                                String str4;
                                Object charArray = str3;
                                if (str3 != null) {
                                    charArray = str3.toCharArray();
                                }
                                char[] cArr = (char[]) charArray;
                                synchronized (C12995a.f96254) {
                                    try {
                                        char[] cArr2 = new char[i8];
                                        C12995a.f96253 = 0;
                                        while (true) {
                                            int i10 = C12995a.f96253;
                                            if (i10 >= i8) {
                                                break;
                                            }
                                            C12995a.f96251 = cArr[i10];
                                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i7);
                                            int i11 = C12995a.f96253;
                                            cArr2[i11] = (char) (cArr2[i11] - f96700);
                                            C12995a.f96253 = i11 + 1;
                                        }
                                        if (i9 > 0) {
                                            C12995a.f96252 = i9;
                                            char[] cArr3 = new char[i8];
                                            System.arraycopy(cArr2, 0, cArr3, 0, i8);
                                            int i12 = C12995a.f96252;
                                            System.arraycopy(cArr3, 0, cArr2, i8 - i12, i12);
                                            int i13 = C12995a.f96252;
                                            System.arraycopy(cArr3, i13, cArr2, 0, i8 - i13);
                                        }
                                        if (z3) {
                                            char[] cArr4 = new char[i8];
                                            C12995a.f96253 = 0;
                                            while (true) {
                                                int i14 = C12995a.f96253;
                                                if (i14 >= i8) {
                                                    break;
                                                }
                                                cArr4[i14] = cArr2[(i8 - i14) - 1];
                                                C12995a.f96253 = i14 + 1;
                                            }
                                            cArr2 = cArr4;
                                        }
                                        str4 = new String(cArr2);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                return str4;
                            }

                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                f96699 = (f96698 + 7) % 128;
                                if (!C13016at.m91097(C13016at.this).containsKey(c13062cl.m92143())) {
                                    C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass3(c13062cl.m92143(), C13020ax.a.f96762));
                                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                                    JSONObject jSONObjectM91099 = C13016at.m91099(C13016at.this, c13062cl);
                                    try {
                                        jSONObjectM91099.put(m91127(true, "\u0005\b\ufff3", 194 - View.resolveSize(0, 0), View.getDefaultSize(0, 0) + 3, 3 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), false);
                                    } catch (JSONException unused) {
                                    }
                                    C13016at.m91054(C13016at.this).put(c13062cl.m92143(), jSONObjectM91099);
                                    String strM91131 = C13016at.m91063(C13016at.this).m91131(c13062cl.m92143());
                                    C13016at.m91097(C13016at.this).put(c13062cl.m92143(), strM91131);
                                    ISAdQualityInitListener iSAdQualityInitListenerM91114 = C13016at.this.m91114();
                                    ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_SDK_REQUIRES_NEWER_AD_QUALITY_SDK;
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(c13062cl.m92141());
                                    sb2.append(m91127(true, "\t\u0018ￅￅ\u0013\u0014\u000e\u0018\u0017\n\u001bￅ\u0010", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 175, 13 - TextUtils.getOffsetBefore("", 0), 3 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern());
                                    sb2.append(c13062cl.m92137());
                                    sb2.append(m91127(false, "\u0012\u0016\n\u0013\u0006\u0014\uffc1\ufff4\u0010\u0010\u000e\r\u0002\uffc1\u0014\u0005\f\uffc1\u0017\u0006\u0013\u0014\n\u0010\u000f\uffc1\uffc1\u0013\u0006", 179 - TextUtils.indexOf("", ""), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 29, ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.ESC).intern());
                                    sb2.append(c13062cl.m92135());
                                    sb2.append(m91127(true, "\u0016\t\u001b\t\u0012ￄ\u0016\u0013ￄ", 175 - ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getWindowTouchSlop() >> 8) + 9, TextUtils.getTrimmedLength("") + 9).intern());
                                    iSAdQualityInitListenerM91114.adQualitySdkInitFailed(iSAdQualityInitError, sb2.toString());
                                    C13262jw.m93195(m91127(true, "\u0001\ufffb\b\ufffb\uffe7\f\t\u000e�\uffff\b\b\t\uffdd\f\uffff", TextUtils.lastIndexOf("", '0') + 187, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 15, 14 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), strM91131, (Throwable) null, true, true, true);
                                }
                                int i7 = f96699 + 95;
                                f96698 = i7 % 128;
                                if (i7 % 2 == 0) {
                                    throw null;
                                }
                            }
                        });
                    }
                }
                f96685 = (f96686 + 41) % 128;
            }
        });
        f96565 = (f96566 + 11) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m91091(C13016at c13016at, Context context, String str, String str2, List list, AbstractRunnableC13227io abstractRunnableC13227io) {
        f96566 = (f96565 + 55) % 128;
        c13016at.m91085(context, str, str2, list, abstractRunnableC13227io);
        f96565 = (f96566 + 97) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m91092(C13016at c13016at, Context context, Map map, Runnable runnable) {
        f96566 = (f96565 + 85) % 128;
        c13016at.m91086(context, (Map<String, List<InterfaceC13162gd>>) map, runnable);
        f96566 = (f96565 + 85) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ boolean m91093(C13016at c13016at) {
        f96566 = (f96565 + 33) % 128;
        boolean zM91048 = c13016at.m91048();
        f96566 = (f96565 + 31) % 128;
        return zM91048;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static boolean m91094(C13062cl c13062cl) {
        int i3 = f96565 + 95;
        f96566 = i3 % 128;
        if (i3 % 2 == 0) {
            c13062cl.m92135();
            throw null;
        }
        String strM92135 = c13062cl.m92135();
        if (strM92135 != null && C13267kb.m93248(IronSourceAdQuality.getSDKVersion(), strM92135) < 0) {
            return false;
        }
        f96566 = (f96565 + 75) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ boolean m91095(C13062cl c13062cl, String str) {
        f96565 = (f96566 + 51) % 128;
        boolean zM91088 = m91088(c13062cl, str);
        int i3 = f96565 + 69;
        f96566 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 3 / 0;
        }
        return zM91088;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91096(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96572[i4 + i5]) ^ (((long) i5) * f96568)) ^ ((long) c3));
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
    static /* synthetic */ Map m91097(C13016at c13016at) {
        f96565 = (f96566 + 61) % 128;
        Map<String, String> mapM91055 = c13016at.m91055();
        int i3 = f96566 + 125;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            return mapM91055;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ Map m91098(C13016at c13016at, Map map) {
        int i3 = (f96566 + 63) % 128;
        f96565 = i3;
        c13016at.f96578 = map;
        f96566 = (i3 + 33) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ JSONObject m91099(C13016at c13016at, C13062cl c13062cl) {
        f96566 = (f96565 + 107) % 128;
        JSONObject jSONObjectM91066 = m91066(c13062cl);
        int i3 = f96565 + 1;
        f96566 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 75 / 0;
        }
        return jSONObjectM91066;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static JSONObject m91100(Map<String, JSONObject> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str : new HashSet(map.keySet())) {
            f96566 = (f96565 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
            jSONObject2.put(str.toLowerCase(), map.get(str));
            f96565 = (f96566 + 11) % 128;
        }
        jSONObject.put(m91065((String) null, (int[]) null, 127 - ((Process.getThreadPriority(0) + 20) >> 6), "\u0095\u0086\u0095\u0094").intern(), jSONObject2);
        int i3 = f96566 + 83;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m91101(Context context, AbstractRunnableC13227io abstractRunnableC13227io) {
        int i3 = f96566 + 55;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            m91083(context, C13024ba.m91194(), C13024ba.m91192(), abstractRunnableC13227io);
        } else {
            m91083(context, C13024ba.m91194(), C13024ba.m91192(), abstractRunnableC13227io);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m91102(Context context, String str, String str2, List<InterfaceC13162gd> list, AbstractRunnableC13227io abstractRunnableC13227io) {
        f96566 = (f96565 + 91) % 128;
        Iterator<InterfaceC13162gd> it = list.iterator();
        while (it.hasNext()) {
            m91068(context, str, str2, it.next(), abstractRunnableC13227io);
        }
        f96565 = (f96566 + 39) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91103(C13016at c13016at, Context context) {
        f96565 = (f96566 + 97) % 128;
        c13016at.m91082(context);
        f96566 = (f96565 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91104(C13016at c13016at, Context context, String str, String str2, InterfaceC13162gd interfaceC13162gd, C13062cl c13062cl, boolean z2, AbstractC13025bb abstractC13025bb, AbstractRunnableC13227io abstractRunnableC13227io) {
        int i3 = f96565 + 43;
        f96566 = i3 % 128;
        int i4 = i3 % 2;
        c13016at.m91090(context, str, str2, interfaceC13162gd, c13062cl, z2, abstractC13025bb, abstractRunnableC13227io);
        if (i4 == 0) {
            throw null;
        }
        int i5 = f96566 + 47;
        f96565 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91105(C13016at c13016at, String str, JSONObject jSONObject) {
        int i3 = f96565 + 19;
        f96566 = i3 % 128;
        int i4 = i3 % 2;
        c13016at.m91078(str, jSONObject);
        if (i4 == 0) {
            throw null;
        }
        int i5 = f96565 + 5;
        f96566 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m91106(final C13062cl c13062cl, final String str) {
        final String strM92143 = c13062cl.m92143();
        C13278t.m93389(this.f96577.new AnonymousClass4(strM92143, C13020ax.e.f96771));
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.4

            /* JADX INFO: renamed from: ﭴ */
            private static int f96643 = 1;

            /* JADX INFO: renamed from: ﭸ */
            private static int f96644 = 0;

            /* JADX INFO: renamed from: ﮉ */
            private static short[] f96645 = null;

            /* JADX INFO: renamed from: ﮌ */
            private static byte[] f96646 = {-84, -16, 3, -5, Ascii.f52490SO, -16, -23, 38, -2, 6, -20, 3, 10, -3, 2, -47, -61, 61, -33, 52, 61, -62, 99, -117, -51, -60, 100, -125, -50, -51, 60, 118, -116, -49, -55, 58, 49, -34, 58, 53, 116, -99, 34, -38, 103, -98, 51, -53, 33, -50, -57, 48, -49, 60, 115, -97, -9, Ascii.CAN, -97, Ascii.f52483FS, -30, -81, 98, -127, 52, -103, -91, -110, -100, 111, 110, -110, 109, -106, 111, 62, -63, 104, 108, 35, -87, 77, 0, -7, 9, -2, -14, Ascii.DLE, -87, 42, -8, Ascii.f52490SO, -52, -62, 40, -48, 58, -43, -36, 43, -44, 39, 104, -112, -42, -33, Ascii.DEL, -116, 60, 105, -105, -44, -38, 41, 40, -44, 43, -48, 41, 120, -121, 36, -57, 114, -121, 46, 42, 101, -122, 33, 98, -71, -7, 84, -84, 70, -87, -96, 87, -88, 91, Ascii.DC4, -18, -82, 82, -72, 70, -86, 92, -81, -94, 92, -84, 82, Ascii.f52488RS, -7, 84, -86, 87, 122};

            /* JADX INFO: renamed from: ﮐ */
            private static int f96647 = -1358038342;

            /* JADX INFO: renamed from: ﱟ */
            private static int f96648 = 0;

            /* JADX INFO: renamed from: ﱡ */
            private static int f96649 = 100;

            /* JADX INFO: renamed from: ﺙ */
            private static char f96650 = 18869;

            /* JADX INFO: renamed from: ﻏ */
            private static int f96651 = 772308654;

            /* JADX INFO: renamed from: ﻐ */
            private static long f96652;

            /* JADX INFO: renamed from: ﾇ */
            private static String m91121(String str2, String str3, String str4, char c3, int i3) {
                String str5;
                Object charArray = str4;
                if (str4 != null) {
                    charArray = str4.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str3;
                if (str3 != null) {
                    charArray2 = str3.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str2;
                if (str2 != null) {
                    charArray3 = str2.toCharArray();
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
                                cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96652) ^ ((long) f96648)) ^ ((long) f96650));
                                C13239j.f98779 = i8 + 1;
                            } else {
                                str5 = new String(cArr6);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str5;
            }

            /* JADX INFO: renamed from: ﾒ */
            private static String m91122(int i3, int i4, int i5, short s2, byte b3) {
                String string;
                synchronized (C13271m.f99031) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int i6 = f96649;
                        int i7 = i5 + i6;
                        int i8 = i7 == -1 ? 1 : 0;
                        if (i8 != 0) {
                            byte[] bArr = f96646;
                            i7 = bArr != null ? (byte) (bArr[f96647 + i4] + i6) : (short) (f96645[f96647 + i4] + i6);
                        }
                        if (i7 > 0) {
                            C13271m.f99036 = ((i4 + i7) - 2) + f96647 + i8;
                            C13271m.f99032 = b3;
                            char c3 = (char) (i3 + f96651);
                            C13271m.f99033 = c3;
                            sb.append(c3);
                            C13271m.f99035 = C13271m.f99033;
                            C13271m.f99034 = 1;
                            while (C13271m.f99034 < i7) {
                                byte[] bArr2 = f96646;
                                if (bArr2 != null) {
                                    int i9 = C13271m.f99036;
                                    C13271m.f99036 = i9 - 1;
                                    C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                                } else {
                                    short[] sArr = f96645;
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

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() throws Exception {
                f96644 = (f96643 + 89) % 128;
                JSONObject jSONObjectM91099 = C13016at.m91099(C13016at.this, c13062cl);
                jSONObjectM91099.put(m91121("\u0000\u0000\u0000\u0000", "襃伪", "쫐ᅔ䴗솜", (char) (40012 - MotionEvent.axisFromString("")), ViewConfiguration.getLongPressTimeout() >> 16).intern(), true);
                C13016at.m91054(C13016at.this).put(c13062cl.m92143(), jSONObjectM91099);
                String strM92137 = c13062cl.m92137();
                if (m91121("\u0000\u0000\u0000\u0000", "袨俣튽즰躈龩簿玫", "ń욌\ued5b픁", (char) (Process.getGidForName("") + 1), ViewConfiguration.getWindowTouchSlop() >> 8).intern().equals(strM92137)) {
                    String strIntern = m91122(TextUtils.indexOf((CharSequence) "", '0') - 772308586, 1358038341 - TextUtils.lastIndexOf("", '0'), (-101) - KeyEvent.normalizeMetaState(0), (short) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) ((-3) - View.MeasureSpec.makeMeasureSpec(0, 0))).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(c13062cl.m92141());
                    sb.append(m91121("\u0000\u0000\u0000\u0000", "ꓐ글ᗬﭢ웬\ue822ⴀ딋䄊臌☌㟁ث릯죻ઈ艖査㫴ꨥ節\ueb94", "鸝➍웗᭏", (char) (ViewConfiguration.getTapTimeout() >> 16), KeyEvent.keyCodeFromString("")).intern());
                    C13270l.m93295(strIntern, sb.toString());
                    C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass4(strM92143, C13020ax.e.f96769));
                } else if (C13016at.m91071(C13016at.this, strM92143)) {
                    String strIntern2 = m91122(((byte) KeyEvent.getModifierMetaStateMask()) - 772308586, (ViewConfiguration.getLongPressTimeout() >> 16) + 1358038342, (ViewConfiguration.getScrollBarSize() >> 8) - 101, (short) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (byte) ((-3) - (ViewConfiguration.getScrollBarSize() >> 8))).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(c13062cl.m92141());
                    sb2.append(m91122((-772308622) - TextUtils.getTrimmedLength(""), 1358038359 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (-100) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (short) (ViewConfiguration.getLongPressTimeout() >> 16), (byte) (48 - (KeyEvent.getMaxKeyCode() >> 16))).intern());
                    C13270l.m93295(strIntern2, sb2.toString());
                    C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass4(strM92143, C13020ax.e.f96769));
                    jSONObjectM91099.put(m91122(((Process.getThreadPriority(0) + 20) >> 6) - 772308554, (ViewConfiguration.getWindowTouchSlop() >> 8) + 1358038397, (-101) - Gravity.getAbsoluteGravity(0, 0), (short) ((-1) - MotionEvent.axisFromString("")), (byte) ((-16777241) - Color.rgb(0, 0, 0))).intern(), true);
                } else if (C13016at.m91095(c13062cl, strM92137)) {
                    C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.4.4

                        /* JADX INFO: renamed from: ﻛ */
                        private static int f96657 = 129;

                        /* JADX INFO: renamed from: ｋ */
                        private static int f96658 = 0;

                        /* JADX INFO: renamed from: ﾒ */
                        private static int f96659 = 1;

                        /* JADX INFO: renamed from: ﾇ */
                        private static String m91124(boolean z2, String str2, int i3, int i4, int i5) {
                            String str3;
                            Object charArray = str2;
                            if (str2 != null) {
                                charArray = str2.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (C12995a.f96254) {
                                try {
                                    char[] cArr2 = new char[i4];
                                    C12995a.f96253 = 0;
                                    while (true) {
                                        int i6 = C12995a.f96253;
                                        if (i6 >= i4) {
                                            break;
                                        }
                                        C12995a.f96251 = cArr[i6];
                                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                                        int i7 = C12995a.f96253;
                                        cArr2[i7] = (char) (cArr2[i7] - f96657);
                                        C12995a.f96253 = i7 + 1;
                                    }
                                    if (i5 > 0) {
                                        C12995a.f96252 = i5;
                                        char[] cArr3 = new char[i4];
                                        System.arraycopy(cArr2, 0, cArr3, 0, i4);
                                        int i8 = C12995a.f96252;
                                        System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                                        int i9 = C12995a.f96252;
                                        System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                                    }
                                    if (z2) {
                                        char[] cArr4 = new char[i4];
                                        C12995a.f96253 = 0;
                                        while (true) {
                                            int i10 = C12995a.f96253;
                                            if (i10 >= i4) {
                                                break;
                                            }
                                            cArr4[i10] = cArr2[(i4 - i10) - 1];
                                            C12995a.f96253 = i10 + 1;
                                        }
                                        cArr2 = cArr4;
                                    }
                                    str3 = new String(cArr2);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return str3;
                        }

                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            c13062cl.m92142();
                            C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass4(strM92143, C13020ax.e.f96770));
                            String strIntern3 = m91124(false, "\f\uffe7\ufffb\b\ufffb\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t", 230 - TextUtils.lastIndexOf("", '0'), TextUtils.lastIndexOf("", '0') + 17, 8 - (ViewConfiguration.getTapTimeout() >> 16)).intern();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(c13062cl.m92141());
                            sb3.append(m91124(false, "\u000f\u0004￼\u0007\u0004\u0015\u0000\uffffﾻ\ufffe\n\t\t\u0000\ufffe\u000f\n\rﾻ\u000e\u0010\ufffe\ufffe\u0000\u000e\u000e\u0001\u0010\u0007\u0007\u0014ﾻ\u0004\t\u0004", ((byte) KeyEvent.getModifierMetaStateMask()) + 231, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34, 8 - TextUtils.indexOf("", "", 0)).intern());
                            C13270l.m93295(strIntern3, sb3.toString());
                            f96659 = (f96658 + BuildConfig.API_LEVEL) % 128;
                        }

                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ﾒ */
                        public final void mo91123(Throwable th) {
                            f96659 = (f96658 + 85) % 128;
                            try {
                                ((JSONObject) C13016at.m91054(C13016at.this).get(c13062cl.m92143())).put(m91124(false, "￼\u0007￼\u0001", TextUtils.getOffsetBefore("", 0) + 238, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1).intern(), false);
                            } catch (JSONException e3) {
                                C13270l.m93303(m91124(false, "\f\uffe7\ufffb\b\ufffb\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t", 232 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 16, 8 - (Process.myTid() >> 22)).intern(), m91124(true, "\u0014ﾾ\u0010\r\u0012\u0001\u0003\f\f\r\u0001ﾾ\r\u0012ﾾ\u0012\u0007\f\u0007ﾾ\u0005\f\u0007\u0012\u0012\u0003\u0011ﾾ\u0010\r\u0010\u0010￣\f\r\u0011\bﾾ\f\r\u0007\u0011\u0010\u0003", Process.getGidForName("") + 228, 44 - TextUtils.indexOf("", "", 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 33).intern(), e3);
                            }
                            C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass3(strM92143, C13020ax.a.f96763));
                            String strIntern3 = m91124(false, "\f\uffe7\ufffb\b\ufffb\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t", 231 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.getMode(0) + 16, 8 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(m91124(true, "ﾾ\u0005\f\u0007\u0018\u0007\n\uffff\u0007\u0012\u0007\f\u0007ﾾ\u0010\r\u0010\u0010￣", 226 - MotionEvent.axisFromString(""), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19).intern());
                            sb3.append(c13062cl.m92141());
                            sb3.append(m91124(false, "ﾼ\uffff\u000b\n\n\u0001\uffff\u0010\u000b\u000e", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 228, TextUtils.lastIndexOf("", '0') + 11, 10 - (ViewConfiguration.getScrollBarSize() >> 8)).intern());
                            C13262jw.m93195(strIntern3, sb3.toString(), th, true, true, true);
                            String strIntern4 = m91124(true, "\ufff3\u0006￣￭￦\ufff5\u001b\u0016\u000b\u000e\u0003\u0017", View.MeasureSpec.getSize(0) + 223, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 13, 4 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(m91124(true, "\u0005\r\u0018\r\u0012\rￄ\t\u0010\r\f\u001bￄ\b\t\u0016\u0016\u0019\u0007\u0007\u0013ￄ\u0016\u0013\u0016\u0016\tￄ\u0012￥ￄ\uffef￨\ufff7ￄ\u001d\u0018\r\u0010\u0005\u0019\ufff5\b￥\ufff7￭ￄ\u000b\u0012\r\u001e\r\u0010", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 221, 53 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), View.resolveSize(0, 0) + 30).intern());
                            sb4.append(c13062cl.m92141());
                            sb4.append(m91124(true, "\u0004\u0006\u000f\u000f\u0010\u0004\uffc1ￏ\u0013\u0010\u0015", 224 - Drawable.resolveOpacity(0, 0), 11 - (Process.myPid() >> 22), 6 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern());
                            C13270l.m93307(strIntern4, sb4.toString());
                            f96658 = (f96659 + 11) % 128;
                        }
                    });
                    C13016at.m91073(C13016at.this).add(c13062cl);
                } else {
                    jSONObjectM91099.put(m91122(TextUtils.getOffsetBefore("", 0) - 772308539, 1358038400 - (KeyEvent.getMaxKeyCode() >> 16), (-101) - View.MeasureSpec.getSize(0), (short) ((-1) - TextUtils.lastIndexOf("", '0')), (byte) (Color.blue(0) - 31)).intern(), false);
                    C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass3(strM92143, C13020ax.a.f96759));
                    String strIntern3 = m91122((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 772308588, (ViewConfiguration.getTapTimeout() >> 16) + 1358038342, (-101) - View.MeasureSpec.makeMeasureSpec(0, 0), (short) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) (Color.argb(0, 0, 0, 0) - 3)).intern();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append(m91122((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 772308623, (ViewConfiguration.getFadingEdgeLength() >> 16) + 1358038403, ImageFormat.getBitsPerPixel(0) - 100, (short) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (byte) (108 - Process.getGidForName(""))).intern());
                    C13262jw.m93195(strIntern3, sb3.toString(), (Throwable) null, true, true, true);
                    ISAdQualityInitListener iSAdQualityInitListenerM91114 = C13016at.this.m91114();
                    ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_VERSION_NOT_SUPPORTED_YET;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(c13062cl.m92141());
                    sb4.append(m91122((-772308622) - (Process.myTid() >> 22), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1358038423, (ViewConfiguration.getJumpTapTimeout() >> 16) - 101, (short) Color.blue(0), (byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) - 1)).intern());
                    sb4.append(c13062cl.m92137());
                    sb4.append(m91122(KeyEvent.normalizeMetaState(0) - 772308622, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1358038434, KeyEvent.normalizeMetaState(0) - 101, (short) (MotionEvent.axisFromString("") + 1), (byte) (43 - Color.argb(0, 0, 0, 0))).intern());
                    iSAdQualityInitListenerM91114.adQualitySdkInitFailed(iSAdQualityInitError, sb4.toString());
                }
                jSONObjectM91099.remove(m91121("\u0000\u0000\u0000\u0000", "襃伪", "쫐ᅔ䴗솜", (char) (40012 - TextUtils.lastIndexOf("", '0', 0)), ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern());
                int i3 = f96643 + 59;
                f96644 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ﾒ */
            public final void mo91123(Throwable th) {
                C13278t.m93389(C13016at.m91063(C13016at.this).new AnonymousClass3(strM92143, C13020ax.a.f96754));
                String strIntern = m91122((-772308587) - View.MeasureSpec.getMode(0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1358038341, (-101) - ExpandableListView.getPackedPositionGroup(0L), (short) TextUtils.getOffsetAfter("", 0), (byte) (Gravity.getAbsoluteGravity(0, 0) - 3)).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m91122((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 772308586, 1358038473 - (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) - 101, (short) Color.red(0), (byte) (87 - ExpandableListView.getPackedPositionGroup(0L))).intern());
                sb.append(strM92143);
                C13262jw.m93195(strIntern, sb.toString(), th, true, true, true);
                int i3 = f96644 + 125;
                f96643 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 57 / 0;
                }
            }
        });
        int i3 = f96566 + 63;
        f96565 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ boolean m91107(C13062cl c13062cl) {
        f96566 = (f96565 + 105) % 128;
        boolean zM91094 = m91094(c13062cl);
        int i3 = f96566 + 23;
        f96565 = i3 % 128;
        if (i3 % 2 == 0) {
            return zM91094;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private boolean m91108(String str) {
        int i3 = f96565 + 85;
        f96566 = i3 % 128;
        if (i3 % 2 == 0) {
            this.f96578.containsKey(str);
            throw null;
        }
        if ((!this.f96578.containsKey(str)) || !this.f96578.get(str).m91137(this.f96580)) {
            return false;
        }
        int i4 = f96566 + 51;
        int i5 = i4 % 128;
        f96565 = i5;
        boolean z2 = i4 % 2 == 0;
        f96566 = (i5 + 85) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m91109(ISAdQualityAdListener iSAdQualityAdListener) {
        int i3 = f96566 + 37;
        f96565 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f96575.m91181(iSAdQualityAdListener);
            int i4 = 39 / 0;
        } else {
            this.f96575.m91181(iSAdQualityAdListener);
        }
        int i5 = f96566 + 81;
        f96565 = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final JSONObject m91110() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator it = new HashSet(m91055().keySet()).iterator();
            f96566 = (f96565 + 7) % 128;
            while (it.hasNext()) {
                int i3 = f96566 + 43;
                f96565 = i3 % 128;
                if (i3 % 2 != 0) {
                    String str = (String) it.next();
                    jSONObject2.put(str, m91055().get(str));
                    throw null;
                }
                String str2 = (String) it.next();
                jSONObject2.put(str2, m91055().get(str2));
            }
            jSONObject.put(m91065((String) null, (int[]) null, 126 - ExpandableListView.getPackedPositionChild(0L), "\u0095\u0084\u0084\u008a").intern(), jSONObject2);
        } catch (JSONException e3) {
            C13270l.m93303(m91096((char) (43612 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 17 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 12 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), m91096((char) (41169 - Gravity.getAbsoluteGravity(0, 0)), 30 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 28).intern(), e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ */
    public final JSONObject m91111() {
        int i3 = f96565 + 101;
        f96566 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                return m91100(m91062());
            }
            m91100(m91062());
            throw null;
        } catch (JSONException e3) {
            C13270l.m93303(m91096((char) (43612 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16, (ViewConfiguration.getEdgeSlop() >> 16) + 12).intern(), m91065((String) null, (int[]) null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, "\u0095\u0086\u0085\u0083\u0095\u0084\u008a\u0094\u0082\u0084\u0085\u0090\u0089\u008a\u0086\u0086\u0085\u0089\u0082\u0093\u0086\u0083\u008c\u008c\u008e\u0082\u0084\u0085\u0084\u0084\u0092").intern(), e3);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final synchronized void m91112() {
        C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.11
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                Iterator it = C13016at.m91080(C13016at.this).iterator();
                while (it.hasNext()) {
                    ((C13062cl) it.next()).m92144();
                }
                C13016at.m91073(C13016at.this).clear();
                C13016at.m91074(C13016at.this, (List) null);
            }
        });
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.au.1
            AnonymousClass1() {
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13017au.this.f96702.clear();
                C13017au.this.f96702 = null;
            }
        });
        this.f96577 = null;
        C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.14
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() throws Exception {
                C13016at.m91072(C13016at.this, (C13094dq) null);
            }
        });
        f96566 = (f96565 + 89) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m91113(String str) {
        m91116(str, new ArrayList());
        int i3 = f96566 + 125;
        f96565 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 27 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized ISAdQualityInitListener m91114() {
        ISAdQualityInitListener iSAdQualityInitListener;
        int i3 = f96565;
        iSAdQualityInitListener = this.f96576;
        f96566 = (i3 + 65) % 128;
        return iSAdQualityInitListener;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void m91115(final Context context, final Runnable runnable) {
        try {
            if (this.f96586) {
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.10
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        runnable.run();
                    }
                });
                return;
            }
            String strIntern = m91096((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 23939), TextUtils.indexOf("", "", 0) + 12, View.resolveSize(0, 0)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m91065((String) null, (int[]) null, 127 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\u0082\u0091\u0090\u0083\u008f\u008e\u0088\u008d\u008c\u008b\u0082\u008a\u0089\u0084\u0088\u0085\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081").intern());
            sb.append(IronSourceAdQuality.getSDKVersion());
            sb.append(m91065((String) null, (int[]) null, 127 - TextUtils.getTrimmedLength(""), "\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0081\u0082").intern());
            C13270l.m93297(strIntern, sb.toString());
            AbstractRunnableC13227io abstractRunnableC13227io = new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.8
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.at.8.4
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            runnable.run();
                        }
                    });
                    C13016at.m91103(C13016at.this, context);
                }
            };
            if (m91052()) {
                int i3 = f96566 + 73;
                f96565 = i3 % 128;
                if (i3 % 2 != 0) {
                    m91084(context, abstractRunnableC13227io);
                    int i4 = 8 / 0;
                } else {
                    m91084(context, abstractRunnableC13227io);
                }
            } else {
                m91101(context, abstractRunnableC13227io);
            }
            this.f96586 = true;
            int i5 = f96565 + 23;
            f96566 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 24 / 0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m91116(String str, List<Object> list) {
        Iterator<C13062cl> it;
        int i3 = f96565 + 91;
        f96566 = i3 % 128;
        if (i3 % 2 == 0) {
            it = m91050().iterator();
            int i4 = 8 / 0;
        } else {
            it = m91050().iterator();
        }
        while (it.hasNext()) {
            int i5 = f96565 + 83;
            f96566 = i5 % 128;
            if (i5 % 2 == 0) {
                it.next().m92140(str, list);
                int i6 = 16 / 0;
            } else {
                it.next().m92140(str, list);
            }
        }
    }
}
