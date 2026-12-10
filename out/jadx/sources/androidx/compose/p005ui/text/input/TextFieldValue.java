package androidx.compose.p005ui.text.input;

import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.NonNullValueClassSaver;
import androidx.compose.p005ui.text.SaversKt;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB)\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u000bJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, m150671d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "", "Landroidx/compose/ui/text/AnnotatedString;", "annotatedString", "Landroidx/compose/ui/text/TextRange;", "selection", "composition", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextRange;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "text", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextRange;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextRange;)Landroidx/compose/ui/text/input/TextFieldValue;", "c", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextRange;)Landroidx/compose/ui/text/input/TextFieldValue;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/AnnotatedString;", "f", "()Landroidx/compose/ui/text/AnnotatedString;", "J", "h", "()J", "Landroidx/compose/ui/text/TextRange;", "g", "()Landroidx/compose/ui/text/TextRange;", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldValue {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final Saver f30395e = SaverKt.m16590a(new Function2<SaverScope, TextFieldValue, Object>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextFieldValue textFieldValue) {
            return CollectionsKt.m151036h(SaversKt.m22226y(textFieldValue.getText(), SaversKt.m22209h(), saverScope), SaversKt.m22226y(TextRange.m22383b(textFieldValue.getSelection()), SaversKt.m22214m(TextRange.INSTANCE), saverScope));
        }
    }, new Function1<Object, TextFieldValue>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextFieldValue invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Saver saverM22209h = SaversKt.m22209h();
            Boolean bool = Boolean.FALSE;
            TextRange textRange = null;
            AnnotatedString annotatedString = ((!Intrinsics.m151739e(obj2, bool) || (saverM22209h instanceof NonNullValueClassSaver)) && obj2 != null) ? (AnnotatedString) saverM22209h.mo7504b(obj2) : null;
            Intrinsics.m151741g(annotatedString);
            Object obj3 = list.get(1);
            Saver saverM22214m = SaversKt.m22214m(TextRange.INSTANCE);
            if ((!Intrinsics.m151739e(obj3, bool) || (saverM22214m instanceof NonNullValueClassSaver)) && obj3 != null) {
                textRange = (TextRange) saverM22214m.mo7504b(obj3);
            }
            Intrinsics.m151741g(textRange);
            return new TextFieldValue(annotatedString, textRange.getPackedValue(), (TextRange) null, 4, (DefaultConstructorMarker) null);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AnnotatedString text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long selection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final TextRange composition;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/text/input/TextFieldValue$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/input/TextFieldValue;", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "a", "()Landroidx/compose/runtime/saveable/Saver;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m23115a() {
            return TextFieldValue.f30395e;
        }
    }

    private TextFieldValue(AnnotatedString annotatedString, long j3, TextRange textRange) {
        this.text = annotatedString;
        this.selection = TextRangeKt.m22403c(j3, 0, m23114i().length());
        this.composition = textRange != null ? TextRange.m22383b(TextRangeKt.m22403c(textRange.getPackedValue(), 0, m23114i().length())) : null;
    }

    public /* synthetic */ TextFieldValue(AnnotatedString annotatedString, long j3, TextRange textRange, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, (i3 & 2) != 0 ? TextRange.INSTANCE.m22400a() : j3, (i3 & 4) != 0 ? null : textRange, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ TextFieldValue(AnnotatedString annotatedString, long j3, TextRange textRange, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j3, textRange);
    }

    private TextFieldValue(String str, long j3, TextRange textRange) {
        this(new AnnotatedString(str, null, null, 6, null), j3, textRange, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ TextFieldValue(String str, long j3, TextRange textRange, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? TextRange.INSTANCE.m22400a() : j3, (i3 & 4) != 0 ? null : textRange, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ TextFieldValue(String str, long j3, TextRange textRange, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j3, textRange);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ TextFieldValue m23107d(TextFieldValue textFieldValue, AnnotatedString annotatedString, long j3, TextRange textRange, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            annotatedString = textFieldValue.text;
        }
        if ((i3 & 2) != 0) {
            j3 = textFieldValue.selection;
        }
        if ((i3 & 4) != 0) {
            textRange = textFieldValue.composition;
        }
        return textFieldValue.m23109b(annotatedString, j3, textRange);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ TextFieldValue m23108e(TextFieldValue textFieldValue, String str, long j3, TextRange textRange, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = textFieldValue.selection;
        }
        if ((i3 & 4) != 0) {
            textRange = textFieldValue.composition;
        }
        return textFieldValue.m23110c(str, j3, textRange);
    }

    /* JADX INFO: renamed from: b */
    public final TextFieldValue m23109b(AnnotatedString annotatedString, long selection, TextRange composition) {
        return new TextFieldValue(annotatedString, selection, composition, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: c */
    public final TextFieldValue m23110c(String text, long selection, TextRange composition) {
        return new TextFieldValue(new AnnotatedString(text, null, null, 6, null), selection, composition, (DefaultConstructorMarker) null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextFieldValue)) {
            return false;
        }
        TextFieldValue textFieldValue = (TextFieldValue) other;
        return TextRange.m22388g(this.selection, textFieldValue.selection) && Intrinsics.m151739e(this.composition, textFieldValue.composition) && Intrinsics.m151739e(this.text, textFieldValue.text);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final AnnotatedString getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextRange getComposition() {
        return this.composition;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + TextRange.m22396o(this.selection)) * 31;
        TextRange textRange = this.composition;
        return iHashCode + (textRange != null ? TextRange.m22396o(textRange.getPackedValue()) : 0);
    }

    /* JADX INFO: renamed from: i */
    public final String m23114i() {
        return this.text.getText();
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.text) + "', selection=" + ((Object) TextRange.m22398q(this.selection)) + ", composition=" + this.composition + ')';
    }
}
