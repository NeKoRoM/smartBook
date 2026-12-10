package androidx.compose.foundation.layout;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087@\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0005J\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsetsSides;", "", "", "value", "m", "(I)I", "sides", "r", "(II)I", "", TtmlNode.TAG_P, "(II)Z", "", "s", "(I)Ljava/lang/String;", "u", CampaignEx.JSON_KEY_AD_Q, "other", C13832nb.f102296q, "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class WindowInsetsSides {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f7906c;

    /* JADX INFO: renamed from: d */
    private static final int f7907d;

    /* JADX INFO: renamed from: e */
    private static final int f7908e;

    /* JADX INFO: renamed from: f */
    private static final int f7909f;

    /* JADX INFO: renamed from: g */
    private static final int f7910g;

    /* JADX INFO: renamed from: h */
    private static final int f7911h;

    /* JADX INFO: renamed from: i */
    private static final int f7912i;

    /* JADX INFO: renamed from: j */
    private static final int f7913j;

    /* JADX INFO: renamed from: k */
    private static final int f7914k;

    /* JADX INFO: renamed from: l */
    private static final int f7915l;

    /* JADX INFO: renamed from: m */
    private static final int f7916m;

    /* JADX INFO: renamed from: n */
    private static final int f7917n;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR \u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR \u0010\r\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u0019\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001d\u0010\u001b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001d\u0010\u001d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsetsSides$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "AllowLeftInLtr", "I", "a", "()I", "AllowRightInLtr", "c", "AllowLeftInRtl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "AllowRightInRtl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Start", "j", "End", "f", "Top", CampaignEx.JSON_KEY_AD_K, "Bottom", "e", "Left", "h", "Right", "i", "Horizontal", "g", "Vertical", "l", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m5637a() {
            return WindowInsetsSides.f7906c;
        }

        /* JADX INFO: renamed from: b */
        public final int m5638b() {
            return WindowInsetsSides.f7908e;
        }

        /* JADX INFO: renamed from: c */
        public final int m5639c() {
            return WindowInsetsSides.f7907d;
        }

        /* JADX INFO: renamed from: d */
        public final int m5640d() {
            return WindowInsetsSides.f7909f;
        }

        /* JADX INFO: renamed from: e */
        public final int m5641e() {
            return WindowInsetsSides.f7913j;
        }

        /* JADX INFO: renamed from: f */
        public final int m5642f() {
            return WindowInsetsSides.f7911h;
        }

        /* JADX INFO: renamed from: g */
        public final int m5643g() {
            return WindowInsetsSides.f7916m;
        }

        /* JADX INFO: renamed from: h */
        public final int m5644h() {
            return WindowInsetsSides.f7914k;
        }

        /* JADX INFO: renamed from: i */
        public final int m5645i() {
            return WindowInsetsSides.f7915l;
        }

        /* JADX INFO: renamed from: j */
        public final int m5646j() {
            return WindowInsetsSides.f7910g;
        }

        /* JADX INFO: renamed from: k */
        public final int m5647k() {
            return WindowInsetsSides.f7912i;
        }

        /* JADX INFO: renamed from: l */
        public final int m5648l() {
            return WindowInsetsSides.f7917n;
        }
    }

    static {
        int iM5627m = m5627m(8);
        f7906c = iM5627m;
        int iM5627m2 = m5627m(4);
        f7907d = iM5627m2;
        int iM5627m3 = m5627m(2);
        f7908e = iM5627m3;
        int iM5627m4 = m5627m(1);
        f7909f = iM5627m4;
        f7910g = m5632r(iM5627m, iM5627m4);
        f7911h = m5632r(iM5627m2, iM5627m3);
        int iM5627m5 = m5627m(16);
        f7912i = iM5627m5;
        int iM5627m6 = m5627m(32);
        f7913j = iM5627m6;
        int iM5632r = m5632r(iM5627m, iM5627m3);
        f7914k = iM5632r;
        int iM5632r2 = m5632r(iM5627m2, iM5627m4);
        f7915l = iM5632r2;
        f7916m = m5632r(iM5632r, iM5632r2);
        f7917n = m5632r(iM5627m5, iM5627m6);
    }

    /* JADX INFO: renamed from: m */
    private static int m5627m(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m5628n(int i3, Object obj) {
        return (obj instanceof WindowInsetsSides) && i3 == ((WindowInsetsSides) obj).getValue();
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m5629o(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m5630p(int i3, int i4) {
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: q */
    public static int m5631q(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: r */
    public static final int m5632r(int i3, int i4) {
        return m5627m(i3 | i4);
    }

    /* JADX INFO: renamed from: s */
    public static String m5633s(int i3) {
        return "WindowInsetsSides(" + m5634u(i3) + ')';
    }

    /* JADX INFO: renamed from: u */
    private static final String m5634u(int i3) {
        StringBuilder sb = new StringBuilder();
        int i4 = f7910g;
        if ((i3 & i4) == i4) {
            m5635v(sb, "Start");
        }
        int i5 = f7914k;
        if ((i3 & i5) == i5) {
            m5635v(sb, "Left");
        }
        int i6 = f7912i;
        if ((i3 & i6) == i6) {
            m5635v(sb, "Top");
        }
        int i7 = f7911h;
        if ((i3 & i7) == i7) {
            m5635v(sb, "End");
        }
        int i8 = f7915l;
        if ((i3 & i8) == i8) {
            m5635v(sb, "Right");
        }
        int i9 = f7913j;
        if ((i3 & i9) == i9) {
            m5635v(sb, "Bottom");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: v */
    private static final void m5635v(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    public boolean equals(Object obj) {
        return m5628n(this.value, obj);
    }

    public int hashCode() {
        return m5631q(this.value);
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m5633s(this.value);
    }
}
