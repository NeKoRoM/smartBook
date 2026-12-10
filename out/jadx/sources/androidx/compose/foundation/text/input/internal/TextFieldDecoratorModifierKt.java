package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.content.MediaType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0004\u0010\u0005\" \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0003\u0012\u0004\b\b\u0010\u0005¨\u0006\n"}, m150671d2 = {"", "Landroidx/compose/foundation/content/MediaType;", "a", "Ljava/util/Set;", "getMediaTypesText$annotations", "()V", "MediaTypesText", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMediaTypesAll$annotations", "MediaTypesAll", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldDecoratorModifierKt {

    /* JADX INFO: renamed from: a */
    private static final Set f10893a;

    /* JADX INFO: renamed from: b */
    private static final Set f10894b;

    static {
        MediaType.Companion companion = MediaType.INSTANCE;
        f10893a = SetsKt.m151241d(companion.m4264b());
        f10894b = SetsKt.m151241d(companion.m4263a());
    }
}
