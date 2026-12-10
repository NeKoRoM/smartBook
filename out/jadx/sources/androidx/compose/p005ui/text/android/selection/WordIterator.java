package androidx.compose.p005ui.text.android.selection;

import androidx.compose.p005ui.text.android.CharSequenceCharacterIterator;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001(B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001bJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u001bJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u0013J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&¨\u0006)"}, m150671d2 = {"Landroidx/compose/ui/text/android/selection/WordIterator;", "", "", "charSequence", "", "start", TtmlNode.END, "Ljava/util/Locale;", CommonUrlParts.LOCALE, "<init>", "(Ljava/lang/CharSequence;IILjava/util/Locale;)V", "offset", "", "getPrevWordBeginningOnTwoWordsBoundary", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IZ)I", "getNextWordEndOnTwoWordBoundary", "c", "m", "(I)Z", "l", "h", "j", "", "a", "(I)V", C13832nb.f102296q, "(I)I", "o", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "i", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/CharSequence;", "I", "Ljava/text/BreakIterator;", "Ljava/text/BreakIterator;", "iterator", "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class WordIterator {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final int f30022f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CharSequence charSequence;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int start;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int end;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BreakIterator iterator;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/text/android/selection/WordIterator$Companion;", "", "<init>", "()V", "", "cp", "", "a", "(I)Z", "WINDOW_WIDTH", "I", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m22691a(int cp) {
            int type = Character.getType(cp);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }
    }

    public WordIterator(CharSequence charSequence, int i3, int i4, Locale locale) {
        this.charSequence = charSequence;
        if (i3 < 0 || i3 > charSequence.length()) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i4 < 0 || i4 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.iterator = wordInstance;
        this.start = Math.max(0, i3 - 50);
        this.end = Math.min(charSequence.length(), i4 + 50);
        wordInstance.setText(new CharSequenceCharacterIterator(charSequence, i3, i4));
    }

    /* JADX INFO: renamed from: a */
    private final void m22676a(int offset) {
        int i3 = this.start;
        if (offset > this.end || i3 > offset) {
            throw new IllegalArgumentException(("Invalid offset: " + offset + ". Valid range is [" + this.start + " , " + this.end + ']').toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private final int m22677b(int offset, boolean getPrevWordBeginningOnTwoWordsBoundary) {
        m22676a(offset);
        if (m22680j(offset)) {
            return (!this.iterator.isBoundary(offset) || (m22679h(offset) && getPrevWordBeginningOnTwoWordsBoundary)) ? this.iterator.preceding(offset) : offset;
        }
        if (m22679h(offset)) {
            return this.iterator.preceding(offset);
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private final int m22678c(int offset, boolean getNextWordEndOnTwoWordBoundary) {
        m22676a(offset);
        if (m22679h(offset)) {
            return (!this.iterator.isBoundary(offset) || (m22680j(offset) && getNextWordEndOnTwoWordBoundary)) ? this.iterator.following(offset) : offset;
        }
        if (m22680j(offset)) {
            return this.iterator.following(offset);
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m22679h(int offset) {
        return offset <= this.end && this.start + 1 <= offset && Character.isLetterOrDigit(Character.codePointBefore(this.charSequence, offset));
    }

    /* JADX INFO: renamed from: j */
    private final boolean m22680j(int offset) {
        return offset < this.end && this.start <= offset && Character.isLetterOrDigit(Character.codePointAt(this.charSequence, offset));
    }

    /* JADX INFO: renamed from: l */
    private final boolean m22681l(int offset) {
        return !m22688k(offset) && m22687i(offset);
    }

    /* JADX INFO: renamed from: m */
    private final boolean m22682m(int offset) {
        return m22688k(offset) && !m22687i(offset);
    }

    /* JADX INFO: renamed from: d */
    public final int m22683d(int offset) {
        return m22678c(offset, true);
    }

    /* JADX INFO: renamed from: e */
    public final int m22684e(int offset) {
        return m22677b(offset, true);
    }

    /* JADX INFO: renamed from: f */
    public final int m22685f(int offset) {
        m22676a(offset);
        while (offset != -1 && !m22682m(offset)) {
            offset = m22690o(offset);
        }
        return offset;
    }

    /* JADX INFO: renamed from: g */
    public final int m22686g(int offset) {
        m22676a(offset);
        while (offset != -1 && !m22681l(offset)) {
            offset = m22689n(offset);
        }
        return offset;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22687i(int offset) {
        int i3 = this.start + 1;
        if (offset > this.end || i3 > offset) {
            return false;
        }
        return INSTANCE.m22691a(Character.codePointBefore(this.charSequence, offset));
    }

    /* JADX INFO: renamed from: k */
    public final boolean m22688k(int offset) {
        int i3 = this.start;
        if (offset >= this.end || i3 > offset) {
            return false;
        }
        return INSTANCE.m22691a(Character.codePointAt(this.charSequence, offset));
    }

    /* JADX INFO: renamed from: n */
    public final int m22689n(int offset) {
        m22676a(offset);
        return this.iterator.following(offset);
    }

    /* JADX INFO: renamed from: o */
    public final int m22690o(int offset) {
        m22676a(offset);
        return this.iterator.preceding(offset);
    }
}
