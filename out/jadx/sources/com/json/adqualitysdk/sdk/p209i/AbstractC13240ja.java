package com.json.adqualitysdk.sdk.p209i;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ja */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC13240ja {

    /* JADX INFO: renamed from: ｋ */
    private static AbstractC13240ja f98782;

    /* JADX INFO: renamed from: ﻛ */
    boolean f98783 = false;

    /* JADX INFO: renamed from: ﾒ */
    private Set<InterfaceC13245jf> f98784 = new HashSet();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ja$d */
    /* JADX INFO: loaded from: classes4.dex */
    @TargetApi(14)
    static class d extends AbstractC13240ja implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: ﱡ */
        private static int f98785 = 0;

        /* JADX INFO: renamed from: ﺙ */
        private static int f98786 = 1;

        /* JADX INFO: renamed from: ｋ */
        private static long f98787 = 493827361334544828L;

        /* JADX INFO: renamed from: ﻐ */
        private Map<Activity, Boolean> f98788;

        /* JADX INFO: renamed from: ﾇ */
        private WeakReference<Activity> f98789;

        /* JADX INFO: renamed from: ﾒ */
        private WeakReference<Application> f98790;

        private d() {
            this.f98788 = new WeakHashMap();
        }

        /* synthetic */ d(byte b3) {
            this();
        }

        /* JADX INFO: renamed from: ﻐ */
        private void m93016(final Activity activity) {
            this.f98789 = new WeakReference<>(activity);
            C13278t.m93381(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.d.3
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() throws Exception {
                    C13260ju.m93164(activity);
                }
            });
            f98785 = (f98786 + 29) % 128;
        }

        /* JADX INFO: renamed from: ﻛ */
        private void m93017(Activity activity) {
            int i3 = f98786 + 47;
            f98785 = i3 % 128;
            if (i3 % 2 != 0) {
                m93010().iterator();
                throw null;
            }
            Iterator<InterfaceC13245jf> it = m93010().iterator();
            while (it.hasNext()) {
                int i4 = f98786 + 83;
                f98785 = i4 % 128;
                if (i4 % 2 != 0) {
                    it.next().mo90879(activity);
                    throw null;
                }
                it.next().mo90879(activity);
            }
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m93018(String str, int i3) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13212i.f98522) {
                try {
                    char[] cArrM92874 = C13212i.m92874(f98787, cArr, i3);
                    C13212i.f98521 = 4;
                    while (true) {
                        int i4 = C13212i.f98521;
                        if (i4 < cArrM92874.length) {
                            C13212i.f98520 = i4 - 4;
                            int i5 = C13212i.f98521;
                            cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98787));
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

        /* JADX INFO: renamed from: ｋ */
        private void m93019(Activity activity) {
            f98785 = (f98786 + 1) % 128;
            Iterator<InterfaceC13245jf> it = m93010().iterator();
            f98785 = (f98786 + 1) % 128;
            while (it.hasNext()) {
                it.next().mo90878(activity);
                f98786 = (f98785 + 89) % 128;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            try {
                synchronized (AbstractC13240ja.class) {
                    try {
                        if (this.f98789 == null) {
                            m93016(activity);
                            AbstractC13240ja.class.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator<InterfaceC13245jf> it = m93010().iterator();
                while (it.hasNext()) {
                    it.next().onActivityCreated(activity, bundle);
                }
            } catch (Exception e3) {
                C13262jw.m93190(m93018("뚆䡯뛁膿ဃ佯茔逗뢯ሹ㤰陴ﬀ徖戯륔숵皏謹쁱\u2d2fⵠ걘\ueaa8瑘쑦핎ඎ彃סּﹺ咄ꙵ鉆", ExpandableListView.getPackedPositionGroup(0L)).intern(), m93018("籋\u2063簎\ue9ad꽺橩㱰嫉탯㜲虱델ㆋ㞐\udd46鱧ࣸẛ㑑\ue540\ue7e2䕫ጱ쾅뺉걪樹⢢閎鍛", (-1) - ImageFormat.getBitsPerPixel(0)).intern(), (Throwable) e3, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            int i3 = f98786 + 123;
            f98785 = i3 % 128;
            try {
                if (i3 % 2 != 0) {
                    m93010().iterator();
                    throw null;
                }
                Iterator<InterfaceC13245jf> it = m93010().iterator();
                while (it.hasNext()) {
                    int i4 = f98786 + 83;
                    f98785 = i4 % 128;
                    if (i4 % 2 != 0) {
                        it.next().onActivityDestroyed(activity);
                        int i5 = 68 / 0;
                    } else {
                        it.next().onActivityDestroyed(activity);
                    }
                }
            } catch (Exception e3) {
                C13262jw.m93190(m93018("뚆䡯뛁膿ဃ佯茔逗뢯ሹ㤰陴ﬀ徖戯륔숵皏謹쁱\u2d2fⵠ걘\ueaa8瑘쑦핎ඎ彃סּﹺ咄ꙵ鉆", Process.myTid() >> 22).intern(), m93018("\ue4a2﴾\ue4e7㓰鞢辎Ҩ술\u0db2틕뺩嚟ꥢ\ueacd\ue59e禀逑쏆ಉ§缋頶⯩⩥♷無勴쵃൭丛秕鑥", Process.getGidForName("") + 1).intern(), (Throwable) e3, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            int i3 = f98786 + 73;
            f98785 = i3 % 128;
            try {
                if (i3 % 2 != 0) {
                    m93010().iterator();
                    throw null;
                }
                Iterator<InterfaceC13245jf> it = m93010().iterator();
                while (it.hasNext()) {
                    int i4 = f98785 + InterfaceC13347c3.d.b.f99513d;
                    f98786 = i4 % 128;
                    if (i4 % 2 == 0) {
                        it.next().onActivityPaused(activity);
                        throw null;
                    }
                    it.next().onActivityPaused(activity);
                }
            } catch (Exception e3) {
                C13262jw.m93190(m93018("뚆䡯뛁膿ဃ佯茔逗뢯ሹ㤰陴ﬀ徖戯륔숵皏謹쁱\u2d2fⵠ걘\ueaa8瑘쑦핎ඎ彃סּﹺ咄ꙵ鉆", ((byte) KeyEvent.getModifierMetaStateMask()) + 1).intern(), m93018("퇙刜톜鯒膳徛ኹ\uf75bꊐˀꢸ蚊鰙䗯\uf38fꦕꕪ泤᪘킲䩰㜔㷸賓ገ\ude05䓢ᵁ㠝", Color.blue(0)).intern(), (Throwable) e3, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            try {
                m93016(activity);
                Iterator<InterfaceC13245jf> it = m93010().iterator();
                while (it.hasNext()) {
                    int i3 = f98786 + 23;
                    f98785 = i3 % 128;
                    if (i3 % 2 != 0) {
                        it.next().onActivityResumed(activity);
                        throw null;
                    }
                    it.next().onActivityResumed(activity);
                }
                f98785 = (f98786 + 101) % 128;
            } catch (Exception e3) {
                C13262jw.m93190(m93018("뚆䡯뛁膿ဃ佯茔逗뢯ሹ㤰陴ﬀ徖戯륔숵皏謹쁱\u2d2fⵠ걘\ueaa8瑘쑦핎ඎ彃סּﹺ咄ꙵ鉆", (-1) - TextUtils.lastIndexOf("", '0')).intern(), m93018("뇏ᘤ놊\udfea\ueb5b\uf02e硑靍\ue6a8굵쉐⤿ﰏǗ饧ؠ야⣜灰缇⩦猬圐嗓猚騻⸌닼堊ꔜ", TextUtils.getOffsetAfter("", 0)).intern(), (Throwable) e3, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            try {
                Iterator<InterfaceC13245jf> it = m93010().iterator();
                f98786 = (f98785 + InterfaceC13347c3.d.b.f99518i) % 128;
                while (it.hasNext()) {
                    int i3 = f98786 + 1;
                    f98785 = i3 % 128;
                    if (i3 % 2 != 0) {
                        it.next().onActivitySaveInstanceState(activity, bundle);
                        throw null;
                    }
                    it.next().onActivitySaveInstanceState(activity, bundle);
                }
            } catch (Exception e3) {
                C13262jw.m93190(m93018("뚆䡯뛁膿ဃ佯茔逗뢯ሹ㤰陴ﬀ徖戯륔숵皏謹쁱\u2d2fⵠ걘\ueaa8瑘쑦핎ඎ彃סּﹺ咄ꙵ鉆", TextUtils.getTrimmedLength("")).intern(), m93018("폷ᆷ펲\ud879♰頏땺\uf575\ue13b암ཻ䄞鸷ل呌渁Ꝅ⽏뵛ᜦ䡞璿騻㷳ᄦ鶭\ue337\udaf9㨹ꊘ젖菡쌉쮘ᄗꣃ\ue403ც翶内", (-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), (Throwable) e3, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            try {
                if (this.f98789 == null) {
                    m93016(activity);
                }
                synchronized (this) {
                    this.f98788.put(activity, Boolean.TRUE);
                }
                Iterator<InterfaceC13245jf> it = m93010().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStarted(activity);
                }
                if (activity.getLocalClassName().equals(m93018("䆃㧺䇠\uf029礂귕\uea17朆줸\uf0cf倖璟చ⹕ଫ寵㔣ܚ\ue23e⊲\uda26峴씁\u086e荝뗿뱋\uef52ꡳ諊靮뙢其\ue3c4乏鵹癬㢾ₖ携ᾐᆢᮖ䬝쒊皒\uf2b6", ViewConfiguration.getTapTimeout() >> 16).intern())) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.f98788.size() == 1 && !this.f98783) {
                            m93019(activity);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e3) {
                C13262jw.m93190(m93018("뚆䡯뛁膿ဃ佯茔逗뢯ሹ㤰陴ﬀ徖戯륔숵皏謹쁱\u2d2fⵠ걘\ueaa8瑘쑦핎ඎ彃סּﹺ咄ꙵ鉆", 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), m93018("ꊦ\ued52ꋣ⒜Რ윧辪萤ᷞ驼㖫Ḷ\uef66瑱溜ㄩ형펪螋䠎㤏衚ꃫ招恢慟\ud9f0藬䭣幪", (-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), (Throwable) e3, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            int size;
            try {
                Iterator<InterfaceC13245jf> it = m93010().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStopped(activity);
                }
                this.f98783 = activity.isChangingConfigurations();
                synchronized (this) {
                    try {
                        if (!this.f98788.containsKey(activity) || activity.getLocalClassName().equals(m93018("䆃㧺䇠\uf029礂귕\uea17朆줸\uf0cf倖璟చ⹕ଫ寵㔣ܚ\ue23e⊲\uda26峴씁\u086e荝뗿뱋\uef52ꡳ諊靮뙢其\ue3c4乏鵹癬㢾ₖ携ᾐᆢᮖ䬝쒊皒\uf2b6", Gravity.getAbsoluteGravity(0, 0)).intern())) {
                            size = -1;
                        } else {
                            this.f98788.remove(activity);
                            size = this.f98788.size();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size < 0 || size != 0 || this.f98783) {
                    return;
                }
                m93017(activity);
            } catch (Exception e3) {
                C13262jw.m93190(m93018("뚆䡯뛁膿ဃ佯茔逗뢯ሹ㤰陴ﬀ徖戯륔숵皏謹쁱\u2d2fⵠ걘\ueaa8瑘쑦핎ඎ彃סּﹺ咄ꙵ鉆", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1).intern(), m93018("䃛괆䂞擈ᦷ犾誽晙嶊\u2fe5ゼꮯഛ뫵残蒰㑨鏾芜ﶗ\udb72젎ꗼ흂舟℅\udce5ぱꤞḾ", TextUtils.getOffsetAfter("", 0)).intern(), (Throwable) e3, false);
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13240ja
        /* JADX INFO: renamed from: ｋ */
        public final Activity mo93011() {
            int i3 = f98785;
            f98786 = (i3 + 73) % 128;
            WeakReference<Activity> weakReference = this.f98789;
            if (weakReference == null) {
                return null;
            }
            f98786 = (i3 + 73) % 128;
            return weakReference.get();
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13240ja
        /* JADX INFO: renamed from: ﾇ */
        public final synchronized void mo93013(Application application, Activity activity) {
            try {
                if (this.f98790 == null) {
                    this.f98790 = new WeakReference<>(application);
                    if (activity != null) {
                        m93016(activity);
                        synchronized (this) {
                            this.f98788.put(activity, Boolean.TRUE);
                        }
                    }
                    application.registerActivityLifecycleCallbacks(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13240ja
        /* JADX INFO: renamed from: ﾒ */
        public final synchronized boolean mo93015() {
            f98785 = (f98786 + 67) % 128;
            if (this.f98788.size() <= 0) {
                return false;
            }
            f98786 = (f98785 + 67) % 128;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ja$e */
    /* JADX INFO: loaded from: classes12.dex */
    static class e extends AbstractC13240ja {

        /* JADX INFO: renamed from: ｋ */
        private static char[] f98792 = {'0', 'b', 'k', 'n', 'o', 'o', 'n', 'v'};

        /* JADX INFO: renamed from: ﾇ */
        private static int f98793 = 1;

        /* JADX INFO: renamed from: ﾒ */
        private static int f98794;

        /* JADX INFO: renamed from: ﻐ */
        private Context f98795;

        private e() {
        }

        /* synthetic */ e(byte b3) {
            this();
        }

        /* JADX INFO: renamed from: ﾇ */
        private static String m93020(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                    System.arraycopy(f98792, i3, cArr, 0, i4);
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

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13240ja
        /* JADX INFO: renamed from: ｋ */
        public final Activity mo93011() {
            int i3 = f98793;
            int i4 = i3 + 7;
            f98794 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 23 / 0;
            }
            f98794 = (i3 + 125) % 128;
            return null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13240ja
        /* JADX INFO: renamed from: ﾇ */
        public final synchronized void mo93013(Application application, Activity activity) {
            if (application != null) {
                int i3 = f98793 + 125;
                f98794 = i3 % 128;
                if (i3 % 2 == 0) {
                    this.f98795 = application.getApplicationContext();
                    return;
                } else {
                    this.f98795 = application.getApplicationContext();
                    throw null;
                }
            }
            if (activity != null) {
                this.f98795 = activity.getApplicationContext();
            }
            int i4 = f98794 + 97;
            f98793 = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            } else {
                throw null;
            }
            throw th;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13240ja
        /* JADX INFO: renamed from: ﾒ */
        public final boolean mo93015() {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
            int i3 = f98794 + 47;
            f98793 = i3 % 128;
            if (i3 % 2 != 0 ? (runningAppProcesses = ((ActivityManager) this.f98795.getSystemService(m93020("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 8, 0, 0}).intern())).getRunningAppProcesses()) == null : (runningAppProcesses = ((ActivityManager) this.f98795.getSystemService(m93020("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 8, 0, 0}).intern())).getRunningAppProcesses()) == null) {
                int i4 = f98793 + 65;
                f98794 = i4 % 128;
                return i4 % 2 != 0;
            }
            String packageName = this.f98795.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100) {
                    int i5 = f98794 + 83;
                    f98793 = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 68 / 0;
                        if (runningAppProcessInfo.processName.equals(packageName)) {
                            return true;
                        }
                    } else if (runningAppProcessInfo.processName.equals(packageName)) {
                        return true;
                    }
                }
                f98794 = (f98793 + 123) % 128;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static synchronized AbstractC13240ja m93009() {
        try {
            if (f98782 == null) {
                f98782 = new d((byte) 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f98782;
    }

    /* JADX INFO: renamed from: ﻛ */
    protected final synchronized List<InterfaceC13245jf> m93010() {
        return new ArrayList(this.f98784);
    }

    /* JADX INFO: renamed from: ｋ */
    public abstract Activity mo93011();

    /* JADX INFO: renamed from: ｋ */
    public final synchronized void m93012(InterfaceC13245jf interfaceC13245jf) {
        this.f98784.remove(interfaceC13245jf);
    }

    /* JADX INFO: renamed from: ﾇ */
    public abstract void mo93013(Application application, Activity activity);

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void m93014(InterfaceC13245jf interfaceC13245jf) {
        this.f98784.add(interfaceC13245jf);
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract boolean mo93015();
}
