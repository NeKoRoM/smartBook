package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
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
import androidx.annotation.Nullable;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.ISAdQualityAdListener;
import com.json.adqualitysdk.sdk.ISAdQualityAdType;
import com.json.adqualitysdk.sdk.ISAdQualityConfig;
import com.json.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.json.adqualitysdk.sdk.ISAdQualityInitError;
import com.json.adqualitysdk.sdk.ISAdQualityInitListener;
import com.json.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.json.adqualitysdk.sdk.ISAdQualitySegment;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collections;
import okhttp3.internal.http2.Settings;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r */
/* JADX INFO: loaded from: classes10.dex */
public class C13276r extends IronSourceAdQuality {

    /* JADX INFO: renamed from: リ */
    private static long f99040 = 0;

    /* JADX INFO: renamed from: 丫 */
    private static int f99041 = 0;

    /* JADX INFO: renamed from: 乁 */
    private static int f99042 = 1;

    /* JADX INFO: renamed from: ﬤ */
    private static char[] f99043;

    /* JADX INFO: renamed from: ﻐ */
    private static C13276r f99044;

    /* JADX INFO: renamed from: 爫 */
    private C13009am f99045;

    /* JADX INFO: renamed from: טּ */
    private ISAdQualityInitListener f99046;

    /* JADX INFO: renamed from: סּ */
    private C13007ak f99047;

    /* JADX INFO: renamed from: ףּ */
    private C13236ix f99048;

    /* JADX INFO: renamed from: ﭖ */
    private C13016at f99049;

    /* JADX INFO: renamed from: ﭴ */
    private ISAdQualityAdListener f99050;

    /* JADX INFO: renamed from: ﭸ */
    private C13231is f99051;

    /* JADX INFO: renamed from: ﮉ */
    private C13002af f99052;

    /* JADX INFO: renamed from: ﮌ */
    private C13244je f99053;

    /* JADX INFO: renamed from: ﺙ */
    private Context f99057;

    /* JADX INFO: renamed from: ｋ */
    private final C13008al f99060 = new C13008al();

    /* JADX INFO: renamed from: ﻛ */
    private boolean f99059 = false;

    /* JADX INFO: renamed from: ﾇ */
    private boolean f99061 = false;

    /* JADX INFO: renamed from: ﾒ */
    private boolean f99062 = false;

    /* JADX INFO: renamed from: ﱟ */
    private boolean f99055 = false;

    /* JADX INFO: renamed from: ﮐ */
    private boolean f99054 = false;

    /* JADX INFO: renamed from: ﻏ */
    private ISAdQualityLogLevel f99058 = ISAdQualityLogLevel.INFO;

