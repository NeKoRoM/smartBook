package androidx.compose.p005ui.autofill;

import androidx.compose.p005ui.ExperimentalComposeUiApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@ExperimentalComposeUiApi
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/autofill/AutofillTree;", "", "<init>", "()V", "", "id", "", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/String;)Lkotlin/Unit;", "", "Landroidx/compose/ui/autofill/AutofillNode;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "children", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AutofillTree {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map children = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getChildren() {
        return this.children;
    }

    /* JADX INFO: renamed from: b */
    public final Unit m17014b(int id, String value) {
        Function1 onFill;
        AutofillNode autofillNode = (AutofillNode) this.children.get(Integer.valueOf(id));
        if (autofillNode == null || (onFill = autofillNode.getOnFill()) == null) {
            return null;
        }
        onFill.invoke(value);
        return Unit.f175455a;
    }
}
