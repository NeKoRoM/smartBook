package androidx.compose.p005ui.text.style;

import androidx.compose.p005ui.text.SpanStyleKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextIndent;", "start", "stop", "", "fraction", "a", "(Landroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/style/TextIndent;F)Landroidx/compose/ui/text/style/TextIndent;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextIndentKt {
    /* JADX INFO: renamed from: a */
    public static final TextIndent m23475a(TextIndent textIndent, TextIndent textIndent2, float f3) {
        return new TextIndent(SpanStyleKt.m22301f(textIndent.getFirstLine(), textIndent2.getFirstLine(), f3), SpanStyleKt.m22301f(textIndent.getRestLine(), textIndent2.getRestLine(), f3), null);
    }
}
