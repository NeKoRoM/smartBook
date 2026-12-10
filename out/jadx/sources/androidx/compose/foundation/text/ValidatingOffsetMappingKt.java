package androidx.compose.foundation.text;

import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.input.OffsetMapping;
import androidx.compose.p005ui.text.input.TransformedText;
import androidx.compose.p005ui.text.input.VisualTransformation;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000f\"\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/text/input/VisualTransformation;", "Landroidx/compose/ui/text/AnnotatedString;", "text", "Landroidx/compose/ui/text/input/TransformedText;", "c", "(Landroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/text/input/TransformedText;", "", "originalLength", "limit", "", "e", "(Landroidx/compose/ui/text/input/TransformedText;II)V", "originalOffset", "offset", "h", "(III)V", "transformedOffset", "transformedLength", "g", "Landroidx/compose/ui/text/input/OffsetMapping;", "a", "Landroidx/compose/ui/text/input/OffsetMapping;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/text/input/OffsetMapping;", "ValidatingEmptyOffsetMappingIdentity", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ValidatingOffsetMappingKt {

    /* JADX INFO: renamed from: a */
    private static final OffsetMapping f10520a = new ValidatingOffsetMapping(OffsetMapping.INSTANCE.m23093a(), 0, 0);

    /* JADX INFO: renamed from: c */
    public static final TransformedText m7410c(VisualTransformation visualTransformation, AnnotatedString annotatedString) {
        TransformedText transformedTextMo11610a = visualTransformation.mo11610a(annotatedString);
        m7413f(transformedTextMo11610a, annotatedString.length(), 0, 2, null);
        return new TransformedText(transformedTextMo11610a.getText(), new ValidatingOffsetMapping(transformedTextMo11610a.getOffsetMapping(), annotatedString.length(), transformedTextMo11610a.getText().length()));
    }

    /* JADX INFO: renamed from: d */
    public static final OffsetMapping m7411d() {
        return f10520a;
    }

    /* JADX INFO: renamed from: e */
    public static final void m7412e(TransformedText transformedText, int i3, int i4) {
        int length = transformedText.getText().length();
        int iMin = Math.min(i3, i4);
        for (int i5 = 0; i5 < iMin; i5++) {
            m7414g(transformedText.getOffsetMapping().mo7407b(i5), length, i5);
        }
        m7414g(transformedText.getOffsetMapping().mo7407b(i3), length, i3);
        int iMin2 = Math.min(length, i4);
        for (int i6 = 0; i6 < iMin2; i6++) {
            m7415h(transformedText.getOffsetMapping().mo7406a(i6), i3, i6);
        }
        m7415h(transformedText.getOffsetMapping().mo7406a(length), i3, length);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m7413f(TransformedText transformedText, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 100;
        }
        m7412e(transformedText, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m7414g(int i3, int i4, int i5) {
        if (i3 < 0 || i3 > i4) {
            throw new IllegalStateException(("OffsetMapping.originalToTransformed returned invalid mapping: " + i5 + " -> " + i3 + " is not in range of transformed text [0, " + i4 + ']').toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m7415h(int i3, int i4, int i5) {
        if (i3 < 0 || i3 > i4) {
            throw new IllegalStateException(("OffsetMapping.transformedToOriginal returned invalid mapping: " + i5 + " -> " + i3 + " is not in range of original text [0, " + i4 + ']').toString());
        }
    }
}
