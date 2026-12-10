package androidx.compose.foundation.content;

import androidx.compose.p005ui.platform.ClipEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/platform/ClipEntry;", "", "a", "(Landroidx/compose/ui/platform/ClipEntry;)Ljava/lang/String;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TransferableContent_androidKt {
    /* JADX INFO: renamed from: a */
    public static final String m4288a(ClipEntry clipEntry) {
        int itemCount = clipEntry.getClipData().getItemCount();
        boolean z2 = false;
        for (int i3 = 0; i3 < itemCount; i3++) {
            z2 = z2 || clipEntry.getClipData().getItemAt(i3).getText() != null;
        }
        if (!z2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int itemCount2 = clipEntry.getClipData().getItemCount();
        boolean z3 = false;
        for (int i4 = 0; i4 < itemCount2; i4++) {
            CharSequence text = clipEntry.getClipData().getItemAt(i4).getText();
            if (text != null) {
                if (z3) {
                    sb.append("\n");
                }
                sb.append(text);
                z3 = true;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