    /* JADX INFO: renamed from: ﱡ */
    private final C13006aj f99056 = new C13006aj();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    final class AnonymousClass2 extends AbstractRunnableC13227io {

        /* JADX INFO: renamed from: ﮐ */
        private static char[] f99063 = {'A', 62617, 59819, 56962, 54165, 51357, 48519, 45727, 42897, 40118, 37286, 34452, 'I', 62611, 59795, 56963, 54173, 51344, 48514, 45698, 42898, 40076, 37260, 34488, 31740, 28846, 26047, 23207, 20408, 17645, 14763, 11959, 9140, 6369, 3541, 734, 63425, 60565, 'W', 62652, 59816, 57017, 54205, 51391, 48553, 45770, 42953, 40132, 37314, 34459, 31667, 28921, 26040, 23228, 20388, 17645, 14765, 11944, 9188, 6317, 3543, 717, 63453, 60565, 57797, 54982, 52184, 49345, 46470, 43735, 40901, 38126, 35310, 32474, 29691, 26869, 24043, 21174, 18428, 15607, 12791, 9754, 7005, 4184, 1367, 64083, 61237, 58395, 55567, 52745, 49936, 47122, 44414, 41516, 38705, 35873, 33082, 30319, 27448, 24620, 21813, 18999, 16141, 13394, 10590, 7762, 4873, 2117, 64860, 62046, 59213, 56325, 53589, 50806, 47984, 45173, 42294, 39537, 36725, 33837, 31086, 28270, 25463, 22626, 19615, 16777, 13980, 11152, 8342, 5582, 2765, 65480, 28707, 34001, 39388, 44743, 41945, 47322, 52680, 49799, 55237, 60628, 57742, 63196, 3053, 226, 5626, 10994, 16326, 13550, 18939, 24302, 26719, 40120, 33197, 46725, 48051, 41106, 54681, 55953, 53143, 62599, 63885, 61082, 5006, 6276, 3552, 12982, 10162, 11450, 20910, 18085, 19387, 28857, 26063, 27277, 40904, 33996, 35286, 48793, 41935, 43213, 56796, 49807, 63382, 'E', 62607, 59784, 56984, 54150, 51409, 48519, 45701, 42881, 40081, 37259, 34494, 31664, 28848, 26028, 23226, 20414, 17578, 14826, 11918, 9111, 6272, 3546, 746, 63437, 60628, 57822, 54982, 52184, 49360, 46470, 43760, 40932, 38102};

        /* JADX INFO: renamed from: ﱟ */
        private static long f99064 = 3936317008027972861L;

        /* JADX INFO: renamed from: ﻐ */
        private /* synthetic */ Activity f99065;

        /* JADX INFO: renamed from: ﻛ */
        private /* synthetic */ ISAdQualityConfig f99066;

        /* JADX INFO: renamed from: ﾇ */
        private /* synthetic */ Application f99068;

        /* JADX INFO: renamed from: ﾒ */
        private /* synthetic */ String f99069;

        AnonymousClass2(ISAdQualityConfig iSAdQualityConfig, String str, Application application, Activity activity) {
            this.f99066 = iSAdQualityConfig;
            this.f99069 = str;
            this.f99068 = application;
            this.f99065 = activity;
        }

        /* JADX INFO: renamed from: ﾇ */
        private static String m93373(int i3, int i4, char c3) {
            String str;
            synchronized (C13077d.f97765) {
                try {
                    char[] cArr = new char[i4];
                    C13077d.f97764 = 0;
                    while (true) {
                        int i5 = C13077d.f97764;
                        if (i5 < i4) {
                            cArr[i5] = (char) ((((long) f99063[i3 + i5]) ^ (((long) i5) * f99064)) ^ ((long) c3));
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
            try {
                String userId = this.f99066.getUserId();
                C13276r.m93347(C13276r.this, this.f99066.getLogLevel());
                String strIntern = m93373((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 12 - ExpandableListView.getPackedPositionGroup(0L), (char) View.getDefaultSize(0, 0)).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m93373(12 - TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 26, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
                sb.append(this.f99069);
                C13270l.m93297(strIntern, sb.toString());
                C13217ie.m92894(this.f99068.getApplicationContext()).m92903();
                C13276r.m93335(C13276r.this, this.f99066.isTestMode());
                if (this.f99066.isTestMode()) {
                    C13270l.m93307(m93373(TextUtils.lastIndexOf("", '0', 0, 0) + 1, TextUtils.indexOf((CharSequence) "", '0') + 13, (char) KeyEvent.keyCodeFromString("")).intern(), m93373((ViewConfiguration.getScrollDefaultDelay() >> 16) + 38, Color.argb(0, 0, 0, 0) + 94, (char) TextUtils.getOffsetAfter("", 0)).intern());
                }
                try {
                    Class.forName(m93373(TextUtils.lastIndexOf("", '0', 0, 0) + 133, 20 - TextUtils.indexOf("", "", 0), (char) ((Process.myTid() >> 22) + 28738)).intern());
                } catch (Throwable unused) {
                }
                Activity activity = this.f99065;
                if (activity != null) {
                    C13260ju.m93164(activity);
                } else {
                    C13260ju.m93170(this.f99068);
                }
                C13276r.m93342(C13276r.this).m90946(this.f99069);
                C13276r.m93342(C13276r.this).m90940(this.f99066.getInitializationSource());
                C13276r.m93342(C13276r.this).m90949(this.f99066.getCoppa());
                C13276r.m93342(C13276r.this).m90942(this.f99066.getDeviceIdType());
                C13276r.m93342(C13276r.this).m90948(this.f99066.getMetaData());
                Context applicationContext = this.f99068.getApplicationContext();
                C13276r.m93359(C13276r.this, applicationContext);
                C13276r.m93344(C13276r.this, new C13231is(applicationContext));
                C13276r c13276r = C13276r.this;
                C13276r.m93360(C13276r.this);
                C13276r.m93351(c13276r, new C13244je(applicationContext, C13006aj.m90913(), "B0r1sW@sH3re"));
                AbstractC13011ao.m90959().mo90988(applicationContext, C13276r.m93332(C13276r.this), C13276r.m93360(C13276r.this), new AbstractC13011ao.c() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.2

                    /* JADX INFO: renamed from: ﻐ */
                    private static long f99078 = -6273176200630829597L;

                    /* JADX INFO: renamed from: ﻛ */
                    private static int f99079 = 1;

                    /* JADX INFO: renamed from: ﾒ */
                    private static int f99080;

                    /* JADX INFO: renamed from: ﾇ */
                    private static String m93375(String str, int i3) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (C13131f.f98117) {
                            try {
                                C13131f.f98116 = i3;
                                char[] cArr2 = new char[cArr.length];
                                C13131f.f98118 = 0;
                                while (true) {
                                    int i4 = C13131f.f98118;
                                    if (i4 < cArr.length) {
                                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f99078);
                                        C13131f.f98118++;
                                    } else {
                                        str2 = new String(cArr2);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str2;
                    }

                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao.c
                    /* JADX INFO: renamed from: ﻐ */
                    public final void mo90993() {
                        C13276r c13276r2;
                        ISAdQualityInitError iSAdQualityInitError;
                        int scrollDefaultDelay;
                        int i3 = f99079 + 123;
                        f99080 = i3 % 128;
                        if (i3 % 2 != 0) {
                            c13276r2 = C13276r.this;
                            iSAdQualityInitError = ISAdQualityInitError.CONFIG_LOAD_TIMEOUT;
                            scrollDefaultDelay = 14706 - (ViewConfiguration.getScrollDefaultDelay() % 54);
                        } else {
                            c13276r2 = C13276r.this;
                            iSAdQualityInitError = ISAdQualityInitError.CONFIG_LOAD_TIMEOUT;
                            scrollDefaultDelay = 20627 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        }
                        C13276r.m93365(c13276r2, iSAdQualityInitError, m93375("ﶪ괣岄ా뿾潉Ự즊礒⢼\ud824讒㭔\uead0関䕞\uf4b0ꑏ埛ݬ뛶憋ᅡ삺灄⏙퍩艂ⶃ\udd2d貴㱋\uefec齥丑", scrollDefaultDelay).intern());
                        f99079 = (f99080 + 11) % 128;
                    }

                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao.c
                    /* JADX INFO: renamed from: ﻛ */
                    public final void mo90994() {
                        C13276r c13276r2;
                        ISAdQualityInitError iSAdQualityInitError;
                        String strM93375;
                        int i3 = f99079 + 73;
                        f99080 = i3 % 128;
                        if (i3 % 2 != 0) {
                            c13276r2 = C13276r.this;
                            iSAdQualityInitError = ISAdQualityInitError.NO_NETWORK_CONNECTION;
                            strM93375 = m93375("ﶭ\u0b51ၹᤚ⛲⿆㒺㶇䭹偍奡替濐璴綛譵遐餺ꘀ꿫듉", 63196 >>> TextUtils.lastIndexOf("", '9', 0));
                        } else {
                            c13276r2 = C13276r.this;
                            iSAdQualityInitError = ISAdQualityInitError.NO_NETWORK_CONNECTION;
                            strM93375 = m93375("ﶭ\u0b51ၹᤚ⛲⿆㒺㶇䭹偍奡替濐璴綛譵遐餺ꘀ꿫듉", 63196 - TextUtils.lastIndexOf("", '0', 0));
                        }
                        C13276r.m93365(c13276r2, iSAdQualityInitError, strM93375.intern());
                        f99079 = (f99080 + 17) % 128;
                    }
                }, C13276r.m93339(C13276r.this));
                C13276r.m93350(C13276r.this, new C13236ix(applicationContext, C13276r.m93332(C13276r.this), C13276r.m93360(C13276r.this).m90917()));
                final String strM93157 = C13259jt.m93157(applicationContext);
                AbstractC13011ao.m90959().mo90984(new InterfaceC13014ar() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.1

                    /* JADX INFO: renamed from: ﱡ */
                    private static int f99070 = 0;

                    /* JADX INFO: renamed from: ﺙ */
                    private static int f99071 = 1;

                    /* JADX INFO: renamed from: ﻏ */
                    private static char f99072 = 64358;

                    /* JADX INFO: renamed from: ﻐ */
                    private static char f99073 = 61792;

                    /* JADX INFO: renamed from: ｋ */
                    private static char f99074 = 26449;

                    /* JADX INFO: renamed from: ﾇ */
                    private static char f99075 = 29948;

                    /* JADX INFO: renamed from: ｋ */
                    private static String m93374(String str, int i3) {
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
                                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f99073)) ^ ((c4 >>> 5) + f99072)));
                                            cArr3[1] = c5;
                                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f99074) ^ ((c5 + i5) ^ ((c5 << 4) + f99075))));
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

                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13014ar
                    /* JADX INFO: renamed from: ﻛ */
                    public final void mo90864() {
                        f99071 = (f99070 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
                        if (!AbstractC13011ao.m90959().mo90986(m93374("뷅橞썖庄쀝褁", 6 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), strM93157)) {
                            C13276r.m93357(C13276r.this);
                        }
                        int i3 = f99070 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
                        f99071 = i3 % 128;
                        if (i3 % 2 == 0) {
                            throw null;
                        }
                    }
                });
                AbstractC13011ao.m90959().mo90983(C13276r.m93327(C13276r.this));
                C13276r.m93334(C13276r.this, applicationContext);
                C13276r.m93340(C13276r.this, new C13002af(applicationContext, C13276r.m93342(C13276r.this), C13276r.m93360(C13276r.this), this.f99065 != null, strM93157, new InterfaceC13274p() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.3
                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13274p
                    public void onEvent(final String str) {
                        C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.3.4

                            /* JADX INFO: renamed from: ﱟ */
                            private static int f99083 = 1;

                            /* JADX INFO: renamed from: ﺙ */
                            private static int f99084 = 0;

                            /* JADX INFO: renamed from: ﻛ */
                            private static int f99085 = -219396870;

                            /* JADX INFO: renamed from: ｋ */
                            private static char f99086;

                            /* JADX INFO: renamed from: ﾒ */
                            private static long f99087;

                            /* JADX INFO: renamed from: ｋ */
                            private static String m93376(String str2, char c3, String str3, String str4, int i3) {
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
                                                cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f99087) ^ ((long) f99085)) ^ ((long) f99086));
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

                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                f99084 = (f99083 + 39) % 128;
                                C13276r.m93328(C13276r.this).m91116(m93376("\u0000\u0000\u0000\u0000", (char) View.MeasureSpec.getMode(0), "㴧\uea40\ued85\ue2c5◱캕\ueae5뻞\uda1d㝬鯻瑼헴\udeaf闦鞺腎ࡏ㎂湥챬᧾鏉", "͜张屋✭", (ViewConfiguration.getTapTimeout() >> 16) + 1264525315).intern(), Collections.singletonList(str));
                                int i3 = f99083 + 41;
                                f99084 = i3 % 128;
                                if (i3 % 2 != 0) {
                                    throw null;
                                }
                            }
                        });
                    }
                }));
                if (!this.f99066.isUserIdSet()) {
                    C13276r.m93342(C13276r.this).m90935();
                    userId = C13276r.m93330(C13276r.this).m90858();
                }
                if (C13276r.this.m93369()) {
                    C13276r.m93330(C13276r.this).m90859(new InterfaceC13005ai() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.4
                        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13005ai
                        public void onEventReceived(JSONObject jSONObject) {
                            C13222ij.m92910(C13276r.m93323(C13276r.this), C13223ik.f98602, jSONObject, new Object[0]);
                        }
                    });
                }
                C13276r.m93330(C13276r.this).m90856(new C13244je.a() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.5
                    @Override // com.json.adqualitysdk.sdk.p209i.C13244je.a
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo93082() {
                        C13276r.m93357(C13276r.this);
                    }
                });
                C13276r.m93361(C13276r.this, new C13016at(C13276r.m93327(C13276r.this), C13276r.m93330(C13276r.this), strM93157, new C13017au(), new ISAdQualityInitListener() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.9
                    @Override // com.json.adqualitysdk.sdk.ISAdQualityInitListener
                    public final void adQualitySdkInitFailed(ISAdQualityInitError iSAdQualityInitError, String str) {
                        C13276r.m93365(C13276r.this, iSAdQualityInitError, str);
                    }

                    @Override // com.json.adqualitysdk.sdk.ISAdQualityInitListener
                    public final void adQualitySdkInitSuccess() {
                        C13276r.m93326(C13276r.this);
                    }
                }));
                C13276r.m93328(C13276r.this).m91109(new ISAdQualityAdListener() { // from class: com.ironsource.adqualitysdk.sdk.i.r.2.7
                    @Override // com.json.adqualitysdk.sdk.ISAdQualityAdListener
                    public final void adClosed(String str, ISAdQualityAdType iSAdQualityAdType) {
                        if (C13276r.m93320(C13276r.this) != null) {
                            C13276r.m93320(C13276r.this).adClosed(str, iSAdQualityAdType);
                        }
                    }

                    @Override // com.json.adqualitysdk.sdk.ISAdQualityAdListener
                    public final void adDisplayed(String str, ISAdQualityAdType iSAdQualityAdType) {
                        if (C13276r.m93320(C13276r.this) != null) {
                            C13276r.m93320(C13276r.this).adDisplayed(str, iSAdQualityAdType);
                        }
                    }
                });
                C13276r.m93341(C13276r.this, new C13007ak(C13276r.m93328(C13276r.this)));
                C13276r.m93343(C13276r.this, new C13009am(C13276r.m93330(C13276r.this)));
                String strIntern2 = m93373(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1, 12 - View.combineMeasuredStates(0, 0), (char) View.getDefaultSize(0, 0)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m93373(153 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 33 - (Process.myTid() >> 22), (char) (26646 - View.resolveSize(0, 0))).intern());
                sb2.append(C13276r.m93360(C13276r.this).m90916());
                C13270l.m93295(strIntern2, sb2.toString());
                C13276r c13276r2 = C13276r.this;
                Context context = this.f99065;
                if (context == null) {
                    context = applicationContext;
                }
                C13276r.m93364(c13276r2, context, userId);
                C13276r.m93358(C13276r.this, applicationContext);
                C13276r.m93318(C13276r.this);
                C13276r.m93322(C13276r.this);
            } catch (Throwable th) {
                String strIntern3 = m93373((-16777031) - Color.rgb(0, 0, 0), 34 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) ((-1) - TextUtils.lastIndexOf("", '0'))).intern();
                C13262jw.m93195(m93373(ViewConfiguration.getDoubleTapTimeout() >> 16, ExpandableListView.getPackedPositionType(0L) + 12, (char) (ViewConfiguration.getTapTimeout() >> 16)).intern(), strIntern3, th, true, false, true);
                C13276r.m93365(C13276r.this, ISAdQualityInitError.EXCEPTION_ON_INIT, strIntern3);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes7.dex */
    final class AnonymousClass4 implements InterfaceC13014ar {

        /* JADX INFO: renamed from: ﻐ */
        final /* synthetic */ boolean f99096;

        /* JADX INFO: renamed from: ﻛ */
        final /* synthetic */ boolean f99097;

        /* JADX INFO: renamed from: ｋ */
        final /* synthetic */ boolean f99098;

        /* JADX INFO: renamed from: ﾇ */
        final /* synthetic */ Context f99099;

        /* JADX INFO: renamed from: ﾒ */
        final /* synthetic */ String f99100;

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.r$4$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes12.dex */
        final class AnonymousClass1 extends AbstractRunnableC13227io {
            AnonymousClass1() {
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                if (anonymousClass4.f99098) {
                    C13276r.m93328(C13276r.this).m91115(AnonymousClass4.this.f99099, (Runnable) new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.r.4.1.4

                        /* JADX INFO: renamed from: ﻛ */
                        private static int f99102 = 1;

                        /* JADX INFO: renamed from: ｋ */
                        private static int[] f99103 = {764954409, -1474259485, 2103911503, -1858867126, -1577323281, -13069620, -2011950775, -890765348, 1830506005, 365626642, 302273019, -1237594146, -1547370478, -580300313, -1199621846, -925981002, -1252904282, -1171892080};

                        /* JADX INFO: renamed from: ﾇ */
                        private static int f99104;

                        /* JADX INFO: renamed from: ｋ */
                        private static String m93377(int[] iArr, int i3) {
                            String str;
                            synchronized (C13104e.f98024) {
                                try {
                                    char[] cArr = new char[4];
                                    char[] cArr2 = new char[iArr.length << 1];
                                    int[] iArr2 = (int[]) f99103.clone();
                                    C13104e.f98023 = 0;
                                    while (true) {
                                        int i4 = C13104e.f98023;
                                        if (i4 < iArr.length) {
                                            int i5 = iArr[i4];
                                            char c3 = (char) (i5 >> 16);
                                            cArr[0] = c3;
                                            char c4 = (char) i5;
                                            cArr[1] = c4;
                                            char c5 = (char) (iArr[i4 + 1] >> 16);
                                            cArr[2] = c5;
                                            char c6 = (char) iArr[i4 + 1];
                                            cArr[3] = c6;
                                            C13104e.f98022 = (c3 << 16) + c4;
                                            C13104e.f98025 = (c5 << 16) + c6;
                                            C13104e.m92554(iArr2);
                                            for (int i6 = 0; i6 < 16; i6++) {
                                                int i7 = C13104e.f98022 ^ iArr2[i6];
                                                C13104e.f98022 = i7;
                                                C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                                                int i8 = C13104e.f98022;
                                                C13104e.f98022 = C13104e.f98025;
                                                C13104e.f98025 = i8;
                                            }
                                            int i9 = C13104e.f98022;
                                            C13104e.f98022 = C13104e.f98025;
                                            C13104e.f98025 = i9;
                                            C13104e.f98025 = i9 ^ iArr2[16];
                                            C13104e.f98022 ^= iArr2[17];
                                            int i10 = C13104e.f98023;
                                            int i11 = C13104e.f98022;
                                            cArr[0] = (char) (i11 >>> 16);
                                            cArr[1] = (char) i11;
                                            int i12 = C13104e.f98025;
                                            cArr[2] = (char) (i12 >>> 16);
                                            cArr[3] = (char) i12;
                                            C13104e.m92554(iArr2);
                                            int i13 = C13104e.f98023;
                                            cArr2[i13 << 1] = cArr[0];
                                            cArr2[(i13 << 1) + 1] = cArr[1];
                                            cArr2[(i13 << 1) + 2] = cArr[2];
                                            cArr2[(i13 << 1) + 3] = cArr[3];
                                            C13104e.f98023 = i13 + 2;
                                        } else {
                                            str = new String(cArr2, 0, i3);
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
                            C13276r.m93319(C13276r.this).m93081(m93377(new int[]{-2023745232, 236189560, 2074748442, 1226794150, 630824267, 302795414, -292454616, 704905540}, TextUtils.lastIndexOf("", '0') + 15).intern(), new C13244je.c() { // from class: com.ironsource.adqualitysdk.sdk.i.r.4.1.4.4

                                /* JADX INFO: renamed from: ﻏ */
                                private static int f99106 = 1;

                                /* JADX INFO: renamed from: ﻐ */
                                private static char f99107 = 46818;

                                /* JADX INFO: renamed from: ﻛ */
                                private static int f99108;

                                /* JADX INFO: renamed from: ｋ */
                                private static int f99109;

                                /* JADX INFO: renamed from: ﾒ */
                                private static long f99110;

                                /* JADX INFO: renamed from: ﾇ */
                                private static String m93378(String str, int i3, char c3, String str2, String str3) {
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
                                            char[] cArr4 = (char[]) cArr3.clone();
                                            char[] cArr5 = (char[]) cArr.clone();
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
                                                    cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f99110) ^ ((long) f99109)) ^ ((long) f99107));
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

                                @Override // com.json.adqualitysdk.sdk.p209i.C13244je.c
                                /* JADX INFO: renamed from: ﾇ */
                                public final void mo93083(String str) {
                                    int i3;
                                    f99108 = (f99106 + 13) % 128;
                                    boolean zIsEmpty = TextUtils.isEmpty(str);
                                    String strIntern = null;
                                    if (zIsEmpty) {
                                        f99106 = (f99108 + 57) % 128;
                                        C13276r.m93319(C13276r.this).m93078(m93378("驖넊癙묒", View.MeasureSpec.getSize(0), (char) (4726 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), "ᬱ靝圪\uf747蘎苤\uef58떌뚫软㚋霦ﵛ艀", "\u0000\u0000\u0000\u0000").intern(), m93378("☙鿹䘔\uda56", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 346028325, (char) (22086 - TextUtils.getOffsetBefore("", 0)), "࠶䢿ᶠ웜䲷", "\u0000\u0000\u0000\u0000").intern(), null);
                                    }
                                    C13002af c13002afM93330 = C13276r.m93330(C13276r.this);
                                    String strIntern2 = m93378("㌿Ʈ쇛ꘖ", (-620646861) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) View.combineMeasuredStates(0, 0), "\uf3ed䥗ꬪ꜋\udd73彼꯸", "\u0000\u0000\u0000\u0000").intern();
                                    AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                                    if (anonymousClass5.f99096) {
                                        strIntern = anonymousClass5.f99100;
                                        if (strIntern != null) {
                                            i3 = f99108 + 123;
                                        } else {
                                            strIntern = m93378("ㆇ骧\u18ac\uddf0", TextUtils.indexOf((CharSequence) "", '0') + 1, (char) (61464 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "뤐뇲ⷭ︆", "\u0000\u0000\u0000\u0000").intern();
                                            i3 = f99108 + 105;
                                        }
                                        f99106 = i3 % 128;
                                    }
                                    C13016at c13016atM93328 = C13276r.m93328(C13276r.this);
                                    new C13167gi(C13276r.m93323(C13276r.this));
                                    C13276r.m93323(C13276r.this);
                                    c13002afM93330.m90857(strIntern2, C13256jq.m93133(strIntern, c13016atM93328, zIsEmpty, C13276r.m93342(C13276r.this)));
                                    AnonymousClass4 anonymousClass6 = AnonymousClass4.this;
                                    if (anonymousClass6.f99097) {
                                        C13276r.m93330(C13276r.this).m90855();
                                    }
                                }
                            });
                            f99104 = (f99102 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
                        }
                    });
                }
            }
        }

        AnonymousClass4(boolean z2, Context context, boolean z3, String str, boolean z4) {
            this.f99098 = z2;
            this.f99099 = context;
            this.f99096 = z3;
            this.f99100 = str;
            this.f99097 = z4;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13014ar
        /* JADX INFO: renamed from: ﻛ */
        public final void mo90864() {
            C13278t.m93381(new AnonymousClass1());
        }
    }

    static {
        m93325();
        f99044 = null;
        f99041 = (f99042 + 83) % 128;
    }

    private C13276r() {
    }

    /* JADX INFO: renamed from: 爫 */
    static /* synthetic */ ISAdQualityInitListener m93314(C13276r c13276r) {
        int i3 = f99041;
        f99042 = (i3 + 83) % 128;
        ISAdQualityInitListener iSAdQualityInitListener = c13276r.f99046;
        f99042 = (i3 + 27) % 128;
        return iSAdQualityInitListener;
    }

    /* JADX INFO: renamed from: ףּ */
    static /* synthetic */ C13009am m93315(C13276r c13276r) {
        int i3 = (f99041 + 7) % 128;
        f99042 = i3;
        C13009am c13009am = c13276r.f99045;
        f99041 = (i3 + 47) % 128;
        return c13009am;
    }

    /* JADX INFO: renamed from: ﭖ */
    private synchronized boolean m93316() {
        int i3 = f99041 + 117;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        return this.f99061;
    }

    /* JADX INFO: renamed from: ﭖ */
    static /* synthetic */ boolean m93317(C13276r c13276r) {
        f99041 = (f99042 + 97) % 128;
        boolean zM93324 = c13276r.m93324();
        f99042 = (f99041 + 11) % 128;
        return zM93324;
    }

    /* JADX INFO: renamed from: ﭴ */
    static /* synthetic */ void m93318(C13276r c13276r) {
        f99041 = (f99042 + 63) % 128;
        c13276r.m93336(true);
        f99042 = (f99041 + 35) % 128;
    }

    /* JADX INFO: renamed from: ﭸ */
    static /* synthetic */ C13244je m93319(C13276r c13276r) {
        int i3 = f99042;
        f99041 = (i3 + 1) % 128;
        C13244je c13244je = c13276r.f99053;
        int i4 = i3 + 21;
        f99041 = i4 % 128;
        if (i4 % 2 == 0) {
            return c13244je;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ */
    static /* synthetic */ ISAdQualityAdListener m93320(C13276r c13276r) {
        int i3 = (f99042 + 125) % 128;
        f99041 = i3;
        ISAdQualityAdListener iSAdQualityAdListener = c13276r.f99050;
        f99042 = (i3 + 75) % 128;
        return iSAdQualityAdListener;
    }

    /* JADX INFO: renamed from: ﮉ */
    private void m93321() {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.r.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13276r.m93314(C13276r.this) != null) {
                    C13276r.m93314(C13276r.this).adQualitySdkInitSuccess();
                    C13276r.m93349(C13276r.this, (ISAdQualityInitListener) null);
                }
            }
        });
        int i3 = f99041 + 57;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮌ */
    static /* synthetic */ void m93322(C13276r c13276r) {
        int i3 = f99041 + 25;
        f99042 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.m93338(false);
        int i5 = f99042 + 53;
        f99041 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ Context m93323(C13276r c13276r) {
        int i3 = f99042 + 13;
        f99041 = i3 % 128;
        int i4 = i3 % 2;
        Context context = c13276r.f99057;
        if (i4 == 0) {
            return context;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    private synchronized boolean m93324() {
        int i3 = f99041 + 77;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        return this.f99059;
    }

    /* JADX INFO: renamed from: ﱟ */
    static void m93325() {
        char[] cArr = new char[1421];
        ByteBuffer.wrap("\u0000Iæ¼Í\u009f´©\u009bí\u0082ÞiûPå7\u0011\u001e\u0013\u0005/ì\u0016Ópºh¡<\u0088hn\u009eU¶<º#Ô\nÍñ÷Øã¿\u0003¦\r\u008dwt%[ZBJ)g\u0010gö\u0089Ý\u0094Äï«ß\u0092ßyû`«G\u0017.\u001c\u0015+ü3ã\u0016ÊG±q\u0098#~\u009de\u0087Lð3Ë\u001a×\u0001íèéÏ[¶+\u009d:\u0084<k^RP9| p\u0006\u008aíÍÔ\u0090»°¢ß\u0089òpäW\u001f>\n%.\f óWÚI\u0000Aæ\u008bÍ\u008f´¸\u009bÝ\u0082ÇióPý7\u0001\u001e4\u0005\u0012ì\u000ep¬\u0096Y½zÄLë\bò;\u0019\u001e \u0000GônöuÊ\u009có£\u0095Ê\u008dÑÙø\u008d\u001e{%SL_S1z(\u0081\u0012¨\u0006ÏæÖèý\u0092\u0004Â+¼2³Y\u0093`\u0086\u0086p\u00ad|´\nÛ8â)\t\u0015\u0010\u00027ú^èën\r\u009b&¸_\u008epÊiù\u0082Ü»ÂÜ6õ4î\b\u0007B8@Q@J~c\u0006\u0085¾¾\u0096×\u0080Èîáâ\u001aÝ3ÁT7M5f\u0015\u009fA°\u007f©fÂ@ûM\u001d¹6£/È@úyë\u0092Õ\u008b\u008c¬?Å+þ_\u0017\u0005\bi!gZPsQ\u0095¡\u008e£§\u0093Ø¸ñæêÔ\u0003Ç$%]mv\u0011o\u0001\u0080s¹d\u007f\u008e\u0099C²}Ë'ä\u0005ýF\u0016>/*HÜaÞzò\u0093é¬\u0095Å\u0087Þ¥÷©\u0011\u001d*?C#\\9u2\u008e\u0017§#ÀåÙÐòû\u000bç$\u0091=\u009dV§oï\u0089o¢i»IÔSí\u0017\u00060\u001f58\u0097Q×jý\u0083ÿ\u009c\u008fµ\u008cÎ¶ç¹\u0001Q\u001a\u0002ô\u001c\u0012Ñ9ï@µo\u0097vÔ\u009d¬¤¸ÃNêLñ`\u0018{'\u0007N\u0015U7|;\u009a\u008f¡ÉÈÂ×£þ\u0097\u0005\u0095, KGR[ya\u0080m¯\u0013¶[Ý\u001fä\u0019\u0002å)\u009f0ç_\u0088f\u0086\u008d«\u0094ô³KÚCák\bt\u0017I>\u0015E9l|\u008aÈ\u0091Ó¸ÿÇ\u0094î\u0088õâ\u001c¦;WBPitp7\u009f\u0001¦\u001dÍd\u0000Cæ\u008eÍ°´ê\u009bÈ\u0082\u008bióPç7\u0011\u001e\u0013\u0005?ì$ÓXºJ¡h\u0088dnÐUò<î#Ü\nÜñëØÁ¿\u001c¦\u0011\u008dwt%[TBJ)4\u0010vöÑÝ\u0082Äª«\u009e\u0092Ãyé`çG\u0016.I\u00157ü5ã\u0016Ê@±y\u0098s~\u0086e\u0098Lþ\u0000Iæ¼Í\u009f´©\u009bí\u0082ÞiûPå7\u0011\u001e\u0013\u0005/ì\u0016Ópºh¡2\u0088vn\u0091U¬<î#Ü\nÀñéØï¿\u0018¦\f\u008d.tf[FBL)f\u0010vö\u0095Ý\u008fÄ¸«Ð\u0092\u0083\u0000Iæ¼Í\u009f´©\u009bí\u0082ÞiûPå7\u0011\u001e\u0013\u0005/ì\u0016Ópºh¡2\u0088vn\u0091U¬<î#Ó\nÉñíØï¿\u000b¦H\u008d>t([\\BP)z\u0010cö\u009dÝ\u0089Äµ«Û\u0092Éy¼`¦GZ.\u0007\u00157ügãXÊ@±q\u0098g~Òe\u0095L¿3\u009f\u001aÝ\u0001õèùÏ\u000f¶\u000e\u009d6\u0084?kYR\b\u0000Iæ¼Í\u009f´©\u009bí\u0082ÞiûPå7\u0011\u001e\u0013\u0005/ìeÓgºg¡Y\u0088!n\u0087U¾<½#\u009d\nßñóØÿ¿\r¦\f\u008d8t1[[\u0000 æ\u0089Í¬´¢\u009bÑ\u0082\u008biÛPí7)\u001e\u0012\u00057ì)Ó]ºW¡k\u0088!n\u0080U³<¯#É\nÊñôØø¿\u0014¨ÔN\fe=\u001c33_*\u001aÁxøp\u009f\u009c¶\u0082\u00ad³D½{Ë\u0012Õ\t£ ôÆ\u000eý9\u00941\u0000Eæ\u009dÍ¬´¢\u009bÎ\u0082\u008biéPì7\f\u001e\u0013\u0005?ì+ÓSº\u0003¡g\u0088rn\u0095U\u00ad<\u0087#Ù\n\u008cíÉ\u000b\u0004 :Y`vBo\u0001\u0084s½kÚ\u0093ó\u0083è»\u0001ª>\u009eWÜLëeî\u0083\b¸uÑ-ÎSç\u0006\u001c<5 RºK±`\u009c\u0099¨¶î¯ÛÄøýä\u001b\u00120\u001e)<F\u0014\u007ft\u0094R\u008dJªÐÃ\u0094ø³\u0011¾\u000e\u009c'Ü\\öuü\u0093\f\u0088\u000f¡5ÞB÷Jì9èq\u000e¨%\u0083\\Åsùjö\u0081Á¸Õßpö&í\u0010\u0004\u0004;hRbI[`E\u0086±½\u008dÔ\u0083ËµâÍ\u0019à0ãW5N\u0011e\n\u009c\u000f³qªeÁOøS\u001eù5\u009b,£CÝz¥\u0091Ö\u0088Æ¯4Æ.ý\u0002\u0014\n\u000b>\"nY]pG\u0096¶\u008d ¤\u0096Ûðò¦é\u0092\u0000Ç';^#u\u001fl\u0007\u0083zº[ÑNÈIî©\u0005\u0083<\u009dSÏ)`Ï¤ä\u0087\u009dÃ²ç«ö@ÑyÕ\u001ev7 ,\u001cÅKúy\u0093l\u0088R¡\bGª|Ñ\u0015\u0082\nö#¢ØÛñÑ\u0096;\u008f*¤Y]\u0007rik*\u0000X9Aß¯ôºí\u0098ù.\u001fÖ4çMéb\u0085{á\u0090Ñ©\u0097Î`çiüO\u0015\u000e*\u0016C\fXYq\u0003\u0097è¬\u0094ÅËÚ£ó«\b\u009c!ÏF2_StP\u008dH¢?»<Ð\u001déI\u000f÷$ê=ÏR°kæ\u0080\u0084\u0099\u0095¾c×gì\u0013\u0005X\u001a23nH\u000fa\t\u0087ê\u009cùµ\u009bÊµãåø\u0080\u0011\u00866|OhdV}\u0003\u00922«\"À\u0010ÙBÿö\u0014ü-ÖBÇ[äp\u0080\u0089\u0095®rÇrÜ\u0011õk\n\u0017#l8\tQ\u0001w¿\u008cÁ¥êºëÓ¿è¥\u0001\u0090&w?kTYmU\u0082+\u009bc°/É)ïÕ\u0004¡É\u0000/à\u0004Æ}ØRµK£ \u0095\u0099\u008fþ4×\u007fÌX%Q\u001axs5h\u0012A\u000e§åºC\\»w\u008a\u000e\u0084!è8\u008cÓ¼êÖ\u008d\u0011¤\u0014¿wV1iW\u0000\u0005\u001ba2tÔ\u009fï·\u0086¯\u0099\u009b°ÞKõbé\u0005_\u001c\n74Î&áRøW\u0093yªpL×g\u0093~º\u0011Ý(ÙÃºÚÄý8\u0094Oc\u0083\u0085b®#×\føtág\nD3ATõ}§f\u009a\u008f\u0083°üÙ®ÂÌëÙ\r/6\u0017_C@din\u0092\u0016»WÜµÅ¶î\u0089\u0017Ë8ù!©JËsÁ\u00955¾<§\u0017Èvñ \u001aD\u0003U$²M¶vÕ\u009f£\u0080ß©¨ÒßûÁ\u001d-\u0006l/\u0018Psy`bX\u008b\u0001¬£Õ´þ\u0091ç\u0097\bº1ÿZ×C\u0089e\u0017\u008e\u001c·=Ø\tÁSêF\u0013A4½]¯F\u0083o\u009d\u0090µ¹Ù¢ÿËãíw\u0000Yæ\u0080Í«´¿\u009b\u009c\u0082âiÉPÈ7\u001c\u001e6\u0005#ì$ÓXºJ¡f\u0088xnÐU\u008c<\u008a#ö\n\u008cñîØù¿\u001c¦\u001a\u008dwt\u000f[qB\u0004)z\u0010qöËÝÀ\u009a\u0086|nWE.\f\u0001 \u0018!ó\u0006Ê\u0015\u00adÞ\u0084ì\u0000tæ\u009dÍ¿´®\u009bÙ\u0082ÉiûPê7\u0013\u001eI\u0005=ì3Ó\u001aºG¡p\u0088/n\u0091U±<¯#Ñ\nÕñïØã¿\u001a¦\u001b\u0000sæ\u0080Í±´ \u009bÐ\u0082Êi·Pú7\u001d\u001e\u0004\u0005$ì Ó@º\u000e¡&\u0088`n\u009eU¾<¢#Ä\nØñòØé¿\n\u0093\u0014uÙ^ç'½\b\u009f\u0011Üú¾Ã»¤[\u008d\u0010\u0096h\u007f|@\u0017)\u001127\u001b8ýÆÆä¯¹°\u009e\u0099\u009eb¿K©,\u000e5R\u001eoçuÈ\u0007ÑSºi\u0083ueïNäWÙ8\u008d\u0001«ê¾ó½ÔA½W\u0086{oipAY!\"\u0007\u000b\u001fí\u0085öÁßæ \u009b\u0089Ù\u0092¹{³\\Y%I\u000ej\u0017pø\u0017Á\u001fªl>\u009cØKó|\u008ah¥M¼\tW.n,\t\u0089 ß;éÒàí\u0080\u0084\u0080\u009f\u00ad¶±PMk.\u0002k\u001d\t4\u000eÏ>æ{\u0081Å\u0098Ö³âJòeÄ|\u0097\u0017§.µÈOãCú{\u0095O¬\u0015G#^3yß\u0010Ñ+èÂúÝ\u008eô\u008e\u008f¬¦¼@D[\u0011GÌ¡,\u008a\u0017ó\u0012Ü~Åo.S\u0017\np¼Y¤B\u008f«\u008d\u0094÷ýúæ\u0091ÏÍ)>\u0012\u0006{\nd\u007fMo¶\u0018\u009feø\u0095á\u0091Ê®3®\u001cÊ\u0005ÐnáWì±\u0014\u009a\f\u0083,ìTÕE>u\u0000Fæ\u008eÍ·´¡\u009bÙ\u0082ÏiºPý7\u0017\u001eG\u0005$ì ÓSºJ¡a\u0088un\u0095U\u00ad<î#ß\nÍñïØþ¿\u001c¦\u001a\u008d.tf[GBA)p\u0010gö\u0098Ý\u0096Äª«Ì\u0000Cæ\u008eÍ°´ê\u009bÈ\u0082\u008biéPì7\f\u001eG\u00057ì!Ó\u0014ºO¡{\u0088rn\u0084Uº< #Ø\nÞñ»Ø§¿Y¦!\u008d\u0004t\u0007[QBu)f\u0010cö\u009dÝ\u0089Ä»«Ç\u0092\u008dyÏ`ÏG1.I\u0015/ü&ãEÊ\u0005±g\u0098k~\u0087e\u0095L´3Ð\u001aÙ\u0001óè¢\u0000Cæ\u008eÍ°´ê\u009bÈ\u0082\u008biéPì7\u0016\u001e\u0003\u0005vì&ÓAºP¡f\u0088nn\u009dUÿ<£#Ø\nÈñòØë¿\r¦\u0001\u008d8t([\u0015BV)v\u0010tö\u0094Ý\u008eÄº«Û\u0092\u008dy±`«G3.:\u0015\u0019ü#ãgÊP±u\u0098o~\u009be\u0095L©3\u009f\u001aý\u0001ÙèÇÏ[¶\u001d\u009d8\u0084;k\u0017RU9} q\u0006\u0087í\u0086Ô¾»·¢Á\u0089°¥ÉC\u0004h:\u0011`>B'\u0001Ìcõf\u0092\u009c»\u0089 üI¬vË\u001fÚ\u0004ì-äË\u0017ðu\u0099)\u0086R¯BTx}a\u001a\u0087\u0003\u008b(²Ñ¢þ\u009fçÜ\u008cüµþS\u001ex\u0004a0\u000eQ7\u0007Ü;Å!â¹\u008b°°\u0093Y©FíoÚ\u0014ÿ=åÛ\u0011À\u001fé#\u0096\u0015¿w¤SMMjÑ\u0013\u00898 !âÎÓ÷Ã\u009cë\u0085®£\u0010H\u0006q2\u001e>\u0007L,uÕkò\u009f\u009b\u009b\u0080µ©§V\u009c\u000b}í°Æ\u008e¿Ô\u0090ö\u0089µb×[Ò<2\u0015y\u000e\u001bç\u001eØm±pªI\u0083Qeº^Á7Ý(£\u0001ÛúöÓõ´#\u00ad\u0007\u0086\u001c\u007f\u0019PgIs\"Y\u001bEýïÖ\u008dÏµ Ë\u0099³rÕkÔL7%w\u001e\u0015÷\u0011è}ÁoºN\u0093Ru»n±GÀ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1421);
        f99043 = cArr;
        f99040 = -8306385183633512721L;
    }

    /* JADX INFO: renamed from: ﱟ */
    static /* synthetic */ void m93326(C13276r c13276r) {
        int i3 = f99042 + 81;
        f99041 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.m93321();
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ C13236ix m93327(C13276r c13276r) {
        int i3 = f99041 + 57;
        int i4 = i3 % 128;
        f99042 = i4;
        int i5 = i3 % 2;
        C13236ix c13236ix = c13276r.f99048;
        if (i5 == 0) {
            throw null;
        }
        f99041 = (i4 + 101) % 128;
        return c13236ix;
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ C13016at m93328(C13276r c13276r) {
        int i3 = f99041;
        f99042 = (i3 + 95) % 128;
        C13016at c13016at = c13276r.f99049;
        f99042 = (i3 + 87) % 128;
        return c13016at;
    }

    /* JADX INFO: renamed from: ﺙ */
    private synchronized boolean m93329() {
        boolean z2;
        int i3 = (f99042 + 71) % 128;
        f99041 = i3;
        z2 = this.f99055;
        int i4 = i3 + 81;
        f99042 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        return z2;
    }

    /* JADX INFO: renamed from: ﻏ */
    static /* synthetic */ C13002af m93330(C13276r c13276r) {
        int i3 = f99042 + 7;
        f99041 = i3 % 128;
        int i4 = i3 % 2;
        C13002af c13002af = c13276r.f99052;
        if (i4 == 0) {
            return c13002af;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    private synchronized C13008al m93331() {
        C13008al c13008al;
        int i3 = f99041;
        int i4 = i3 + 43;
        f99042 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        c13008al = this.f99060;
        int i5 = i3 + 67;
        f99042 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        throw th;
        return c13008al;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ C13231is m93332(C13276r c13276r) {
        int i3 = (f99042 + 11) % 128;
        f99041 = i3;
        C13231is c13231is = c13276r.f99051;
        int i4 = i3 + 105;
        f99042 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return c13231is;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m93333(Application application, String str, ISAdQualityConfig iSAdQualityConfig) {
        int i3 = f99042 + 95;
        f99041 = i3 % 128;
        int i4 = i3 % 2;
        m93363(application, null, str, iSAdQualityConfig);
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m93334(C13276r c13276r, Context context) {
        int i3 = f99041 + 69;
        f99042 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.m93353(context);
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m93335(C13276r c13276r, boolean z2) {
        int i3 = f99042 + 123;
        f99041 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.m93366(z2);
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private synchronized void m93336(boolean z2) {
        int i3 = f99042;
        this.f99059 = true;
        f99041 = (i3 + 73) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m93337(Context context) {
        try {
            context.registerReceiver(new BroadcastReceiver() { // from class: com.ironsource.adqualitysdk.sdk.i.r.1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    C13260ju.m93174(intent);
                }
            }, new IntentFilter(m93345((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1107, TextUtils.getTrimmedLength("") + 37, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18348)).intern()), null, C13278t.m93388());
            f99041 = (f99042 + 93) % 128;
        } catch (Throwable th) {
            C13270l.m93313(m93345((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 74, TextUtils.lastIndexOf("", '0', 0) + 13, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), m93345(1145 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 35 - View.MeasureSpec.getSize(0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private synchronized void m93338(boolean z2) {
        try {
            int i3 = f99042 + 27;
            f99041 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f99061 = z2;
                int i4 = 93 / 0;
            } else {
                this.f99061 = z2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m93339(C13276r c13276r) {
        f99042 = (f99041 + 5) % 128;
        boolean zM93329 = c13276r.m93329();
        int i3 = f99041 + 31;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
        return zM93329;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13002af m93340(C13276r c13276r, C13002af c13002af) {
        int i3 = (f99041 + 125) % 128;
        f99042 = i3;
        c13276r.f99052 = c13002af;
        int i4 = i3 + 45;
        f99041 = i4 % 128;
        if (i4 % 2 == 0) {
            return c13002af;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13007ak m93341(C13276r c13276r, C13007ak c13007ak) {
        int i3 = (f99042 + 3) % 128;
        f99041 = i3;
        c13276r.f99047 = c13007ak;
        int i4 = i3 + 119;
        f99042 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return c13007ak;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13008al m93342(C13276r c13276r) {
        f99041 = (f99042 + 91) % 128;
        C13008al c13008alM93331 = c13276r.m93331();
        int i3 = f99042 + 89;
        f99041 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13008alM93331;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13009am m93343(C13276r c13276r, C13009am c13009am) {
        int i3 = f99041;
        int i4 = i3 + 25;
        f99042 = i4 % 128;
        int i5 = i4 % 2;
        c13276r.f99045 = c13009am;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i3 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
        f99042 = i6 % 128;
        if (i6 % 2 != 0) {
            return c13009am;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13231is m93344(C13276r c13276r, C13231is c13231is) {
        int i3 = (f99041 + 65) % 128;
        f99042 = i3;
        c13276r.f99051 = c13231is;
        f99041 = (i3 + 35) % 128;
        return c13231is;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93345(int i3, int i4, char c3) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i4];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i4) {
                        cArr[i5] = (char) ((((long) f99043[i3 + i5]) ^ (((long) i5) * f99040)) ^ ((long) c3));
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
    private synchronized void m93346(ISAdQualityLogLevel iSAdQualityLogLevel) {
        try {
            int i3 = f99042;
            int i4 = i3 + 1;
            f99041 = i4 % 128;
            if (i4 % 2 != 0) {
                this.f99058 = iSAdQualityLogLevel;
                throw null;
            }
            this.f99058 = iSAdQualityLogLevel;
            int i5 = i3 + 55;
            f99041 = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m93347(C13276r c13276r, ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i3 = f99042 + 55;
        f99041 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.m93346(iSAdQualityLogLevel);
        if (i4 != 0) {
            throw null;
        }
        f99042 = (f99041 + 105) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private synchronized void m93348(boolean z2) {
        int i3 = f99041 + 45;
        f99042 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                m93372();
                throw null;
            }
            if (m93372()) {
                C13270l.m93307(m93345(74 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 12 - TextUtils.indexOf("", "", 0), (char) ((-1) - TextUtils.lastIndexOf("", '0'))).intern(), m93345(342 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 36 - (Process.myPid() >> 22), (char) ExpandableListView.getPackedPositionType(0L)).intern());
                return;
            }
            if (!m93324()) {
                f99041 = (f99042 + 29) % 128;
                C13270l.m93307(m93345((ViewConfiguration.getTapTimeout() >> 16) + 74, (ViewConfiguration.getScrollBarSize() >> 8) + 12, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m93345(View.combineMeasuredStates(0, 0) + 378, 59 - View.getDefaultSize(0, 0), (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern());
                f99041 = (f99042 + 105) % 128;
                return;
            }
            String strIntern = m93345(((byte) KeyEvent.getModifierMetaStateMask()) + 438, 28 - Color.red(0), (char) KeyEvent.keyCodeFromString("")).intern();
            if (z2) {
                StringBuilder sb = new StringBuilder();
                sb.append(strIntern);
                sb.append(m93345(TextUtils.indexOf((CharSequence) "", '0', 0) + 466, 25 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0))).intern());
                strIntern = sb.toString();
            }
            C13270l.m93295(m93345(MotionEvent.axisFromString("") + 75, 12 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) TextUtils.indexOf("", "")).intern(), strIntern);
            m93355(ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, strIntern);
            this.f99062 = true;
            AbstractC13011ao.m90959().mo90967();
            C13217ie.m92894(this.f99057).m92901();
            this.f99049.m91112();
            this.f99051.m92940();
            this.f99052.m90860();
            C13203hr.m92756();
        } catch (Exception e3) {
            C13262jw.m93195(m93345(Drawable.resolveOpacity(0, 0) + 74, TextUtils.indexOf("", "", 0) + 12, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)))).intern(), m93345(490 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 19, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 43153)).intern(), (Throwable) e3, true, false, true);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ ISAdQualityInitListener m93349(C13276r c13276r, ISAdQualityInitListener iSAdQualityInitListener) {
        int i3 = f99042 + 9;
        f99041 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.f99046 = iSAdQualityInitListener;
        if (i4 == 0) {
            return iSAdQualityInitListener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ C13236ix m93350(C13276r c13276r, C13236ix c13236ix) {
        int i3 = f99041 + 55;
        f99042 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.f99048 = c13236ix;
        if (i4 == 0) {
            int i5 = 67 / 0;
        }
        return c13236ix;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ C13244je m93351(C13276r c13276r, C13244je c13244je) {
        int i3 = f99041 + 73;
        f99042 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.f99053 = c13244je;
        if (i4 != 0) {
            return c13244je;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93352(Activity activity, String str, ISAdQualityConfig iSAdQualityConfig) {
        f99041 = (f99042 + 59) % 128;
        m93363(activity.getApplication(), activity, str, iSAdQualityConfig);
        int i3 = f99041 + 7;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93353(Context context) {
        f99042 = (f99041 + 75) % 128;
        String strM93074 = this.f99053.m93074(m93345((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 941, TextUtils.lastIndexOf("", '0') + 11, (char) (39663 - TextUtils.getOffsetAfter("", 0))).intern());
        if (TextUtils.isEmpty(strM93074)) {
            return;
        }
        new C13244je(context, m93345((KeyEvent.getMaxKeyCode() >> 16) + 950, 25 - TextUtils.indexOf("", ""), (char) Color.alpha(0)).intern(), m93345(974 - TextUtils.lastIndexOf("", '0', 0, 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 23, (char) ((Process.getThreadPriority(0) + 20) >> 6)).intern()).m93077(m93345((-16776276) - Color.rgb(0, 0, 0), View.MeasureSpec.getSize(0) + 10, (char) (39662 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), strM93074);
        this.f99053.m93076(m93345(940 - View.MeasureSpec.getMode(0), Color.green(0) + 10, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 39663)).intern());
        f99042 = (f99041 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93354(Context context, String str, boolean z2, boolean z3, boolean z4) {
        String strM90941 = m93331().m90941();
        m93331().m90943(str);
        if (str == null) {
            f99041 = (f99042 + 87) % 128;
            C13270l.m93307(m93345('z' - AndroidCharacter.getMirror('0'), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 11, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m93345(Gravity.getAbsoluteGravity(0, 0) + 680, 93 - TextUtils.getTrimmedLength(""), (char) (((Process.getThreadPriority(0) + 20) >> 6) + 63851)).intern());
        } else if (str.equals(m93345(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 774, TextUtils.getCapsMode("", 0, 0) + 17, (char) (51554 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)))).intern())) {
            String strIntern = m93345(73 - ExpandableListView.getPackedPositionChild(0L), 12 - TextUtils.indexOf("", "", 0), (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93345(TextUtils.lastIndexOf("", '0', 0) + 791, 41 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (47623 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).intern());
            sb.append(str);
            sb.append(m93345(830 - (ViewConfiguration.getTapTimeout() >> 16), TextUtils.indexOf("", "", 0, 0) + 77, (char) (Process.getGidForName("") + 25518)).intern());
            C13270l.m93307(strIntern, sb.toString());
        } else {
            String strIntern2 = m93345(Gravity.getAbsoluteGravity(0, 0) + 74, ExpandableListView.getPackedPositionGroup(0L) + 12, (char) ((Process.getThreadPriority(0) + 20) >> 6)).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m93345(View.resolveSizeAndState(0, 0, 0) + 907, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 32, (char) KeyEvent.normalizeMetaState(0)).intern());
            sb2.append(str);
            C13270l.m93297(strIntern2, sb2.toString());
        }
        AbstractC13011ao.m90959().mo90980(new AnonymousClass4(z2, context, z3, strM90941, z4));
        AbstractC13011ao.m90959().mo90979(context, m93331(), true);
        int i3 = f99042 + 55;
        f99041 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93355(final ISAdQualityInitError iSAdQualityInitError, final String str) {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.r.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13276r.m93314(C13276r.this) != null) {
                    C13276r.m93314(C13276r.this).adQualitySdkInitFailed(iSAdQualityInitError, str);
                    C13276r.m93349(C13276r.this, (ISAdQualityInitListener) null);
                }
            }
        });
        f99041 = (f99042 + 55) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93356(final ISAdQualityInitListener iSAdQualityInitListener, final ISAdQualityInitError iSAdQualityInitError, final String str) {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.r.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                ISAdQualityInitListener iSAdQualityInitListener2 = iSAdQualityInitListener;
                if (iSAdQualityInitListener2 != null) {
                    iSAdQualityInitListener2.adQualitySdkInitFailed(iSAdQualityInitError, str);
                }
            }
        });
        f99041 = (f99042 + 83) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m93357(C13276r c13276r) {
        f99041 = (f99042 + 5) % 128;
        c13276r.m93348(true);
        f99042 = (f99041 + 1) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m93358(C13276r c13276r, Context context) {
        f99041 = (f99042 + 15) % 128;
        c13276r.m93337(context);
        f99041 = (f99042 + 41) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ Context m93359(C13276r c13276r, Context context) {
        int i3 = (f99042 + 107) % 128;
        f99041 = i3;
        c13276r.f99057 = context;
        f99042 = (i3 + 45) % 128;
        return context;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ C13006aj m93360(C13276r c13276r) {
        int i3 = (f99042 + 11) % 128;
        f99041 = i3;
        C13006aj c13006aj = c13276r.f99056;
        f99042 = (i3 + 57) % 128;
        return c13006aj;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ C13016at m93361(C13276r c13276r, C13016at c13016at) {
        int i3 = f99041 + 91;
        int i4 = i3 % 128;
        f99042 = i4;
        int i5 = i3 % 2;
        c13276r.f99049 = c13016at;
        if (i5 == 0) {
            int i6 = 41 / 0;
        }
        int i7 = i4 + 119;
        f99041 = i7 % 128;
        if (i7 % 2 == 0) {
            return c13016at;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static C13276r m93362() {
        synchronized (C13276r.class) {
            try {
                if (f99044 == null) {
                    f99044 = new C13276r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f99044;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m93363(Application application, Activity activity, String str, @Nullable ISAdQualityConfig iSAdQualityConfig) {
        f99041 = (f99042 + 55) % 128;
        String strIntern = m93345(TextUtils.lastIndexOf("", '0', 0) + 75, Process.getGidForName("") + 13, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern();
        ISAdQualityConfig iSAdQualityConfigBuild = iSAdQualityConfig == null ? new ISAdQualityConfig.Builder().build() : iSAdQualityConfig;
        if (m93316()) {
            String strIntern2 = m93345((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 86, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 39, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 28900)).intern();
            C13270l.m93295(strIntern, strIntern2);
            m93356(iSAdQualityConfigBuild.getAdQualityInitListener(), ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED, strIntern2);
            return;
        }
        if (m93324()) {
            String strIntern3 = m93345((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 127, ((Process.getThreadPriority(0) + 20) >> 6) + 59, (char) (60199 - (Process.myPid() >> 22))).intern();
            C13270l.m93295(strIntern, strIntern3);
            m93356(iSAdQualityConfigBuild.getAdQualityInitListener(), ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED, strIntern3);
            return;
        }
        if (m93372()) {
            String strIntern4 = m93345(View.MeasureSpec.makeMeasureSpec(0, 0) + 185, TextUtils.getTrimmedLength("") + 48, (char) (TextUtils.indexOf("", "") + 32717)).intern();
            C13270l.m93307(strIntern, strIntern4);
            m93356(iSAdQualityConfigBuild.getAdQualityInitListener(), ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, strIntern4);
            return;
        }
        if (TextUtils.isEmpty(iSAdQualityConfigBuild.getUserId())) {
            f99042 = (f99041 + 73) % 128;
            if (iSAdQualityConfigBuild.isUserIdSet()) {
                String strIntern5 = m93345(ExpandableListView.getPackedPositionType(0L) + 233, 60 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (62559 - Color.red(0))).intern();
                C13270l.m93307(strIntern, strIntern5);
                m93356(iSAdQualityConfigBuild.getAdQualityInitListener(), ISAdQualityInitError.ILLEGAL_USER_ID, strIntern5);
                f99041 = (f99042 + 21) % 128;
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            String strIntern6 = m93345(ExpandableListView.getPackedPositionChild(0L) + 294, KeyEvent.normalizeMetaState(0) + 49, (char) View.MeasureSpec.getMode(0)).intern();
            C13270l.m93307(strIntern, strIntern6);
            m93356(iSAdQualityConfigBuild.getAdQualityInitListener(), ISAdQualityInitError.ILLEGAL_APP_KEY, strIntern6);
        } else {
            this.f99046 = iSAdQualityConfigBuild.getAdQualityInitListener();
            m93338(true);
            AbstractC13240ja.m93009().mo93013(application, activity);
            C13243jd.m93059().m93066();
            C13242jc.m93041().m93048();
            C13278t.m93381(new AnonymousClass2(iSAdQualityConfigBuild, str, application, activity));
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m93364(C13276r c13276r, Context context, String str) {
        f99042 = (f99041 + 107) % 128;
        c13276r.m93354(context, str, true, false, true);
        f99041 = (f99042 + 117) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m93365(C13276r c13276r, ISAdQualityInitError iSAdQualityInitError, String str) {
        int i3 = f99041 + 99;
        f99042 = i3 % 128;
        int i4 = i3 % 2;
        c13276r.m93355(iSAdQualityInitError, str);
        if (i4 == 0) {
            int i5 = 32 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private synchronized void m93366(boolean z2) {
        try {
            int i3 = f99041 + 1;
            int i4 = i3 % 128;
            f99042 = i4;
            if (i3 % 2 == 0) {
                this.f99055 = z2;
                int i5 = 6 / 0;
            } else {
                this.f99055 = z2;
            }
            f99041 = (i4 + 95) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0062, code lost:
    
        if (m93324() != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0064, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13276r.f99041 = (com.json.adqualitysdk.sdk.p209i.C13276r.f99042 + io.appmetrica.analytics.BuildConfig.API_LEVEL) % 128;
        com.json.adqualitysdk.sdk.p209i.C13270l.m93307(m93345(74 - (android.view.ViewConfiguration.getTouchSlop() >> 8), (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12, (char) (android.view.KeyEvent.getMaxKeyCode() >> 16)).intern(), m93345((android.view.ViewConfiguration.getEdgeSlop() >> 16) + 581, (android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16) + 65, (char) ((android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 59432)).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b8, code lost:
    
        if ((!android.text.TextUtils.isEmpty(r8)) == true) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ba, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13276r.f99041 = (com.json.adqualitysdk.sdk.p209i.C13276r.f99042 + 43) % 128;
        com.json.adqualitysdk.sdk.p209i.C13270l.m93307(m93345((android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 74, android.graphics.Color.green(0) + 12, (char) (android.view.ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), m93345((android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16) + 646, android.text.TextUtils.lastIndexOf("", '0', 0, 0) + 35, (char) ((android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16) + 10542)).intern());
        com.json.adqualitysdk.sdk.p209i.C13276r.f99041 = (com.json.adqualitysdk.sdk.p209i.C13276r.f99042 + 95) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x010d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x010e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (m93372() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (m93372() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13270l.m93307(m93345(android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 74, 12 - android.view.Gravity.getAbsoluteGravity(0, 0), (char) android.graphics.Color.blue(0)).intern(), m93345((android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 528, (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 52, (char) (60809 - android.graphics.ImageFormat.getBitsPerPixel(0))).intern());
     */
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m93367(String str) {
        int i3 = f99042 + 61;
        f99041 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 28 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    public void changeUserId(String str) {
        f99041 = (f99042 + 59) % 128;
        try {
            if (m93367(str)) {
                boolean zEquals = str.equals(m93331().m90941());
                boolean z2 = !zEquals;
                boolean zMo93015 = AbstractC13240ja.m93009().mo93015();
                if (!zEquals && !(!zMo93015)) {
                    int i3 = f99041 + 97;
                    f99042 = i3 % 128;
                    if (i3 % 2 == 0) {
                        this.f99052.m90862();
                        throw null;
                    }
                    this.f99052.m90862();
                }
                m93354(this.f99057, str, z2, true, zMo93015);
            }
        } catch (Exception e3) {
            String strIntern = m93345(74 - (ViewConfiguration.getScrollBarSize() >> 8), TextUtils.getCapsMode("", 0, 0) + 12, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()))).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93345(508 - Drawable.resolveOpacity(0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 21, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0))).intern());
            sb.append(str);
            C13262jw.m93195(strIntern, sb.toString(), (Throwable) e3, true, false, true);
        }
    }

    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    public void initialize(Context context, String str) {
        int i3 = f99041 + 19;
        f99042 = i3 % 128;
        int i4 = i3 % 2;
        initialize(context, str, null);
        if (i4 == 0) {
            throw null;
        }
        f99041 = (f99042 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    public void initialize(Context context, String str, ISAdQualityConfig iSAdQualityConfig) {
        if (context instanceof Application) {
            m93333((Application) context, str, iSAdQualityConfig);
            return;
        }
        if (context != null && (context.getApplicationContext() instanceof Application)) {
            m93333((Application) context.getApplicationContext(), str, iSAdQualityConfig);
            return;
        }
        if (!(context instanceof Activity)) {
            String strIntern = m93345((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 74 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1)).intern();
            C13270l.m93307(m93345((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 74, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 11, (char) (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), strIntern);
            this.f99046 = iSAdQualityConfig.getAdQualityInitListener();
            m93355(ISAdQualityInitError.EXCEPTION_ON_INIT, strIntern);
            f99041 = (f99042 + 73) % 128;
            return;
        }
        int i3 = f99042 + 19;
        f99041 = i3 % 128;
        if (i3 % 2 == 0) {
            m93352((Activity) context, str, iSAdQualityConfig);
        } else {
            m93352((Activity) context, str, iSAdQualityConfig);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x006b, code lost:
    
        if (m93324() != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006d, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13276r.f99041 = (com.json.adqualitysdk.sdk.p209i.C13276r.f99042 + 81) % 128;
        com.json.adqualitysdk.sdk.p209i.C13270l.m93307(m93345(74 - android.graphics.Color.green(0), (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 11, (char) (android.view.ViewConfiguration.getPressedStateDuration() >> 16)).intern(), m93345(1299 - android.text.TextUtils.getTrimmedLength(""), (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 72, (char) (android.graphics.Color.alpha(0) + 42378)).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00b9, code lost:
    
        r7.f99047.m90931(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00be, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (m93372() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (m93372() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13276r.f99041 = (com.json.adqualitysdk.sdk.p209i.C13276r.f99042 + 59) % 128;
        com.json.adqualitysdk.sdk.p209i.C13270l.m93307(m93345(73 - ((byte) android.view.KeyEvent.getModifierMetaStateMask()), (android.view.ViewConfiguration.getLongPressTimeout() >> 16) + 12, (char) (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m93345(android.graphics.Color.alpha(0) + 1232, 67 - ((android.os.Process.getThreadPriority(0) + 20) >> 6), (char) (android.view.ViewConfiguration.getJumpTapTimeout() >> 16)).intern());
     */
    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendCustomMediationRevenue(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        int i3 = f99041 + 77;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 91 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0069, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        r7.f99050 = r8;
        r8 = com.json.adqualitysdk.sdk.p209i.C13276r.f99041 + com.json.InterfaceC13347c3.d.b.f99518i;
        com.json.adqualitysdk.sdk.p209i.C13276r.f99042 = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0076, code lost:
    
        if ((r8 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        r8 = 41 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (m93372() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (m93372() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13276r.f99041 = (com.json.adqualitysdk.sdk.p209i.C13276r.f99042 + 33) % 128;
        com.json.adqualitysdk.sdk.p209i.C13270l.m93307(m93345((android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 75, 12 - android.text.TextUtils.indexOf("", "", 0), (char) (1 - (android.os.SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1)))).intern(), m93345((android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1179, android.graphics.Color.red(0) + 53, (char) android.graphics.Color.red(0)).intern());
     */
    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAdListener(ISAdQualityAdListener iSAdQualityAdListener) {
        int i3 = f99041 + 49;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 71 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    public void setSegment(final ISAdQualitySegment iSAdQualitySegment) {
        int i3 = f99042 + 105;
        f99041 = i3 % 128;
        if (i3 % 2 != 0) {
            m93372();
            throw null;
        }
        if (!m93372()) {
            C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.r.5

                /* JADX INFO: renamed from: ﻐ */
                private static int f99112 = 0;

                /* JADX INFO: renamed from: ﻛ */
                private static int f99113 = 1;

                /* JADX INFO: renamed from: ｋ */
                private static char[] f99114 = {'e', 199, 203, 230, 246, 238, 234, 230, 235, 227, 218, 210, 28, 'T', 'o', 'z', '|', 'u', 'q', 'p', 'y', 'y', 'v', 'v', 'O', 'U', '|', 'y', 'R', 'T', 'y', 'O', '@', 'R', 'V', 'D', 'W', 129, 'y', 'u', 'q', 'v', 'n', 'e', ']', 'U', 'Y', '?', '1', '1', 'U', '|', 't', 't', 'u', 'q', 'w', 'T', 'U', 'w', 'w', 'T', 'U', 'X', 'U', 'r', ']'};

                /* JADX INFO: renamed from: ｋ */
                private static String m93379(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
                    String str2;
                    Object bytes = str;
                    if (str != null) {
                        bytes = str.getBytes("ISO-8859-1");
                    }
                    byte[] bArr = (byte[]) bytes;
                    synchronized (C13158g.f98230) {
                        try {
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            int i6 = iArr[2];
                            int i7 = iArr[3];
                            char[] cArr = new char[i5];
                            System.arraycopy(f99114, i4, cArr, 0, i5);
                            if (bArr != null) {
                                char[] cArr2 = new char[i5];
                                C13158g.f98229 = 0;
                                char c3 = 0;
                                while (true) {
                                    int i8 = C13158g.f98229;
                                    if (i8 >= i5) {
                                        break;
                                    }
                                    if (bArr[i8] == 1) {
                                        cArr2[i8] = (char) (((cArr[i8] << 1) + 1) - c3);
                                    } else {
                                        cArr2[i8] = (char) ((cArr[i8] << 1) - c3);
                                    }
                                    c3 = cArr2[i8];
                                    C13158g.f98229 = i8 + 1;
                                }
                                cArr = cArr2;
                            }
                            if (i7 > 0) {
                                char[] cArr3 = new char[i5];
                                System.arraycopy(cArr, 0, cArr3, 0, i5);
                                int i9 = i5 - i7;
                                System.arraycopy(cArr3, 0, cArr, i9, i7);
                                System.arraycopy(cArr3, i7, cArr, 0, i9);
                            }
                            if (z2) {
                                char[] cArr4 = new char[i5];
                                C13158g.f98229 = 0;
                                while (true) {
                                    int i10 = C13158g.f98229;
                                    if (i10 >= i5) {
                                        break;
                                    }
                                    cArr4[i10] = cArr[(i5 - i10) - 1];
                                    C13158g.f98229 = i10 + 1;
                                }
                                cArr = cArr4;
                            }
                            if (i6 > 0) {
                                C13158g.f98229 = 0;
                                while (true) {
                                    int i11 = C13158g.f98229;
                                    if (i11 >= i5) {
                                        break;
                                    }
                                    cArr[i11] = (char) (cArr[i11] - iArr[2]);
                                    C13158g.f98229 = i11 + 1;
                                }
                            }
                            str2 = new String(cArr);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return str2;
                }

                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    if (!C13276r.m93317(C13276r.this)) {
                        C13270l.m93307(m93379("\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001", true, new int[]{0, 12, 128, 12}).intern(), m93379("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000", true, new int[]{12, 55, 11, 0}).intern());
                        return;
                    }
                    if (C13276r.m93315(C13276r.this) != null) {
                        f99113 = (f99112 + 85) % 128;
                        C13276r.m93315(C13276r.this).m90953(iSAdQualitySegment);
                    }
                    f99112 = (f99113 + 101) % 128;
                }
            });
            return;
        }
        C13270l.m93307(m93345((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 73, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 11, (char) Color.red(0)).intern(), m93345(1372 - (ViewConfiguration.getTapTimeout() >> 16), ((Process.getThreadPriority(0) + 20) >> 6) + 49, (char) (2878 - (KeyEvent.getMaxKeyCode() >> 16))).intern());
        int i4 = f99041 + 79;
        f99042 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    @Deprecated
    public void setUserConsent(boolean z2) {
        f99042 = (f99041 + 1) % 128;
        m93331().m90944(z2);
        int i3 = f99041 + 121;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 99 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.IronSourceAdQuality
    public synchronized void shutdown() {
        f99042 = (f99041 + 95) % 128;
        m93348(false);
        int i3 = f99041 + 101;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱡ */
    public final synchronized C13016at m93368() {
        C13016at c13016at;
        int i3 = f99042;
        c13016at = this.f99049;
        int i4 = i3 + 15;
        f99041 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        return c13016at;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final synchronized boolean m93369() {
        boolean z2;
        try {
            int i3 = f99041 + 25;
            f99042 = i3 % 128;
            if (i3 % 2 == 0) {
                z2 = this.f99054;
                int i4 = 15 / 0;
            } else {
                z2 = this.f99054;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z2;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized void m93370() {
        int i3 = f99041 + 43;
        f99042 = i3 % 128;
        if (i3 % 2 == 0) {
            m93372();
            throw null;
        }
        if (m93372()) {
            C13270l.m93307(m93345(View.resolveSize(0, 0) + 74, 12 - TextUtils.getOffsetBefore("", 0), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern(), m93345(999 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), TextUtils.getTrimmedLength("") + 60, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 37720)).intern());
            return;
        }
        if (m93324()) {
            C13270l.m93307(m93345(74 - TextUtils.indexOf("", "", 0), 12 - (Process.myTid() >> 22), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), m93345(TextUtils.getOffsetAfter("", 0) + 1059, 49 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (16082 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern());
            f99041 = (f99042 + 99) % 128;
            return;
        }
        this.f99054 = true;
        int i4 = f99042 + 77;
        f99041 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        } else {
            throw null;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ｋ */
    public final synchronized ISAdQualityLogLevel m93371() {
        ISAdQualityLogLevel iSAdQualityLogLevel;
        int i3 = (f99041 + 59) % 128;
        f99042 = i3;
        iSAdQualityLogLevel = this.f99058;
        int i4 = i3 + 65;
        f99041 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        return iSAdQualityLogLevel;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final synchronized boolean m93372() {
        boolean z2;
        int i3 = (f99041 + 75) % 128;
        f99042 = i3;
        z2 = this.f99062;
        f99041 = (i3 + 101) % 128;
        return z2;
    }
}
