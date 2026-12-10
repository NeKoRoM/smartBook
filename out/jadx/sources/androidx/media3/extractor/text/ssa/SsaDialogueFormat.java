package androidx.media3.extractor.text.ssa;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import com.google.common.base.Ascii;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes11.dex */
final class SsaDialogueFormat {

    /* JADX INFO: renamed from: a */
    public final int f45040a;

    /* JADX INFO: renamed from: b */
    public final int f45041b;

    /* JADX INFO: renamed from: c */
    public final int f45042c;

    /* JADX INFO: renamed from: d */
    public final int f45043d;

    /* JADX INFO: renamed from: e */
    public final int f45044e;

    private SsaDialogueFormat(int i3, int i4, int i5, int i6, int i7) {
        this.f45040a = i3;
        this.f45041b = i4;
        this.f45042c = i5;
        this.f45043d = i6;
        this.f45044e = i7;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    /* JADX INFO: renamed from: a */
    public static SsaDialogueFormat m38054a(String str) {
        Assertions.m32640a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            String strM79169e = Ascii.m79169e(strArrSplit[i7].trim());
            strM79169e.hashCode();
            switch (strM79169e) {
                case "end":
                    i4 = i7;
                    break;
                case "text":
                    i6 = i7;
                    break;
                case "start":
                    i3 = i7;
                    break;
                case "style":
                    i5 = i7;
                    break;
            }
        }
        if (i3 == -1 || i4 == -1 || i6 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i3, i4, i5, i6, strArrSplit.length);
    }
}
