package androidx.compose.foundation.text;

import androidx.compose.p005ui.input.key.Key_androidKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b4\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0014\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u0010\u001a\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001d\u0010\u001c\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u001e\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001d\u0010 \u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001d\u0010\"\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001d\u0010#\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u0010&\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\bR\u001d\u0010)\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u001d\u0010+\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b*\u0010\bR\u001d\u0010,\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b'\u0010\bR\u001d\u0010-\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b$\u0010\bR\u001d\u0010/\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b!\u0010\bR\u001d\u00101\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u00102\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001d\u00103\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b.\u0010\bR\u001d\u00104\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u00105\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u001d\u00107\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b0\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, m150671d2 = {"Landroidx/compose/foundation/text/MappedKeys;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/Key;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "a", "()J", "A", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "C", "m", "H", "e", "u", "V", "f", "w", "Y", "g", "v", "X", "h", "x", "Z", "i", "Backslash", "j", "DirectionLeft", CampaignEx.JSON_KEY_AD_K, "DirectionRight", "l", "DirectionUp", "DirectionDown", C13832nb.f102296q, "r", "PageUp", "o", CampaignEx.JSON_KEY_AD_Q, "PageDown", TtmlNode.TAG_P, "MoveHome", "MoveEnd", "Insert", "s", "Enter", "t", "Backspace", "Delete", "Paste", "Cut", "Copy", "y", "Tab", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class MappedKeys {

    /* JADX INFO: renamed from: a */
    public static final MappedKeys f10289a = new MappedKeys();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final long A = Key_androidKt.m19217a(29);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final long C = Key_androidKt.m19217a(31);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final long H = Key_androidKt.m19217a(36);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final long V = Key_androidKt.m19217a(50);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final long Y = Key_androidKt.m19217a(53);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final long X = Key_androidKt.m19217a(52);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final long Z = Key_androidKt.m19217a(54);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final long Backslash = Key_androidKt.m19217a(73);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final long DirectionLeft = Key_androidKt.m19217a(21);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final long DirectionRight = Key_androidKt.m19217a(22);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final long DirectionUp = Key_androidKt.m19217a(19);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final long DirectionDown = Key_androidKt.m19217a(20);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final long PageUp = Key_androidKt.m19217a(92);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final long PageDown = Key_androidKt.m19217a(93);

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final long MoveHome = Key_androidKt.m19217a(122);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final long MoveEnd = Key_androidKt.m19217a(123);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final long Insert = Key_androidKt.m19217a(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final long Enter = Key_androidKt.m19217a(66);

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final long Backspace = Key_androidKt.m19217a(67);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final long Delete = Key_androidKt.m19217a(InterfaceC13347c3.d.b.f99519j);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final long Paste = Key_androidKt.m19217a(279);

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final long Cut = Key_androidKt.m19217a(277);

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final long Copy = Key_androidKt.m19217a(278);

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final long Tab = Key_androidKt.m19217a(61);

    private MappedKeys() {
    }

    /* JADX INFO: renamed from: a */
    public final long m7178a() {
        return A;
    }

    /* JADX INFO: renamed from: b */
    public final long m7179b() {
        return Backslash;
    }

    /* JADX INFO: renamed from: c */
    public final long m7180c() {
        return Backspace;
    }

    /* JADX INFO: renamed from: d */
    public final long m7181d() {
        return C;
    }

    /* JADX INFO: renamed from: e */
    public final long m7182e() {
        return Copy;
    }

    /* JADX INFO: renamed from: f */
    public final long m7183f() {
        return Cut;
    }

    /* JADX INFO: renamed from: g */
    public final long m7184g() {
        return Delete;
    }

    /* JADX INFO: renamed from: h */
    public final long m7185h() {
        return DirectionDown;
    }

    /* JADX INFO: renamed from: i */
    public final long m7186i() {
        return DirectionLeft;
    }

    /* JADX INFO: renamed from: j */
    public final long m7187j() {
        return DirectionRight;
    }

    /* JADX INFO: renamed from: k */
    public final long m7188k() {
        return DirectionUp;
    }

    /* JADX INFO: renamed from: l */
    public final long m7189l() {
        return Enter;
    }

    /* JADX INFO: renamed from: m */
    public final long m7190m() {
        return H;
    }

    /* JADX INFO: renamed from: n */
    public final long m7191n() {
        return Insert;
    }

    /* JADX INFO: renamed from: o */
    public final long m7192o() {
        return MoveEnd;
    }

    /* JADX INFO: renamed from: p */
    public final long m7193p() {
        return MoveHome;
    }

    /* JADX INFO: renamed from: q */
    public final long m7194q() {
        return PageDown;
    }

    /* JADX INFO: renamed from: r */
    public final long m7195r() {
        return PageUp;
    }

    /* JADX INFO: renamed from: s */
    public final long m7196s() {
        return Paste;
    }

    /* JADX INFO: renamed from: t */
    public final long m7197t() {
        return Tab;
    }

    /* JADX INFO: renamed from: u */
    public final long m7198u() {
        return V;
    }

    /* JADX INFO: renamed from: v */
    public final long m7199v() {
        return X;
    }

    /* JADX INFO: renamed from: w */
    public final long m7200w() {
        return Y;
    }

    /* JADX INFO: renamed from: x */
    public final long m7201x() {
        return Z;
    }
}
