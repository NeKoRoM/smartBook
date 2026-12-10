package androidx.compose.p005ui.text.intl;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;", "a", "()Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidPlatformLocale_androidKt {
    /* JADX INFO: renamed from: a */
    public static final PlatformLocaleDelegate m23180a() {
        return Build.VERSION.SDK_INT >= 24 ? new AndroidLocaleDelegateAPI24() : new AndroidLocaleDelegateAPI23();
    }
}
