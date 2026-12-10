package androidx.compose.p005ui.text.font;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\u0001\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/text/font/TypefaceRequestCache;", "a", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/ui/text/font/TypefaceRequestCache;", "GlobalTypefaceRequestCache", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "()Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "GlobalAsyncTypefaceCache", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FontFamilyResolverKt {

    /* JADX INFO: renamed from: a */
    private static final TypefaceRequestCache f30176a = new TypefaceRequestCache();

    /* JADX INFO: renamed from: b */
    private static final AsyncTypefaceCache f30177b = new AsyncTypefaceCache();

    /* JADX INFO: renamed from: a */
    public static final AsyncTypefaceCache m22811a() {
        return f30177b;
    }

    /* JADX INFO: renamed from: b */
    public static final TypefaceRequestCache m22812b() {
        return f30176a;
    }
}
