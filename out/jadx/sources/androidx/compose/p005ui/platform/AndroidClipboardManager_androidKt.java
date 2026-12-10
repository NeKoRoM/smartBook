package androidx.compose.p005ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.SpanStyle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\b*\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r*\n\u0010\u000f\"\u00020\u000e2\u00020\u000e¨\u0006\u0010"}, m150671d2 = {"Landroid/content/ClipData;", "Landroidx/compose/ui/platform/ClipEntry;", "c", "(Landroid/content/ClipData;)Landroidx/compose/ui/platform/ClipEntry;", "Landroid/content/ClipDescription;", "Landroidx/compose/ui/platform/ClipMetadata;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/ClipDescription;)Landroidx/compose/ui/platform/ClipMetadata;", "", "Landroidx/compose/ui/text/AnnotatedString;", "a", "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/AnnotatedString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/AnnotatedString;)Ljava/lang/CharSequence;", "Landroid/content/ClipboardManager;", "NativeClipboard", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidClipboardManager_androidKt {
    /* JADX INFO: renamed from: a */
    public static final AnnotatedString m20815a(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new AnnotatedString(charSequence.toString(), null, null, 6, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i3 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, charSequence.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int iW0 = ArraysKt.m151008w0(annotationArr);
        if (iW0 >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i3];
                if (Intrinsics.m151739e(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new AnnotatedString.Range(new DecodeHelper(annotation.getValue()).m21209k(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i3 == iW0) {
                    break;
                }
                i3++;
            }
        }
        return new AnnotatedString(charSequence.toString(), arrayList, null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static final CharSequence m20816b(AnnotatedString annotatedString) {
        if (annotatedString.m21995g().isEmpty()) {
            return annotatedString.getText();
        }
        SpannableString spannableString = new SpannableString(annotatedString.getText());
        EncodeHelper encodeHelper = new EncodeHelper();
        List listM21995g = annotatedString.m21995g();
        int size = listM21995g.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range range = (AnnotatedString.Range) listM21995g.get(i3);
            SpanStyle spanStyle = (SpanStyle) range.getItem();
            int start = range.getStart();
            int end = range.getEnd();
            encodeHelper.m21278q();
            encodeHelper.m21266e(spanStyle);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", encodeHelper.m21277p()), start, end, 33);
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: c */
    public static final ClipEntry m20817c(ClipData clipData) {
        return new ClipEntry(clipData);
    }

    /* JADX INFO: renamed from: d */
    public static final ClipMetadata m20818d(ClipDescription clipDescription) {
        return new ClipMetadata(clipDescription);
    }
}
