package com.kursx.smartbook.prefs;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/KeyValue;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/kursx/smartbook/prefs/SBKey;", C14170v8.h.f104159W, "defaultValue", "<init>", "(Lcom/kursx/smartbook/prefs/SBKey;Ljava/lang/Object;)V", "a", "Lcom/kursx/smartbook/prefs/SBKey;", "A", "()Lcom/kursx/smartbook/prefs/SBKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "z", "()Ljava/lang/Object;", "setDefaultValue", "(Ljava/lang/Object;)V", "c", "Companion", "prefs_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class KeyValue<T> {

    /* JADX INFO: renamed from: A */
    private static final KeyValue f112489A;

    /* JADX INFO: renamed from: B */
    private static final KeyValue f112490B;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static KeyValue f112492d = new KeyValue(SBKey.PREMIUM_COST.f112644c, "$10.00");

    /* JADX INFO: renamed from: e */
    private static KeyValue f112493e = new KeyValue(SBKey.REWORD_PREMIUM_COST.f112663c, "$9.00");

    /* JADX INFO: renamed from: f */
    private static KeyValue f112494f = new KeyValue(SBKey.SUBSCRIPTION_COST.f112723c, "$2.00");

    /* JADX INFO: renamed from: g */
    private static KeyValue f112495g = new KeyValue(SBKey.YEAR_SUBSCRIPTION_COST.f112738c, "$20.00");

    /* JADX INFO: renamed from: h */
    private static KeyValue f112496h = new KeyValue(SBKey.DISABLED_TRANSLATORS.f112590c, "");

    /* JADX INFO: renamed from: i */
    private static KeyValue f112497i = new KeyValue(SBKey.DONATION_COST.f112591c, "$5.00");

    /* JADX INFO: renamed from: j */
    private static final KeyValue f112498j;

    /* JADX INFO: renamed from: k */
    private static final KeyValue f112499k;

    /* JADX INFO: renamed from: l */
    private static final KeyValue f112500l;

    /* JADX INFO: renamed from: m */
    private static final KeyValue f112501m;

    /* JADX INFO: renamed from: n */
    private static KeyValue f112502n;

    /* JADX INFO: renamed from: o */
    private static KeyValue f112503o;

    /* JADX INFO: renamed from: p */
    private static KeyValue f112504p;

    /* JADX INFO: renamed from: q */
    private static KeyValue f112505q;

    /* JADX INFO: renamed from: r */
    private static KeyValue f112506r;

    /* JADX INFO: renamed from: s */
    private static KeyValue f112507s;

    /* JADX INFO: renamed from: t */
    private static KeyValue f112508t;

    /* JADX INFO: renamed from: u */
    private static KeyValue f112509u;

    /* JADX INFO: renamed from: v */
    private static KeyValue f112510v;

    /* JADX INFO: renamed from: w */
    private static KeyValue f112511w;

    /* JADX INFO: renamed from: x */
    private static KeyValue f112512x;

    /* JADX INFO: renamed from: y */
    private static KeyValue f112513y;

    /* JADX INFO: renamed from: z */
    private static KeyValue f112514z;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SBKey key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object defaultValue;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u000bR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006¢\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u000bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000bR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u000b\"\u0004\b(\u0010\rR(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\t\u001a\u0004\b*\u0010\u000b\"\u0004\b+\u0010\rR(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\t\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010\rR(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000b\"\u0004\b1\u0010\rR(\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\t\u001a\u0004\b3\u0010\u000b\"\u0004\b4\u0010\rR(\u00105\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\t\u001a\u0004\b6\u0010\u000b\"\u0004\b7\u0010\rR(\u00108\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\t\u001a\u0004\b9\u0010\u000b\"\u0004\b:\u0010\rR(\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\t\u001a\u0004\b<\u0010\u000b\"\u0004\b=\u0010\rR(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\t\u001a\u0004\b?\u0010\u000b\"\u0004\b@\u0010\rR(\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\t\u001a\u0004\bB\u0010\u000b\"\u0004\bC\u0010\rR(\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010\t\u001a\u0004\bE\u0010\u000b\"\u0004\bF\u0010\rR(\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010\t\u001a\u0004\bH\u0010\u000b\"\u0004\bI\u0010\rR(\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\t\u001a\u0004\bL\u0010\u000b\"\u0004\bM\u0010\rR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020J0\u00078\u0006¢\u0006\f\n\u0004\bN\u0010\t\u001a\u0004\bO\u0010\u000bR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020J0\u00078\u0006¢\u0006\f\n\u0004\bP\u0010\t\u001a\u0004\bQ\u0010\u000b¨\u0006R"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/KeyValue$Companion;", "", "<init>", "()V", "", "z", "()Ljava/lang/String;", "Lcom/kursx/smartbook/prefs/KeyValue;", "PREMIUM_COST", "Lcom/kursx/smartbook/prefs/KeyValue;", "e", "()Lcom/kursx/smartbook/prefs/KeyValue;", "setPREMIUM_COST", "(Lcom/kursx/smartbook/prefs/KeyValue;)V", "REWORD_PREMIUM_COST", "g", "setREWORD_PREMIUM_COST", "SUBSCRIPTION_COST", "w", "setSUBSCRIPTION_COST", "YEAR_SUBSCRIPTION_COST", "y", "setYEAR_SUBSCRIPTION_COST", "DISABLED_TRANSLATORS", "a", "setDISABLED_TRANSLATORS", "DONATION_COST", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setDONATION_COST", "", "SELECTION_SAVED_WORDS", "h", "SETTINGS_PARAGRAPH", CampaignEx.JSON_KEY_AD_Q, "REWORD_COLORS", "f", "NMT_FROM_PAST", "c", "SETTINGS_LINE", "o", "setSETTINGS_LINE", "SETTINGS_ADD_SPEAKER_SWAP", "i", "setSETTINGS_ADD_SPEAKER_SWAP", "SETTINGS_AUDIO_SCROLLING", "j", "setSETTINGS_AUDIO_SCROLLING", "SETTINGS_LEFT", C13832nb.f102296q, "setSETTINGS_LEFT", "SETTINGS_VERTICAL_INDENTS", "u", "setSETTINGS_VERTICAL_INDENTS", "SETTINGS_PAGER_BOTTOM_SPACE", TtmlNode.TAG_P, "setSETTINGS_PAGER_BOTTOM_SPACE", "SETTINGS_HIDE_TRANSLATION_IN_PANEL", "m", "setSETTINGS_HIDE_TRANSLATION_IN_PANEL", "SETTINGS_AUTO_EXPAND_TRANSLATION", CampaignEx.JSON_KEY_AD_K, "setSETTINGS_AUTO_EXPAND_TRANSLATION", "SETTINGS_TRANSLATION_IN_TOP", "t", "setSETTINGS_TRANSLATION_IN_TOP", "SETTINGS_BOOK_ON_START", "l", "setSETTINGS_BOOK_ON_START", "USERS_BOOK_DOWNLOADED", "x", "setUSERS_BOOK_DOWNLOADED", "PIN_OXFORD_LOOKUP", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setPIN_OXFORD_LOOKUP", "", "SETTINGS_SPACING", "s", "setSETTINGS_SPACING", "SLEEP_TIMER", "v", "SETTINGS_RECOMMENDATIONS_CLICKS", "r", "prefs_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KeyValue m104901a() {
            return KeyValue.f112496h;
        }

        /* JADX INFO: renamed from: b */
        public final KeyValue m104902b() {
            return KeyValue.f112497i;
        }

        /* JADX INFO: renamed from: c */
        public final KeyValue m104903c() {
            return KeyValue.f112501m;
        }

        /* JADX INFO: renamed from: d */
        public final KeyValue m104904d() {
            return KeyValue.f112513y;
        }

        /* JADX INFO: renamed from: e */
        public final KeyValue m104905e() {
            return KeyValue.f112492d;
        }

        /* JADX INFO: renamed from: f */
        public final KeyValue m104906f() {
            return KeyValue.f112500l;
        }

        /* JADX INFO: renamed from: g */
        public final KeyValue m104907g() {
            return KeyValue.f112493e;
        }

        /* JADX INFO: renamed from: h */
        public final KeyValue m104908h() {
            return KeyValue.f112498j;
        }

        /* JADX INFO: renamed from: i */
        public final KeyValue m104909i() {
            return KeyValue.f112503o;
        }

        /* JADX INFO: renamed from: j */
        public final KeyValue m104910j() {
            return KeyValue.f112504p;
        }

        /* JADX INFO: renamed from: k */
        public final KeyValue m104911k() {
            return KeyValue.f112509u;
        }

        /* JADX INFO: renamed from: l */
        public final KeyValue m104912l() {
            return KeyValue.f112511w;
        }

        /* JADX INFO: renamed from: m */
        public final KeyValue m104913m() {
            return KeyValue.f112508t;
        }

        /* JADX INFO: renamed from: n */
        public final KeyValue m104914n() {
            return KeyValue.f112505q;
        }

        /* JADX INFO: renamed from: o */
        public final KeyValue m104915o() {
            return KeyValue.f112502n;
        }

        /* JADX INFO: renamed from: p */
        public final KeyValue m104916p() {
            return KeyValue.f112507s;
        }

        /* JADX INFO: renamed from: q */
        public final KeyValue m104917q() {
            return KeyValue.f112499k;
        }

        /* JADX INFO: renamed from: r */
        public final KeyValue m104918r() {
            return KeyValue.f112490B;
        }

        /* JADX INFO: renamed from: s */
        public final KeyValue m104919s() {
            return KeyValue.f112514z;
        }

        /* JADX INFO: renamed from: t */
        public final KeyValue m104920t() {
            return KeyValue.f112510v;
        }

        /* JADX INFO: renamed from: u */
        public final KeyValue m104921u() {
            return KeyValue.f112506r;
        }

        /* JADX INFO: renamed from: v */
        public final KeyValue m104922v() {
            return KeyValue.f112489A;
        }

        /* JADX INFO: renamed from: w */
        public final KeyValue m104923w() {
            return KeyValue.f112494f;
        }

        /* JADX INFO: renamed from: x */
        public final KeyValue m104924x() {
            return KeyValue.f112512x;
        }

        /* JADX INFO: renamed from: y */
        public final KeyValue m104925y() {
            return KeyValue.f112495g;
        }

        /* JADX INFO: renamed from: z */
        public final String m104926z() {
            return "z";
        }
    }

    static {
        SBKey.SELECTION_SAVED_WORDS selection_saved_words = SBKey.SELECTION_SAVED_WORDS.f112667c;
        Boolean bool = Boolean.TRUE;
        f112498j = new KeyValue(selection_saved_words, bool);
        f112499k = new KeyValue(SBKey.SETTINGS_PARAGRAPH.f112693c, bool);
        f112500l = new KeyValue(SBKey.REWORD_COLORS.f112661c, bool);
        SBKey.NMT_FROM_PAST nmt_from_past = SBKey.NMT_FROM_PAST.f112632c;
        Boolean bool2 = Boolean.FALSE;
        f112501m = new KeyValue(nmt_from_past, bool2);
        f112502n = new KeyValue(SBKey.SETTINGS_LINE.f112688c, bool2);
        f112503o = new KeyValue(SBKey.SETTINGS_ADD_SPEAKER_SWAP.f112669c, bool2);
        f112504p = new KeyValue(SBKey.SETTINGS_AUDIO_SCROLLING.f112671c, bool2);
        f112505q = new KeyValue(SBKey.SETTINGS_LEFT.f112687c, bool2);
        f112506r = new KeyValue(SBKey.SETTINGS_VERTICAL_INDENTS.f112712c, bool2);
        f112507s = new KeyValue(SBKey.SETTINGS_PAGER_BOTTOM_SPACE.f112692c, bool2);
        f112508t = new KeyValue(SBKey.SETTINGS_HIDE_TRANSLATION_IN_PANEL.f112685c, bool2);
        f112509u = new KeyValue(SBKey.SETTINGS_AUTO_EXPAND_TRANSLATION.f112672c, bool2);
        f112510v = new KeyValue(SBKey.SETTINGS_TRANSLATION_IN_TOP.f112705c, bool2);
        f112511w = new KeyValue(SBKey.SETTINGS_BOOK_ON_START.f112680c, bool2);
        f112512x = new KeyValue(SBKey.USERS_BOOK_DOWNLOADED.f112736c, bool2);
        f112513y = new KeyValue(SBKey.PIN_OXFORD_LOOKUP.f112641c, bool2);
        f112514z = new KeyValue(SBKey.SETTINGS_SPACING.f112700c, 0);
        f112489A = new KeyValue(SBKey.SLEEP_TIMER.f112721c, 60);
        f112490B = new KeyValue(SBKey.SETTINGS_RECOMMENDATIONS_CLICKS.f112696c, 5);
    }

    public KeyValue(SBKey key, Object obj) {
        Intrinsics.m151744j(key, "key");
        this.key = key;
        this.defaultValue = obj;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final SBKey getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final Object getDefaultValue() {
        return this.defaultValue;
    }
}
