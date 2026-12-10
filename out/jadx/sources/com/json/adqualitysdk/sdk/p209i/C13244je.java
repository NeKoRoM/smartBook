package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.je */
/* JADX INFO: loaded from: classes9.dex */
public class C13244je {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98858 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static int f98859 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98860 = 6456033239502888262L;

    /* JADX INFO: renamed from: ﾒ */
    private static Handler f98861;

    /* JADX INFO: renamed from: ﻐ */
    private C13216id f98862;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.je$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: ｋ */
        void mo93082();
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.je$c */
    /* JADX INFO: loaded from: classes14.dex */
    public interface c {
        /* JADX INFO: renamed from: ﾇ */
        void mo93083(String str);
    }

    public C13244je(Context context, String str, String str2) {
        this.f98862 = new C13216id(context, str, str2);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m93068(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m93072("ȲȜ担翯浫\ud877垆迖睞\uedc4슿ᓹ\ue863磭䦲", ViewConfiguration.getJumpTapTimeout() >> 16).intern());
        String string = sb.toString();
        int i3 = f98858 + 81;
        f98859 = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m93069(a aVar) {
        if (aVar != null) {
            C13278t.m93389(new AbstractRunnableC13227io(aVar) { // from class: com.ironsource.adqualitysdk.sdk.i.je.3
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                }
            });
            f98859 = (f98858 + 11) % 128;
        }
        int i3 = f98858 + 101;
        f98859 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m93070(C13244je c13244je, a aVar) {
        f98858 = (f98859 + 69) % 128;
        c13244je.m93069(aVar);
        int i3 = f98859 + 71;
        f98858 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static Handler m93071() {
        Handler handler;
        synchronized (C13244je.class) {
            try {
                if (f98861 == null) {
                    HandlerThread handlerThread = new HandlerThread(m93072("्आ쪏\ud7acۨ㑀㰝揄簴䖞ꤹ\uf8cf\ue32e킮∻瘰噤ꭅ齙", ViewConfiguration.getKeyRepeatTimeout() >> 16).intern());
                    handlerThread.start();
                    f98861 = new Handler(handlerThread.getLooper());
                }
                handler = f98861;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m93072(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98860, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98860));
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

    /* JADX INFO: renamed from: ﻐ */
    public final HashMap<String, String> m93073(String str, int i3) {
        f98858 = (f98859 + 39) % 128;
        HashMap<String, String> mapM92889 = this.f98862.m92889(str, i3);
        int i4 = f98859 + 73;
        f98858 = i4 % 128;
        if (i4 % 2 != 0) {
            return mapM92889;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m93074(String str) {
        f98858 = (f98859 + 101) % 128;
        String strM92891 = this.f98862.m92891(str);
        int i3 = f98859 + 17;
        f98858 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM92891;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93075(String str, String str2) {
        f98859 = (f98858 + 25) % 128;
        m93077(str, str2);
        m93077(m93068(str), Long.toString(C13255jp.m93128()));
        f98859 = (f98858 + 9) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93076(String str) {
        int i3 = f98858 + 91;
        f98859 = i3 % 128;
        if (i3 % 2 == 0) {
            this.f98862.m92888(str);
        } else {
            this.f98862.m92888(str);
            int i4 = 80 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93077(String str, String str2) {
        int i3 = f98858 + 95;
        f98859 = i3 % 128;
        if (i3 % 2 == 0) {
            this.f98862.m92892(str, str2);
        } else {
            this.f98862.m92892(str, str2);
            int i4 = 27 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93078(final String str, final String str2, final a aVar) {
        m93071().post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.je.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13244je.this.m93077(str, str2);
                C13244je.m93070(C13244je.this, aVar);
            }
        });
        int i3 = f98859 + 49;
        f98858 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final int m93079(String str) {
        f98858 = (f98859 + 61) % 128;
        int iM92890 = this.f98862.m92890(str);
        int i3 = f98858 + 7;
        f98859 = i3 % 128;
        if (i3 % 2 == 0) {
            return iM92890;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m93080(final String str, final String str2, final a aVar) {
        m93071().post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.je.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13244je.this.m93075(str, str2);
                C13244je.m93070(C13244je.this, aVar);
            }
        });
        f98859 = (f98858 + InterfaceC13347c3.d.b.f99513d) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m93081(final String str, final c cVar) {
        m93071().post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.je.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                final String strM93074 = C13244je.this.m93074(str);
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.je.4.3
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        cVar.mo93083(strM93074);
                    }
                });
            }
        });
        int i3 = f98859 + InterfaceC13347c3.d.b.f99518i;
        f98858 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }
}
