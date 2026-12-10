package androidx.compose.material3.tokens;

import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.font.GenericFontFamily;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\r\u0010\u0010¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/material3/tokens/TypefaceTokens;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/GenericFontFamily;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/font/GenericFontFamily;", "a", "()Landroidx/compose/ui/text/font/GenericFontFamily;", "Brand", "c", "Plain", "Landroidx/compose/ui/text/font/FontWeight;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/text/font/FontWeight;", "getWeightBold", "()Landroidx/compose/ui/text/font/FontWeight;", "WeightBold", "e", "WeightMedium", "f", "WeightRegular", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TypefaceTokens {

    /* JADX INFO: renamed from: a */
    public static final TypefaceTokens f24531a = new TypefaceTokens();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final GenericFontFamily Brand;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final GenericFontFamily Plain;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final FontWeight WeightBold;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final FontWeight WeightMedium;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final FontWeight WeightRegular;

    static {
        FontFamily.Companion companion = FontFamily.INSTANCE;
        Brand = companion.m22795d();
        Plain = companion.m22795d();
        FontWeight.Companion companion2 = FontWeight.INSTANCE;
        WeightBold = companion2.m22882a();
        WeightMedium = companion2.m22884c();
        WeightRegular = companion2.m22885d();
    }

    private TypefaceTokens() {
    }

    /* JADX INFO: renamed from: a */
    public final GenericFontFamily m14815a() {
        return Brand;
    }

    /* JADX INFO: renamed from: b */
    public final GenericFontFamily m14816b() {
        return Plain;
    }

    /* JADX INFO: renamed from: c */
    public final FontWeight m14817c() {
        return WeightMedium;
    }

    /* JADX INFO: renamed from: d */
    public final FontWeight m14818d() {
        return WeightRegular;
    }
}
