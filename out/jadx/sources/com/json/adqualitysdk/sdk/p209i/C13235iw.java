package com.json.adqualitysdk.sdk.p209i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.ImageFormat;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iw */
/* JADX INFO: loaded from: classes7.dex */
public final class C13235iw extends BroadcastReceiver {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98686 = 1;

    /* JADX INFO: renamed from: ﱟ */
    private static int f98687;

    /* JADX INFO: renamed from: ｋ */
    private static String f98688;

    /* JADX INFO: renamed from: ﾒ */
    private static long f98689;

    /* JADX INFO: renamed from: ﻛ */
    private Context f98691;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f98690 = false;

    /* JADX INFO: renamed from: ﾇ */
    private Set<InterfaceC13232it> f98692 = new HashSet();

    static {
        m92953();
        f98688 = m92957("\uf222칸諺䝈χ\udc2b颡唨ᆐ\uedf4깲櫒❲\ue3b4밡碖㔕\uf19b췻蹽", View.MeasureSpec.getMode(0) + 15473).intern();
        int i3 = f98687 + 17;
        f98686 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public C13235iw(Context context) {
        this.f98691 = context.getApplicationContext();
        C13270l.m93292(f98688, m92957("\uf23f纈\ueb1a垛쀁䲇뤍○阑ʕ轆ﮅ搒킎崃즇㨟ꚜግ龋ࡘ璋\ue11f涘\ude11䪜뜀⎒갂ᣟ", ((Process.getThreadPriority(0) + 20) >> 6) + 35969).intern());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(m92957("\uf20d艷ዢꍁ㏗쁌傶\ue171熪ؔ隊❅띳䟲푤擙\uf512藪ᨙꪍ㬆쮰堡\ue8bb磝ॗ駇\u2e6f뻹佲\udf99氏ﲍ贷ᶡ귖", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 28789).intern());
        this.f98691.registerReceiver(this, intentFilter);
    }

    /* JADX INFO: renamed from: ﮐ */
    private synchronized Set<InterfaceC13232it> m92952() {
        HashSet hashSet;
        hashSet = new HashSet(this.f98692);
        f98687 = (f98686 + InterfaceC13347c3.d.b.f99516g) % 128;
        return hashSet;
    }

    /* JADX INFO: renamed from: ﻏ */
    static void m92953() {
        f98689 = -8861012980202999188L;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static NetworkInfo m92954(Context context) {
        int i3 = f98687;
        int i4 = (i3 + 35) % 128;
        f98686 = i4;
        if (context != null) {
            f98687 = (i4 + 47) % 128;
            return ((ConnectivityManager) context.getSystemService(m92957("\uf20fǸᗴ⧳㷥\u31e8䗺姘淂懖痖觜", (ViewConfiguration.getWindowTouchSlop() >> 8) + 62459).intern())).getActiveNetworkInfo();
        }
        int i5 = i3 + 113;
        f98686 = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m92955(C13235iw c13235iw, Context context) {
        boolean zM92960;
        int i3 = f98686 + 99;
        f98687 = i3 % 128;
        if (i3 % 2 != 0) {
            zM92960 = m92960(context);
            int i4 = 99 / 0;
        } else {
            zM92960 = m92960(context);
        }
        f98687 = (f98686 + 107) % 128;
        return zM92960;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m92956() {
        int i3 = f98687 + 61;
        f98686 = i3 % 128;
        if (i3 % 2 != 0) {
            return f98688;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92957(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98689);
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

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m92958(C13235iw c13235iw, boolean z2) {
        int i3 = f98687 + 93;
        f98686 = i3 % 128;
        int i4 = i3 % 2;
        c13235iw.m92959(z2);
        if (i4 == 0) {
            throw null;
        }
        int i5 = f98687 + BuildConfig.API_LEVEL;
        f98686 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private synchronized void m92959(boolean z2) {
        int i3 = f98686;
        this.f98690 = z2;
        int i4 = i3 + 19;
        f98687 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static boolean m92960(Context context) {
        f98687 = (f98686 + 31) % 128;
        NetworkInfo networkInfoM92954 = m92954(context);
        if (networkInfoM92954 == null || !networkInfoM92954.isConnected()) {
            f98687 = (f98686 + BuildConfig.API_LEVEL) % 128;
            return false;
        }
        String str = f98688;
        StringBuilder sb = new StringBuilder();
        sb.append(m92957("\uf222퇦뗆駖綿䆵▝\u09c5", 9198 - ImageFormat.getBitsPerPixel(0)).intern());
        sb.append(networkInfoM92954.getTypeName());
        sb.append(m92957("\uf24c댴灵ㆳ\uf6ee됮畭㪅\ufbd1뤛縌", 16698 - ImageFormat.getBitsPerPixel(0)).intern());
        C13270l.m93295(str, sb.toString());
        f98687 = (f98686 + 31) % 128;
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.5

            /* JADX INFO: renamed from: ﻏ */
            private static int f98693 = 1;

            /* JADX INFO: renamed from: ﻐ */
            private static long f98694 = 8220718150332713057L;

            /* JADX INFO: renamed from: ﾒ */
            private static int f98695;

            /* JADX INFO: renamed from: ﾇ */
            private static String m92967(String str, int i3) {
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
                                cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98694);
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

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                f98695 = (f98693 + 33) % 128;
                try {
                    if (intent.getAction().equals(m92967("ࠀ鄐㨻썎汲\uf593麿➖샷樓\uf323鰚╶캝垽\uf0de馿⌭찀啢﹃螯₈짼勀ﰰ蔎\u2e70띜傽呂苨⯀듐常\ue719", KeyEvent.getDeadChar(0, 0) + 39199).intern())) {
                        C13270l.m93295(C13235iw.m92956(), m92967("\u082f\udcb5ꅷ瘅嫊⽦\uf42c\ud896궊爷䛥⮔\uf048쓿ꦻ繗䌇៉ﱧ섻閕窇伿Ꮷ\uf897쵏釾", 54448 - TextUtils.lastIndexOf("", '0', 0)).intern());
                        if (intent.getBooleanExtra(m92967("ࠏ䵛芈쟱ᵛ劦韺\ued51⊽柵뵅\uf2af㟩赉", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 17748).intern(), false)) {
                            C13270l.m93295(C13235iw.m92956(), m92967("࠵㟚瞢띪\uf748㝙盠뚄\uf697㙥癿똞\uf5e0㖢疜땓\uf523㔉璗뒫\uf472㑀琭돱\uf3ca㎎獦덖\uf31c㋲犢", 16340 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern());
                            C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.5.5
                                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo90808() {
                                    C13235iw.this.m92962();
                                    C13235iw.m92958(C13235iw.this, false);
                                }
                            });
                        } else if (!C13235iw.m92955(C13235iw.this, context)) {
                            C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.5.2
                                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo90808() {
                                    C13235iw.m92958(C13235iw.this, false);
                                    C13235iw.this.m92962();
                                }
                            });
                        } else {
                            C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.5.1
                                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo90808() {
                                    C13235iw.m92958(C13235iw.this, true);
                                    C13235iw.this.m92966();
                                }
                            });
                            f98695 = (f98693 + 47) % 128;
                        }
                    }
                } catch (Exception e3) {
                    C13262jw.m93190(C13235iw.m92956(), m92967("ࠤ聲ᣑ鄭⦗ꆤ㩎늨䭉썧寅퐘沈\ue4ef絊\uf5a7踇ٵ", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34912).intern(), (Throwable) e3, false);
                }
            }
        });
        int i3 = f98687 + 19;
        f98686 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final synchronized boolean m92961() {
        boolean z2;
        int i3 = f98687;
        z2 = this.f98690;
        f98686 = (i3 + 89) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m92962() {
        int i3 = f98686 + 19;
        f98687 = i3 % 128;
        if (i3 % 2 != 0) {
            m92952().iterator();
            throw null;
        }
        Iterator<InterfaceC13232it> it = m92952().iterator();
        f98686 = (f98687 + 69) % 128;
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized void m92963(InterfaceC13232it interfaceC13232it) {
        int i3 = f98686 + 79;
        f98687 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f98692.add(interfaceC13232it);
            throw null;
        }
        this.f98692.add(interfaceC13232it);
        int i4 = f98687 + 5;
        f98686 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
            return;
        }
        return;
        throw th;
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m92964() {
        f98687 = (f98686 + InterfaceC13347c3.d.b.f99516g) % 128;
        this.f98691.unregisterReceiver(this);
        int i3 = f98686 + 105;
        f98687 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 26 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final synchronized void m92965(InterfaceC13232it interfaceC13232it) {
        f98687 = (f98686 + 29) % 128;
        this.f98692.remove(interfaceC13232it);
        int i3 = f98686 + 25;
        f98687 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m92966() {
        Iterator<InterfaceC13232it> it = m92952().iterator();
        f98687 = (f98686 + 3) % 128;
        while (it.hasNext()) {
            int i3 = f98687 + 55;
            f98686 = i3 % 128;
            if (i3 % 2 == 0) {
                it.next().mo90873();
                int i4 = 25 / 0;
            } else {
                it.next().mo90873();
            }
        }
        f98687 = (f98686 + 25) % 128;
    }
}
