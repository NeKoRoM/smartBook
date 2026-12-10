package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.af */
/* JADX INFO: loaded from: classes9.dex */
public final class C13002af {

    /* JADX INFO: renamed from: リ */
    private static int f96322 = 1;

    /* JADX INFO: renamed from: ヶ */
    private static boolean f96323 = true;

    /* JADX INFO: renamed from: 丫 */
    private static int f96324 = 0;

    /* JADX INFO: renamed from: ﬤ */
    private static boolean f96327 = true;

    /* JADX INFO: renamed from: סּ */
    private static int f96328 = 250;

    /* JADX INFO: renamed from: טּ */
    private String f96329;

    /* JADX INFO: renamed from: ףּ */
    private InterfaceC13274p f96330;

    /* JADX INFO: renamed from: ﭖ */
    private C13003ag f96331;

    /* JADX INFO: renamed from: ﭴ */
    private InterfaceC13232it f96332;

    /* JADX INFO: renamed from: ﭸ */
    private Context f96333;

    /* JADX INFO: renamed from: ﮌ */
    private C13248ji f96335;

    /* JADX INFO: renamed from: ﱟ */
    private boolean f96337;

    /* JADX INFO: renamed from: ﱡ */
    private boolean f96338;

    /* JADX INFO: renamed from: ﺙ */
    private Handler f96339;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f96341;

    /* JADX INFO: renamed from: ﻛ */
    private C13001ae f96342;

    /* JADX INFO: renamed from: ｋ */
    private C13237iy f96343;

    /* JADX INFO: renamed from: ﾇ */
    private C13231is f96344;

    /* JADX INFO: renamed from: ﾒ */
    private C13006aj f96345;

    /* JADX INFO: renamed from: 爫 */
    private static char[] f96326 = {366, 364, 347, 349, 351, 348, 357, 296, 368, 350, 360, 358, 371, 355, 365, 362, 345, 315, 282, 290, 370, 367, 291, 323, 333, 353, 352, 361, 359, 354};

    /* JADX INFO: renamed from: 乁 */
    private static long f96325 = -6100394460430870059L;

    /* JADX INFO: renamed from: ﮐ */
    private List<InterfaceC13005ai> f96336 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ */
    private List<C13244je.a> f96340 = new ArrayList();

