package androidx.compose.foundation.relocation;

import androidx.compose.p005ui.Modifier;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "a", "()Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "Landroidx/compose/ui/Modifier;", "bringIntoViewRequester", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/relocation/BringIntoViewRequester;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m150672k = 5, m150673mv = {1, 8, 0}, m150675xi = 48, m150676xs = "androidx/compose/foundation/relocation/BringIntoViewRequesterKt")
final /* synthetic */ class BringIntoViewRequesterKt__BringIntoViewRequesterKt {
    /* JADX INFO: renamed from: a */
    public static final BringIntoViewRequester m6808a() {
        return new BringIntoViewRequesterImpl();
    }

    /* JADX INFO: renamed from: b */
    public static final Modifier m6809b(Modifier modifier, BringIntoViewRequester bringIntoViewRequester) {
        return modifier.mo2732j0(new BringIntoViewRequesterElement(bringIntoViewRequester));
    }
}
