package androidx.compose.p005ui.text.style;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087@\u0018\u0000 \u00192\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00108Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0017\u0010\u0015\u001a\u00020\u00138Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0017\u0010\u0018\u001a\u00020\u00168Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak;", "", "", "mask", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "", CampaignEx.JSON_KEY_AD_K, "(I)Ljava/lang/String;", "j", "other", "", "e", "(ILjava/lang/Object;)Z", "a", "I", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "g", "strategy", "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "h", "strictness", "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "i", "wordBreak", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "Strategy", "Strictness", "WordBreak", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class LineBreak {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f30525c;

    /* JADX INFO: renamed from: d */
    private static final int f30526d;

    /* JADX INFO: renamed from: e */
    private static final int f30527e;

    /* JADX INFO: renamed from: f */
    private static final int f30528f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int mask;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak;", "Simple", "I", "a", "()I", "getSimple-rAG3T2k$annotations", "Unspecified", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getUnspecified-rAG3T2k$annotations", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m23334a() {
            return LineBreak.f30525c;
        }

        /* JADX INFO: renamed from: b */
        public final int m23335b() {
            return LineBreak.f30528f;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strategy;", "", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "", "h", "(I)Ljava/lang/String;", "g", "other", "", "e", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @JvmInline
    public static final class Strategy {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: c */
        private static final int f30531c = m23339d(1);

        /* JADX INFO: renamed from: d */
        private static final int f30532d = m23339d(2);

        /* JADX INFO: renamed from: e */
        private static final int f30533e = m23339d(3);

        /* JADX INFO: renamed from: f */
        private static final int f30534f = m23339d(0);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int value;

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strategy$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "Simple", "I", "c", "()I", "HighQuality", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Balanced", "a", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final int m23345a() {
                return Strategy.f30533e;
            }

            /* JADX INFO: renamed from: b */
            public final int m23346b() {
                return Strategy.f30532d;
            }

            /* JADX INFO: renamed from: c */
            public final int m23347c() {
                return Strategy.f30531c;
            }
        }

        /* JADX INFO: renamed from: d */
        public static int m23339d(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: e */
        public static boolean m23340e(int i3, Object obj) {
            return (obj instanceof Strategy) && i3 == ((Strategy) obj).getValue();
        }

        /* JADX INFO: renamed from: f */
        public static final boolean m23341f(int i3, int i4) {
            return i3 == i4;
        }

        /* JADX INFO: renamed from: g */
        public static int m23342g(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: h */
        public static String m23343h(int i3) {
            if (m23341f(i3, f30531c)) {
                return "Strategy.Simple";
            }
            if (m23341f(i3, f30532d)) {
                return "Strategy.HighQuality";
            }
            if (m23341f(i3, f30533e)) {
                return "Strategy.Balanced";
            }
            return m23341f(i3, f30534f) ? "Strategy.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m23340e(this.value, obj);
        }

        public int hashCode() {
            return m23342g(this.value);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final /* synthetic */ int getValue() {
            return this.value;
        }

        public String toString() {
            return m23343h(this.value);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strictness;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "h", "other", "", "f", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @JvmInline
    public static final class Strictness {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: c */
        private static final int f30537c = m23352e(1);

        /* JADX INFO: renamed from: d */
        private static final int f30538d = m23352e(2);

        /* JADX INFO: renamed from: e */
        private static final int f30539e = m23352e(3);

        /* JADX INFO: renamed from: f */
        private static final int f30540f = m23352e(4);

        /* JADX INFO: renamed from: g */
        private static final int f30541g = m23352e(0);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int value;

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strictness$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "Default", "I", "a", "()I", "Loose", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Normal", "c", "Strict", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final int m23358a() {
                return Strictness.f30537c;
            }

            /* JADX INFO: renamed from: b */
            public final int m23359b() {
                return Strictness.f30538d;
            }

            /* JADX INFO: renamed from: c */
            public final int m23360c() {
                return Strictness.f30539e;
            }

            /* JADX INFO: renamed from: d */
            public final int m23361d() {
                return Strictness.f30540f;
            }
        }

        /* JADX INFO: renamed from: e */
        public static int m23352e(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: f */
        public static boolean m23353f(int i3, Object obj) {
            return (obj instanceof Strictness) && i3 == ((Strictness) obj).getValue();
        }

        /* JADX INFO: renamed from: g */
        public static final boolean m23354g(int i3, int i4) {
            return i3 == i4;
        }

        /* JADX INFO: renamed from: h */
        public static int m23355h(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: i */
        public static String m23356i(int i3) {
            if (m23354g(i3, f30537c)) {
                return "Strictness.None";
            }
            if (m23354g(i3, f30538d)) {
                return "Strictness.Loose";
            }
            if (m23354g(i3, f30539e)) {
                return "Strictness.Normal";
            }
            if (m23354g(i3, f30540f)) {
                return "Strictness.Strict";
            }
            return m23354g(i3, f30541g) ? "Strictness.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m23353f(this.value, obj);
        }

        public int hashCode() {
            return m23355h(this.value);
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final /* synthetic */ int getValue() {
            return this.value;
        }

        public String toString() {
            return m23356i(this.value);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "", "", "value", "c", "(I)I", "", "g", "(I)Ljava/lang/String;", "f", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @JvmInline
    public static final class WordBreak {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: c */
        private static final int f30544c = m23364c(1);

        /* JADX INFO: renamed from: d */
        private static final int f30545d = m23364c(2);

        /* JADX INFO: renamed from: e */
        private static final int f30546e = m23364c(0);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int value;

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/text/style/LineBreak$WordBreak$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "Default", "I", "a", "()I", "Phrase", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final int m23370a() {
                return WordBreak.f30544c;
            }

            /* JADX INFO: renamed from: b */
            public final int m23371b() {
                return WordBreak.f30545d;
            }
        }

        /* JADX INFO: renamed from: c */
        public static int m23364c(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: d */
        public static boolean m23365d(int i3, Object obj) {
            return (obj instanceof WordBreak) && i3 == ((WordBreak) obj).getValue();
        }

        /* JADX INFO: renamed from: e */
        public static final boolean m23366e(int i3, int i4) {
            return i3 == i4;
        }

        /* JADX INFO: renamed from: f */
        public static int m23367f(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: g */
        public static String m23368g(int i3) {
            if (m23366e(i3, f30544c)) {
                return "WordBreak.None";
            }
            if (m23366e(i3, f30545d)) {
                return "WordBreak.Phrase";
            }
            return m23366e(i3, f30546e) ? "WordBreak.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m23365d(this.value, obj);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final /* synthetic */ int getValue() {
            return this.value;
        }

        public int hashCode() {
            return m23367f(this.value);
        }

        public String toString() {
            return m23368g(this.value);
        }
    }

    static {
        Strategy.Companion companion = Strategy.INSTANCE;
        int iM23347c = companion.m23347c();
        Strictness.Companion companion2 = Strictness.INSTANCE;
        int iM23360c = companion2.m23360c();
        WordBreak.Companion companion3 = WordBreak.INSTANCE;
        f30525c = m23325d(LineBreak_androidKt.m23376e(iM23347c, iM23360c, companion3.m23370a()));
        f30526d = m23325d(LineBreak_androidKt.m23376e(companion.m23345a(), companion2.m23359b(), companion3.m23371b()));
        f30527e = m23325d(LineBreak_androidKt.m23376e(companion.m23346b(), companion2.m23361d(), companion3.m23370a()));
        f30528f = m23325d(0);
    }

    private /* synthetic */ LineBreak(int i3) {
        this.mask = i3;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ LineBreak m23324c(int i3) {
        return new LineBreak(i3);
    }

    /* JADX INFO: renamed from: d */
    private static int m23325d(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m23326e(int i3, Object obj) {
        return (obj instanceof LineBreak) && i3 == ((LineBreak) obj).getMask();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m23327f(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: g */
    public static final int m23328g(int i3) {
        return Strategy.m23339d(LineBreak_androidKt.m23377f(i3));
    }

    /* JADX INFO: renamed from: h */
    public static final int m23329h(int i3) {
        return Strictness.m23352e(LineBreak_androidKt.m23378g(i3));
    }

    /* JADX INFO: renamed from: i */
    public static final int m23330i(int i3) {
        return WordBreak.m23364c(LineBreak_androidKt.m23379h(i3));
    }

    /* JADX INFO: renamed from: j */
    public static int m23331j(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: k */
    public static String m23332k(int i3) {
        return "LineBreak(strategy=" + ((Object) Strategy.m23343h(m23328g(i3))) + ", strictness=" + ((Object) Strictness.m23356i(m23329h(i3))) + ", wordBreak=" + ((Object) WordBreak.m23368g(m23330i(i3))) + ')';
    }

    public boolean equals(Object obj) {
        return m23326e(this.mask, obj);
    }

    public int hashCode() {
        return m23331j(this.mask);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final /* synthetic */ int getMask() {
        return this.mask;
    }

    public String toString() {
        return m23332k(this.mask);
    }
}
