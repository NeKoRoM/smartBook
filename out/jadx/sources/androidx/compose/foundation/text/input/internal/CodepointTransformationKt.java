package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.StringHelpers_jvmKt;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "offsetMappingCalculator", "", "a", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;)Ljava/lang/CharSequence;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CodepointTransformationKt {
    /* JADX INFO: renamed from: a */
    public static final CharSequence m7612a(TextFieldCharSequence textFieldCharSequence, CodepointTransformation codepointTransformation, OffsetMappingCalculator offsetMappingCalculator) {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        while (i3 < textFieldCharSequence.length()) {
            int iM7610b = CodepointHelpers_jvmKt.m7610b(textFieldCharSequence, i3);
            int iMo7421a = codepointTransformation.mo7421a(i4, iM7610b);
            int iM7609a = CodepointHelpers_jvmKt.m7609a(iM7610b);
            if (iMo7421a != iM7610b) {
                offsetMappingCalculator.m7826e(sb.length(), sb.length() + iM7609a, CodepointHelpers_jvmKt.m7609a(iMo7421a));
                z2 = true;
            }
            StringHelpers_jvmKt.m7227a(sb, iMo7421a);
            i3 += iM7609a;
            i4++;
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return z2 ? string : textFieldCharSequence;
    }
}
