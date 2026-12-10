package androidx.compose.p005ui.text;

import androidx.compose.runtime.Immutable;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0087@\u0018\u0000 '2\u00020\u0001:\u0001(B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\tJ\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u001b\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u001d\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u001f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\"\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0011\u0010&\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b%\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, m150671d2 = {"Landroidx/compose/ui/text/TextRange;", "", "", "packedValue", "c", "(J)J", "other", "", TtmlNode.TAG_P, "(JJ)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "offset", "e", "(JI)Z", "", CampaignEx.JSON_KEY_AD_Q, "(J)Ljava/lang/String;", "o", "(J)I", "f", "(JLjava/lang/Object;)Z", "a", "J", C13832nb.f102296q, "start", "i", TtmlNode.END, "l", "min", CampaignEx.JSON_KEY_AD_K, AppLovinMediationProvider.MAX, "h", "(J)Z", "collapsed", "m", "reversed", "j", "length", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class TextRange {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f29897c = TextRangeKt.m22401a(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/text/TextRange$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/TextRange;", "Zero", "J", "a", "()J", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m22400a() {
            return TextRange.f29897c;
        }
    }

    private /* synthetic */ TextRange(long j3) {
        this.packedValue = j3;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ TextRange m22383b(long j3) {
        return new TextRange(j3);
    }

    /* JADX INFO: renamed from: c */
    public static long m22384c(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m22385d(long j3, long j4) {
        return m22393l(j3) <= m22393l(j4) && m22392k(j4) <= m22392k(j3);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m22386e(long j3, int i3) {
        return i3 < m22392k(j3) && m22393l(j3) <= i3;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m22387f(long j3, Object obj) {
        return (obj instanceof TextRange) && j3 == ((TextRange) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m22388g(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m22389h(long j3) {
        return m22395n(j3) == m22390i(j3);
    }

    /* JADX INFO: renamed from: i */
    public static final int m22390i(long j3) {
        return (int) (j3 & 4294967295L);
    }

    /* JADX INFO: renamed from: j */
    public static final int m22391j(long j3) {
        return m22392k(j3) - m22393l(j3);
    }

    /* JADX INFO: renamed from: k */
    public static final int m22392k(long j3) {
        return m22395n(j3) > m22390i(j3) ? m22395n(j3) : m22390i(j3);
    }

    /* JADX INFO: renamed from: l */
    public static final int m22393l(long j3) {
        return m22395n(j3) > m22390i(j3) ? m22390i(j3) : m22395n(j3);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m22394m(long j3) {
        return m22395n(j3) > m22390i(j3);
    }

    /* JADX INFO: renamed from: n */
    public static final int m22395n(long j3) {
        return (int) (j3 >> 32);
    }

    /* JADX INFO: renamed from: o */
    public static int m22396o(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m22397p(long j3, long j4) {
        return m22393l(j3) < m22392k(j4) && m22393l(j4) < m22392k(j3);
    }

    /* JADX INFO: renamed from: q */
    public static String m22398q(long j3) {
        return "TextRange(" + m22395n(j3) + ", " + m22390i(j3) + ')';
    }

    public boolean equals(Object obj) {
        return m22387f(this.packedValue, obj);
    }

    public int hashCode() {
        return m22396o(this.packedValue);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m22398q(this.packedValue);
    }
}
