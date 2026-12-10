package androidx.compose.foundation.text.handwriting;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"", "a", "Z", "()Z", "isStylusHandwritingSupported", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class StylusHandwriting_androidKt {

    /* JADX INFO: renamed from: a */
    private static final boolean f10562a;

    static {
        f10562a = Build.VERSION.SDK_INT >= 34;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m7446a() {
        return f10562a;
    }
}
