package com.json.adqualitysdk.sdk.p209i;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.is */
/* JADX INFO: loaded from: classes13.dex */
public final class C13231is {

    /* JADX INFO: renamed from: ﻏ */
    private static int f98657 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98658 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char f98659 = 6;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f98660 = {'N', 'e', 't', 'w', 'o', 'r', 'k', 'M', 'a', 'n', 'g', 'U', 'b', 'l', ' ', 'p', 's', 'c', 'u', 'm', 'q', 'i', 'h', 'R', 'L', 'H', 'd', 'v', 'S', 'O', 'P', 'Q', 'T', 'V', 'W', 'X'};

    /* JADX INFO: renamed from: ｋ */
    private boolean f98661 = false;

    /* JADX INFO: renamed from: ﾒ */
    private final C13235iw f98662;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.is$b */
    /* JADX INFO: loaded from: classes5.dex */
    interface b {
        /* JADX INFO: renamed from: ｋ */
        C13229iq mo92947();
    }

    public C13231is(Context context) {
        this.f98662 = new C13235iw(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92936(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98660;
                char c3 = f98659;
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

    /* JADX INFO: renamed from: ﻛ */
    private void m92937(final InterfaceC13233iu interfaceC13233iu, final b bVar) {
        int i3 = (f98658 + 21) % 128;
        f98657 = i3;
        if (this.f98661) {
            f98658 = (i3 + 13) % 128;
            C13270l.m93301(m92936(Color.rgb(0, 0, 0) + 16777230, (byte) (57 - View.MeasureSpec.getMode(0)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\t\n\t\u000b\u0002\u0000").intern(), m92936(Color.red(0) + 63, (byte) (31 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), "\"\n\u0019\u0007\u0003\n\u0002\r\u0003\u0000\u0013\u0003 \u0014\u0003\u0005\u000f\u0014\u000f!\u0000\n\u0005\u0013\u0002\u0013\u0013\u0000\u000e\u0004\u000f\u0002\u0013\u0004\b\u000f\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\t\n\t\u000b\u0002\u0000\u000f\u0002\n\u000e\u000f\u0011\u0017\u0013\b \u0005\u0004\u008d").intern());
            return;
        }
        C13255jp.m93127(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.is.3

            /* JADX INFO: renamed from: ﺙ */
            private static int f98663 = 1;

            /* JADX INFO: renamed from: ﻛ */
            private static int f98664 = 0;

            /* JADX INFO: renamed from: ｋ */
            private static int f98665 = 184;

            /* JADX INFO: renamed from: ﻐ */
            private void m92943(final InterfaceC13233iu interfaceC13233iu2, final b bVar2) {
                C13231is.m92938(C13231is.this).m92963(new InterfaceC13232it() { // from class: com.ironsource.adqualitysdk.sdk.i.is.3.5
                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13232it
                    /* JADX INFO: renamed from: ﾒ */
                    public final void mo90873() {
                        C13231is.m92938(C13231is.this).m92965(this);
                        C13231is.m92939(C13231is.this, interfaceC13233iu2, bVar2);
                    }
                });
                int i4 = f98664 + InterfaceC13347c3.d.b.f99516g;
                f98663 = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻛ */
            private static String m92944(boolean z2, String str, int i4, int i5, int i6) {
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
                            int i7 = C12995a.f96253;
                            if (i7 >= i5) {
                                break;
                            }
                            C12995a.f96251 = cArr[i7];
                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i4);
                            int i8 = C12995a.f96253;
                            cArr2[i8] = (char) (cArr2[i8] - f98665);
                            C12995a.f96253 = i8 + 1;
                        }
                        if (i6 > 0) {
                            C12995a.f96252 = i6;
                            char[] cArr3 = new char[i5];
                            System.arraycopy(cArr2, 0, cArr3, 0, i5);
                            int i9 = C12995a.f96252;
                            System.arraycopy(cArr3, 0, cArr2, i5 - i9, i9);
                            int i10 = C12995a.f96252;
                            System.arraycopy(cArr3, i10, cArr2, 0, i5 - i10);
                        }
                        if (z2) {
                            char[] cArr4 = new char[i5];
                            C12995a.f96253 = 0;
                            while (true) {
                                int i11 = C12995a.f96253;
                                if (i11 >= i5) {
                                    break;
                                }
                                cArr4[i11] = cArr2[(i5 - i11) - 1];
                                C12995a.f96253 = i11 + 1;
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

            /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
            
                if ((r0 % 2) != 0) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
            
                m92943(r12, r13);
             */
            /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
            
                m92943(r12, r13);
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
            
                throw null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
            
                r13 = r13.mo92947();
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
            
                if (r13 == null) goto L21;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
            
                r1 = com.json.adqualitysdk.sdk.p209i.C13230ir.m92923(r13);
                r5 = m92944(true, "\ufffa\u0007\ufffa￦\u0004\u000b\b\u0010\r\ufffe\uffe7\u000b\ufffe\u0000", 287 - (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16), (android.view.ViewConfiguration.getPressedStateDuration() >> 16) + 14, (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 11).intern();
                r6 = new java.lang.StringBuilder();
                r6.append(m92944(false, "\u0010ￃ\u0016\b\u0015\u0019\b\u0015ￃ\u001a\f\u0017\u000bￃ\u0007\u0004\u0017\u0004\uffddￃ￪\u0012\u0017ￃ\u0004ￃ\u0016\u0018\u0006\u0006\b\u0016\u0016ￃ\u0015\b\u0016\u0013\u0012\u0011\u0016\bￃ\t\u0015\u0012", 276 - android.text.TextUtils.lastIndexOf("", '0', 0, 0), (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 46, 20 - (android.os.Process.myTid() >> 22)).intern());
                r6.append(r1);
                com.json.adqualitysdk.sdk.p209i.C13270l.m93292(r5, r6.toString());
                com.json.adqualitysdk.sdk.p209i.C13278t.m93389(new com.json.adqualitysdk.sdk.p209i.C13231is.AnonymousClass3.AnonymousClass4());
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x00aa, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x00ab, code lost:
            
                r13 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x00ad, code lost:
            
                com.json.adqualitysdk.sdk.p209i.C13278t.m93389(new com.json.adqualitysdk.sdk.p209i.C13231is.AnonymousClass3.AnonymousClass1());
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x00b5, code lost:
            
                com.json.adqualitysdk.sdk.p209i.C13231is.AnonymousClass3.f98663 = (com.json.adqualitysdk.sdk.p209i.C13231is.AnonymousClass3.f98664 + 113) % 128;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x00bd, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x00be, code lost:
            
                r1 = new java.lang.StringBuilder();
                r1.append(m92944(false, "\uffc1\ufff6\u000f\u0002\u0003\r\u0006\uffc1\u0015\u0010\uffc1\u0014\u0006\u000f\u0005\uffc1\u0004\u0016\u0014\u0015\u0010\u000e\uffc1\u0013\u0006\u0012\u0016\u0006\u0014\u0015", (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16) + 279, 30 - android.text.TextUtils.indexOf("", ""), android.view.View.MeasureSpec.getMode(0) + 1).intern());
                r1.append(r13.getLocalizedMessage());
                r12.mo90875(null, r1.toString());
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00f1, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
            
                if (com.json.adqualitysdk.sdk.p209i.C13231is.m92938(r11.f98666).m92961() != true) goto L9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
            
                if (com.json.adqualitysdk.sdk.p209i.C13231is.m92938(r11.f98666).m92961() == false) goto L9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
            
                r0 = com.json.adqualitysdk.sdk.p209i.C13231is.AnonymousClass3.f98663 + 65;
                com.json.adqualitysdk.sdk.p209i.C13231is.AnonymousClass3.f98664 = r0 % 128;
             */
            /* JADX INFO: renamed from: ﻛ */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private void m92945(final InterfaceC13233iu interfaceC13233iu2, b bVar2) {
                int i4 = f98664 + 13;
                f98663 = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 95 / 0;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                int i4 = f98663 + 45;
                f98664 = i4 % 128;
                if (i4 % 2 == 0) {
                    m92945(interfaceC13233iu, bVar);
                } else {
                    m92945(interfaceC13233iu, bVar);
                    throw null;
                }
            }
        });
        int i4 = f98657 + BuildConfig.API_LEVEL;
        f98658 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13235iw m92938(C13231is c13231is) {
        int i3 = f98657;
        int i4 = i3 + 53;
        f98658 = i4 % 128;
        int i5 = i4 % 2;
        C13235iw c13235iw = c13231is.f98662;
        if (i5 != 0) {
            throw null;
        }
        f98658 = (i3 + 3) % 128;
        return c13235iw;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m92939(C13231is c13231is, InterfaceC13233iu interfaceC13233iu, b bVar) {
        int i3 = f98657 + 117;
        f98658 = i3 % 128;
        int i4 = i3 % 2;
        c13231is.m92937(interfaceC13233iu, bVar);
        if (i4 != 0) {
            int i5 = 88 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m92940() {
        int i3 = f98657 + 93;
        f98658 = i3 % 128;
        int i4 = i3 % 2;
        this.f98662.m92964();
        this.f98661 = true;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final C13235iw m92941() {
        int i3 = f98657 + 1;
        int i4 = i3 % 128;
        f98658 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        C13235iw c13235iw = this.f98662;
        f98657 = (i4 + 13) % 128;
        return c13235iw;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0060, code lost:
    
        if ((r4 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0062, code lost:
    
        r4 = 44 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        m92937(r6, new com.json.adqualitysdk.sdk.p209i.C13231is.AnonymousClass4());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (android.text.TextUtils.isEmpty(r4) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (android.text.TextUtils.isEmpty(r4) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13270l.m93291(m92936(13 - android.text.TextUtils.lastIndexOf("", '0'), (byte) (57 - (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\t\n\t\u000b\u0002\u0000").intern(), m92936((android.os.Process.myPid() >> 22) + 77, (byte) (33 - android.graphics.Color.alpha(0)), "\u0006\n\u0006\u000e\u0013\u0007\u0014\b\u0002\u0010\u0010\u0003\u000e\u0004\u000f\f\u0016\f\u0003\u0005\u0014\r\u0000\u0002\u0015\u0013\u0004\r\b\u0014\u0003\u0013\u0004\u0014\u0002\u0000\u0011\b\u0012\u001d\u0010\u0002\u0002\u0011\u0000\u0002\u0011\u0010\u0003\n\r\u0004\u001a\u0007\b\u001b\u0013\u0007\u0002\u0011\u0004\u0002\u0000\u0002\u000f\b\u0005\u0003\u000f\u0010\u0000\u0005!\u001b\u0019\u0002\u0085").intern());
        r4 = com.json.adqualitysdk.sdk.p209i.C13231is.f98658 + 75;
        com.json.adqualitysdk.sdk.p209i.C13231is.f98657 = r4 % 128;
     */
    @TargetApi(3)
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m92942(final String str, final JSONObject jSONObject, InterfaceC13233iu interfaceC13233iu) {
        int i3 = f98657 + 125;
        f98658 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 27 / 0;
        }
    }
}
