package androidx.compose.foundation.text.input;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/foundation/text/input/InputTransformation;", "next", "a", "(Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/InputTransformation;)Landroidx/compose/foundation/text/input/InputTransformation;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class InputTransformationKt {
    /* JADX INFO: renamed from: a */
    public static final InputTransformation m7447a(InputTransformation inputTransformation, InputTransformation inputTransformation2) {
        return new FilterChain(inputTransformation, inputTransformation2);
    }
}
