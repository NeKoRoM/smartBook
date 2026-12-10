package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface AccessibilityViewCommand {

    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class CommandArguments {

        /* JADX INFO: renamed from: a */
        Bundle f36162a;

        /* JADX INFO: renamed from: a */
        public void m28442a(Bundle bundle) {
            this.f36162a = bundle;
        }
    }

    public static final class MoveAtGranularityArguments extends CommandArguments {
    }

    public static final class MoveHtmlArguments extends CommandArguments {
    }

    public static final class MoveWindowArguments extends CommandArguments {
    }

    public static final class ScrollToPositionArguments extends CommandArguments {
    }

    public static final class SetProgressArguments extends CommandArguments {
    }

    public static final class SetSelectionArguments extends CommandArguments {
    }

    public static final class SetTextArguments extends CommandArguments {
    }

    /* JADX INFO: renamed from: a */
    boolean mo28441a(View view, CommandArguments commandArguments);
}
