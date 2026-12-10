package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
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
import com.json.adqualitysdk.sdk.ISAdQualityAdType;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ao */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC13011ao extends AnonymousClass1 {

    /* JADX INFO: renamed from: ﻐ */
    private static AbstractC13011ao f96487;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ao$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes12.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: ﻛ */
        private JSONObject f96488;

        /* JADX INFO: renamed from: ｋ */
        private C13012ap f96489;

        /* JADX INFO: renamed from: ト */
        public final C13012ap m90989() {
            return this.f96489;
        }

        /* JADX INFO: renamed from: リ */
        public final synchronized JSONObject m90990() {
            return this.f96488;
        }

        /* JADX INFO: renamed from: ﻐ */
        public synchronized void mo90991(JSONObject jSONObject) {
            this.f96488 = jSONObject;
        }

        /* JADX INFO: renamed from: ｋ */
        public final void m90992(C13012ap c13012ap) {
            this.f96489 = c13012ap;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ao$c */
    /* JADX INFO: loaded from: classes11.dex */
    public interface c {
        /* JADX INFO: renamed from: ﻐ */
        void mo90993();

        /* JADX INFO: renamed from: ﻛ */
        void mo90994();
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ao$e */
    /* JADX INFO: loaded from: classes13.dex */
    static class e extends AbstractC13011ao {

        /* JADX INFO: renamed from: ゥ */
        private static int f96490 = 1;

        /* JADX INFO: renamed from: ト */
        private static int f96491 = 0;

        /* JADX INFO: renamed from: ヶ */
        private static int f96494 = 78;

        /* JADX INFO: renamed from: 丫 */
        private static boolean f96495 = true;

        /* JADX INFO: renamed from: 乁 */
        private static boolean f96496 = true;

        /* JADX INFO: renamed from: 爫 */
        private boolean f96498;

        /* JADX INFO: renamed from: ﬤ */
        private boolean f96499;

        /* JADX INFO: renamed from: סּ */
        private C13006aj f96500;

        /* JADX INFO: renamed from: ףּ */
        private List f96501;

        /* JADX INFO: renamed from: ﭖ */
        private List<InterfaceC13014ar> f96502;

        /* JADX INFO: renamed from: ﭴ */
        private c f96503;

        /* JADX INFO: renamed from: ﭸ */
        private List<InterfaceC13014ar> f96504;

        /* JADX INFO: renamed from: ﮉ */
        private InterfaceC13014ar f96505;

        /* JADX INFO: renamed from: ﮌ */
        private boolean f96506;

        /* JADX INFO: renamed from: ﮐ */
        private C13019aw f96507;

        /* JADX INFO: renamed from: ﱟ */
        private C13013aq f96508;

        /* JADX INFO: renamed from: ﱡ */
        private Handler f96509;

        /* JADX INFO: renamed from: ﺙ */
        private C13015as f96510;

        /* JADX INFO: renamed from: ﻏ */
        private C13231is f96511;

        /* JADX INFO: renamed from: ﻐ */
        private final int f96512;

        /* JADX INFO: renamed from: ﻛ */
        private C13244je f96513;

        /* JADX INFO: renamed from: ｋ */
        private final int f96514;

        /* JADX INFO: renamed from: ﾇ */
        private final int f96515;

        /* JADX INFO: renamed from: ﾒ */
        private final int f96516;

        /* JADX INFO: renamed from: טּ */
        private static char[] f96497 = {179, 188, 196, 177, 193, 186, 178, 175, 191, 189, 187, '{', 192, 194, 130, 180, 183, 181, '|', 182, 160, 145, 147, 'n', 176, 162, 146};

        /* JADX INFO: renamed from: リ */
        private static char f96492 = 5;

        /* JADX INFO: renamed from: ヮ */
        private static char[] f96493 = {'e', 'm', 'd', 'c', 'g', 'l', 't', 's', 'n', 'i', 'p', 'a', 'b', 'r', 'k', '.', 'v', 'o', 'f', 'q', 'C', 'U', 'T', 'h', 'j'};

        public e() {
            super((byte) 0);
            m91003(null, null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u0083\u0082\u0081").intern();
            m91002(ExpandableListView.getPackedPositionType(0L) + 3, (byte) (ExpandableListView.getPackedPositionChild(0L) + InterfaceC13347c3.d.b.f99517h), "\u0001\u0002Ñ").intern();
            m91002(4 - TextUtils.getTrimmedLength(""), (byte) (18 - (Process.myTid() >> 22)), "\u0004\u0000\u0006\u0007").intern();
            m91002(4 - (Process.myTid() >> 22), (byte) (10 - (ViewConfiguration.getLongPressTimeout() >> 16)), "\u0002\b\u0006\u0007").intern();
            m91002((ViewConfiguration.getKeyRepeatDelay() >> 16) + 4, (byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 21), "\t\u0005\u0005\u000f").intern();
            m91002(4 - (Process.myPid() >> 22), (byte) (52 - TextUtils.indexOf((CharSequence) "", '0')), "\u0010\u000b\u0007\u000b").intern();
            m91003(null, null, (ViewConfiguration.getEdgeSlop() >> 16) + 127, "\u0087\u0086\u0085\u0084").intern();
            m91003(null, null, TextUtils.lastIndexOf("", '0', 0, 0) + 128, "\u0087\u0086\u0085").intern();
            m91003(null, null, KeyEvent.getDeadChar(0, 0) + 127, "\u0085\u0089\u0088\u0085").intern();
            TimeUnit timeUnit = TimeUnit.HOURS;
            timeUnit.toMillis(24L);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            this.f96514 = (int) timeUnit2.toMillis(5L);
            this.f96516 = (int) timeUnit.toMillis(12L);
            this.f96515 = (int) timeUnit2.toMillis(3L);
            this.f96512 = (int) timeUnit2.toMillis(10L);
            this.f96501 = null;
            this.f96498 = false;
        }

        /* JADX INFO: renamed from: Ύ */
        private synchronized void m90995() {
            try {
                int i3 = f96490 + 39;
                f96491 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                Handler handler = this.f96509;
                if (handler != null) {
                    handler.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.1
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            e.this.m91013(true);
                            if (e.m90998(e.this) != null) {
                                e.m90998(e.this).mo90864();
                            }
                            Iterator it = new ArrayList(e.m91000(e.this)).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC13014ar) it.next()).mo90864();
                            }
                            e.m91000(e.this).clear();
                            Iterator it2 = new ArrayList(e.m91004(e.this)).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC13014ar) it2.next()).mo90864();
                            }
                        }
                    });
                }
                int i4 = f96490 + 15;
                f96491 = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 11 / 0;
                    return;
                }
                return;
            } catch (Throwable th) {
                throw th;
            }
            throw th;
        }

        /* JADX INFO: renamed from: く */
        private JSONObject m90996() {
            String strM93074;
            int i3 = f96491 + 51;
            f96490 = i3 % 128;
            if (i3 % 2 != 0 ? (strM93074 = this.f96513.m93074(m91003(null, null, 127 - (ViewConfiguration.getJumpTapTimeout() >> 16), "\u0081\u0094\u0084\u0088\u0084\u0093\u0092\u0091\u0090\u0082\u008a\u0084\u008d").intern())) != null : (strM93074 = this.f96513.m93074(m91003(null, null, 20 >>> (ViewConfiguration.getJumpTapTimeout() / 82), "\u0081\u0094\u0084\u0088\u0084\u0093\u0092\u0091\u0090\u0082\u008a\u0084\u008d").intern())) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(strM93074);
                    f96490 = (f96491 + 45) % 128;
                    return jSONObject;
                } catch (JSONException unused) {
                }
            }
            return new JSONObject();
        }

        /* JADX INFO: renamed from: ﺙ */
        static /* synthetic */ Handler m90997(e eVar) {
            int i3 = (f96490 + 19) % 128;
            f96491 = i3;
            Handler handler = eVar.f96509;
            f96490 = (i3 + 43) % 128;
            return handler;
        }

        /* JADX INFO: renamed from: ﻏ */
        static /* synthetic */ InterfaceC13014ar m90998(e eVar) {
            int i3 = (f96490 + 47) % 128;
            f96491 = i3;
            InterfaceC13014ar interfaceC13014ar = eVar.f96505;
            int i4 = i3 + 83;
            f96490 = i4 % 128;
            if (i4 % 2 != 0) {
                return interfaceC13014ar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ */
        static /* synthetic */ InterfaceC13014ar m90999(e eVar, InterfaceC13014ar interfaceC13014ar) {
            int i3 = f96491 + 123;
            f96490 = i3 % 128;
            int i4 = i3 % 2;
            eVar.f96505 = interfaceC13014ar;
            if (i4 == 0) {
                int i5 = 7 / 0;
            }
            return interfaceC13014ar;
        }

        /* JADX INFO: renamed from: ﻐ */
        static /* synthetic */ List m91000(e eVar) {
            int i3 = (f96491 + 43) % 128;
            f96490 = i3;
            List<InterfaceC13014ar> list = eVar.f96504;
            int i4 = i3 + 13;
            f96491 = i4 % 128;
            if (i4 % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ */
        static /* synthetic */ C13244je m91001(e eVar) {
            int i3 = f96491;
            f96490 = (i3 + 91) % 128;
            C13244je c13244je = eVar.f96513;
            f96490 = (i3 + 35) % 128;
            return c13244je;
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m91002(int i3, byte b3, String str) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13185h.f98353) {
                try {
                    char[] cArr2 = f96493;
                    char c3 = f96492;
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
                    str2 = new String(cArr3);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m91003(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                    char[] cArr2 = f96497;
                    int i4 = f96494;
                    if (f96495) {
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
                    if (f96496) {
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

        /* JADX INFO: renamed from: ｋ */
        static /* synthetic */ List m91004(e eVar) {
            int i3 = f96490;
            int i4 = i3 + 19;
            f96491 = i4 % 128;
            int i5 = i4 % 2;
            List<InterfaceC13014ar> list = eVar.f96502;
            if (i5 != 0) {
                throw null;
            }
            int i6 = i3 + 13;
            f96491 = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 87 / 0;
            }
            return list;
        }

        /* JADX INFO: renamed from: ﾇ */
        static /* synthetic */ c m91005(e eVar) {
            int i3 = f96490;
            int i4 = i3 + 77;
            f96491 = i4 % 128;
            int i5 = i4 % 2;
            c cVar = eVar.f96503;
            if (i5 != 0) {
                throw null;
            }
            int i6 = i3 + 123;
            f96491 = i6 % 128;
            if (i6 % 2 == 0) {
                return cVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ */
        private static void m91006(JSONObject jSONObject, long j3) {
            if (jSONObject.has(m91002(((Process.getThreadPriority(0) + 20) >> 6) + 3, (byte) (KeyEvent.getDeadChar(0, 0) + 58), "\b\u0007\u00ad").intern())) {
                f96491 = (f96490 + 31) % 128;
                try {
                    jSONObject.put(m91002(3 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (byte) ((ViewConfiguration.getTapTimeout() >> 16) + 58), "\b\u0007\u00ad").intern(), jSONObject.optLong(m91002(3 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (byte) (57 - ((byte) KeyEvent.getModifierMetaStateMask())), "\b\u0007\u00ad").intern()) + (j3 / 2));
                    return;
                } catch (JSONException unused) {
                }
            }
            int i3 = f96491 + 93;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: ﾒ */
        static /* synthetic */ void m91007(e eVar) {
            int i3 = f96491 + 75;
            f96490 = i3 % 128;
            int i4 = i3 % 2;
            eVar.m90995();
            if (i4 == 0) {
                throw null;
            }
            f96491 = (f96490 + 97) % 128;
        }

        /* JADX INFO: renamed from: ﾒ */
        static /* synthetic */ void m91008(JSONObject jSONObject, long j3) {
            int i3 = f96490 + 121;
            f96491 = i3 % 128;
            int i4 = i3 % 2;
            m91006(jSONObject, j3);
            if (i4 != 0) {
                throw null;
            }
            int i5 = f96490 + InterfaceC13347c3.d.b.f99513d;
            f96491 = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: っ */
        public final synchronized C13231is m91009() {
            C13231is c13231is;
            int i3 = f96491;
            int i4 = i3 + 31;
            f96490 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            c13231is = this.f96511;
            f96490 = (i3 + 65) % 128;
            return c13231is;
        }

        /* JADX INFO: renamed from: へ */
        public final int m91010() {
            f96490 = (f96491 + 19) % 128;
            int iOptInt = m90990().optInt(m91003(null, null, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, "\u008e\u0088\u0084").intern(), this.f96516);
            f96490 = (f96491 + 55) % 128;
            return iOptInt;
        }

        /* JADX INFO: renamed from: ゥ */
        public final int m91011() {
            JSONObject jSONObjectM90990;
            String strM91002;
            int i3 = f96491 + InterfaceC13347c3.d.b.f99513d;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                jSONObjectM90990 = m90990();
                strM91002 = m91002(3 >>> (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (byte) (18 >> (ViewConfiguration.getFadingEdgeLength() + 18)), "\b\u0012¼");
            } else {
                jSONObjectM90990 = m90990();
                strM91002 = m91002((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2, (byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 72), "\b\u0012¼");
            }
            return jSONObjectM90990.optInt(strM91002.intern(), this.f96514);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ヮ */
        public final int mo90960() {
            int iOptInt;
            synchronized (this) {
                iOptInt = m90990().optInt(m91003(null, null, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u0087\u0086\u0085").intern(), 100);
            }
            return iOptInt;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ヶ */
        public final boolean mo90961() throws UnsupportedEncodingException {
            JSONObject jSONObjectM90990;
            String strM91003;
            int i3 = f96491 + InterfaceC13347c3.d.b.f99518i;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                jSONObjectM90990 = m90990();
                strM91003 = m91003(null, null, 5 % (ViewConfiguration.getDoubleTapTimeout() % 80), "\u0087\u0086\u0085\u0084");
            } else {
                jSONObjectM90990 = m90990();
                strM91003 = m91003(null, null, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, "\u0087\u0086\u0085\u0084");
            }
            return jSONObjectM90990.optBoolean(strM91003.intern());
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: 丫 */
        public final long mo90962() {
            f96490 = (f96491 + 29) % 128;
            String strM93074 = this.f96513.m93074(m91002((Process.myTid() >> 22) + 37, (byte) ((ViewConfiguration.getPressedStateDuration() >> 16) + 60), "\u0007\u000f\t\u0003\u0010\n\u0004\u0011\u0014\n\f\u0006\u0005\u0015\u0012\u0007\u0005\u0003\u0001\b\u0012\f\u0014\u000b\u0001\f\u0005\u0001\u0018\u0007\u0002\u0001\b\u0007\u0010\u0006¬").intern());
            long j3 = !TextUtils.isEmpty(strM93074) ? Long.parseLong(strM93074) : 0L;
            f96490 = (f96491 + 63) % 128;
            return j3;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: 乁 */
        public final boolean mo90963() {
            JSONObject jSONObjectM90990;
            int maximumFlingVelocity;
            int i3 = f96491 + InterfaceC13347c3.d.b.f99513d;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                jSONObjectM90990 = m90990();
                maximumFlingVelocity = InterfaceC13347c3.d.b.f99513d >>> (ViewConfiguration.getMaximumFlingVelocity() + 87);
            } else {
                jSONObjectM90990 = m90990();
                maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 127;
            }
            boolean zOptBoolean = jSONObjectM90990.optBoolean(m91003(null, null, maximumFlingVelocity, "\u0085\u0089\u0088\u0085").intern());
            f96490 = (f96491 + 121) % 128;
            return zOptBoolean;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0019  */
        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: 爫 */
        public final List mo90964() {
            int i3 = f96491 + 125;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 10 / 0;
                if (this.f96501 == null) {
                    this.f96501 = C13263jx.m93211(m90990().optJSONArray(m91002(4 - View.getDefaultSize(0, 0), (byte) (53 - ((Process.getThreadPriority(0) + 20) >> 6)), "\u0010\u000b\u0007\u000b").intern()), new C13263jx.d<ISAdQualityAdType>() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.7
                        @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.d
                        /* JADX INFO: renamed from: ﾇ */
                        public final /* synthetic */ ISAdQualityAdType mo91018(JSONArray jSONArray, int i5) {
                            return ISAdQualityAdType.fromInt(jSONArray.optInt(i5));
                        }
                    });
                }
            } else if (this.f96501 == null) {
                this.f96501 = C13263jx.m93211(m90990().optJSONArray(m91002(4 - View.getDefaultSize(0, 0), (byte) (53 - ((Process.getThreadPriority(0) + 20) >> 6)), "\u0010\u000b\u0007\u000b").intern()), new C13263jx.d<ISAdQualityAdType>() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.7
                    @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.d
                    /* JADX INFO: renamed from: ﾇ */
                    public final /* synthetic */ ISAdQualityAdType mo91018(JSONArray jSONArray, int i5) {
                        return ISAdQualityAdType.fromInt(jSONArray.optInt(i5));
                    }
                });
            }
            List list = this.f96501;
            int i5 = f96491 + 119;
            f96490 = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﬤ */
        public final JSONObject mo90965() {
            JSONObject jSONObjectM91026;
            if (m90989() == null) {
                f96491 = (f96490 + 53) % 128;
                return null;
            }
            int i3 = f96490 + 61;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                jSONObjectM91026 = m90989().m91026();
                int i4 = 95 / 0;
            } else {
                jSONObjectM91026 = m90989().m91026();
            }
            f96490 = (f96491 + 17) % 128;
            return jSONObjectM91026;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: טּ */
        public final String mo90966() {
            f96491 = (f96490 + 93) % 128;
            if (m90990() == null) {
                return null;
            }
            String strOptString = m90990().optString(m91003(null, null, 126 - TextUtils.lastIndexOf("", '0', 0, 0), "\u008e\u0087\u008e\u0087").intern());
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = m90989().m91025();
                f96491 = (f96490 + 69) % 128;
            }
            int i3 = f96490 + 107;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 31 / 0;
            }
            return strOptString;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: סּ */
        public final synchronized void mo90967() {
            this.f96509.removeCallbacksAndMessages(null);
            this.f96509 = null;
            C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.4
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    e.m91000(e.this).clear();
                    e.m91004(e.this).clear();
                    e.m90999(e.this, null);
                }
            });
            f96490 = (f96491 + 35) % 128;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ףּ */
        public final int mo90968() {
            f96491 = (f96490 + 121) % 128;
            int iOptInt = m90990().optInt(m91002((ViewConfiguration.getTapTimeout() >> 16) + 4, (byte) (MotionEvent.axisFromString("") + 11), "\u0002\b\u0006\u0007").intern(), this.f96512);
            int i3 = f96490 + 31;
            f96491 = i3 % 128;
            if (i3 % 2 == 0) {
                return iOptInt;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﭖ */
        public final String mo90969() {
            JSONObject jSONObjectM90990;
            int iGreen;
            int i3 = f96490 + 113;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                jSONObjectM90990 = m90990();
                iGreen = 81 - Color.green(1);
            } else {
                jSONObjectM90990 = m90990();
                iGreen = Color.green(0) + 127;
            }
            String strOptString = jSONObjectM90990.optString(m91003(null, null, iGreen, "\u0083\u0082\u0081").intern());
            int i4 = f96491 + 35;
            f96490 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 46 / 0;
            }
            return strOptString;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﭴ */
        public final C13015as mo90970() {
            int i3 = (f96490 + 97) % 128;
            f96491 = i3;
            C13015as c13015as = this.f96510;
            f96490 = (i3 + BuildConfig.API_LEVEL) % 128;
            return c13015as;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﭸ */
        public final C13013aq mo90971() {
            C13013aq c13013aq;
            int i3 = f96491 + 123;
            int i4 = i3 % 128;
            f96490 = i4;
            if (i3 % 2 == 0) {
                c13013aq = this.f96508;
                int i5 = 44 / 0;
            } else {
                c13013aq = this.f96508;
            }
            f96491 = (i4 + 107) % 128;
            return c13013aq;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﮉ */
        public final int mo90972() {
            JSONObject jSONObjectM90990;
            String strM91002;
            int i3 = f96490 + 121;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                jSONObjectM90990 = m90990();
                strM91002 = m91002(3 % (ViewConfiguration.getTouchSlop() % 51), (byte) (ExpandableListView.getPackedPositionType(1L) * 78), "\u0004\u0000\u0006\u0007");
            } else {
                jSONObjectM90990 = m90990();
                strM91002 = m91002(4 - (ViewConfiguration.getTouchSlop() >> 8), (byte) (ExpandableListView.getPackedPositionType(0L) + 18), "\u0004\u0000\u0006\u0007");
            }
            int iOptInt = jSONObjectM90990.optInt(strM91002.intern(), this.f96515);
            int i4 = f96491 + 105;
            f96490 = i4 % 128;
            if (i4 % 2 != 0) {
                return iOptInt;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﮌ */
        public final C13019aw mo90973() {
            int i3 = f96490 + 27;
            f96491 = i3 % 128;
            if (i3 % 2 == 0) {
                return this.f96507;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﮐ */
        public final synchronized boolean mo90974() {
            boolean z2;
            int i3 = f96491;
            z2 = this.f96506;
            f96490 = (i3 + 91) % 128;
            return z2;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﱟ */
        public final boolean mo90975() {
            boolean z2;
            int i3 = f96491;
            int i4 = i3 + 29;
            f96490 = i4 % 128;
            if (i4 % 2 == 0) {
                z2 = this.f96499;
                int i5 = 44 / 0;
            } else {
                z2 = this.f96499;
            }
            f96490 = (i3 + 9) % 128;
            return z2;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﱡ */
        public final double mo90976() {
            JSONObject jSONObjectM90990;
            int absoluteGravity;
            byte bMakeMeasureSpec;
            int i3 = f96491 + 29;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                jSONObjectM90990 = m90990();
                absoluteGravity = 5 >> Gravity.getAbsoluteGravity(1, 1);
                bMakeMeasureSpec = (byte) (38 / View.MeasureSpec.makeMeasureSpec(0, 0));
            } else {
                jSONObjectM90990 = m90990();
                absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 4;
                bMakeMeasureSpec = (byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 22);
            }
            return jSONObjectM90990.optDouble(m91002(absoluteGravity, bMakeMeasureSpec, "\t\u0005\u0005\u000f").intern(), 1.0d);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﺙ */
        public final double mo90977() {
            f96490 = (f96491 + 67) % 128;
            double dOptDouble = m90990().optDouble(m91002(3 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) (TextUtils.indexOf("", "") + 123), "\u0005\u0001ë").intern(), 5.0d);
            int i3 = f96490 + 101;
            f96491 = i3 % 128;
            if (i3 % 2 == 0) {
                return dOptDouble;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﻏ */
        public final int mo90978() {
            f96491 = (f96490 + 125) % 128;
            C13012ap c13012apM90989 = m90989();
            if (c13012apM90989 == null) {
                return 3000;
            }
            int iM91024 = c13012apM90989.m91024();
            f96490 = (f96491 + 27) % 128;
            return iM91024;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﻐ */
        public final void mo90979(final Context context, final C13008al c13008al, boolean z2) {
            f96490 = (f96491 + 83) % 128;
            if (z2) {
                C13278t.m93382(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.5
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        if (!e.this.m91009().m92941().m92961()) {
                            e.m91005(e.this).mo90994();
                        } else {
                            if (e.this.mo90974()) {
                                return;
                            }
                            e.m91005(e.this).mo90993();
                        }
                    }
                }, AbstractC13011ao.m90959().mo90972());
            }
            m91013(false);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new C13258js(context, c13008al, mo90962()).mo90806(new JSONObject(), m91009().m92941().m92961(), true, false);
            } catch (JSONException e3) {
                C13270l.m93303(m91003(null, null, Color.argb(0, 0, 0, 0) + 127, "\u0092\u0091\u0090\u0082\u008a\u0096\u0081\u008e\u008a\u008b\u0081\u0095").intern(), m91003(null, null, 128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\u008e\u0082\u0081\u0083\u0081\u0098\u0081\u0085\u0088\u0099\u0098\u0092\u0082\u0091\u008e\u0088\u0081\u008d\u0084\u0098\u008d\u008a\u008d\u008d\u0097").intern(), e3);
            }
            m91009().m92942(this.f96500.m90918(m91003(null, null, 127 - (ViewConfiguration.getTapTimeout() >> 16), "\u008e\u0091\u0082\u0091").intern()), jSONObject, new InterfaceC13233iu() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.3

                /* JADX INFO: renamed from: ﭴ */
                private static int f96520 = 0;

                /* JADX INFO: renamed from: ﭸ */
                private static short[] f96521 = null;

                /* JADX INFO: renamed from: ﮉ */
                private static byte[] f96522 = {-88, Ascii.f52489SI, -14, 9, Ascii.f52490SO, -35, 47, 0, -12, -13, -7, -30, -71, -35, -16, Ascii.f52480CR, -10, -15, 2, 77, -78, -15, -31, 3, 10, Ascii.f52482FF, -16, -3, 92, -87, 3, Ascii.f52490SO, -7, 1, -3, Ascii.f52490SO, 0, Ascii.f52482FF, Ascii.f52490SO, -32, 44, -96, -80, 94, -72, -87, 73, -79, -74, 74, -127, 115, 74, -73, 76, 75, -72, 69};

                /* JADX INFO: renamed from: ﮌ */
                private static int f96523 = 1;

                /* JADX INFO: renamed from: ﮐ */
                private static char f96524 = 19533;

                /* JADX INFO: renamed from: ﱟ */
                private static int f96525 = 355829165;

                /* JADX INFO: renamed from: ﱡ */
                private static char f96526 = 38191;

                /* JADX INFO: renamed from: ﺙ */
                private static int f96527 = 100;

                /* JADX INFO: renamed from: ﻏ */
                private static int f96528 = 1001399524;

                /* JADX INFO: renamed from: ﻛ */
                private static char f96529 = 48528;

                /* JADX INFO: renamed from: ｋ */
                private static char f96530 = 2682;

                /* JADX INFO: renamed from: ﻐ */
                private void m91015(int i3) {
                    synchronized (e.this) {
                        try {
                            if (e.m90997(e.this) != null) {
                                C13278t.m93390(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.3.2
                                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                    /* JADX INFO: renamed from: ｋ */
                                    public final void mo90808() {
                                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                        e.this.mo90979(context, c13008al, false);
                                    }
                                }, i3);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }

                /* JADX INFO: renamed from: ﻛ */
                private static String m91016(int i3, int i4, int i5, short s2, byte b3) {
                    String string;
                    synchronized (C13271m.f99031) {
                        try {
                            StringBuilder sb = new StringBuilder();
                            int i6 = f96527;
                            int i7 = i5 + i6;
                            int i8 = i7 == -1 ? 1 : 0;
                            if (i8 != 0) {
                                byte[] bArr = f96522;
                                i7 = bArr != null ? (byte) (bArr[f96525 + i4] + i6) : (short) (f96521[f96525 + i4] + i6);
                            }
                            if (i7 > 0) {
                                C13271m.f99036 = ((i4 + i7) - 2) + f96525 + i8;
                                C13271m.f99032 = b3;
                                char c3 = (char) (i3 + f96528);
                                C13271m.f99033 = c3;
                                sb.append(c3);
                                C13271m.f99035 = C13271m.f99033;
                                C13271m.f99034 = 1;
                                while (C13271m.f99034 < i7) {
                                    byte[] bArr2 = f96522;
                                    if (bArr2 != null) {
                                        int i9 = C13271m.f99036;
                                        C13271m.f99036 = i9 - 1;
                                        C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                                    } else {
                                        short[] sArr = f96521;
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

                /* JADX INFO: renamed from: ﾇ */
                private static String m91017(String str, int i3) {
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
                                        char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f96526)) ^ ((c4 >>> 5) + f96524)));
                                        cArr3[1] = c5;
                                        cArr3[0] = (char) (c4 - (((c5 >>> 5) + f96529) ^ ((c5 + i5) ^ ((c5 << 4) + f96530))));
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

                @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13233iu
                /* JADX INFO: renamed from: ﻛ */
                public final void mo90875(C13229iq c13229iq, String str) {
                    int iM92920;
                    f96520 = (f96523 + 117) % 128;
                    if (c13229iq != null) {
                        iM92920 = c13229iq.m92919().m92920();
                        f96520 = (f96523 + 117) % 128;
                    } else {
                        iM92920 = -1;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(m91017("\u0c54Ⅻ猄⸔ﶫℓ尵ꖮꞖ\ue4fe\uf559䝤㻌︌诅떝퐽眲轸\uec60괯Ỡ猄⸔슢庥찯瘘孊\uf498蠣즽즄䲮", ExpandableListView.getPackedPositionGroup(0L) + 34).intern());
                    sb.append(iM92920);
                    C13270l.m93307(m91016(View.resolveSize(0, 0) - 1001399442, (-355829165) - TextUtils.getOffsetBefore("", 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 101, (short) View.combineMeasuredStates(0, 0), (byte) ((-14) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern(), sb.toString());
                    if (iM92920 != 403) {
                        f96523 = (f96520 + 99) % 128;
                        m91015(e.this.m91011());
                        f96523 = (f96520 + 41) % 128;
                    }
                }

                @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13233iu
                /* JADX INFO: renamed from: ﾒ */
                public final void mo90876(C13229iq c13229iq) {
                    f96523 = (f96520 + 67) % 128;
                    try {
                        int iM92920 = c13229iq.m92919().m92920();
                        String strM92921 = c13229iq.m92919().m92921();
                        if (iM92920 < 200 || iM92920 > 299) {
                            mo90875(c13229iq, strM92921);
                            return;
                        }
                        JSONObject jSONObjectM92918 = c13229iq.m92918();
                        if (jSONObjectM92918.optBoolean(m91017("▴ᮻꁧꥬ", (ViewConfiguration.getPressedStateDuration() >> 16) + 3).intern())) {
                            f96520 = (f96523 + 83) % 128;
                            C13276r.m93362().m93370();
                        }
                        C13270l.m93308(m91016((-1001399442) - (ViewConfiguration.getDoubleTapTimeout() >> 16), (-355829165) - View.MeasureSpec.getMode(0), TextUtils.getOffsetBefore("", 0) - 101, (short) (Process.getGidForName("") + 1), (byte) ((-15) - (ViewConfiguration.getLongPressTimeout() >> 16))).intern(), m91016(TextUtils.lastIndexOf("", '0', 0) - 1001399440, (Process.myTid() >> 22) - 355829153, (-101) - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (short) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 13)).intern(), jSONObjectM92918);
                        JSONObject jSONObjectM93199 = C13263jx.m93199(jSONObjectM92918);
                        e.this.m91012(jSONObjectM93199.optLong(m91016((-1001399416) - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (-355829124) - TextUtils.getTrimmedLength(""), (-100) - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (short) TextUtils.getCapsMode("", 0, 0), (byte) ((ViewConfiguration.getTouchSlop() >> 8) + 79)).intern(), 0L));
                        jSONObjectM93199.remove(m91017("暀ƿ躑㐳", 3 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern());
                        e.m91001(e.this).m93080(m91016(KeyEvent.normalizeMetaState(0) - 1001399410, KeyEvent.getDeadChar(0, 0) - 355829120, Color.red(0) - 101, (short) View.MeasureSpec.getSize(0), (byte) ((-76) - Color.argb(0, 0, 0, 0))).intern(), jSONObjectM93199.toString(), null);
                        jSONObjectM92918.put(m91017("菱鏙", 2 - Drawable.resolveOpacity(0, 0)).intern(), C13255jp.m93128());
                        jSONObjectM92918.put(m91017("갹ﵔ", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 2).intern(), C13255jp.m93129());
                        e.m91008(jSONObjectM92918, c13229iq.m92916());
                        e.this.mo90991(jSONObjectM92918);
                        e.m91007(e.this);
                        m91015(e.this.m91010());
                    } catch (Exception e4) {
                        C13262jw.m93191(m91016(((byte) KeyEvent.getModifierMetaStateMask()) - 1001399441, (KeyEvent.getMaxKeyCode() >> 16) - 355829165, TextUtils.getOffsetBefore("", 0) - 101, (short) (ImageFormat.getBitsPerPixel(0) + 1), (byte) ((-16) - TextUtils.lastIndexOf("", '0'))).intern(), m91017("\u0c54Ⅻ猄⸔ﶫℓ\udebbゲﱐ陷\uf559䝤㻌︌뭦쳕蛤ꊚఝ\udf69\uf5d5磝\uf7eb室랷ﲌ㻌︌ᖛဵ\uf7eb室", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 31).intern(), e4, false, true);
                    }
                }
            });
            int i3 = f96490 + 27;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﻐ */
        public final void mo90980(final InterfaceC13014ar interfaceC13014ar) {
            int i3 = f96490 + InterfaceC13347c3.d.b.f99518i;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            Handler handler = this.f96509;
            if (handler != null) {
                handler.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.2
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        e.m91004(e.this).add(interfaceC13014ar);
                        if (e.this.mo90974()) {
                            interfaceC13014ar.mo90864();
                        }
                    }
                });
                f96490 = (f96491 + 25) % 128;
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao.AnonymousClass1
        /* JADX INFO: renamed from: ﻐ */
        public final synchronized void mo90991(JSONObject jSONObject) {
            f96491 = (f96490 + 15) % 128;
            super.mo90991(jSONObject);
            this.f96507.mo90991(jSONObject);
            this.f96508.mo90991(jSONObject);
            this.f96510.mo90991(jSONObject);
            int i3 = f96491 + 69;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﻐ */
        public final boolean mo90981() {
            f96491 = (f96490 + 71) % 128;
            boolean zOptBoolean = m90990().optBoolean(m91003(null, null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\u0085\u0090\u0081").intern(), false);
            int i3 = f96490 + 21;
            f96491 = i3 % 128;
            if (i3 % 2 == 0) {
                return zOptBoolean;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﻛ */
        public final Map<String, C13018av> mo90982() {
            Map<String, C13018av> map = new HashMap<>();
            try {
                String strOptString = m90990().optString(m91003(null, null, 127 - ExpandableListView.getPackedPositionGroup(0L), "\u0085\u0084\u0087").intern());
                if (!TextUtils.isEmpty(strOptString)) {
                    map = C13263jx.m93197(new JSONObject(strOptString), new C13263jx.e<C13018av>() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.10
                        @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
                        /* JADX INFO: renamed from: ｋ */
                        public final /* synthetic */ C13018av mo91014(JSONObject jSONObject, String str) {
                            return new C13018av(jSONObject.optJSONObject(str));
                        }
                    });
                    f96491 = (f96490 + 13) % 128;
                }
            } catch (JSONException e3) {
                C13262jw.m93190(m91003(null, null, TextUtils.indexOf((CharSequence) "", '0') + 128, "\u0092\u0091\u0090\u0082\u008a\u0096\u0081\u008e\u008a\u008b\u0081\u0095").intern(), m91003(null, null, 127 - (ViewConfiguration.getEdgeSlop() >> 16), "\u0081\u0086\u0099\u0088\u0085\u0091\u009b\u008a\u009a\u0085\u008d\u008a\u008e\u0084\u0081\u0082\u0082\u008a\u0096\u008e\u0081\u0092\u0098\u0082\u0091\u0098\u008d\u008a\u008d\u008d\u0097").intern(), (Throwable) e3, false);
            }
            return map;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﻛ */
        public final void mo90983(C13236ix c13236ix) {
            int i3 = f96491 + 97;
            f96490 = i3 % 128;
            if (i3 % 2 != 0) {
                m90989().m91030(c13236ix);
            } else {
                m90989().m91030(c13236ix);
                throw null;
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ｋ */
        public final void mo90984(final InterfaceC13014ar interfaceC13014ar) {
            int i3 = f96490 + 61;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            Handler handler = this.f96509;
            if (handler != null) {
                handler.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ao.e.8
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        e.m90999(e.this, interfaceC13014ar);
                        if (e.this.mo90974()) {
                            interfaceC13014ar.mo90864();
                        }
                    }
                });
            }
            int i4 = f96490 + 77;
            f96491 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ｋ */
        public final boolean mo90985() {
            f96491 = (f96490 + 35) % 128;
            boolean zOptBoolean = m90990().optBoolean(m91003(null, null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, "\u0088\u0084\u0090\u008d").intern(), true);
            f96491 = (f96490 + 3) % 128;
            return zOptBoolean;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ｋ */
        public final boolean mo90986(String str, String str2) {
            int i3 = f96490 + 33;
            f96491 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (str != null) {
                C13018av c13018av = mo90982().get(str);
                if (c13018av != null && c13018av.m91137(str2)) {
                    return false;
                }
                f96491 = (f96490 + 29) % 128;
            }
            return true;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﾇ */
        public final boolean mo90987() {
            f96490 = (f96491 + 21) % 128;
            boolean zOptBoolean = m90990().optBoolean(m91003(null, null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\u0081\u0087\u008d").intern(), true);
            int i3 = f96490 + 87;
            f96491 = i3 % 128;
            if (i3 % 2 == 0) {
                return zOptBoolean;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final void m91012(long j3) {
            int i3 = f96491 + 83;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 / 0;
                if (!(!this.f96498)) {
                    return;
                }
            } else if (this.f96498) {
                return;
            }
            this.f96513.m93077(m91002(37 - TextUtils.indexOf("", ""), (byte) (60 - View.MeasureSpec.getSize(0)), "\u0007\u000f\t\u0003\u0010\n\u0004\u0011\u0014\n\f\u0006\u0005\u0015\u0012\u0007\u0005\u0003\u0001\b\u0012\f\u0014\u000b\u0001\f\u0005\u0001\u0018\u0007\u0002\u0001\b\u0007\u0010\u0006¬").intern(), String.valueOf(j3));
            this.f96498 = true;
            f96491 = (f96490 + 61) % 128;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13011ao
        /* JADX INFO: renamed from: ﾒ */
        public final void mo90988(Context context, C13231is c13231is, C13006aj c13006aj, c cVar, boolean z2) {
            this.f96513 = new C13244je(context, m91002(28 - View.combineMeasuredStates(0, 0), (byte) (TextUtils.indexOf((CharSequence) "", '0') + 105), "\b\u000b\r\u0001\u0002\n\r\u0001\n\u0013\u000b\u0013\u0011\u0000\n\u0011\n\u0003\u0002\u0010\u0005\u0001\u0002\u0012\r\u0017\u000e\t").intern(), m91003(null, null, View.getDefaultSize(0, 0) + 127, "\u0090\u0082\u008a\u0084\u008d\u008f\u008c\u008e\u0081\u008d\u0084\u0081\u0085\u008c\u0088\u0086\u008b\u008a\u008a\u0085").intern());
            this.f96511 = c13231is;
            this.f96506 = false;
            this.f96499 = z2;
            this.f96500 = c13006aj;
            this.f96509 = new Handler(Looper.getMainLooper());
            C13012ap c13012ap = new C13012ap();
            this.f96507 = new C13019aw(c13012ap);
            this.f96508 = new C13013aq(c13012ap);
            this.f96510 = new C13015as(c13012ap);
            mo90991(m90996());
            m90992(c13012ap);
            this.f96503 = cVar;
            this.f96504 = new ArrayList();
            this.f96502 = new ArrayList();
            int i3 = f96491 + 99;
            f96490 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: ﾒ */
        public final synchronized void m91013(boolean z2) {
            int i3 = f96490;
            this.f96506 = z2;
            int i4 = i3 + 3;
            f96491 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    private AbstractC13011ao() {
    }

    /* synthetic */ AbstractC13011ao(byte b3) {
        this();
    }

    /* JADX INFO: renamed from: ﾒ */
    public static synchronized AbstractC13011ao m90959() {
        try {
            if (f96487 == null) {
                f96487 = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f96487;
    }

    /* JADX INFO: renamed from: ヮ */
    public abstract int mo90960();

    /* JADX INFO: renamed from: ヶ */
    public abstract boolean mo90961();

    /* JADX INFO: renamed from: 丫 */
    public abstract long mo90962();

    /* JADX INFO: renamed from: 乁 */
    public abstract boolean mo90963();

    /* JADX INFO: renamed from: 爫 */
    public abstract List mo90964();

    /* JADX INFO: renamed from: ﬤ */
    public abstract JSONObject mo90965();

    /* JADX INFO: renamed from: טּ */
    public abstract String mo90966();

    /* JADX INFO: renamed from: סּ */
    public abstract void mo90967();

    /* JADX INFO: renamed from: ףּ */
    public abstract int mo90968();

    /* JADX INFO: renamed from: ﭖ */
    public abstract String mo90969();

    /* JADX INFO: renamed from: ﭴ */
    public abstract C13015as mo90970();

    /* JADX INFO: renamed from: ﭸ */
    public abstract C13013aq mo90971();

    /* JADX INFO: renamed from: ﮉ */
    public abstract int mo90972();

    /* JADX INFO: renamed from: ﮌ */
    public abstract C13019aw mo90973();

    /* JADX INFO: renamed from: ﮐ */
    public abstract boolean mo90974();

    /* JADX INFO: renamed from: ﱟ */
    public abstract boolean mo90975();

    /* JADX INFO: renamed from: ﱡ */
    public abstract double mo90976();

    /* JADX INFO: renamed from: ﺙ */
    public abstract double mo90977();

    /* JADX INFO: renamed from: ﻏ */
    public abstract int mo90978();

    /* JADX INFO: renamed from: ﻐ */
    public abstract void mo90979(Context context, C13008al c13008al, boolean z2);

    /* JADX INFO: renamed from: ﻐ */
    public abstract void mo90980(InterfaceC13014ar interfaceC13014ar);

    /* JADX INFO: renamed from: ﻐ */
    public abstract boolean mo90981();

    /* JADX INFO: renamed from: ﻛ */
    public abstract Map<String, C13018av> mo90982();

    /* JADX INFO: renamed from: ﻛ */
    public abstract void mo90983(C13236ix c13236ix);

    /* JADX INFO: renamed from: ｋ */
    public abstract void mo90984(InterfaceC13014ar interfaceC13014ar);

    /* JADX INFO: renamed from: ｋ */
    public abstract boolean mo90985();

    /* JADX INFO: renamed from: ｋ */
    public abstract boolean mo90986(String str, String str2);

    /* JADX INFO: renamed from: ﾇ */
    public abstract boolean mo90987();

    /* JADX INFO: renamed from: ﾒ */
    public abstract void mo90988(Context context, C13231is c13231is, C13006aj c13006aj, c cVar, boolean z2);
}
