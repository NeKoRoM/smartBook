package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/input/key/KeyEvent;", "", "a", "(Landroid/view/KeyEvent;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KeyEventHelpers_androidKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m7089a(KeyEvent keyEvent) {
        return keyEvent.getKeyCode() == 4 && KeyEventType.m19198f(KeyEvent_androidKt.m19206b(keyEvent), KeyEventType.INSTANCE.m19203b());
    }

    /* JADX INFO: renamed from: b */
    public static final void m7090b() {
    }
}
