package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldCharSequence;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0010\r\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"", "", "destination", "", "destinationOffset", "startIndex", "endIndex", "", "a", "(Ljava/lang/CharSequence;[CIII)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ToCharArray_androidKt {
    /* JADX INFO: renamed from: a */
    public static final void m8044a(CharSequence charSequence, char[] cArr, int i3, int i4, int i5) {
        if (charSequence instanceof TextFieldCharSequence) {
            ((TextFieldCharSequence) charSequence).m7478i(cArr, i3, i4, i5);
            return;
        }
        while (i4 < i5) {
            cArr[i3] = charSequence.charAt(i4);
            i4++;
            i3++;
        }
    }
}
