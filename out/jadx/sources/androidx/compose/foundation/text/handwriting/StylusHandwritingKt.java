package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001a\u0010\r\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "Lkotlin/Function0;", "onHandwritingSlopExceeded", "c", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "HandwritingBoundsVerticalOffset", "HandwritingBoundsHorizontalOffset", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StylusHandwritingKt {

    /* JADX INFO: renamed from: a */
    private static final float f10546a = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: b */
    private static final float f10547b = C1840Dp.m23553h(10);

    /* JADX INFO: renamed from: a */
    public static final float m7436a() {
        return f10547b;
    }

    /* JADX INFO: renamed from: b */
    public static final float m7437b() {
        return f10546a;
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m7438c(Modifier modifier, boolean z2, Function0 function0) {
        return (z2 && StylusHandwriting_androidKt.m7446a()) ? PaddingKt.m5392j(modifier.mo2732j0(new StylusHandwritingElementWithNegativePadding(function0)), f10547b, f10546a) : modifier;
    }
}
