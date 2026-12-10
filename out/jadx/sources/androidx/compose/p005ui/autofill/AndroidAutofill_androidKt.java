package androidx.compose.p005ui.autofill;

import android.util.Log;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.compose.p005ui.geometry.Rect;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p359d.AbstractC22955e;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\t\u001a\u00020\u0003*\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/autofill/AndroidAutofill;", "Landroid/view/ViewStructure;", "root", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/autofill/AndroidAutofill;Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "a", "(Landroidx/compose/ui/autofill/AndroidAutofill;Landroid/util/SparseArray;)V", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidAutofill_androidKt {
    /* JADX INFO: renamed from: a */
    public static final void m16993a(AndroidAutofill androidAutofill, SparseArray sparseArray) {
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            AutofillValue autofillValueM143691a = AbstractC22955e.m143691a(sparseArray.get(iKeyAt));
            AutofillApi26Helper autofillApi26Helper = AutofillApi26Helper.f26030a;
            if (autofillApi26Helper.m17002d(autofillValueM143691a)) {
                androidAutofill.getAutofillTree().m17014b(iKeyAt, autofillApi26Helper.m17007i(autofillValueM143691a).toString());
            } else {
                if (autofillApi26Helper.m17000b(autofillValueM143691a)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (autofillApi26Helper.m17001c(autofillValueM143691a)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (autofillApi26Helper.m17003e(autofillValueM143691a)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m16994b(AndroidAutofill androidAutofill, ViewStructure viewStructure) {
        int iM16995a = AutofillApi23Helper.f26029a.m16995a(viewStructure, androidAutofill.getAutofillTree().getChildren().size());
        for (Map.Entry entry : androidAutofill.getAutofillTree().getChildren().entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            AutofillNode autofillNode = (AutofillNode) entry.getValue();
            AutofillApi23Helper autofillApi23Helper = AutofillApi23Helper.f26029a;
            ViewStructure viewStructureM16996b = autofillApi23Helper.m16996b(viewStructure, iM16995a);
            if (viewStructureM16996b != null) {
                AutofillApi26Helper autofillApi26Helper = AutofillApi26Helper.f26030a;
                AutofillId autofillIdM16999a = autofillApi26Helper.m16999a(viewStructure);
                Intrinsics.m151741g(autofillIdM16999a);
                autofillApi26Helper.m17005g(viewStructureM16996b, autofillIdM16999a, iIntValue);
                autofillApi23Helper.m16998d(viewStructureM16996b, iIntValue, androidAutofill.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getContext().getPackageName(), null, null);
                autofillApi26Helper.m17006h(viewStructureM16996b, ContentDataType.INSTANCE.m17022a());
                List autofillTypes = autofillNode.getAutofillTypes();
                ArrayList arrayList = new ArrayList(autofillTypes.size());
                int size = autofillTypes.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(AndroidAutofillType_androidKt.m16992a((AutofillType) autofillTypes.get(i3)));
                }
                autofillApi26Helper.m17004f(viewStructureM16996b, (String[]) arrayList.toArray(new String[0]));
                Rect boundingBox = autofillNode.getBoundingBox();
                if (boundingBox == null) {
                    Log.w("Autofill Warning", "Bounding box not set.\n                        Did you call perform autofillTree before the component was positioned? ");
                } else {
                    int iRound = Math.round(boundingBox.m17496o());
                    int iRound2 = Math.round(boundingBox.m17499r());
                    int iRound3 = Math.round(boundingBox.m17497p());
                    int iRound4 = Math.round(boundingBox.m17490i()) - iRound2;
                    AutofillApi23Helper.f26029a.m16997c(viewStructureM16996b, iRound, iRound2, 0, 0, iRound3 - iRound, iRound4);
                }
            }
            iM16995a++;
        }
    }
}
