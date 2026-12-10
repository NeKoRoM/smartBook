package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.input.internal.IndexTransformationType;
import androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.p005ui.text.TextRange;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"", "transformedText", "", "cursor", "", ToolBar.FORWARD, "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "state", "a", "(Ljava/lang/String;IZLandroidx/compose/foundation/text/input/internal/TransformedTextFieldState;)I", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextPreparedSelectionKt {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11302a;

        static {
            int[] iArr = new int[IndexTransformationType.values().length];
            try {
                iArr[IndexTransformationType.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IndexTransformationType.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IndexTransformationType.Replacement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IndexTransformationType.Insertion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11302a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m8331a(String str, int i3, boolean z2, TransformedTextFieldState transformedTextFieldState) {
        IndexTransformationType indexTransformationType;
        int iM7224a = z2 ? StringHelpers_androidKt.m7224a(str, i3) : StringHelpers_androidKt.m7225b(str, i3);
        if (iM7224a == -1) {
            return i3;
        }
        long jM8063n = transformedTextFieldState.m8063n(iM7224a);
        long jM8065p = transformedTextFieldState.m8065p(jM8063n);
        if (TextRange.m22389h(jM8063n) && TextRange.m22389h(jM8065p)) {
            indexTransformationType = IndexTransformationType.Untransformed;
        } else if (TextRange.m22389h(jM8063n) || TextRange.m22389h(jM8065p)) {
            indexTransformationType = (!TextRange.m22389h(jM8063n) || TextRange.m22389h(jM8065p)) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion;
        } else {
            indexTransformationType = IndexTransformationType.Replacement;
        }
        int i4 = WhenMappings.f11302a[indexTransformationType.ordinal()];
        if (i4 == 1 || i4 == 2) {
            return iM7224a;
        }
        if (i4 == 3) {
            return z2 ? TextRange.m22390i(jM8065p) : TextRange.m22395n(jM8065p);
        }
        if (i4 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (z2) {
            if (iM7224a == TextRange.m22395n(jM8065p)) {
                transformedTextFieldState.m8051A(new SelectionWedgeAffinity(WedgeAffinity.Start));
                return iM7224a;
            }
            transformedTextFieldState.m8051A(new SelectionWedgeAffinity(WedgeAffinity.End));
            return i3;
        }
        if (iM7224a == TextRange.m22390i(jM8065p)) {
            transformedTextFieldState.m8051A(new SelectionWedgeAffinity(WedgeAffinity.End));
            return iM7224a;
        }
        transformedTextFieldState.m8051A(new SelectionWedgeAffinity(WedgeAffinity.Start));
        return i3;
    }
}
