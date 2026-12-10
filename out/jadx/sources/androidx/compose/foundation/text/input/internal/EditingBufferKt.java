package androidx.compose.foundation.text.input.internal;

import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/ui/text/TextRange;", "target", "deleted", "a", "(JJ)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: a */
    public static final long m7674a(long j3, long j4) {
        int iM22391j;
        int iM22393l = TextRange.m22393l(j3);
        int iM22392k = TextRange.m22392k(j3);
        if (TextRange.m22397p(j4, j3)) {
            if (TextRange.m22385d(j4, j3)) {
                iM22393l = TextRange.m22393l(j4);
                iM22392k = iM22393l;
            } else {
                if (TextRange.m22385d(j3, j4)) {
                    iM22391j = TextRange.m22391j(j4);
                } else if (TextRange.m22386e(j4, iM22393l)) {
                    iM22393l = TextRange.m22393l(j4);
                    iM22391j = TextRange.m22391j(j4);
                } else {
                    iM22392k = TextRange.m22393l(j4);
                }
                iM22392k -= iM22391j;
            }
        } else if (iM22392k > TextRange.m22393l(j4)) {
            iM22393l -= TextRange.m22391j(j4);
            iM22391j = TextRange.m22391j(j4);
            iM22392k -= iM22391j;
        }
        return TextRangeKt.m22402b(iM22393l, iM22392k);
    }
}
