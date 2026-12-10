package androidx.compose.p005ui.graphics.vector.compat;

import android.R;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bI\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010!\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\u000eR\u001a\u0010#\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b\f\u0010\u000eR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001a\u0010'\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010)\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010*\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010,\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010.\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b\"\u0010\u000eR\u001a\u00100\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b$\u0010\u000eR\u001a\u00102\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b&\u0010\u000eR\u001a\u00104\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010\f\u001a\u0004\b(\u0010\u000eR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b+\u0010\bR\u001a\u00108\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b7\u0010\f\u001a\u0004\b-\u0010\u000eR\u001a\u0010:\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b/\u0010\u000eR\u001a\u0010<\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b1\u0010\u000eR\u001a\u0010>\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b=\u0010\f\u001a\u0004\b3\u0010\u000eR\u001a\u0010@\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b5\u0010\u000eR\u001a\u0010B\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bA\u0010\f\u001a\u0004\b7\u0010\u000eR\u001a\u0010D\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bC\u0010\f\u001a\u0004\b9\u0010\u000eR\u001a\u0010F\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bE\u0010\f\u001a\u0004\b;\u0010\u000eR\u001a\u0010H\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bG\u0010\f\u001a\u0004\b=\u0010\u000eR\u001a\u0010I\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b?\u0010\u000eR\u001a\u0010J\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\bA\u0010\u000eR\u001a\u0010K\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\bE\u0010\u000eR\u001a\u0010L\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\bG\u0010\u000eR\u001a\u0010M\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010\f\u001a\u0004\bC\u0010\u000eR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010P\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bO\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u001a\u0010R\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bQ\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006S"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/compat/AndroidVectorResources;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[I", "F", "()[I", "STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY", "", "c", "I", "getSTYLEABLE_VECTOR_DRAWABLE_ALPHA", "()I", "STYLEABLE_VECTOR_DRAWABLE_ALPHA", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "STYLEABLE_VECTOR_DRAWABLE_AUTO_MIRRORED", "e", C13832nb.f102296q, "STYLEABLE_VECTOR_DRAWABLE_HEIGHT", "f", "D", "STYLEABLE_VECTOR_DRAWABLE_TINT", "g", "E", "STYLEABLE_VECTOR_DRAWABLE_TINT_MODE", "h", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_HEIGHT", "i", "H", "STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_WIDTH", "j", "STYLEABLE_VECTOR_DRAWABLE_WIDTH", CampaignEx.JSON_KEY_AD_K, "STYLEABLE_VECTOR_DRAWABLE_GROUP", "l", "STYLEABLE_VECTOR_DRAWABLE_GROUP_NAME", "m", "STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_X", "STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_Y", "o", "STYLEABLE_VECTOR_DRAWABLE_GROUP_ROTATION", TtmlNode.TAG_P, "STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_X", CampaignEx.JSON_KEY_AD_Q, "STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_Y", "r", "STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_X", "s", "STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_Y", "t", "STYLEABLE_VECTOR_DRAWABLE_PATH", "u", "STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_ALPHA", "v", "STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_COLOR", "w", "STYLEABLE_VECTOR_DRAWABLE_PATH_NAME", "x", "STYLEABLE_VECTOR_DRAWABLE_PATH_PATH_DATA", "y", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_ALPHA", "z", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_COLOR", "A", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_CAP", "B", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_JOIN", "C", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_MITER_LIMIT", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_WIDTH", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_END", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_OFFSET", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_START", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_FILLTYPE", "STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH", "J", "STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_NAME", "K", "STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_PATH_DATA", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidVectorResources {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_NAME = 0;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_NAME = 0;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_NAME = 0;

    /* JADX INFO: renamed from: a */
    public static final AndroidVectorResources f27395a = new AndroidVectorResources();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final int[] STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_ALPHA = 4;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_AUTO_MIRRORED = 5;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_HEIGHT = 2;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_TINT = 1;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_TINT_MODE = 6;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_HEIGHT = 8;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_WIDTH = 7;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_WIDTH = 3;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final int[] STYLEABLE_VECTOR_DRAWABLE_GROUP = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_X = 1;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_Y = 2;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_ROTATION = 5;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_X = 3;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_Y = 4;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_X = 6;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_Y = 7;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final int[] STYLEABLE_VECTOR_DRAWABLE_PATH = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_ALPHA = 12;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_COLOR = 1;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_PATH_DATA = 2;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_ALPHA = 11;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_COLOR = 3;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_CAP = 8;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_JOIN = 9;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_MITER_LIMIT = 10;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_WIDTH = 4;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_END = 6;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_OFFSET = 7;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_START = 5;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_FILLTYPE = 13;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final int[] STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH = {R.attr.name, R.attr.pathData};

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final int STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_PATH_DATA = 1;

    /* JADX INFO: renamed from: L */
    public static final int f27394L = 8;

    private AndroidVectorResources() {
    }

    /* JADX INFO: renamed from: A */
    public final int m19070A() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_FILLTYPE;
    }

    /* JADX INFO: renamed from: B */
    public final int m19071B() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_OFFSET;
    }

    /* JADX INFO: renamed from: C */
    public final int m19072C() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_START;
    }

    /* JADX INFO: renamed from: D */
    public final int m19073D() {
        return STYLEABLE_VECTOR_DRAWABLE_TINT;
    }

    /* JADX INFO: renamed from: E */
    public final int m19074E() {
        return STYLEABLE_VECTOR_DRAWABLE_TINT_MODE;
    }

    /* JADX INFO: renamed from: F */
    public final int[] m19075F() {
        return STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY;
    }

    /* JADX INFO: renamed from: G */
    public final int m19076G() {
        return STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_HEIGHT;
    }

    /* JADX INFO: renamed from: H */
    public final int m19077H() {
        return STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_WIDTH;
    }

    /* JADX INFO: renamed from: I */
    public final int m19078I() {
        return STYLEABLE_VECTOR_DRAWABLE_WIDTH;
    }

    /* JADX INFO: renamed from: a */
    public final int m19079a() {
        return STYLEABLE_VECTOR_DRAWABLE_AUTO_MIRRORED;
    }

    /* JADX INFO: renamed from: b */
    public final int[] m19080b() {
        return STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH;
    }

    /* JADX INFO: renamed from: c */
    public final int m19081c() {
        return STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_NAME;
    }

    /* JADX INFO: renamed from: d */
    public final int m19082d() {
        return STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_PATH_DATA;
    }

    /* JADX INFO: renamed from: e */
    public final int[] m19083e() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP;
    }

    /* JADX INFO: renamed from: f */
    public final int m19084f() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_NAME;
    }

    /* JADX INFO: renamed from: g */
    public final int m19085g() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_X;
    }

    /* JADX INFO: renamed from: h */
    public final int m19086h() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_Y;
    }

    /* JADX INFO: renamed from: i */
    public final int m19087i() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_ROTATION;
    }

    /* JADX INFO: renamed from: j */
    public final int m19088j() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_X;
    }

    /* JADX INFO: renamed from: k */
    public final int m19089k() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_Y;
    }

    /* JADX INFO: renamed from: l */
    public final int m19090l() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_X;
    }

    /* JADX INFO: renamed from: m */
    public final int m19091m() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_Y;
    }

    /* JADX INFO: renamed from: n */
    public final int m19092n() {
        return STYLEABLE_VECTOR_DRAWABLE_HEIGHT;
    }

    /* JADX INFO: renamed from: o */
    public final int[] m19093o() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH;
    }

    /* JADX INFO: renamed from: p */
    public final int m19094p() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_ALPHA;
    }

    /* JADX INFO: renamed from: q */
    public final int m19095q() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_COLOR;
    }

    /* JADX INFO: renamed from: r */
    public final int m19096r() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_NAME;
    }

    /* JADX INFO: renamed from: s */
    public final int m19097s() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_PATH_DATA;
    }

    /* JADX INFO: renamed from: t */
    public final int m19098t() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_ALPHA;
    }

    /* JADX INFO: renamed from: u */
    public final int m19099u() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_COLOR;
    }

    /* JADX INFO: renamed from: v */
    public final int m19100v() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_CAP;
    }

    /* JADX INFO: renamed from: w */
    public final int m19101w() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_JOIN;
    }

    /* JADX INFO: renamed from: x */
    public final int m19102x() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_MITER_LIMIT;
    }

    /* JADX INFO: renamed from: y */
    public final int m19103y() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_WIDTH;
    }

    /* JADX INFO: renamed from: z */
    public final int m19104z() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_END;
    }
}