    /* JADX INFO: renamed from: ﮉ */
    private Thread.UncaughtExceptionHandler f96334 = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.af$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    class AnonymousClass6 implements C13001ae.c {

        /* JADX INFO: renamed from: ﻐ */
        final /* synthetic */ InterfaceC13233iu f96373;

        /* JADX INFO: renamed from: ﻛ */
        final /* synthetic */ JSONArray f96374;

        /* JADX INFO: renamed from: ﾒ */
        final /* synthetic */ List f96376;

        AnonymousClass6(JSONArray jSONArray, List list, InterfaceC13233iu interfaceC13233iu) {
            this.f96374 = jSONArray;
            this.f96376 = list;
            this.f96373 = interfaceC13233iu;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.C13001ae.c
        public void onEventGenerated(JSONObject jSONObject) {
            C13002af.m90841(C13002af.this).m90897(jSONObject);
            C13002af.m90811(C13002af.this).m92942(C13002af.m90815(C13002af.this).m90919(C13002af.m90821(C13002af.this)), jSONObject, new InterfaceC13233iu() { // from class: com.ironsource.adqualitysdk.sdk.i.af.6.1

                /* JADX INFO: renamed from: ﱡ */
                private static int f96377 = 0;

                /* JADX INFO: renamed from: ﻏ */
                private static int f96378 = 1;

                /* JADX INFO: renamed from: ﻐ */
                private static char[] f96379 = {182, 227, 214, 225, 238, 233, 222, 216, 232, 188, 228, 149, 234, 218, 231, 229, 219, 217, 186, 235, 150, 200, 226, 221, 220, 236, 163, 175};

                /* JADX INFO: renamed from: ﻛ */
                private static boolean f96380 = true;

                /* JADX INFO: renamed from: ｋ */
                private static int f96381 = 117;

                /* JADX INFO: renamed from: ﾒ */
                private static boolean f96382 = true;

                /* JADX INFO: renamed from: ﾇ */
                private static String m90874(int[] iArr, int i3, String str, String str2) throws UnsupportedEncodingException {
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
                            char[] cArr2 = f96379;
                            int i4 = f96381;
                            if (f96380) {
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
                            if (f96382) {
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

                @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13233iu
                /* JADX INFO: renamed from: ﻛ */
                public final void mo90875(final C13229iq c13229iq, final String str) {
                    C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.6.1.4
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            AnonymousClass6.this.f96373.mo90875(c13229iq, str);
                        }
                    });
                    f96378 = (f96377 + 41) % 128;
                }

                @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13233iu
                /* JADX INFO: renamed from: ﾒ */
                public final void mo90876(final C13229iq c13229iq) {
                    final int iM92920 = c13229iq.m92919().m92920();
                    final String strM92921 = c13229iq.m92919().m92921();
                    if (iM92920 >= 200 && iM92920 <= 299) {
                        C13270l.m93308(m90874(null, 127 - Color.green(0), null, "\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m90874(null, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, null, "\u0095\u0086\u0082\u008e\u0094\u0093\u0092\u0082\u008e\u0089\u008c\u008f\u008b\u0091\u008c\u008e\u0089\u0082\u008b\u0090\u0089\u008e\u008f\u008c\u0089\u0089\u008e\u0088\u0088\u008d\u0089\u008c\u0083\u008c\u0086\u008b\u008a").intern(), AnonymousClass6.this.f96374);
                        Iterator it = AnonymousClass6.this.f96376.iterator();
                        while (it.hasNext()) {
                            C13002af.m90816(C13002af.this).m92995(((C13004ah) it.next()).m90911());
                        }
                        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.6.1.3
                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                AnonymousClass6.this.f96373.mo90876(c13229iq);
                            }
                        });
                        return;
                    }
                    if (iM92920 == 403) {
                        synchronized (C13002af.this) {
                            try {
                                for (final C13244je.a aVar : C13002af.m90810(C13002af.this)) {
                                    C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.6.1.5
                                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                        /* JADX INFO: renamed from: ｋ */
                                        public final void mo90808() {
                                            aVar.mo93082();
                                        }
                                    });
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        String strIntern = m90874(null, 127 - Color.green(0), null, "\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m90874(null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), null, "\u008c\u009c\u008e\u0089\u0082\u008b\u0090\u0089\u008e\u008f\u008c\u0086\u008b\u008a\u008c\u009b\u0086\u0082\u008e\u0094\u0093\u0092\u0082\u008e\u0089\u008c\u0098\u0086\u0087\u009a\u008c\u0099\u0082\u008b\u008f\u009a\u008c\u0086\u0082\u008e\u009a\u008c\u0099\u0082\u0087\u0098\u0086\u008e\u0097\u008b\u0096").intern());
                        sb.append(iM92920);
                        sb.append(m90874(null, TextUtils.indexOf("", "", 0, 0) + 127, null, "\u008c").intern());
                        sb.append(strM92921);
                        C13270l.m93295(strIntern, sb.toString());
                    }
                    C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.6.1.2

                        /* JADX INFO: renamed from: ﮐ */
                        private static int f96384 = 0;

                        /* JADX INFO: renamed from: ﺙ */
                        private static int f96385 = 1;

                        /* JADX INFO: renamed from: ﻐ */
                        private static int f96386 = 140;

                        /* JADX INFO: renamed from: ﾒ */
                        private static String m90877(boolean z2, String str, int i3, int i4, int i5) {
                            String str2;
                            Object charArray = str;
                            if (str != null) {
                                charArray = str.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (C12995a.f96254) {
                                try {
                                    char[] cArr2 = new char[i5];
                                    C12995a.f96253 = 0;
                                    while (true) {
                                        int i6 = C12995a.f96253;
                                        if (i6 >= i5) {
                                            break;
                                        }
                                        C12995a.f96251 = cArr[i6];
                                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                                        int i7 = C12995a.f96253;
                                        cArr2[i7] = (char) (cArr2[i7] - f96386);
                                        C12995a.f96253 = i7 + 1;
                                    }
                                    if (i4 > 0) {
                                        C12995a.f96252 = i4;
                                        char[] cArr3 = new char[i5];
                                        System.arraycopy(cArr2, 0, cArr3, 0, i5);
                                        int i8 = C12995a.f96252;
                                        System.arraycopy(cArr3, 0, cArr2, i5 - i8, i8);
                                        int i9 = C12995a.f96252;
                                        System.arraycopy(cArr3, i9, cArr2, 0, i5 - i9);
                                    }
                                    if (z2) {
                                        char[] cArr4 = new char[i5];
                                        C12995a.f96253 = 0;
                                        while (true) {
                                            int i10 = C12995a.f96253;
                                            if (i10 >= i5) {
                                                break;
                                            }
                                            cArr4[i10] = cArr2[(i5 - i10) - 1];
                                            C12995a.f96253 = i10 + 1;
                                        }
                                        cArr2 = cArr4;
                                    }
                                    str2 = new String(cArr2);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return str2;
                        }

                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            InterfaceC13233iu interfaceC13233iu = AnonymousClass6.this.f96373;
                            C13229iq c13229iq2 = c13229iq;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m90877(false, "\uffd0ￂ￩\u0011\u0016ￂ\u0014\u0007\u0015\u0012\u0011\u0010\u0015\u0007ￜￂ\ufff5\u0011\u000f\u0007\u0016\n\u000b\u0010\tￂ\u0019\u0007\u0010\u0016ￂ\u0019\u0014\u0011\u0010\tￂ\u0019\u000b\u0016\nￂ\u0015\u0007\u0010\u0006\uffe7\u0018\u0007\u0010\u0016", 234 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), View.MeasureSpec.makeMeasureSpec(0, 0) + 16, 50 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
                            sb2.append(iM92920);
                            sb2.append(m90877(false, "\u0000", Process.getGidForName("") + 173, View.MeasureSpec.makeMeasureSpec(0, 0) + 1, -ImageFormat.getBitsPerPixel(0)).intern());
                            sb2.append(strM92921);
                            interfaceC13233iu.mo90875(c13229iq2, sb2.toString());
                            f96385 = (f96384 + 107) % 128;
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.af$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes14.dex */
    final class AnonymousClass8 implements InterfaceC13233iu, C13237iy.d {
        AnonymousClass8() {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.C13237iy.d
        /* JADX INFO: renamed from: ﻐ */
        public final void mo90880(List<C13234iv> list) {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        PriorityQueue priorityQueue = new PriorityQueue();
                        Iterator<C13234iv> it = list.iterator();
                        while (it.hasNext()) {
                            priorityQueue.add(new C13004ah(it.next()));
                        }
                        ArrayList arrayList = new ArrayList();
                        for (C13004ah c13004ah = (C13004ah) priorityQueue.poll(); c13004ah != null; c13004ah = (C13004ah) priorityQueue.poll()) {
                            if (C13002af.m90854(C13002af.this, c13004ah)) {
                                if (TextUtils.isEmpty(c13004ah.m90908())) {
                                    c13004ah.m90907(C13002af.m90818(C13002af.this).m93152().m90941());
                                }
                                arrayList.add(c13004ah);
                            } else {
                                C13002af.m90816(C13002af.this).m92995(c13004ah.m90911());
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        C13002af.m90847(C13002af.this, arrayList, this);
                        return;
                    }
                } catch (Exception unused) {
                    C13002af.m90831(C13002af.this);
                    return;
                }
            }
            C13002af.m90831(C13002af.this);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13233iu
        /* JADX INFO: renamed from: ﻛ */
        public final void mo90875(C13229iq c13229iq, String str) {
            C13002af.m90831(C13002af.this);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13233iu
        /* JADX INFO: renamed from: ﾒ */
        public final void mo90876(C13229iq c13229iq) {
            C13002af.m90831(C13002af.this);
            C13002af.m90836(C13002af.this);
        }
    }

    public C13002af(Context context, C13008al c13008al, C13006aj c13006aj, boolean z2, String str, InterfaceC13274p interfaceC13274p) {
        this.f96330 = interfaceC13274p;
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.ironsource.adqualitysdk.sdk.i.af.4

            /* JADX INFO: renamed from: ﱡ */
            private static int f96366 = 1;

            /* JADX INFO: renamed from: ﻐ */
            private static char f96367 = 0;

            /* JADX INFO: renamed from: ｋ */
            private static long f96368 = 0;

            /* JADX INFO: renamed from: ﾇ */
            private static int f96369 = 0;

            /* JADX INFO: renamed from: ﾒ */
            private static int f96370 = 1950123647;

            /* JADX INFO: renamed from: ﻛ */
            private static String m90872(String str2, String str3, String str4, int i3, char c3) {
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
                                cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96368) ^ ((long) f96370)) ^ ((long) f96367));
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

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                f96366 = (f96369 + 121) % 128;
                C13262jw.m93189(m90872("\u0000\u0000\u0000\u0000", "鑕싻ꕋ\ue616ㆨ㈱靋\u0b46킚", "젺\udfc9ᗾᓭ", (-18888247) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0') + 1)).intern(), m90872("\u0000\u0000\u0000\u0000", "朩䓖앟츙婋棌痂賓玗不\ud871畃勊냞勜軞\ue61c䒒", "鹛铉\u0bc9ྋ", View.resolveSize(0, 0), (char) (35595 - TextUtils.getOffsetBefore("", 0))).intern(), m90872("\u0000\u0000\u0000\u0000", "㨪\ud91c尧댑﹍ⶱ\ueb76⸔溌", "鏙Ồ뒭ꦤ", (-1390488941) - (ViewConfiguration.getPressedStateDuration() >> 16), (char) View.MeasureSpec.getMode(0)).intern(), th);
                C13002af.this.m90863();
                C13002af.m90846(C13002af.this).uncaughtException(thread, th);
                int i3 = f96369 + 49;
                f96366 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 75 / 0;
                }
            }
        });
        this.f96345 = c13006aj;
        this.f96333 = context;
        C13244je c13244je = new C13244je(context, m90833(128 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0083\u0088\u0086\u008a\u0088\u0089\u0087\u0088\u0087\u0084\u0083\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m90845("\udf3e\udf4d\u1ae1썛랒ї戕\uef07렆宩굁隵ᇳ닿㖲㹗\ueab6ᔝ帀ꄏ䈀涥\ue704䢣\udbee쓱྿\uf045", 1 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern());
        this.f96343 = new C13237iy(m90845("\u0ff4ྼ⤕\uf097ᣍꬢㇼ복棅桒ɇ앜", TextUtils.indexOf("", "", 0, 0) + 1).intern(), m90845("誸諝掑먲␝韒룱㗠\ued98⊖", -((byte) KeyEvent.getModifierMetaStateMask())).intern(), c13244je);
        int iM90840 = m90840(c13244je);
        this.f96342 = new C13001ae(context, c13008al, iM90840, m90834(c13244je), AbstractC13011ao.m90959().mo90962());
        this.f96344 = new C13231is(context);
        this.f96341 = false;
        HandlerThread handlerThread = new HandlerThread(m90845("\ue5d8\ue59b\ue3d2㩦ᕩꚠ醑ᲆ苩ꊫ\u0fe5攭⬓䯊靈췅큋\uec71", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern());
        handlerThread.start();
        this.f96339 = new Handler(handlerThread.getLooper());
        this.f96331 = new C13003ag(iM90840);
        this.f96337 = !z2;
        this.f96329 = str;
        m90853(true);
        m90825();
    }

    /* JADX INFO: renamed from: ﬤ */
    static /* synthetic */ List m90810(C13002af c13002af) {
        int i3 = (f96322 + 51) % 128;
        f96324 = i3;
        List<C13244je.a> list = c13002af.f96340;
        int i4 = i3 + 65;
        f96322 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: טּ */
    static /* synthetic */ C13231is m90811(C13002af c13002af) {
        int i3 = f96322;
        f96324 = (i3 + 117) % 128;
        C13231is c13231is = c13002af.f96344;
        f96324 = (i3 + 89) % 128;
        return c13231is;
    }

    /* JADX INFO: renamed from: ﭖ */
    static /* synthetic */ int m90812(C13002af c13002af) {
        int i3 = f96324 + 41;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            c13002af.m90814();
            throw null;
        }
        int iM90814 = c13002af.m90814();
        f96322 = (f96324 + 113) % 128;
        return iM90814;
    }

    /* JADX INFO: renamed from: ﭖ */
    private String m90813() {
        f96324 = (f96322 + 93) % 128;
        if (AbstractC13011ao.m90959().mo90975()) {
            String strM91039 = m90820().m91039();
            int i3 = f96322 + 23;
            f96324 = i3 % 128;
            if (i3 % 2 == 0) {
                return strM91039;
            }
            throw null;
        }
        int i4 = f96324 + 55;
        f96322 = i4 % 128;
        if (i4 % 2 != 0) {
            return m90820().m91036();
        }
        m90820().m91036();
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ */
    private int m90814() {
        f96324 = (f96322 + 93) % 128;
        if (m90820() == null) {
            return 100;
        }
        int i3 = f96324 + 27;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            AbstractC13011ao.m90959().mo90975();
            throw null;
        }
        if (AbstractC13011ao.m90959().mo90975()) {
            return 100;
        }
        int i4 = f96324 + 121;
        f96322 = i4 % 128;
        if (i4 % 2 != 0) {
            return m90820().m91041();
        }
        int i5 = 85 / 0;
        return m90820().m91041();
    }

    /* JADX INFO: renamed from: ﭴ */
    static /* synthetic */ C13006aj m90815(C13002af c13002af) {
        int i3 = (f96324 + 51) % 128;
        f96322 = i3;
        C13006aj c13006aj = c13002af.f96345;
        int i4 = i3 + 19;
        f96324 = i4 % 128;
        if (i4 % 2 == 0) {
            return c13006aj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ */
    static /* synthetic */ C13237iy m90816(C13002af c13002af) {
        int i3 = (f96324 + 83) % 128;
        f96322 = i3;
        C13237iy c13237iy = c13002af.f96343;
        int i4 = i3 + 43;
        f96324 = i4 % 128;
        if (i4 % 2 == 0) {
            return c13237iy;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ */
    private synchronized void m90817() {
        int i3 = f96322 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f96324 = i3 % 128;
        if (i3 % 2 != 0) {
            m90819();
            throw null;
        }
        if (m90819() && !TextUtils.isEmpty(this.f96342.m93152().m90941())) {
            f96324 = (f96322 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
            if (!m90829()) {
                m90849(true);
                C13270l.m93295(m90833(AndroidCharacter.getMirror('0') + 'O', null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0092").intern(), m90833(126 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), null, null, "\u0085\u009e\u0084\u0083\u0084\u0093\u009d\u009c\u0082\u009b\u0093\u008f\u0081\u008b\u0085\u0089\u0085\u0093\u009a\u008b\u008e\u008a\u008b\u0085\u0099").intern());
                this.f96343.m92993(m90820().m91043(), new AnonymousClass8());
            }
        }
    }

    /* JADX INFO: renamed from: ﮉ */
    static /* synthetic */ C13001ae m90818(C13002af c13002af) {
        int i3 = f96324 + 23;
        f96322 = i3 % 128;
        int i4 = i3 % 2;
        C13001ae c13001ae = c13002af.f96342;
        if (i4 != 0) {
            return c13001ae;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ */
    private synchronized boolean m90819() {
        boolean z2;
        int i3 = f96324;
        z2 = this.f96341;
        f96322 = (i3 + 83) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﮌ */
    private synchronized C13013aq m90820() {
        C13013aq c13013aqMo90971;
        f96322 = (f96324 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        c13013aqMo90971 = AbstractC13011ao.m90959().mo90971();
        f96324 = (f96322 + 53) % 128;
        return c13013aqMo90971;
    }

    /* JADX INFO: renamed from: ﮌ */
    static /* synthetic */ String m90821(C13002af c13002af) {
        f96324 = (f96322 + 69) % 128;
        String strM90813 = c13002af.m90813();
        int i3 = f96324 + 21;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 7 / 0;
        }
        return strM90813;
    }

    /* JADX INFO: renamed from: ﮐ */
    private void m90822() {
        if (this.f96337) {
            f96322 = (f96324 + 83) % 128;
            m90855();
        }
        this.f96337 = false;
        int i3 = f96324 + 35;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 65 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ void m90823(C13002af c13002af) {
        f96322 = (f96324 + 33) % 128;
        c13002af.m90817();
        int i3 = f96324 + 33;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱟ */
    static /* synthetic */ Handler m90824(C13002af c13002af) {
        int i3 = f96322;
        f96324 = (i3 + 121) % 128;
        Handler handler = c13002af.f96339;
        f96324 = (i3 + 99) % 128;
        return handler;
    }

    /* JADX INFO: renamed from: ﱟ */
    private void m90825() {
        this.f96332 = new InterfaceC13232it() { // from class: com.ironsource.adqualitysdk.sdk.i.af.5
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13232it
            /* JADX INFO: renamed from: ﾒ */
            public final void mo90873() {
                C13002af.m90850(C13002af.this);
            }
        };
        this.f96344.m92941().m92963(this.f96332);
        this.f96335 = new C13248ji(new InterfaceC13253jn() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2

            /* JADX INFO: renamed from: ﻐ */
            private static char f96349 = 5;

            /* JADX INFO: renamed from: ﻛ */
            private static int f96350 = 0;

            /* JADX INFO: renamed from: ｋ */
            private static char[] f96351 = {'a', 'c', 't', 'N', 'm', 'e', 'A', 'n', 'l', 'y', 'i', 's', 'E', 'r', 'o', ' ', 'd', 'g', 'v', 'b', 'f', 'h', 'j', 'k', 'p'};

            /* JADX INFO: renamed from: ﾇ */
            private static int f96352 = 1;

            /* JADX INFO: renamed from: ﻛ */
            static /* synthetic */ JSONObject m90865(Activity activity) {
                int i3 = f96350 + 97;
                f96352 = i3 % 128;
                if (i3 % 2 != 0) {
                    return m90867(activity);
                }
                m90867(activity);
                throw null;
            }

            /* JADX INFO: renamed from: ﾇ */
            private static String m90866(int i3, byte b3, String str) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (C13185h.f98353) {
                    try {
                        char[] cArr2 = f96351;
                        char c3 = f96349;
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

            /* JADX INFO: renamed from: ﾒ */
            private static JSONObject m90867(Activity activity) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(m90866(6 - TextUtils.lastIndexOf("", '0', 0), (byte) (96 - TextUtils.lastIndexOf("", '0', 0)), "\u0001\u0002\u0003\u0004\u0001\u0000Æ").intern(), activity.getClass().getName());
                } catch (JSONException unused) {
                    C13270l.m93301(m90866(10 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (byte) (Process.getGidForName("") + 95), "\u0007\b\u0003\u0005\u0007\u0004\u000b\u0000Ñ").intern(), m90866((ViewConfiguration.getFadingEdgeLength() >> 16) + 26, (byte) (Color.red(0) + 106), "\r\u000e\u000e\n\n\u0012\u0001\u000f\u000f\u000b\f\u0016\u0014\u0005\u0002\u0003\r\u000f\f\u0000\u0005\u0013\u0005\u0002\u0000\t").intern());
                }
                int i3 = f96352 + 123;
                f96350 = i3 % 128;
                if (i3 % 2 == 0) {
                    return jSONObject;
                }
                throw null;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13253jn
            /* JADX INFO: renamed from: ﻐ */
            public final void mo90868(final Activity activity) {
                C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2.4

                    /* JADX INFO: renamed from: ｋ */
                    private static int f96359 = 1;

                    /* JADX INFO: renamed from: ﾇ */
                    private static char[] f96360 = {'P', 165, 164, 167, 175, 164, 163, 166, 167, 174, 172, 171, 166, 159};

                    /* JADX INFO: renamed from: ﾒ */
                    private static int f96361;

                    /* JADX INFO: renamed from: ﻛ */
                    private static String m90871(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
                        String str2;
                        Object bytes = str;
                        if (str != null) {
                            bytes = str.getBytes("ISO-8859-1");
                        }
                        byte[] bArr = (byte[]) bytes;
                        synchronized (C13158g.f98230) {
                            try {
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                int i5 = iArr[2];
                                int i6 = iArr[3];
                                char[] cArr = new char[i4];
                                System.arraycopy(f96360, i3, cArr, 0, i4);
                                if (bArr != null) {
                                    char[] cArr2 = new char[i4];
                                    C13158g.f98229 = 0;
                                    char c3 = 0;
                                    while (true) {
                                        int i7 = C13158g.f98229;
                                        if (i7 >= i4) {
                                            break;
                                        }
                                        if (bArr[i7] == 1) {
                                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                                        } else {
                                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                                        }
                                        c3 = cArr2[i7];
                                        C13158g.f98229 = i7 + 1;
                                    }
                                    cArr = cArr2;
                                }
                                if (i6 > 0) {
                                    char[] cArr3 = new char[i4];
                                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                                    int i8 = i4 - i6;
                                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                                }
                                if (z2) {
                                    char[] cArr4 = new char[i4];
                                    C13158g.f98229 = 0;
                                    while (true) {
                                        int i9 = C13158g.f98229;
                                        if (i9 >= i4) {
                                            break;
                                        }
                                        cArr4[i9] = cArr[(i4 - i9) - 1];
                                        C13158g.f98229 = i9 + 1;
                                    }
                                    cArr = cArr4;
                                }
                                if (i5 > 0) {
                                    C13158g.f98229 = 0;
                                    while (true) {
                                        int i10 = C13158g.f98229;
                                        if (i10 >= i4) {
                                            break;
                                        }
                                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                                        C13158g.f98229 = i10 + 1;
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
                        f96361 = (f96359 + 121) % 128;
                        C13002af.m90832(C13002af.this).onEvent(m90871("\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 14, 59, 0}).intern());
                        C13002af.this.m90857(m90871("\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 14, 59, 0}).intern(), AnonymousClass2.m90865(activity));
                        f96361 = (f96359 + 61) % 128;
                    }
                });
                int i3 = f96350 + 101;
                f96352 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13253jn
            /* JADX INFO: renamed from: ｋ */
            public final void mo90869(final Activity activity) {
                C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.2.3

                    /* JADX INFO: renamed from: ﻛ */
                    private static int f96354 = 1;

                    /* JADX INFO: renamed from: ﾇ */
                    private static int f96355 = 38;

                    /* JADX INFO: renamed from: ﾒ */
                    private static int f96356;

                    /* JADX INFO: renamed from: ﻐ */
                    private static String m90870(boolean z2, String str, int i3, int i4, int i5) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (C12995a.f96254) {
                            try {
                                char[] cArr2 = new char[i5];
                                C12995a.f96253 = 0;
                                while (true) {
                                    int i6 = C12995a.f96253;
                                    if (i6 >= i5) {
                                        break;
                                    }
                                    C12995a.f96251 = cArr[i6];
                                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                                    int i7 = C12995a.f96253;
                                    cArr2[i7] = (char) (cArr2[i7] - f96355);
                                    C12995a.f96253 = i7 + 1;
                                }
                                if (i4 > 0) {
                                    C12995a.f96252 = i4;
                                    char[] cArr3 = new char[i5];
                                    System.arraycopy(cArr2, 0, cArr3, 0, i5);
                                    int i8 = C12995a.f96252;
                                    System.arraycopy(cArr3, 0, cArr2, i5 - i8, i8);
                                    int i9 = C12995a.f96252;
                                    System.arraycopy(cArr3, i9, cArr2, 0, i5 - i9);
                                }
                                if (z2) {
                                    char[] cArr4 = new char[i5];
                                    C12995a.f96253 = 0;
                                    while (true) {
                                        int i10 = C12995a.f96253;
                                        if (i10 >= i5) {
                                            break;
                                        }
                                        cArr4[i10] = cArr2[(i5 - i10) - 1];
                                        C12995a.f96253 = i10 + 1;
                                    }
                                    cArr2 = cArr4;
                                }
                                str2 = new String(cArr2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str2;
                    }

                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        f96356 = (f96354 + 5) % 128;
                        C13002af.m90832(C13002af.this).onEvent(m90870(false, "\u0007\b\ufffa\u0003\ufff7\t\u0007\ufff3\u0000\u0003", 145 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), View.getDefaultSize(0, 0) + 2, 10 - View.resolveSize(0, 0)).intern());
                        C13002af.this.m90857(m90870(false, "\u0007\b\ufffa\u0003\ufff7\t\u0007\ufff3\u0000\u0003", 146 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.blue(0) + 2, 10 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), AnonymousClass2.m90865(activity));
                        int i3 = f96356 + 15;
                        f96354 = i3 % 128;
                        if (i3 % 2 == 0) {
                            int i4 = 14 / 0;
                        }
                    }
                });
                f96350 = (f96352 + 27) % 128;
            }
        });
        AbstractC13240ja.m93009().m93014(new AbstractC13249jj() { // from class: com.ironsource.adqualitysdk.sdk.i.af.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
            /* JADX INFO: renamed from: ﻐ */
            public final void mo90878(Activity activity) {
                C13002af.m90828(C13002af.this);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
            /* JADX INFO: renamed from: ｋ */
            public final void mo90879(Activity activity) {
                C13002af.this.m90863();
            }
        });
        AbstractC13011ao.m90959().mo90980(new InterfaceC13014ar() { // from class: com.ironsource.adqualitysdk.sdk.i.af.10
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13014ar
            /* JADX INFO: renamed from: ﻛ */
            public final void mo90864() {
                C13002af.m90827(C13002af.this);
            }
        });
        f96324 = (f96322 + 81) % 128;
    }

    /* JADX INFO: renamed from: ﱡ */
    private void m90826() {
        f96322 = (f96324 + 73) % 128;
        m90853(false);
        int i3 = f96322 + 37;
        f96324 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ void m90827(C13002af c13002af) {
        int i3 = f96324 + 63;
        f96322 = i3 % 128;
        int i4 = i3 % 2;
        c13002af.m90843(true);
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ void m90828(C13002af c13002af) {
        f96324 = (f96322 + 117) % 128;
        c13002af.m90822();
        f96322 = (f96324 + 89) % 128;
    }

    /* JADX INFO: renamed from: ﺙ */
    private synchronized boolean m90829() {
        boolean z2;
        int i3 = (f96322 + 119) % 128;
        f96324 = i3;
        z2 = this.f96338;
        f96322 = (i3 + 123) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﻏ */
    private void m90830() {
        int i3 = (f96322 + 47) % 128;
        f96324 = i3;
        if (this.f96332 != null) {
            f96322 = (i3 + 99) % 128;
            this.f96344.m92941().m92965(this.f96332);
        }
        this.f96335.m93100();
        this.f96335 = null;
    }

    /* JADX INFO: renamed from: ﻏ */
    static /* synthetic */ void m90831(C13002af c13002af) {
        f96324 = (f96322 + 9) % 128;
        c13002af.m90849(false);
        int i3 = f96322 + 21;
        f96324 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 10 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ InterfaceC13274p m90832(C13002af c13002af) {
        int i3 = f96324 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f96322 = i3 % 128;
        int i4 = i3 % 2;
        InterfaceC13274p interfaceC13274p = c13002af.f96330;
        if (i4 == 0) {
            int i5 = 22 / 0;
        }
        return interfaceC13274p;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m90833(int i3, int[] iArr, String str, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f96326;
                int i4 = f96328;
                if (f96323) {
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
                if (f96327) {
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

    /* JADX INFO: renamed from: ﻛ */
    private static String m90834(C13244je c13244je) {
        f96322 = (f96324 + 13) % 128;
        String strM93074 = c13244je.m93074(m90845("뉆눵\uecf3㕒哤\ue73c\ue837攡핼궽临Თ粁䓡훛둼蟛\ue377봫⬨", 1 - View.resolveSize(0, 0)).intern());
        if (!TextUtils.isEmpty(strM93074)) {
            return strM93074;
        }
        f96322 = (f96324 + 63) % 128;
        String string = UUID.randomUUID().toString();
        c13244je.m93077(m90845("뉆눵\uecf3㕒哤\ue73c\ue837攡핼궽临Თ粁䓡훛둼蟛\ue377봫⬨", KeyEvent.normalizeMetaState(0) + 1).intern(), string);
        f96324 = (f96322 + 3) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static JSONObject m90835(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(m90845("袳裖椥낂\ue8c3嬝\ud92a吴\uef80", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), str);
            jSONObject2.put(m90845("ᛐᚵ菧婀面⒥氣\ue12f燣", View.combineMeasuredStates(0, 0) + 1).intern(), str2);
            jSONObject2.put(m90845("擅撠ꌪ窍⎆遏뺸㎨ϵ\ue266", 1 - TextUtils.indexOf("", "", 0, 0)).intern(), str3);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject2.put(m90845("᚜\u16f9廊\u208f痆옟ଽ蘶熣", 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), str4);
                f96322 = (f96324 + 107) % 128;
            }
            if (jSONObject != null) {
                f96322 = (f96324 + 123) % 128;
                C13263jx.m93210(jSONObject2, jSONObject);
            }
            f96324 = (f96322 + 93) % 128;
        } catch (JSONException e3) {
            C13270l.m93303(m90833(ExpandableListView.getPackedPositionGroup(0L) + 127, null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0092").intern(), m90845("ㄪㅯ蟔平\uea94奌섈䰘嘌웝\uf00b㖿￦⿀梨鵈Ӷ衠̀ȁ강\uf083멎\uebaa㗫姞助半媵쉼", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), e3);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m90836(C13002af c13002af) {
        f96324 = (f96322 + 33) % 128;
        c13002af.m90853(false);
        int i3 = f96324 + 23;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m90837(JSONObject jSONObject, AbstractRunnableC13227io abstractRunnableC13227io) {
        m90842(jSONObject);
        C13004ah c13004ah = new C13004ah(C13237iy.m92987(jSONObject));
        c13004ah.m90910(m90820().m91042());
        this.f96343.m92996(c13004ah.m90911(), abstractRunnableC13227io);
        m90848(c13004ah.m90906());
        C13278t.m93389(abstractRunnableC13227io);
        f96324 = (f96322 + 91) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m90838(C13002af c13002af, int i3) {
        f96322 = (f96324 + 13) % 128;
        boolean zM90844 = c13002af.m90844(i3);
        int i4 = f96324 + 13;
        f96322 = i4 % 128;
        if (i4 % 2 != 0) {
            return zM90844;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private boolean m90839(C13004ah c13004ah) {
        f96324 = (f96322 + 1) % 128;
        boolean zMo90986 = AbstractC13011ao.m90959().mo90986(c13004ah.m90909(), this.f96329);
        f96322 = (f96324 + 35) % 128;
        return zMo90986;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048 A[PHI: r0
      0x0048: PHI (r0v9 java.lang.String) = (r0v8 java.lang.String), (r0v24 java.lang.String) binds: [B:9:0x0045, B:5:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ｋ */
    private static int m90840(C13244je c13244je) {
        String strM93074;
        int i3 = f96322 + 41;
        f96324 = i3 % 128;
        int i4 = 1;
        if (i3 % 2 != 0) {
            strM93074 = c13244je.m93074(m90833((ViewConfiguration.getTapTimeout() >> 121) * 105, null, null, "\u008a\u0098\u008f\u008f\u0085\u008f\u0088\u0081\u008b\u008e").intern());
            if (TextUtils.isEmpty(strM93074)) {
                i4 = 0;
            } else {
                i4 = 1 + Integer.parseInt(strM93074);
                f96324 = (f96322 + BuildConfig.API_LEVEL) % 128;
            }
        } else {
            strM93074 = c13244je.m93074(m90833((ViewConfiguration.getTapTimeout() >> 16) + 127, null, null, "\u008a\u0098\u008f\u008f\u0085\u008f\u0088\u0081\u008b\u008e").intern());
            if (!TextUtils.isEmpty(strM93074)) {
                i4 = 1 + Integer.parseInt(strM93074);
                f96324 = (f96322 + BuildConfig.API_LEVEL) % 128;
            }
        }
        c13244je.m93077(m90833((ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, null, null, "\u008a\u0098\u008f\u008f\u0085\u008f\u0088\u0081\u008b\u008e").intern(), String.valueOf(i4));
        return i4;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13003ag m90841(C13002af c13002af) {
        int i3 = f96324;
        int i4 = i3 + 101;
        f96322 = i4 % 128;
        int i5 = i4 % 2;
        C13003ag c13003ag = c13002af.f96331;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i3 + 83;
        f96322 = i6 % 128;
        if (i6 % 2 != 0) {
            return c13003ag;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m90842(JSONObject jSONObject) {
        Iterator<String> it;
        int i3 = f96322 + 49;
        f96324 = i3 % 128;
        if (i3 % 2 != 0) {
            it = m90820().m91044().iterator();
            int i4 = 28 / 0;
        } else {
            it = m90820().m91044().iterator();
        }
        while (it.hasNext()) {
            jSONObject.remove(it.next());
        }
        f96324 = (f96322 + 99) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private synchronized void m90843(boolean z2) {
        f96322 = (f96324 + 37) % 128;
        this.f96341 = true;
        m90853(true);
        f96322 = (f96324 + 125) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if ((r4 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r4 = 54 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r4 >= m90820().m91043()) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (r4 >= m90820().m91043()) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        r4 = com.json.adqualitysdk.sdk.p209i.C13002af.f96322 + 105;
        com.json.adqualitysdk.sdk.p209i.C13002af.f96324 = r4 % 128;
     */
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m90844(int i3) {
        int i4 = f96322 + 69;
        f96324 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m90845(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f96325, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f96325));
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
    static /* synthetic */ Thread.UncaughtExceptionHandler m90846(C13002af c13002af) {
        int i3 = f96322 + 49;
        int i4 = i3 % 128;
        f96324 = i4;
        int i5 = i3 % 2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c13002af.f96334;
        if (i5 != 0) {
            throw null;
        }
        f96322 = (i4 + 85) % 128;
        return uncaughtExceptionHandler;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m90847(C13002af c13002af, List list, InterfaceC13233iu interfaceC13233iu) {
        f96324 = (f96322 + 75) % 128;
        c13002af.m90852((List<C13004ah>) list, interfaceC13233iu);
        f96322 = (f96324 + 41) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m90848(final JSONObject jSONObject) {
        final ArrayList arrayList;
        if (C13276r.m93362().m93369()) {
            synchronized (this) {
                arrayList = new ArrayList(this.f96336);
            }
            C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.1
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC13005ai) it.next()).onEventReceived(jSONObject);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private synchronized void m90849(boolean z2) {
        int i3 = (f96322 + 107) % 128;
        f96324 = i3;
        this.f96338 = z2;
        f96322 = (i3 + 87) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m90850(C13002af c13002af) {
        f96324 = (f96322 + 13) % 128;
        c13002af.m90826();
        f96324 = (f96322 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m90851(C13002af c13002af, JSONObject jSONObject, AbstractRunnableC13227io abstractRunnableC13227io) {
        int i3 = f96322 + 75;
        f96324 = i3 % 128;
        int i4 = i3 % 2;
        c13002af.m90837(jSONObject, abstractRunnableC13227io);
        if (i4 != 0) {
            throw null;
        }
        int i5 = f96322 + 53;
        f96324 = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ﾒ */
    private void m90852(List<C13004ah> list, InterfaceC13233iu interfaceC13233iu) {
        String strIntern;
        long jOptLong;
        JSONArray jSONArray = new JSONArray();
        for (C13004ah c13004ah : list) {
            f96322 = (f96324 + 25) % 128;
            JSONObject jSONObjectM90906 = c13004ah.m90906();
            if (!jSONObjectM90906.has(m90833(127 - (ViewConfiguration.getEdgeSlop() >> 16), null, null, "\u008f\u0081\u008a").intern())) {
                int i3 = f96322 + 45;
                f96324 = i3 % 128;
                if (i3 % 2 != 0) {
                    try {
                        strIntern = m90833(View.MeasureSpec.getMode(1) + 91, null, null, "\u008f\u0081\u008a").intern();
                        jOptLong = jSONObjectM90906.optLong(C13223ik.f98631);
                    } catch (JSONException unused) {
                    }
                } else {
                    strIntern = m90833(127 - View.MeasureSpec.getMode(0), null, null, "\u008f\u0081\u008a").intern();
                    jOptLong = jSONObjectM90906.optLong(C13223ik.f98631);
                }
                jSONObjectM90906.put(strIntern, jOptLong);
            }
            if (this.f96331.m90897(jSONObjectM90906)) {
                this.f96343.m92996(c13004ah.m90911(), null);
            }
            jSONArray.put(jSONObjectM90906);
        }
        this.f96342.m90805(jSONArray, this.f96344.m92941().m92961(), new AnonymousClass6(jSONArray, list, interfaceC13233iu));
    }

    /* JADX INFO: renamed from: ﾒ */
    private synchronized void m90853(final boolean z2) {
        this.f96343.m92994(new C13237iy.e() { // from class: com.ironsource.adqualitysdk.sdk.i.af.9
            @Override // com.json.adqualitysdk.sdk.p209i.C13237iy.e
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90881(int i3) {
                C13002af.m90824(C13002af.this).removeCallbacksAndMessages(null);
                C13002af.m90824(C13002af.this).postDelayed(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.9.1

                    /* JADX INFO: renamed from: ﻛ */
                    private static char[] f96401 = {'9', 'k', 'f', 'n', 'v', 'r', 'f', 'g', 'W', '\"', '[', 'r', 'p', 'p', 'I', 'I', 'l', 'i', 'i', 'f', 'k', 'j', 'C', 'B', 'm', 'm', 'i', 'q', 's', 'I', 'C', 'l', 'p', 'n', 'F', 'A', 'b', 'b', 'e', 'f'};

                    /* JADX INFO: renamed from: ｋ */
                    private static int f96402 = 1;

                    /* JADX INFO: renamed from: ﾒ */
                    private static int f96403;

                    /* JADX INFO: renamed from: ﻛ */
                    private static String m90882(String str, boolean z3, int[] iArr) throws UnsupportedEncodingException {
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
                                System.arraycopy(f96401, i4, cArr, 0, i5);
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
                                if (z3) {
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
                        f96402 = (f96403 + 43) % 128;
                        try {
                            C13002af.m90823(C13002af.this);
                            int i4 = f96403 + 119;
                            f96402 = i4 % 128;
                            if (i4 % 2 == 0) {
                                throw null;
                            }
                        } catch (Throwable th) {
                            C13270l.m93313(m90882("\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{0, 9, 0, 0}).intern(), m90882("\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001", false, new int[]{9, 31, 0, 0}).intern(), th);
                            C13002af.m90831(C13002af.this);
                        }
                    }
                }, (C13002af.m90838(C13002af.this, i3) || z2) ? 0L : C13002af.m90812(C13002af.this));
            }
        });
        int i3 = f96324 + 1;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ boolean m90854(C13002af c13002af, C13004ah c13004ah) {
        f96322 = (f96324 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        boolean zM90839 = c13002af.m90839(c13004ah);
        int i3 = f96324 + 95;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 21 / 0;
        }
        return zM90839;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m90855() {
        this.f96330.onEvent(m90833(ExpandableListView.getPackedPositionGroup(0L) + 127, null, null, "\u0081\u0082\u0083\u0081\u008f\u0091\u008f\u008f\u0085\u008f\u0091\u0090\u0081").intern());
        m90857(m90833(127 - TextUtils.getTrimmedLength(""), null, null, "\u0081\u0082\u0083\u0081\u008f\u0091\u008f\u008f\u0085\u008f\u0091\u0090\u0081").intern(), new JSONObject());
        int i3 = f96322 + BuildConfig.API_LEVEL;
        f96324 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 34 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final synchronized void m90856(C13244je.a aVar) {
        f96322 = (f96324 + 71) % 128;
        this.f96340.add(aVar);
        int i3 = f96322 + 31;
        f96324 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m90857(String str, JSONObject jSONObject) {
        f96324 = (f96322 + 79) % 128;
        m90861(str, jSONObject, null);
        f96322 = (f96324 + 1) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m90858() {
        String strM90834 = m90834(new C13244je(this.f96333, m90833(127 - Color.red(0), null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0083\u0088\u0086\u008a\u0088\u0089\u0087\u0088\u0087\u0084\u0083\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m90845("\udf3e\udf4d\u1ae1썛랒ї戕\uef07렆宩굁隵ᇳ닿㖲㹗\ueab6ᔝ帀ꄏ䈀涥\ue704䢣\udbee쓱྿\uf045", ExpandableListView.getPackedPositionType(0L) + 1).intern()));
        f96322 = (f96324 + 63) % 128;
        return strM90834;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized void m90859(InterfaceC13005ai interfaceC13005ai) {
        int i3 = f96324 + 73;
        f96322 = i3 % 128;
        if (i3 % 2 == 0) {
            this.f96336.add(interfaceC13005ai);
            throw null;
        }
        this.f96336.add(interfaceC13005ai);
    }

    /* JADX INFO: renamed from: ｋ */
    public final synchronized void m90860() {
        try {
            int i3 = f96322 + 45;
            f96324 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f96341 = false;
                if (this.f96339 != null) {
                    this.f96339.removeCallbacksAndMessages(null);
                    f96324 = (f96322 + 7) % 128;
                }
            } else {
                this.f96341 = false;
                if (this.f96339 != null) {
                    this.f96339.removeCallbacksAndMessages(null);
                    f96324 = (f96322 + 7) % 128;
                }
            }
            this.f96344.m92940();
            m90830();
            f96324 = (f96322 + 57) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m90861(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        String strIntern = m90833((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 127, null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0092").intern();
        StringBuilder sb = new StringBuilder();
        sb.append(m90845("㠊㡞檭댊\ue3b3偠\uecba憬弰⯣省\u181d\uf6cd싰憒냸\u0d98攘ਵ⾤ꔬᷭ댧영㲔듴", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
        sb.append(str);
        sb.append(m90845("䩵䩕镉䳫圮\ue4edố鏚ⵉ푀䶵\uea7a蒩㵆픝䋖翠髶뻮\uddc5휟", -ExpandableListView.getPackedPositionChild(0L)).intern());
        C13270l.m93308(strIntern, sb.toString(), jSONObject);
        try {
            if (m90820().m91045().contains(str)) {
                String strIntern2 = m90833(128 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0092").intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m90845("徺忴ཱུ훏玪쁴Ṍ錓㢝丹椺\ueafb酻Ꝧ\uf19f䉋樣Ò驩\udd59슞硰⌧㓪孪텤쯄谁㐣䫕汭\ue701賖", 1 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
                sb2.append(str);
                sb2.append(m90833((ViewConfiguration.getEdgeSlop() >> 16) + 127, null, null, "\u0097\u0082\u0085\u0089\u0082\u0085\u008f\u0093\u008d\u0086\u0093\u008a\u0085\u008a\u0096\u008c\u0084\u0095\u0085\u0094\u0093").intern());
                C13270l.m93295(strIntern2, sb2.toString());
                f96324 = (f96322 + 83) % 128;
                return;
            }
            String strIntern3 = m90833(127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0092").intern();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m90845("鉥鈱㒯\ued08㇙舊褐睶\uf55f痡⬇\u0ec7岢鳲돸꘢ꟷ㬚\ud85f㥾གྷ䏯慍탛雡\ueaa1觾样淋煂⸕Ͷ䅄駫뜕骋", -TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
            sb3.append(str);
            C13270l.m93295(strIntern3, sb3.toString());
            this.f96342.m90804(str, jSONObject, jSONObject2, this.f96344.m92941().m92961(), new C13001ae.c() { // from class: com.ironsource.adqualitysdk.sdk.i.af.3
                @Override // com.json.adqualitysdk.sdk.p209i.C13001ae.c
                public void onEventGenerated(JSONObject jSONObject3) {
                    C13002af.m90841(C13002af.this).m90897(jSONObject3);
                    C13002af.m90851(C13002af.this, jSONObject3, new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.af.3.2
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            C13002af.m90836(C13002af.this);
                        }
                    });
                }
            });
            f96322 = (f96324 + 1) % 128;
        } catch (Exception e3) {
            C13262jw.m93195(m90833(127 - View.resolveSize(0, 0), null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0092").intern(), m90845("\uec1b\uec5eｃ⛤ઈ륐篎\uf6de謽빊ဟ轳⊓坍袿➇\ud983\uf0d7\ue358룐焥蠒", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), (Throwable) e3, false, false, true);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m90862() {
        this.f96330.onEvent(m90833(128 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), null, null, "\u008a\u008b\u0085\u0091\u008f\u008f\u0085\u008f\u0091\u0090\u0081").intern());
        m90857(m90833(128 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), null, null, "\u008a\u008b\u0085\u0091\u008f\u008f\u0085\u008f\u0091\u0090\u0081").intern(), new JSONObject());
        f96324 = (f96322 + 69) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m90863() {
        try {
            this.f96337 = true;
            m90862();
            synchronized (this) {
                try {
                    Handler handler = this.f96339;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                    m90853(true);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            C13262jw.m93190(m90833(ExpandableListView.getPackedPositionType(0L) + 127, null, null, "\u008f\u0084\u008e\u0081\u008d\u008c\u0083\u008b\u0092").intern(), m90845("ꌂꍇ\u1756컱껙ᴁ\udbaa嚺쐤噟둎⼗涊뽄⳥蟌階\u18f7䜫ᢾ㸐怒﹀\uf10eꟁ쥝ᛸ䧼좔勿", KeyEvent.keyCodeFromString("") + 1).intern(), (Throwable) e3, false);
        }
    }
}
