package com.mbridge.msdk.newreward.function.command.receiver;

import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16740a;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16742c;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16743d;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16744e;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16745f;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16746g;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16748i;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16749j;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16750k;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16754a;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16755b;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16756c;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16757d;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16758e;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16759f;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16760g;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16761h;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16762i;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16751d {

    /* JADX INFO: renamed from: a */
    private static volatile C16751d f124773a;

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<EnumC16730f, Object> f124774b;

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<String, Object> f124775c;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.d$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124776a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124776a = iArr;
            try {
                iArr[EnumC16730f.RESTORE_DB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124776a[EnumC16730f.SMART_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124776a[EnumC16730f.CAMPAIGN_REDIRECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f124776a[EnumC16730f.SHOW_ADD_TEMPLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f124776a[EnumC16730f.SHOW_LIFE_CYCLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f124776a[EnumC16730f.SHOW_OR_PRELOAD_WEB_EC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f124776a[EnumC16730f.NORMAL_LOAD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f124776a[EnumC16730f.PRE_HANDLE_LOAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f124776a[EnumC16730f.UNIT_INIT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f124776a[EnumC16730f.BUILD_MORE_OFFER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f124776a[EnumC16730f.CHECK_IS_REQUEST_CONTROL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f124776a[EnumC16730f.UPDATE_CAM_TOKEN_RULE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f124776a[EnumC16730f.START_LOAD_CHECK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f124776a[EnumC16730f.CANDIDATE_LOAD_ACTION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f124776a[EnumC16730f.TEMP_PLAYER_INIT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f124776a[EnumC16730f.TEMP_PLAY_START_COUNT_DOWN.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f124776a[EnumC16730f.TEMP_PLAY_PROGRESS_COUNT_DOWN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f124776a[EnumC16730f.ADD_SHAKE_VIEW.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f124776a[EnumC16730f.ADD_BAIT_CLICK.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    private C16751d() {
    }

    /* JADX INFO: renamed from: a */
    public static C16751d m114091a() {
        if (f124773a == null) {
            synchronized (C16751d.class) {
                try {
                    if (f124773a == null) {
                        f124773a = new C16751d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f124773a;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC16737b> T m114092a(EnumC16730f enumC16730f) {
        int i3 = AnonymousClass1.f124776a[enumC16730f.ordinal()];
        if (i3 == 3) {
            return new C16760g();
        }
        if (i3 == 4) {
            return new C16755b();
        }
        if (i3 == 5) {
            return new C16754a();
        }
        if (i3 != 6) {
            return null;
        }
        if (this.f124774b == null) {
            this.f124774b = new ConcurrentHashMap<>();
        }
        ConcurrentHashMap<EnumC16730f, Object> concurrentHashMap = this.f124774b;
        EnumC16730f enumC16730f2 = EnumC16730f.SHOW_OR_PRELOAD_WEB_EC;
        C16761h c16761h = concurrentHashMap.containsKey(enumC16730f2) ? (C16761h) this.f124774b.get(enumC16730f2) : null;
        if (c16761h != null) {
            return c16761h;
        }
        C16761h c16761h2 = new C16761h();
        this.f124774b.put(enumC16730f2, c16761h2);
        return c16761h2;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC16737b> T m114093a(EnumC16730f enumC16730f, String str) {
        if (enumC16730f != EnumC16730f.SHOW_OR_PRELOAD_WEB_TEMPLATE) {
            return null;
        }
        if (this.f124775c == null) {
            this.f124775c = new ConcurrentHashMap<>();
        }
        C16762i c16762i = this.f124775c.containsKey(str) ? (C16762i) this.f124775c.get(str) : null;
        if (c16762i != null) {
            return c16762i;
        }
        C16762i c16762i2 = new C16762i();
        this.f124775c.put(str, c16762i2);
        return c16762i2;
    }

    /* JADX INFO: renamed from: a */
    public final void m114094a(String str) {
        ConcurrentHashMap<String, Object> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.f124775c) == null) {
            return;
        }
        concurrentHashMap.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public final <T extends InterfaceC16731a> T m114095b(EnumC16730f enumC16730f) {
        int i3 = AnonymousClass1.f124776a[enumC16730f.ordinal()];
        if (i3 == 1) {
            return new C16746g();
        }
        if (i3 == 2) {
            return new C16748i();
        }
        if (i3 == 4) {
            return new C16757d();
        }
        switch (i3) {
            case 7:
                return new C16743d();
            case 8:
                return new C16744e();
            case 9:
                return new C16749j();
            case 10:
                return new C16758e();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final <T extends InterfaceC16752e> T m114096c(EnumC16730f enumC16730f) {
        switch (AnonymousClass1.f124776a[enumC16730f.ordinal()]) {
            case 11:
                return new C16745f();
            case 12:
                return new C16750k();
            case 13:
                return new C16742c();
            case 14:
                if (this.f124774b == null) {
                    this.f124774b = new ConcurrentHashMap<>();
                }
                ConcurrentHashMap<EnumC16730f, Object> concurrentHashMap = this.f124774b;
                EnumC16730f enumC16730f2 = EnumC16730f.CANDIDATE_LOAD_ACTION;
                T t2 = concurrentHashMap.containsKey(enumC16730f2) ? (T) this.f124774b.get(enumC16730f2) : null;
                if (t2 != null) {
                    return t2;
                }
                C16740a c16740a = new C16740a();
                this.f124774b.put(enumC16730f2, c16740a);
                return c16740a;
            case 15:
            case 16:
            case 17:
                return new C16759f(enumC16730f);
            case 18:
            case 19:
                return new C16756c(enumC16730f);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m114097d(EnumC16730f enumC16730f) {
        ConcurrentHashMap<EnumC16730f, Object> concurrentHashMap;
        if (enumC16730f == null || (concurrentHashMap = this.f124774b) == null) {
            return;
        }
        concurrentHashMap.remove(enumC16730f);
    }
}
