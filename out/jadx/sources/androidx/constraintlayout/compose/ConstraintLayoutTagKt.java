package androidx.constraintlayout.compose;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\f\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "layoutId", "tag", "c", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/Measurable;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;", "constraintLayoutTag", "a", "constraintLayoutId", "constraintlayout-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConstraintLayoutTagKt {
    /* JADX INFO: renamed from: a */
    public static final Object m24030a(Measurable measurable) {
        Object objMo19638v = measurable.mo19638v();
        ConstraintLayoutTagParentData constraintLayoutTagParentData = objMo19638v instanceof ConstraintLayoutTagParentData ? (ConstraintLayoutTagParentData) objMo19638v : null;
        if (constraintLayoutTagParentData != null) {
            return constraintLayoutTagParentData.getConstraintLayoutId();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m24031b(Measurable measurable) {
        Object objMo19638v = measurable.mo19638v();
        ConstraintLayoutTagParentData constraintLayoutTagParentData = objMo19638v instanceof ConstraintLayoutTagParentData ? (ConstraintLayoutTagParentData) objMo19638v : null;
        if (constraintLayoutTagParentData != null) {
            return constraintLayoutTagParentData.getConstraintLayoutTag();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m24032c(Modifier modifier, final String str, String str2) {
        if (str2 == null) {
            return LayoutIdKt.m19667b(modifier, str);
        }
        return modifier.mo2732j0(new ConstraintLayoutTag(str2, str, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutTagKt$layoutId$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m24034b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("constraintLayoutId");
                inspectorInfo.m21306c(str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m24034b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a()));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Modifier m24033d(Modifier modifier, String str, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        return m24032c(modifier, str, str2);
    }
}
