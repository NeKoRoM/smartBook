package androidx.compose.p005ui.text.input;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/input/KeyboardCapitalization;", "", "", "value", "g", "(I)I", "", CampaignEx.JSON_KEY_AD_K, "(I)Ljava/lang/String;", "j", "other", "", "h", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class KeyboardCapitalization {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f30348c = m23051g(-1);

    /* JADX INFO: renamed from: d */
    private static final int f30349d = m23051g(0);

    /* JADX INFO: renamed from: e */
    private static final int f30350e = m23051g(1);

    /* JADX INFO: renamed from: f */
    private static final int f30351f = m23051g(2);

    /* JADX INFO: renamed from: g */
    private static final int f30352g = m23051g(3);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR&\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR&\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR&\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/text/input/KeyboardCapitalization$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "Unspecified", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "getUnspecified-IUNYP9k$annotations", "None", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getNone-IUNYP9k$annotations", "Characters", "a", "getCharacters-IUNYP9k$annotations", "Words", "e", "getWords-IUNYP9k$annotations", "Sentences", "c", "getSentences-IUNYP9k$annotations", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m23057a() {
            return KeyboardCapitalization.f30350e;
        }

        /* JADX INFO: renamed from: b */
        public final int m23058b() {
            return KeyboardCapitalization.f30349d;
        }

        /* JADX INFO: renamed from: c */
        public final int m23059c() {
            return KeyboardCapitalization.f30352g;
        }

        /* JADX INFO: renamed from: d */
        public final int m23060d() {
            return KeyboardCapitalization.f30348c;
        }

        /* JADX INFO: renamed from: e */
        public final int m23061e() {
            return KeyboardCapitalization.f30351f;
        }
    }

    private /* synthetic */ KeyboardCapitalization(int i3) {
        this.value = i3;
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KeyboardCapitalization m23050f(int i3) {
        return new KeyboardCapitalization(i3);
    }

    /* JADX INFO: renamed from: g */
    private static int m23051g(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m23052h(int i3, Object obj) {
        return (obj instanceof KeyboardCapitalization) && i3 == ((KeyboardCapitalization) obj).getValue();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m23053i(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: j */
    public static int m23054j(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: k */
    public static String m23055k(int i3) {
        if (m23053i(i3, f30348c)) {
            return "Unspecified";
        }
        if (m23053i(i3, f30349d)) {
            return "None";
        }
        if (m23053i(i3, f30350e)) {
            return "Characters";
        }
        if (m23053i(i3, f30351f)) {
            return "Words";
        }
        return m23053i(i3, f30352g) ? "Sentences" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m23052h(this.value, obj);
    }

    public int hashCode() {
        return m23054j(this.value);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m23055k(this.value);
    }
}
